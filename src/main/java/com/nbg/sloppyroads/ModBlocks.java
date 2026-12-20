package com.nbg.sloppyroads;

import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Mod.EventBusSubscriber(modid = SloppyRoads.MOD_ID)
public final class ModBlocks {

    private static final int[] LAYER_PIXELS = { 2, 4, 6, 8, 10, 12, 14 };

    public static final Block ASPHALT = configure(new Block(Material.ROCK, MapColor.BLACK), "asphalt");

    /** The full block followed by every layer, from thinnest to thickest. */
    public static final List<Block> ALL = createAll();

    private ModBlocks() { }

    private static List<Block> createAll() {
        List<Block> blocks = new ArrayList<>();
        blocks.add(ASPHALT);
        for (int pixels : LAYER_PIXELS) {
            blocks.add(configure(new AsphaltLayerBlock(pixels), "asphalt_" + pixels + "px"));
        }
        return Collections.unmodifiableList(blocks);
    }

    private static Block configure(Block block, String name) {
        block.setRegistryName(SloppyRoads.MOD_ID, name);
        block.setTranslationKey(SloppyRoads.MOD_ID + "." + name);
        block.setCreativeTab(CreativeTabs.BUILDING_BLOCKS);
        block.setHardness(2.0F);
        block.setResistance(10.0F);
        block.setHarvestLevel("pickaxe", 0);
        return block;
    }

    @SubscribeEvent
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        for (Block block : ALL) {
            event.getRegistry().register(block);
        }
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        for (Block block : ALL) {
            event.getRegistry().register(new ItemBlock(block).setRegistryName(Objects.requireNonNull(block.getRegistryName())));
        }
    }

}
