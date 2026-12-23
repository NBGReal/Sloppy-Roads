package com.nbg.sloppyroads;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

/** A plain item that shows a built-in English name when the language file has no entry for it. */
public class NamedItem extends Item {

    private final String englishName;

    public NamedItem(String englishName) {
        this.englishName = englishName;
    }

    @Override
    public String getItemStackDisplayName(ItemStack stack) {
        return Lang.translate(getTranslationKey(stack) + ".name", englishName).trim();
    }

}
