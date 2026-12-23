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

    private ModItems() { }

    private static Item createItem(String name, String englishName) {
        Item item = new NamedItem(englishName);
        item.setRegistryName(SloppyRoads.MOD_ID, name);
        item.setTranslationKey(SloppyRoads.MOD_ID + "." + name);
        item.setCreativeTab(SloppyRoadsTab.INSTANCE);
        return item;
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().register(ASPHALT_MIXER_MAINBOARD);
        event.getRegistry().register(ADVANCED_ASPHALT_MIXER_MAINBOARD);
    }

}
