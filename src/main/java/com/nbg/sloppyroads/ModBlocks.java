package com.nbg.sloppyroads;

import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.util.Objects;

@Mod.EventBusSubscriber(modid = SloppyRoads.MOD_ID)
public final class ModBlocks {

    public static final Block ASPHALT = createAsphalt();

    private ModBlocks() { }

    private static Block createAsphalt() {
        Block block = new AsphaltBlock();
        block.setRegistryName(SloppyRoads.MOD_ID, "asphalt");
        block.setTranslationKey(SloppyRoads.MOD_ID + ".asphalt");
        block.setCreativeTab(CreativeTabs.BUILDING_BLOCKS);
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
        event.getRegistry()
                .register(new AsphaltItem(ASPHALT).setRegistryName(Objects.requireNonNull(ASPHALT.getRegistryName())));
    }

}
