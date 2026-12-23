package com.nbg.sloppyroads;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.network.NetworkRegistry;

@Mod(modid = SloppyRoads.MOD_ID, name = "@{MOD_NAME}", version = "@{MOD_VERSION}")
public class SloppyRoads {

    public static final String MOD_ID = "@{MOD_ID}";

    @Mod.Instance
    public static SloppyRoads instance;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        NetworkRegistry.INSTANCE.registerGuiHandler(this, new GuiHandler());
    }

}
