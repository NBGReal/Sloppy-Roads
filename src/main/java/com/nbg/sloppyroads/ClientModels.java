package com.nbg.sloppyroads;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

import java.util.Objects;

@Mod.EventBusSubscriber(modid = SloppyRoads.MOD_ID, value = Side.CLIENT)
public final class ClientModels {

    private ClientModels() { }

    @SubscribeEvent
    public static void registerModels(ModelRegistryEvent event) {
        for (Block block : ModBlocks.ALL) {
            String baseName = Objects.requireNonNull(block.getRegistryName()).getPath();
            Item item = Item.getItemFromBlock(block);
            for (int variant = 0; variant < AsphaltBlock.VARIANTS; variant++) {
                ResourceLocation model = new ResourceLocation(SloppyRoads.MOD_ID,
                        AsphaltBlock.modelName(baseName, variant));
                ModelLoader.setCustomModelResourceLocation(item, variant, new ModelResourceLocation(model, "inventory"));
            }
        }
        ModelLoader.setCustomModelResourceLocation(Item.getItemFromBlock(ModBlocks.ASPHALT_MIXER), 0,
                new ModelResourceLocation(Objects.requireNonNull(ModBlocks.ASPHALT_MIXER.getRegistryName()),
                        "inventory"));
        ModelLoader.setCustomModelResourceLocation(ModItems.ASPHALT_MIXER_MAINBOARD, 0, new ModelResourceLocation(
                Objects.requireNonNull(ModItems.ASPHALT_MIXER_MAINBOARD.getRegistryName()), "inventory"));
        for (Block paint : ModBlocks.PAINTS) {
            registerItemModel(paint);
        }
        registerItemModel(ModBlocks.ADVANCED_ASPHALT_MIXER);
        registerItemModel(ModBlocks.PAINT_BENCH);
        for (Item cutter : new Item[] { ModItems.IRON_ASPHALT_CUTTER, ModItems.STEEL_ASPHALT_CUTTER,
                ModItems.DIAMOND_ASPHALT_CUTTER }) {
            ModelLoader.setCustomModelResourceLocation(cutter, 0,
                    new ModelResourceLocation(Objects.requireNonNull(cutter.getRegistryName()), "inventory"));
        }
        ModelLoader.setCustomModelResourceLocation(ModItems.ADVANCED_ASPHALT_MIXER_MAINBOARD, 0,
                new ModelResourceLocation(
                        Objects.requireNonNull(ModItems.ADVANCED_ASPHALT_MIXER_MAINBOARD.getRegistryName()),
                        "inventory"));
    }

    private static void registerItemModel(Block block) {
        ModelLoader.setCustomModelResourceLocation(Item.getItemFromBlock(block), 0,
                new ModelResourceLocation(Objects.requireNonNull(block.getRegistryName()), "inventory"));
    }

}
