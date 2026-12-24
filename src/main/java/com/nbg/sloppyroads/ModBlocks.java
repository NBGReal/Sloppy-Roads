package com.nbg.sloppyroads;

import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Mod.EventBusSubscriber(modid = SloppyRoads.MOD_ID)
public final class ModBlocks {

    /** Ticks per batch and RF per tick of each mixer tier. */
    private static final int BASIC_MIXER_TICKS = 80;
    private static final int BASIC_MIXER_POWER = 80;
    private static final int ADVANCED_MIXER_TICKS = 40;
    private static final int ADVANCED_MIXER_POWER = 100;

    public static final AsphaltBlock BLACK_ASPHALT = createAsphalt("black_asphalt", "Black Asphalt", MapColor.BLACK);
    public static final AsphaltBlock DARK_GREY_ASPHALT = createAsphalt("dark_grey_asphalt", "Dark Gray Asphalt",
            MapColor.GRAY);
    public static final AsphaltBlock GRAY_ASPHALT = createAsphalt("gray_asphalt", "Gray Asphalt", MapColor.STONE);
    public static final AsphaltBlock LIGHT_GRAY_ASPHALT = createAsphalt("light_gray_asphalt", "Light Gray Asphalt",
            MapColor.SILVER);

    /** Every asphalt block, darkest first. */
    public static final List<AsphaltBlock> ALL = Collections.unmodifiableList(
            Arrays.asList(BLACK_ASPHALT, DARK_GREY_ASPHALT, GRAY_ASPHALT, LIGHT_GRAY_ASPHALT));

    public static final AsphaltMixerBlock ASPHALT_MIXER = createMixer("asphalt_mixer", "Asphalt Mixer",
            BASIC_MIXER_TICKS, BASIC_MIXER_POWER);
    public static final AsphaltMixerBlock ADVANCED_ASPHALT_MIXER = createMixer("advanced_asphalt_mixer",
            "Advanced Asphalt Mixer", ADVANCED_MIXER_TICKS, ADVANCED_MIXER_POWER);

    /** Registry name and English name of every road paint, in creative tab order. */
    private static final String[][] PAINT_NAMES = {
            { "arrow_paint", "Arrow" },
            { "warning_paint", "Warning" },
            { "straight_line_paint", "Straight Line" },
            { "thick_straight_line_paint", "Thick Straight Line" },
            { "double_straight_line_paint", "Double Straight Line" },
            { "double_thick_straight_line_paint", "Double Thick Straight Line" },
            { "short_straight_line_paint", "Short Straight Line" },
            { "short_thick_straight_line_paint", "Short Thick Straight Line" },
            { "edge_line_paint", "Edge Line" },
            { "corner_line_paint", "Corner Line" },
            { "cross_paint", "Cross" },
            { "thick_cross_paint", "Thick Cross" },
            { "double_cross_paint", "Double Cross" },
            { "double_thick_cross_paint", "Double Thick Cross" },
            { "crossing_paint", "Crossing" },
            { "hatching_box_paint", "Hatching Box" },
            { "chevron_paint", "Chevron" },
            { "arrow_head_paint", "Arrow Head" },
            { "arrow_head_small_paint", "Arrow Head Small" },
            { "arrow_normal_stem_paint", "Arrow Normal Stem" },
            { "arrow_thick_stem_paint", "Arrow Thick Stem" },
            { "arrow_small_normal_stem_paint", "Arrow Small Normal Stem" },
            { "arrow_small_thick_stem_paint", "Arrow Small Thick Stem" },
            { "diagonal_line_paint", "Diagonal Line" },
            { "thick_diagonal_line_paint", "Thick Diagonal Line" },
            { "short_diagonal_line_paint", "Short Diagonal Line" },
            { "short_thick_diagonal_line_paint", "Short Thick Diagonal Line" },
            { "thick_edge_line_paint", "Thick Edge Line" },
            { "thick_corner_line_paint", "Thick Corner Line" },
            { "mid_corner_left_paint", "Mid Corner Left" },
            { "mid_corner_right_paint", "Mid Corner Right" },
            { "thick_mid_corner_left_paint", "Thick Mid Corner Left" },
            { "thick_mid_corner_right_paint", "Thick Mid Corner Right" },
            { "parallel_stripes_paint", "Parallel Stripes" },
            { "thick_parallel_stripes_paint", "Thick Parallel Stripes" },
    };

    public static final List<RoadPaintBlock> PAINTS = createPaints();

    private ModBlocks() { }

    private static List<RoadPaintBlock> createPaints() {
        List<RoadPaintBlock> paints = new ArrayList<>();
        for (String[] names : PAINT_NAMES) {
            RoadPaintBlock block = new RoadPaintBlock(names[1]);
            block.setRegistryName(SloppyRoads.MOD_ID, names[0]);
            block.setTranslationKey(SloppyRoads.MOD_ID + "." + names[0]);
            block.setCreativeTab(SloppyRoadsTab.INSTANCE);
            block.setHardness(0.2F);
            paints.add(block);
        }
        return Collections.unmodifiableList(paints);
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

    private static AsphaltMixerBlock createMixer(String name, String englishName, int processTicks,
            int energyPerTick) {
        AsphaltMixerBlock block = new AsphaltMixerBlock(englishName, processTicks, energyPerTick);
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
        event.getRegistry().register(ADVANCED_ASPHALT_MIXER);
        for (RoadPaintBlock paint : PAINTS) {
            event.getRegistry().register(paint);
        }
        GameRegistry.registerTileEntity(AsphaltMixerTileEntity.class,
                new ResourceLocation(SloppyRoads.MOD_ID, "asphalt_mixer"));
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        for (AsphaltBlock block : ALL) {
            event.getRegistry()
                    .register(new AsphaltItem(block).setRegistryName(Objects.requireNonNull(block.getRegistryName())));
        }
        for (AsphaltMixerBlock mixer : Arrays.asList(ASPHALT_MIXER, ADVANCED_ASPHALT_MIXER)) {
            event.getRegistry()
                    .register(new NamedItemBlock(mixer, mixer.getEnglishName())
                            .setRegistryName(Objects.requireNonNull(mixer.getRegistryName())));
        }
        for (RoadPaintBlock paint : PAINTS) {
            event.getRegistry()
                    .register(new NamedItemBlock(paint, paint.getEnglishName())
                            .setRegistryName(Objects.requireNonNull(paint.getRegistryName())));
        }
    }

}
