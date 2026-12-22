package com.nbg.sloppyroads;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;

/** The creative inventory tab that holds everything from this mod. */
public final class SloppyRoadsTab extends CreativeTabs {

    public static final CreativeTabs INSTANCE = new SloppyRoadsTab();

    private SloppyRoadsTab() {
        super(SloppyRoads.MOD_ID);
    }

    @Override
    public ItemStack createIcon() {
        return new ItemStack(ModBlocks.BLACK_ASPHALT);
    }

}
