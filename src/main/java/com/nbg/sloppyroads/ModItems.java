package com.nbg.sloppyroads;

import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

/** Items that are not the item form of a block. */
@Mod.EventBusSubscriber(modid = SloppyRoads.MOD_ID)
public final class ModItems {

    public static final Item ASPHALT_MIXER_MAINBOARD = createItem("asphalt_mixer_mainboard",
            "Asphalt Mixer Mainboard");
    public static final Item ADVANCED_ASPHALT_MIXER_MAINBOARD = createItem("advanced_asphalt_mixer_mainboard",
            "Advanced Asphalt Mixer Mainboard");

    public static final Item IRON_ASPHALT_CUTTER = createCutter("iron_asphalt_cutter", "Iron Asphalt Cutter", 1000);
    public static final Item STEEL_ASPHALT_CUTTER = createCutter("steel_asphalt_cutter", "Steel Asphalt Cutter", 3500);
    public static final Item DIAMOND_ASPHALT_CUTTER = createCutter("diamond_asphalt_cutter", "Diamond Asphalt Cutter",
            8500);

    private ModItems() { }

    private static Item createCutter(String name, String englishName, int cuts) {
        return configure(new AsphaltCutterItem(englishName, cuts), name);
    }

    private static Item createItem(String name, String englishName) {
        return configure(new NamedItem(englishName), name);
    }

    private static Item configure(Item item, String name) {
        item.setRegistryName(SloppyRoads.MOD_ID, name);
        item.setTranslationKey(SloppyRoads.MOD_ID + "." + name);
        item.setCreativeTab(SloppyRoadsTab.INSTANCE);
        return item;
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().register(ASPHALT_MIXER_MAINBOARD);
        event.getRegistry().register(ADVANCED_ASPHALT_MIXER_MAINBOARD);
        event.getRegistry().register(IRON_ASPHALT_CUTTER);
        event.getRegistry().register(STEEL_ASPHALT_CUTTER);
        event.getRegistry().register(DIAMOND_ASPHALT_CUTTER);
    }

}
