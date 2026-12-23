package com.nbg.sloppyroads;

import net.minecraft.util.text.translation.I18n;

/** Translation helper that falls back to the English text when the language file has no entry. */
public final class Lang {

    private Lang() { }

    @SuppressWarnings("deprecation")
    public static String translate(String key, String english) {
        return I18n.canTranslate(key) ? I18n.translateToLocal(key) : english;
    }

}
