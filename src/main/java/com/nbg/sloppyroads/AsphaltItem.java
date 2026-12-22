package com.nbg.sloppyroads;

import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.translation.I18n;

/** The item form of {@link AsphaltBlock}, one subtype per variant. */
public class AsphaltItem extends ItemBlock {

    private static final String HEIGHT_KEY = SloppyRoads.MOD_ID + ".asphalt.height";

    public AsphaltItem(Block block) {
        super(block);
        setHasSubtypes(true);
    }

    @Override
    public int getMetadata(int damage) {
        return Math.min(Math.max(damage, 0), AsphaltBlock.VARIANTS - 1);
    }

    @Override
    public String getTranslationKey(ItemStack stack) {
        return super.getTranslationKey(stack) + "." + getMetadata(stack.getMetadata());
    }

    /** The block's own name, followed by the height for every variant that is not the full block. */
    @Override
    @SuppressWarnings("deprecation")
    public String getItemStackDisplayName(ItemStack stack) {
        String name = I18n.translateToLocal(getTranslationKey() + ".name").trim();
        int variant = getMetadata(stack.getMetadata());
        if (variant == 0) {
            return name;
        }
        return I18n.translateToLocalFormatted(HEIGHT_KEY, name, AsphaltBlock.heightInPixels(variant)).trim();
    }

}
