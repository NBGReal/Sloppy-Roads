package com.nbg.sloppyroads;

import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.translation.I18n;

/** The item form of {@link AsphaltBlock}, one subtype per variant. */
public class AsphaltItem extends ItemBlock {

    private static final String HEIGHT_KEY = SloppyRoads.MOD_ID + ".asphalt.height";

    private final AsphaltBlock asphalt;

    public AsphaltItem(AsphaltBlock block) {
        super(block);
        this.asphalt = block;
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

    /**
     * The block's name, followed by the height for every variant that is not the full block. The language file is used
     * when it has the entries, otherwise the English names built into the block.
     */
    @Override
    @SuppressWarnings("deprecation")
    public String getItemStackDisplayName(ItemStack stack) {
        String nameKey = getTranslationKey() + ".name";
        String name = I18n.canTranslate(nameKey) ? I18n.translateToLocal(nameKey).trim() : asphalt.getEnglishName();
        int variant = getMetadata(stack.getMetadata());
        if (variant == 0) {
            return name;
        }
        int height = AsphaltBlock.heightInPixels(variant);
        if (I18n.canTranslate(HEIGHT_KEY)) {
            return I18n.translateToLocalFormatted(HEIGHT_KEY, name, height).trim();
        }
        return name + " (" + height + "px)";
    }

}
