package com.nbg.sloppyroads;

import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;

/** An item block that shows a built-in English name when the language file has no entry for it. */
public class NamedItemBlock extends ItemBlock {

    private final String englishName;

    public NamedItemBlock(Block block, String englishName) {
        super(block);
        this.englishName = englishName;
    }

    @Override
    public String getItemStackDisplayName(ItemStack stack) {
        return Lang.translate(getTranslationKey(stack) + ".name", englishName).trim();
    }

}
