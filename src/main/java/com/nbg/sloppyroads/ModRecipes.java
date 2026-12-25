package com.nbg.sloppyroads;

import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Stacking asphalt layers back together. Every mix of layers of one colour that adds up to a full block or less has a
 * shapeless recipe, made here rather than as hundreds of files.
 */
@Mod.EventBusSubscriber(modid = SloppyRoads.MOD_ID)
public final class ModRecipes {

    /** A full block, counted in 2px pieces. */
    private static final int FULL = AsphaltBlock.VARIANTS;

    private ModRecipes() { }

    @SubscribeEvent
    public static void registerRecipes(RegistryEvent.Register<IRecipe> event) {
        for (AsphaltBlock block : ModBlocks.ALL) {
            addCombinations(event.getRegistry(), block, new ArrayList<>(), 1, 0);
        }
    }

    /** Tries every next piece no smaller than the last one, so each mix is registered once. */
    private static void addCombinations(IForgeRegistry<IRecipe> registry, AsphaltBlock block, List<Integer> pieces,
            int smallest, int total) {
        for (int units = smallest; units < FULL && total + units <= FULL; units++) {
            pieces.add(units);
            if (pieces.size() > 1) {
                register(registry, block, pieces, total + units);
            }
            addCombinations(registry, block, pieces, units, total + units);
            pieces.remove(pieces.size() - 1);
        }
    }

    private static void register(IForgeRegistry<IRecipe> registry, AsphaltBlock block, List<Integer> pieces,
            int total) {
        NonNullList<Ingredient> ingredients = NonNullList.create();
        StringBuilder name = new StringBuilder("combine_")
                .append(Objects.requireNonNull(block.getRegistryName()).getPath());
        for (int units : pieces) {
            // metadata 0 is the full block, and each step up is one piece shorter
            ingredients.add(Ingredient.fromStacks(new ItemStack(block, 1, FULL - units)));
            name.append('_').append(units);
        }
        ShapelessRecipes recipe = new ShapelessRecipes(SloppyRoads.MOD_ID + ":combine_asphalt",
                new ItemStack(block, 1, FULL - total), ingredients);
        registry.register(recipe.setRegistryName(new ResourceLocation(SloppyRoads.MOD_ID, name.toString())));
    }

}
