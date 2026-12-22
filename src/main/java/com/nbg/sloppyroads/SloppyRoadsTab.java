package com.nbg.sloppyroads;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.translation.I18n;

/** The creative inventory tab that holds everything from this mod. */
public final class SloppyRoadsTab extends CreativeTabs {

    public static final CreativeTabs INSTANCE = new SloppyRoadsTab();

    private static final String NAME_KEY = "itemGroup." + SloppyRoads.MOD_ID;
    private static final String ENGLISH_NAME = "Sloppy Roads";

    private SloppyRoadsTab() {
        super(SloppyRoads.MOD_ID);
    }

    @Override
    public ItemStack createIcon() {
        return new ItemStack(ModBlocks.BLACK_ASPHALT);
    }

    /** The language file entry when there is one, otherwise the English name, which is shown as is. */
    @Override
    @SuppressWarnings("deprecation")
    public String getTranslationKey() {
        return I18n.canTranslate(NAME_KEY) ? NAME_KEY : ENGLISH_NAME;
    }

}
