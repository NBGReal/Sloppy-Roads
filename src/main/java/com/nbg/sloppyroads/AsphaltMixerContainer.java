package com.nbg.sloppyroads;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;

public class AsphaltMixerContainer extends Container {

    /** Slot positions, shared with the background texture. */
    public static final int INPUT_X = 8;
    public static final int[] INPUT_Y = { 20, 38, 56, 74 };
    public static final int OUTPUT_X = 146;
    public static final int OUTPUT_Y = 47;
    public static final int GUI_HEIGHT = 188;

    private static final int PLAYER_INVENTORY_Y = 106;
    private static final int PROGRESS_ID = 0;

    private final AsphaltMixerTileEntity tile;
    private int lastProgress = -1;

    public AsphaltMixerContainer(InventoryPlayer playerInventory, AsphaltMixerTileEntity tile) {
        this.tile = tile;
        IItemHandler inventory = tile.getInventory();
        addSlotToContainer(new SlotItemHandler(inventory, AsphaltMixerTileEntity.GRAVEL, INPUT_X, INPUT_Y[0]));
        addSlotToContainer(new SlotItemHandler(inventory, AsphaltMixerTileEntity.SAND, INPUT_X, INPUT_Y[1]));
        addSlotToContainer(new SlotItemHandler(inventory, AsphaltMixerTileEntity.COAL, INPUT_X, INPUT_Y[2]));
        addSlotToContainer(new SlotItemHandler(inventory, AsphaltMixerTileEntity.DYE, INPUT_X, INPUT_Y[3]));
        addSlotToContainer(new SlotItemHandler(inventory, AsphaltMixerTileEntity.OUTPUT, OUTPUT_X, OUTPUT_Y) {

            @Override
            public boolean isItemValid(ItemStack stack) {
                return false;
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

    public AsphaltMixerTileEntity getTile() {
        return tile;
    }

    @Override
    public boolean canInteractWith(EntityPlayer player) {
        BlockPosHolder position = new BlockPosHolder(tile);
        return tile.getWorld().getTileEntity(tile.getPos()) == tile
                && player.getDistanceSq(position.x, position.y, position.z) <= 64.0;
    }

    @Override
    public void detectAndSendChanges() {
        super.detectAndSendChanges();
        int progress = tile.getProgress();
        if (progress != lastProgress) {
            for (IContainerListener listener : listeners) {
                listener.sendWindowProperty(this, PROGRESS_ID, progress);
            }
            lastProgress = progress;
        }
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void updateProgressBar(int id, int data) {
        if (id == PROGRESS_ID) {
            tile.setProgress(data);
        }
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer player, int index) {
        ItemStack result = ItemStack.EMPTY;
        Slot slot = inventorySlots.get(index);
        if (slot != null && slot.getHasStack()) {
            ItemStack stack = slot.getStack();
            result = stack.copy();
            int machineEnd = AsphaltMixerTileEntity.SLOT_COUNT;
            int inventoryEnd = machineEnd + 27;
            int hotbarEnd = inventoryEnd + 9;
            if (index < machineEnd) {
                if (!mergeItemStack(stack, machineEnd, hotbarEnd, true)) {
                    return ItemStack.EMPTY;
                }
            } else if (!mergeItemStack(stack, 0, AsphaltMixerTileEntity.OUTPUT, false)) {
                if (index < inventoryEnd) {
                    if (!mergeItemStack(stack, inventoryEnd, hotbarEnd, false)) {
                        return ItemStack.EMPTY;
                    }
                } else if (!mergeItemStack(stack, machineEnd, inventoryEnd, false)) {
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
        }
        return result;
    }

    /** The centre of the mixer's block, for the distance check. */
    private static final class BlockPosHolder {

        private final double x;
        private final double y;
        private final double z;

        private BlockPosHolder(AsphaltMixerTileEntity tile) {
            this.x = tile.getPos().getX() + 0.5;
            this.y = tile.getPos().getY() + 0.5;
            this.z = tile.getPos().getZ() + 0.5;
        }

    }

}
