package com.nbg.sloppyroads;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(modid = SloppyRoads.MOD_ID, value = Side.CLIENT)
public final class ClientModels {

    private ClientModels() { }

    @SubscribeEvent
    public static void registerModels(ModelRegistryEvent event) {
        Item item = Item.getItemFromBlock(ModBlocks.ASPHALT);
        for (int variant = 0; variant < AsphaltBlock.VARIANTS; variant++) {
            ResourceLocation model = new ResourceLocation(SloppyRoads.MOD_ID, AsphaltBlock.modelName(variant));
            ModelLoader.setCustomModelResourceLocation(item, variant, new ModelResourceLocation(model, "inventory"));
        }
    }

}
