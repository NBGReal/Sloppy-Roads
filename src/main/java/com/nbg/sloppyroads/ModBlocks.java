/*
 * Copyright (c) 2026 CleanroomMC contributors
 * SPDX-License-Identifier: LGPL-3.0-only
 */

package com.nbg.sloppyroads;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = SloppyRoads.MOD_ID)
public final class ModBlocks {

    public static final ResourceLocation ASPHALT_ID = new ResourceLocation(SloppyRoads.MOD_ID, "asphalt");

    public static final Block ASPHALT = createAsphalt();

    private ModBlocks() { }

    private static Block createAsphalt() {
        Block block = new Block(Material.ROCK, MapColor.BLACK);
        block.setRegistryName(ASPHALT_ID);
        block.setUnlocalizedName(SloppyRoads.MOD_ID + ".asphalt");
        block.setCreativeTab(CreativeTabs.BUILDING_BLOCKS);
        block.setSoundType(SoundType.STONE);
        block.setHardness(2.0F);
        block.setResistance(10.0F);
        block.setHarvestLevel("pickaxe", 0);
        return block;
    }

    @SubscribeEvent
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        event.getRegistry().register(ASPHALT);
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().register(new ItemBlock(ASPHALT).setRegistryName(ASPHALT_ID));
    }

}
