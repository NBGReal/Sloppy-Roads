package com.nbg.sloppyroads;

import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = SloppyRoads.MOD_ID)
public final class ModSounds {

    public static final SoundEvent ASPHALT_MIXING = createSound("asphalt_mixing");

    private ModSounds() { }

    private static SoundEvent createSound(String name) {
        ResourceLocation id = new ResourceLocation(SloppyRoads.MOD_ID, name);
        SoundEvent sound = new SoundEvent(id);
        sound.setRegistryName(id);
        return sound;
    }

    @SubscribeEvent
    public static void registerSounds(RegistryEvent.Register<SoundEvent> event) {
        event.getRegistry().register(ASPHALT_MIXING);
    }

}
