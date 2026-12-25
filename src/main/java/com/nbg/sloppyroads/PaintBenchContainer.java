package com.nbg.sloppyroads;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.inventory.InventoryCraftResult;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.oredict.OreDictionary;

/**
 * One dye in, {@value #PAINTS_PER_DYE} of the chosen road paint out. Nothing is stored in the world: whatever is left
 * in the input goes back to the player when the bench is closed.
 */
public class PaintBenchContainer extends Container {

    public static final int PAINTS_PER_DYE = 16;

    /** Slot positions, shared with the background texture. */
    public static final int INPUT_X = 62;
    public static final int OUTPUT_X = 116;
    public static final int BENCH_Y = 106;
    public static final int PLAYER_INVENTORY_Y = 136;

    private static final int INPUT = 0;
    private static final int OUTPUT = 1;
    private static final int PLAYER_START = 2;
    private static final int HOTBAR_START = PLAYER_START + 27;
    private static final int PLAYER_END = HOTBAR_START + 9;

    private final World world;
    private final BlockPos pos;
    private final InventoryBasic input = new InventoryBasic("PaintBench", false, 1) {

        @Override
        public void markDirty() {
            super.markDirty();
            updateOutput();
        }

    };
    private final InventoryCraftResult output = new InventoryCraftResult();

    /** Index into {@link ModBlocks#PAINTS}, or -1 while nothing is chosen. */
    private int selected = -1;

    public PaintBenchContainer(InventoryPlayer playerInventory, World world, BlockPos pos) {
        this.world = world;
        this.pos = pos;
        addSlotToContainer(new Slot(input, 0, INPUT_X, BENCH_Y) {

            @Override
            public boolean isItemValid(ItemStack stack) {
                return isDye(stack, "dyeWhite") || isDye(stack, "dyeYellow");
            }

        });
        addSlotToContainer(new Slot(output, 0, OUTPUT_X, BENCH_Y) {

            @Override
            public boolean isItemValid(ItemStack stack) {
                return false;
            }

            @Override
            public ItemStack onTake(EntityPlayer player, ItemStack stack) {
                input.decrStackSize(0, 1);
                updateOutput();
                return stack;
            }

        });
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                addSlotToContainer(new Slot(playerInventory, column + row * 9 + 9, 8 + column * 18,
                        PLAYER_INVENTORY_Y + row * 18));
            }
        }
        for (int column = 0; column < 9; column++) {
            addSlotToContainer(new Slot(playerInventory, column, 8 + column * 18, PLAYER_INVENTORY_Y + 58));
        }
    }

    public int getSelected() {
        return selected;
    }

    /** Vanilla's container button packet, used to say which paint was picked. It carries one signed byte. */
    @Override
    public boolean enchantItem(EntityPlayer player, int id) {
        if (id < -1 || id >= ModBlocks.PAINTS.size()) {
            return false;
        }
        selected = id;
        updateOutput();
        return true;
    }

    private void updateOutput() {
        ItemStack result = ItemStack.EMPTY;
        if (selected >= 0) {
            RoadPaintBlock paint = ModBlocks.PAINTS.get(selected);
            if (isDye(input.getStackInSlot(0), paint.isYellow() ? "dyeYellow" : "dyeWhite")) {
                result = new ItemStack(paint, PAINTS_PER_DYE);
            }
        }
        output.setInventorySlotContents(0, result);
    }

    private static boolean isDye(ItemStack stack, String ore) {
        if (stack.isEmpty()) {
            return false;
        }
        int id = OreDictionary.getOreID(ore);
        for (int candidate : OreDictionary.getOreIDs(stack)) {
            if (candidate == id) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean canInteractWith(EntityPlayer player) {
        return world.getBlockState(pos).getBlock() instanceof PaintBenchBlock
                && player.getDistanceSq(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) <= 64.0;
    }

    @Override
    public void onContainerClosed(EntityPlayer player) {
        super.onContainerClosed(player);
        if (!world.isRemote) {
            clearContainer(player, world, input);
        }
    }

    /** Stops a double click from pulling paint out of the output without paying for it. */
    @Override
    public boolean canMergeSlot(ItemStack stack, Slot slot) {
        return slot.inventory != output && super.canMergeSlot(stack, slot);
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer player, int index) {
        ItemStack result = ItemStack.EMPTY;
        Slot slot = inventorySlots.get(index);
        if (slot != null && slot.getHasStack()) {
            ItemStack stack = slot.getStack();
            result = stack.copy();
            if (index == OUTPUT || index == INPUT) {
                if (!mergeItemStack(stack, PLAYER_START, PLAYER_END, index == OUTPUT)) {
                    return ItemStack.EMPTY;
                }
            } else if (!mergeItemStack(stack, INPUT, INPUT + 1, false)) {
                if (index < HOTBAR_START) {
                    if (!mergeItemStack(stack, HOTBAR_START, PLAYER_END, false)) {
                        return ItemStack.EMPTY;
                    }
                } else if (!mergeItemStack(stack, PLAYER_START, HOTBAR_START, false)) {
                    return ItemStack.EMPTY;
                }
            }
            if (stack.isEmpty()) {
                slot.putStack(ItemStack.EMPTY);
            } else {
                slot.onSlotChanged();
            }
            if (stack.getCount() == result.getCount()) {
                return ItemStack.EMPTY;
            }
            slot.onTake(player, stack);
            // like a crafting table: paint that did not fit is dropped rather than lost
            if (index == OUTPUT) {
                player.dropItem(stack, false);
            }
        }
        return result;
    }

}
