package com.nbg.sloppyroads.jei;

import com.nbg.sloppyroads.AsphaltMixerTileEntity;

import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IRecipeWrapper;

import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** One batch of one colour. The inputs are in the same order as the mixer's slots. */
public class MixerRecipe implements IRecipeWrapper {

    private final List<List<ItemStack>> inputs;
    private final ItemStack output;

    private MixerRecipe(ItemStack dye) {
        List<ItemStack> coal = Arrays.asList(new ItemStack(Items.COAL, AsphaltMixerTileEntity.COAL_PER_BATCH, 0),
                new ItemStack(Items.COAL, AsphaltMixerTileEntity.COAL_PER_BATCH, 1));
        this.inputs = Arrays.asList(
                ores("gravel", AsphaltMixerTileEntity.GRAVEL_PER_BATCH),
                ores("sand", AsphaltMixerTileEntity.SAND_PER_BATCH),
                coal,
                dye.isEmpty() ? Collections.<ItemStack>emptyList() : Collections.singletonList(dye));
        this.output = new ItemStack(AsphaltMixerTileEntity.colourFor(dye), AsphaltMixerTileEntity.BLOCKS_PER_BATCH);
    }

    public static List<MixerRecipe> all() {
        return Arrays.asList(
                new MixerRecipe(ItemStack.EMPTY),
                new MixerRecipe(dye(EnumDyeColor.GRAY)),
                new MixerRecipe(dye(EnumDyeColor.SILVER)),
                new MixerRecipe(dye(EnumDyeColor.WHITE)));
    }

    private static ItemStack dye(EnumDyeColor colour) {
        return new ItemStack(Items.DYE, 1, colour.getDyeDamage());
    }

    private static List<ItemStack> ores(String name, int count) {
        List<ItemStack> stacks = new ArrayList<>();
        for (ItemStack ore : OreDictionary.getOres(name)) {
            ItemStack stack = ore.copy();
            stack.setCount(count);
            stacks.add(stack);
        }
        return stacks;
    }

    @Override
    public void getIngredients(IIngredients ingredients) {
        ingredients.setInputLists(VanillaTypes.ITEM, inputs);
        ingredients.setOutput(VanillaTypes.ITEM, output);
    }

}
