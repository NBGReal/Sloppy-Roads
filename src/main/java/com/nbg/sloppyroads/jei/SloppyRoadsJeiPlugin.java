package com.nbg.sloppyroads.jei;

import com.nbg.sloppyroads.AsphaltMixerGui;
import com.nbg.sloppyroads.ModBlocks;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;

import net.minecraft.item.ItemStack;

/** Found and loaded by JEI/HEI itself, so nothing here runs when neither is installed. */
@JEIPlugin
public class SloppyRoadsJeiPlugin implements IModPlugin {

    @Override
    public void registerCategories(IRecipeCategoryRegistration registry) {
        registry.addRecipeCategories(new MixerCategory(registry.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void register(IModRegistry registry) {
        registry.addRecipes(MixerRecipe.all(), MixerCategory.UID);
        registry.addRecipeCatalyst(new ItemStack(ModBlocks.ASPHALT_MIXER), MixerCategory.UID);
        registry.addRecipeCatalyst(new ItemStack(ModBlocks.ADVANCED_ASPHALT_MIXER), MixerCategory.UID);
        // clicking the progress arrow in either mixer opens the recipes
        registry.addRecipeClickArea(AsphaltMixerGui.class, 84, 47, 24, 17, MixerCategory.UID);
    }

}
