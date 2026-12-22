package com.nbg.sloppyroads;

import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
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

    public static final AsphaltBlock BLACK_ASPHALT = createAsphalt("black_asphalt", "Black Asphalt", MapColor.BLACK);
    public static final AsphaltBlock DARK_GREY_ASPHALT = createAsphalt("dark_grey_asphalt", "Dark Gray Asphalt",
            MapColor.GRAY);
    public static final AsphaltBlock GRAY_ASPHALT = createAsphalt("gray_asphalt", "Gray Asphalt", MapColor.STONE);
    public static final AsphaltBlock LIGHT_GRAY_ASPHALT = createAsphalt("light_gray_asphalt", "Light Gray Asphalt",
            MapColor.SILVER);

    /** Every asphalt block, darkest first. */
    public static final List<AsphaltBlock> ALL = Collections.unmodifiableList(
            Arrays.asList(BLACK_ASPHALT, DARK_GREY_ASPHALT, GRAY_ASPHALT, LIGHT_GRAY_ASPHALT));

    private ModBlocks() { }

    private static AsphaltBlock createAsphalt(String name, String englishName, MapColor color) {
        AsphaltBlock block = new AsphaltBlock(color, englishName);
        block.setRegistryName(SloppyRoads.MOD_ID, name);
        block.setTranslationKey(SloppyRoads.MOD_ID + "." + name);
        block.setCreativeTab(SloppyRoadsTab.INSTANCE);
        block.setHardness(2.0F);
        block.setResistance(10.0F);
        block.setHarvestLevel("pickaxe", 0);
        return block;
    }

    @SubscribeEvent
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        for (AsphaltBlock block : ALL) {
            event.getRegistry().register(block);
        }
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        for (AsphaltBlock block : ALL) {
            event.getRegistry()
                    .register(new AsphaltItem(block).setRegistryName(Objects.requireNonNull(block.getRegistryName())));
        }
    }

}
