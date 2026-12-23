package com.nbg.sloppyroads;

import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Mod.EventBusSubscriber(modid = SloppyRoads.MOD_ID)
public final class ModBlocks {

    /** Ticks the first mixer tier needs for one block. */
    private static final int BASIC_MIXER_TICKS = 80;

    public static final AsphaltBlock BLACK_ASPHALT = createAsphalt("black_asphalt", "Black Asphalt", MapColor.BLACK);
    public static final AsphaltBlock DARK_GREY_ASPHALT = createAsphalt("dark_grey_asphalt", "Dark Gray Asphalt",
            MapColor.GRAY);
    public static final AsphaltBlock GRAY_ASPHALT = createAsphalt("gray_asphalt", "Gray Asphalt", MapColor.STONE);
    public static final AsphaltBlock LIGHT_GRAY_ASPHALT = createAsphalt("light_gray_asphalt", "Light Gray Asphalt",
            MapColor.SILVER);

    /** Every asphalt block, darkest first. */
    public static final List<AsphaltBlock> ALL = Collections.unmodifiableList(
            Arrays.asList(BLACK_ASPHALT, DARK_GREY_ASPHALT, GRAY_ASPHALT, LIGHT_GRAY_ASPHALT));

    public static final AsphaltMixerBlock ASPHALT_MIXER = createMixer("asphalt_mixer", BASIC_MIXER_TICKS);

    public static final RoadPaintBlock ARROW_PAINT = createPaint("arrow_paint");
    public static final RoadPaintBlock WARNING_PAINT = createPaint("warning_paint");

    private ModBlocks() { }

    private static RoadPaintBlock createPaint(String name) {
        RoadPaintBlock block = new RoadPaintBlock();
        block.setRegistryName(SloppyRoads.MOD_ID, name);
        block.setTranslationKey(SloppyRoads.MOD_ID + "." + name);
        block.setCreativeTab(SloppyRoadsTab.INSTANCE);
        block.setHardness(0.2F);
        return block;
    }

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

    private static AsphaltMixerBlock createMixer(String name, int processTicks) {
        AsphaltMixerBlock block = new AsphaltMixerBlock(processTicks);
        block.setRegistryName(SloppyRoads.MOD_ID, name);
        block.setTranslationKey(SloppyRoads.MOD_ID + "." + name);
        block.setCreativeTab(SloppyRoadsTab.INSTANCE);
        block.setHardness(3.5F);
        block.setResistance(15.0F);
        block.setHarvestLevel("pickaxe", 0);
        return block;
    }

    @SubscribeEvent
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        for (AsphaltBlock block : ALL) {
            event.getRegistry().register(block);
        }
        event.getRegistry().register(ASPHALT_MIXER);
        event.getRegistry().register(ARROW_PAINT);
        event.getRegistry().register(WARNING_PAINT);
        GameRegistry.registerTileEntity(AsphaltMixerTileEntity.class,
                new ResourceLocation(SloppyRoads.MOD_ID, "asphalt_mixer"));
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        for (AsphaltBlock block : ALL) {
            event.getRegistry()
                    .register(new AsphaltItem(block).setRegistryName(Objects.requireNonNull(block.getRegistryName())));
        }
        event.getRegistry()
                .register(new NamedItemBlock(ASPHALT_MIXER, "Asphalt Mixer")
                        .setRegistryName(Objects.requireNonNull(ASPHALT_MIXER.getRegistryName())));
        event.getRegistry()
                .register(new NamedItemBlock(ARROW_PAINT, "Arrow")
                        .setRegistryName(Objects.requireNonNull(ARROW_PAINT.getRegistryName())));
        event.getRegistry()
                .register(new NamedItemBlock(WARNING_PAINT, "Warning")
                        .setRegistryName(Objects.requireNonNull(WARNING_PAINT.getRegistryName())));
    }

}
