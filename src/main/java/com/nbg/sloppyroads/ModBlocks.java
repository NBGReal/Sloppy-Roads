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
            { "arrow_paint_white", "Arrow (White)" },
            { "warning_paint_white", "Warning (White)" },
            { "straight_line_paint_white", "Straight Line (White)" },
            { "thick_straight_line_paint_white", "Thick Straight Line (White)" },
            { "double_straight_line_paint_white", "Double Straight Line (White)" },
            { "double_thick_straight_line_paint_white", "Double Thick Straight Line (White)" },
            { "short_straight_line_paint_white", "Short Straight Line (White)" },
            { "short_thick_straight_line_paint_white", "Short Thick Straight Line (White)" },
            { "edge_line_paint_white", "Edge Line (White)" },
            { "corner_line_paint_white", "Corner Line (White)" },
            { "t_line_paint_white", "T Line (White)" },
            { "thick_t_line_paint_white", "Thick T Line (White)" },
            { "cross_paint_white", "Cross (White)" },
            { "thick_cross_paint_white", "Thick Cross (White)" },
            { "double_cross_paint_white", "Double Cross (White)" },
            { "double_thick_cross_paint_white", "Double Thick Cross (White)" },
            { "crossing_paint_white", "Crossing (White)" },
            { "hatching_box_paint_white", "Hatching Box (White)" },
            { "chevron_paint_white", "Chevron (White)" },
            { "arrow_head_paint_white", "Arrow Head (White)" },
            { "arrow_head_small_paint_white", "Arrow Head Small (White)" },
            { "arrow_normal_stem_paint_white", "Arrow Normal Stem (White)" },
            { "arrow_thick_stem_paint_white", "Arrow Thick Stem (White)" },
            { "arrow_small_normal_stem_paint_white", "Arrow Small Normal Stem (White)" },
            { "arrow_small_thick_stem_paint_white", "Arrow Small Thick Stem (White)" },
            { "diagonal_line_paint_white", "Diagonal Line (White)" },
            { "thick_diagonal_line_paint_white", "Thick Diagonal Line (White)" },
            { "short_diagonal_line_paint_white", "Short Diagonal Line (White)" },
            { "short_thick_diagonal_line_paint_white", "Short Thick Diagonal Line (White)" },
            { "thick_edge_line_paint_white", "Thick Edge Line (White)" },
            { "thick_corner_line_paint_white", "Thick Corner Line (White)" },
            { "mid_corner_left_paint_white", "Mid Corner Left (White)" },
            { "mid_corner_right_paint_white", "Mid Corner Right (White)" },
            { "thick_mid_corner_left_paint_white", "Thick Mid Corner Left (White)" },
            { "thick_mid_corner_right_paint_white", "Thick Mid Corner Right (White)" },
            { "parallel_stripes_paint_white", "Parallel Stripes (White)" },
            { "thick_parallel_stripes_paint_white", "Thick Parallel Stripes (White)" },
            { "straight_line_paint_yellow", "Straight Line (Yellow)" },
            { "thick_straight_line_paint_yellow", "Thick Straight Line (Yellow)" },
            { "double_straight_line_paint_yellow", "Double Straight Line (Yellow)" },
            { "double_thick_straight_line_paint_yellow", "Double Thick Straight Line (Yellow)" },
            { "short_straight_line_paint_yellow", "Short Straight Line (Yellow)" },
            { "short_thick_straight_line_paint_yellow", "Short Thick Straight Line (Yellow)" },
            { "edge_line_paint_yellow", "Edge Line (Yellow)" },
            { "corner_line_paint_yellow", "Corner Line (Yellow)" },
            { "t_line_paint_yellow", "T Line (Yellow)" },
            { "thick_t_line_paint_yellow", "Thick T Line (Yellow)" },
            { "cross_paint_yellow", "Cross (Yellow)" },
            { "thick_cross_paint_yellow", "Thick Cross (Yellow)" },
            { "double_cross_paint_yellow", "Double Cross (Yellow)" },
            { "double_thick_cross_paint_yellow", "Double Thick Cross (Yellow)" },
            { "crossing_paint_yellow", "Crossing (Yellow)" },
            { "hatching_box_paint_yellow", "Hatching Box (Yellow)" },
            { "chevron_paint_yellow", "Chevron (Yellow)" },
            { "arrow_head_paint_yellow", "Arrow Head (Yellow)" },
            { "arrow_head_small_paint_yellow", "Arrow Head Small (Yellow)" },
            { "arrow_normal_stem_paint_yellow", "Arrow Normal Stem (Yellow)" },
            { "arrow_thick_stem_paint_yellow", "Arrow Thick Stem (Yellow)" },
            { "arrow_small_normal_stem_paint_yellow", "Arrow Small Normal Stem (Yellow)" },
            { "arrow_small_thick_stem_paint_yellow", "Arrow Small Thick Stem (Yellow)" },
            { "diagonal_line_paint_yellow", "Diagonal Line (Yellow)" },
            { "thick_diagonal_line_paint_yellow", "Thick Diagonal Line (Yellow)" },
            { "short_diagonal_line_paint_yellow", "Short Diagonal Line (Yellow)" },
            { "short_thick_diagonal_line_paint_yellow", "Short Thick Diagonal Line (Yellow)" },
            { "thick_edge_line_paint_yellow", "Thick Edge Line (Yellow)" },
            { "thick_corner_line_paint_yellow", "Thick Corner Line (Yellow)" },
            { "mid_corner_left_paint_yellow", "Mid Corner Left (Yellow)" },
            { "mid_corner_right_paint_yellow", "Mid Corner Right (Yellow)" },
            { "thick_mid_corner_left_paint_yellow", "Thick Mid Corner Left (Yellow)" },
            { "thick_mid_corner_right_paint_yellow", "Thick Mid Corner Right (Yellow)" },
            { "parallel_stripes_paint_yellow", "Parallel Stripes (Yellow)" },
            { "thick_parallel_stripes_paint_yellow", "Thick Parallel Stripes (Yellow)" },
    };

    public static final List<RoadPaintBlock> PAINTS = createPaints();

    public static final PaintBenchBlock PAINT_BENCH = createPaintBench();

    private ModBlocks() { }

    private static PaintBenchBlock createPaintBench() {
        PaintBenchBlock block = new PaintBenchBlock();
        block.setRegistryName(SloppyRoads.MOD_ID, "paint_bench");
        block.setTranslationKey(SloppyRoads.MOD_ID + ".paint_bench");
        block.setCreativeTab(SloppyRoadsTab.INSTANCE);
        block.setHardness(2.5F);
        block.setHarvestLevel("axe", 0);
        return block;
    }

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
        event.getRegistry().register(PAINT_BENCH);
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
        event.getRegistry()
                .register(new NamedItemBlock(PAINT_BENCH, "Paint Bench")
                        .setRegistryName(Objects.requireNonNull(PAINT_BENCH.getRegistryName())));
        for (RoadPaintBlock paint : PAINTS) {
            event.getRegistry()
                    .register(new NamedItemBlock(paint, paint.getEnglishName())
                            .setRegistryName(Objects.requireNonNull(paint.getRegistryName())));
        }
    }

}
