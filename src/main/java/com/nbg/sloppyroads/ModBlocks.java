package com.nbg.sloppyroads;

import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Mod.EventBusSubscriber(modid = SloppyRoads.MOD_ID)
public final class ModBlocks {

    public static final Block BLACK_ASPHALT = createAsphalt("black_asphalt", MapColor.BLACK);
    public static final Block DARK_GREY_ASPHALT = createAsphalt("dark_grey_asphalt", MapColor.GRAY);
    public static final Block GRAY_ASPHALT = createAsphalt("gray_asphalt", MapColor.STONE);
    public static final Block LIGHT_GRAY_ASPHALT = createAsphalt("light_gray_asphalt", MapColor.SILVER);

    /** Every asphalt block, darkest first. */
    public static final List<Block> ALL = Collections.unmodifiableList(
            Arrays.asList(BLACK_ASPHALT, DARK_GREY_ASPHALT, GRAY_ASPHALT, LIGHT_GRAY_ASPHALT));

    private ModBlocks() { }

    private static Block createAsphalt(String name, MapColor color) {
        Block block = new AsphaltBlock(color);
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
            event.getRegistry()
                    .register(new AsphaltItem(block).setRegistryName(Objects.requireNonNull(block.getRegistryName())));
        }
    }

}
