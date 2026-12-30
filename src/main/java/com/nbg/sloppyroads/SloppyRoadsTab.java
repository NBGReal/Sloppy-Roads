package com.nbg.sloppyroads;

import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.text.translation.I18n;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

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

    /**
     * Vanilla lists a tab by item id, and an existing world hands newly added items whatever ids are free. Sorting here
     * keeps the same order in every world.
     */
    @Override
    @SideOnly(Side.CLIENT)
    public void displayAllRelevantItems(NonNullList<ItemStack> items) {
        super.displayAllRelevantItems(items);
        List<Item> order = order();
        // the sort is stable, so the heights of one asphalt block stay in their own order
        items.sort(Comparator.comparingInt((ItemStack stack) -> order.indexOf(stack.getItem())));
    }

    private static List<Item> order() {
        List<Block> blocks = new ArrayList<>(ModBlocks.ALL);
        blocks.add(ModBlocks.ASPHALT_MIXER);
        blocks.add(ModBlocks.ADVANCED_ASPHALT_MIXER);
        blocks.add(ModBlocks.PAINT_BENCH);
        blocks.addAll(ModBlocks.PAINTS);
        List<Item> order = new ArrayList<>();
        for (Block block : blocks) {
            order.add(Item.getItemFromBlock(block));
        }
        order.addAll(Arrays.asList(ModItems.ASPHALT_MIXER_MAINBOARD, ModItems.ADVANCED_ASPHALT_MIXER_MAINBOARD,
                ModItems.IRON_ASPHALT_CUTTER, ModItems.STEEL_ASPHALT_CUTTER, ModItems.DIAMOND_ASPHALT_CUTTER));
        return order;
    }

}
