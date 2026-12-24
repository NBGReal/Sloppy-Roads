package com.nbg.sloppyroads;

import net.minecraft.init.Items;
import net.minecraft.block.state.IBlockState;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.energy.EnergyStorage;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.oredict.OreDictionary;

/**
 * Makes 16 asphalt blocks from 12 gravel, 12 sand, 2 coal and, optionally, one dye. Without a dye the blocks are
 * black, gray dye makes dark gray, light gray dye makes gray and white dye (or bone meal) makes light gray.
 */
public class AsphaltMixerTileEntity extends TileEntity implements ITickable {

    public static final int GRAVEL = 0;
    public static final int SAND = 1;
    public static final int COAL = 2;
    public static final int DYE = 3;
    public static final int OUTPUT = 4;
    public static final int SLOT_COUNT = 5;

    /** What one batch takes, and how many blocks it makes. */
    public static final int GRAVEL_PER_BATCH = 12;
    public static final int SAND_PER_BATCH = 12;
    public static final int COAL_PER_BATCH = 2;
    public static final int BLOCKS_PER_BATCH = 16;

    private static final int DEFAULT_PROCESS_TICKS = 80;

    public static final int ENERGY_CAPACITY = 80000;
    private static final int DEFAULT_ENERGY_PER_TICK = 80;

    private final MixerEnergy energy = new MixerEnergy();

    private final ItemStackHandler inventory = new ItemStackHandler(SLOT_COUNT) {

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return isValidInput(slot, stack);
        }

        @Override
        public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
            return isValidInput(slot, stack) ? super.insertItem(slot, stack, simulate) : stack;
        }

        @Override
        protected void onContentsChanged(int slot) {
            markDirty();
        }

    };

    /** What hoppers and pipes see: anything valid goes in, and only the output comes out. */
    private final IItemHandler automation = new IItemHandler() {

        @Override
        public int getSlots() {
            return SLOT_COUNT;
        }

        @Override
        public ItemStack getStackInSlot(int slot) {
            return inventory.getStackInSlot(slot);
        }

        @Override
        public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
            return inventory.insertItem(slot, stack, simulate);
        }

        @Override
        public ItemStack extractItem(int slot, int amount, boolean simulate) {
            return slot == OUTPUT ? inventory.extractItem(slot, amount, simulate) : ItemStack.EMPTY;
        }

        @Override
        public int getSlotLimit(int slot) {
            return inventory.getSlotLimit(slot);
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return inventory.isItemValid(slot, stack);
        }

    };

    private int progress;

    /** Ticks the mixer stays on after it last did any work, so a patchy power supply does not make it flicker. */
    private static final int IDLE_DELAY = 20;

    private int idleTicks = IDLE_DELAY;

    /** The client's mixing sound. Typed loosely because the sound classes do not exist on a server. */
    Object soundHandle;

    public boolean isActive() {
        IBlockState state = world.getBlockState(pos);
        return state.getBlock() instanceof AsphaltMixerBlock && state.getValue(AsphaltMixerBlock.ACTIVE);
    }

    private void updateActive(boolean working) {
        idleTicks = working ? 0 : Math.min(idleTicks + 1, IDLE_DELAY);
        boolean active = idleTicks < IDLE_DELAY;
        IBlockState state = world.getBlockState(pos);
        if (state.getBlock() instanceof AsphaltMixerBlock && state.getValue(AsphaltMixerBlock.ACTIVE) != active) {
            world.setBlockState(pos, state.withProperty(AsphaltMixerBlock.ACTIVE, active), 3);
        }
    }

    /** Switching on and off changes the block state, which must not replace this tile entity and its contents. */
    @Override
    public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState) {
        return oldState.getBlock() != newState.getBlock();
    }

    public static boolean isValidInput(int slot, ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }
        return switch (slot) {
            case GRAVEL -> matchesOre(stack, "gravel");
            case SAND -> matchesOre(stack, "sand");
            case COAL -> stack.getItem() == Items.COAL || matchesOre(stack, "coal") || matchesOre(stack, "charcoal");
            case DYE -> colourFor(stack) != null;
            default -> false;
        };
    }

    /** The asphalt a dye makes, black for no dye at all, or null for a dye that makes nothing. */
    public static AsphaltBlock colourFor(ItemStack dye) {
        if (dye.isEmpty()) {
            return ModBlocks.BLACK_ASPHALT;
        }
        if (dye.getItem() != Items.DYE) {
            return null;
        }
        int damage = dye.getMetadata();
        if (damage == EnumDyeColor.GRAY.getDyeDamage()) {
            return ModBlocks.DARK_GREY_ASPHALT;
        }
        if (damage == EnumDyeColor.SILVER.getDyeDamage()) {
            return ModBlocks.GRAY_ASPHALT;
        }
        if (damage == EnumDyeColor.WHITE.getDyeDamage()) {
            return ModBlocks.LIGHT_GRAY_ASPHALT;
        }
        return null;
    }

    private static boolean matchesOre(ItemStack stack, String ore) {
        int id = OreDictionary.getOreID(ore);
        for (int candidate : OreDictionary.getOreIDs(stack)) {
            if (candidate == id) {
                return true;
            }
        }
        return false;
    }

    public ItemStackHandler getInventory() {
        return inventory;
    }

    public int getEnergy() {
        return energy.getEnergyStored();
    }

    public void setEnergy(int amount) {
        energy.set(amount);
    }

    public int getProgress() {
        return progress;
    }

    public void setProgress(int progress) {
        this.progress = progress;
    }

    public int getProcessTicks() {
        return getBlockType() instanceof AsphaltMixerBlock
                ? ((AsphaltMixerBlock) getBlockType()).getProcessTicks()
                : DEFAULT_PROCESS_TICKS;
    }

    public int getEnergyPerTick() {
        return getBlockType() instanceof AsphaltMixerBlock
                ? ((AsphaltMixerBlock) getBlockType()).getEnergyPerTick()
                : DEFAULT_ENERGY_PER_TICK;
    }

    @Override
    public void update() {
        if (world.isRemote) {
            MixerSound.tick(this);
            return;
        }
        ItemStack result = findResult();
        if (result.isEmpty() || !hasRoomFor(result)) {
            if (progress != 0) {
                progress = 0;
                markDirty();
            }
            updateActive(false);
            return;
        }
        if (!energy.consume(getEnergyPerTick())) {
            updateActive(false);
            return;
        }
        updateActive(true);
        progress++;
        if (progress >= getProcessTicks()) {
            craft(result);
            progress = 0;
        }
        markDirty();
    }

    /** The blocks the current inputs would make, or an empty stack when something is missing. */
    private ItemStack findResult() {
        if (inventory.getStackInSlot(GRAVEL).getCount() < GRAVEL_PER_BATCH
                || inventory.getStackInSlot(SAND).getCount() < SAND_PER_BATCH
                || inventory.getStackInSlot(COAL).getCount() < COAL_PER_BATCH) {
            return ItemStack.EMPTY;
        }
        AsphaltBlock block = colourFor(inventory.getStackInSlot(DYE));
        return block == null ? ItemStack.EMPTY : new ItemStack(block, BLOCKS_PER_BATCH);
    }

    private boolean hasRoomFor(ItemStack result) {
        ItemStack output = inventory.getStackInSlot(OUTPUT);
        return output.isEmpty()
                || output.getItem() == result.getItem() && output.getMetadata() == result.getMetadata()
                        && output.getCount() + result.getCount() <= output.getMaxStackSize();
    }

    private void craft(ItemStack result) {
        inventory.extractItem(GRAVEL, GRAVEL_PER_BATCH, false);
        inventory.extractItem(SAND, SAND_PER_BATCH, false);
        inventory.extractItem(COAL, COAL_PER_BATCH, false);
        if (!inventory.getStackInSlot(DYE).isEmpty()) {
            inventory.extractItem(DYE, 1, false);
        }
        ItemStack output = inventory.getStackInSlot(OUTPUT);
        if (output.isEmpty()) {
            inventory.setStackInSlot(OUTPUT, result.copy());
        } else {
            ItemStack grown = output.copy();
            grown.grow(result.getCount());
            inventory.setStackInSlot(OUTPUT, grown);
        }
    }

    public void dropContents(World world, BlockPos pos) {
        for (int slot = 0; slot < inventory.getSlots(); slot++) {
            InventoryHelper.spawnItemStack(world, pos.getX(), pos.getY(), pos.getZ(), inventory.getStackInSlot(slot));
        }
    }

    @Override
    public boolean hasCapability(Capability<?> capability, EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || capability == CapabilityEnergy.ENERGY
                || super.hasCapability(capability, facing);
    }

    @Override
    public <T> T getCapability(Capability<T> capability, EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast(automation);
        }
        if (capability == CapabilityEnergy.ENERGY) {
            return CapabilityEnergy.ENERGY.cast(energy);
        }
        return super.getCapability(capability, facing);
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound) {
        super.writeToNBT(compound);
        compound.setTag("Inventory", inventory.serializeNBT());
        compound.setInteger("Progress", progress);
        compound.setInteger("Energy", energy.getEnergyStored());
        return compound;
    }

    @Override
    public void readFromNBT(NBTTagCompound compound) {
        super.readFromNBT(compound);
        inventory.deserializeNBT(compound.getCompoundTag("Inventory"));
        progress = compound.getInteger("Progress");
        energy.set(compound.getInteger("Energy"));
    }

    /** Takes power from outside and only gives it to the mixer itself. */
    private final class MixerEnergy extends EnergyStorage {

        private MixerEnergy() {
            super(ENERGY_CAPACITY, ENERGY_CAPACITY, 0);
        }

        @Override
        public int receiveEnergy(int maxReceive, boolean simulate) {
            int received = super.receiveEnergy(maxReceive, simulate);
            if (received > 0 && !simulate) {
                markDirty();
            }
            return received;
        }

        private boolean consume(int amount) {
            if (energy < amount) {
                return false;
            }
            energy -= amount;
            return true;
        }

        private void set(int amount) {
            energy = Math.max(0, Math.min(amount, capacity));
        }

    }

}
