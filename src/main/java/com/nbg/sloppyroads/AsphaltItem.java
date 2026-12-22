package com.nbg.sloppyroads;

import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;

/** The item form of {@link AsphaltBlock}, one subtype per variant. */
public class AsphaltItem extends ItemBlock {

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

}
