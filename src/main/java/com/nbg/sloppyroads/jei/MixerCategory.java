package com.nbg.sloppyroads.jei;

import com.nbg.sloppyroads.AsphaltMixerBlock;
import com.nbg.sloppyroads.AsphaltMixerTileEntity;
import com.nbg.sloppyroads.Lang;
import com.nbg.sloppyroads.ModBlocks;
import com.nbg.sloppyroads.SloppyRoads;

import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.gui.IDrawableAnimated;
import mezz.jei.api.gui.IDrawableStatic;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.recipe.IRecipeCategory;

import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public class MixerCategory implements IRecipeCategory<MixerRecipe> {

    public static final String UID = SloppyRoads.MOD_ID + ".asphalt_mixer";

    private static final ResourceLocation TEXTURE = new ResourceLocation(SloppyRoads.MOD_ID,
            "textures/gui/asphalt_mixer.png");
    private static final int TEXT_COLOUR = 0x404040;

    private final IDrawable background;
    private final IDrawable icon;
    private final IDrawableAnimated arrow;

    public MixerCategory(IGuiHelper guiHelper) {
        // the machine part of the mixer's own GUI, with room underneath for the figures of both tiers
        this.background = guiHelper.drawableBuilder(TEXTURE, 5, 16, 148, 78).addPadding(0, 22, 0, 0).build();
        this.icon = guiHelper.createDrawableIngredient(new net.minecraft.item.ItemStack(ModBlocks.ASPHALT_MIXER));
        IDrawableStatic filled = guiHelper.createDrawable(TEXTURE, 176, 0, 24, 17);
        this.arrow = guiHelper.createAnimatedDrawable(filled, 40, IDrawableAnimated.StartDirection.LEFT, false);
    }

    @Override
    public String getUid() {
        return UID;
    }

    @Override
    public String getTitle() {
        return Lang.translate("jei.sloppyroads.asphalt_mixer", "Asphalt Mixing");
    }

    @Override
    public String getModName() {
        return "Sloppy Roads";
    }

    @Override
    public IDrawable getBackground() {
        return background;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayout layout, MixerRecipe recipe, IIngredients ingredients) {
        IGuiItemStackGroup stacks = layout.getItemStacks();
        // slot 0 to 3 are the inputs, top to bottom
        for (int slot = 0; slot < 4; slot++) {
            stacks.init(slot, true, 2, 3 + slot * 18);
        }
        stacks.init(4, false, 121, 30);
        stacks.set(ingredients);
    }

    @Override
    public void drawExtras(Minecraft minecraft) {
        arrow.draw(minecraft, 79, 31);
        String[] labels = {
                Lang.translate("gui.sloppyroads.asphalt_mixer.gravel", "Gravel"),
                Lang.translate("gui.sloppyroads.asphalt_mixer.sand", "Sand"),
                Lang.translate("gui.sloppyroads.asphalt_mixer.coal", "Coal"),
                Lang.translate("gui.sloppyroads.asphalt_mixer.dye", "Dye")
        };
        for (int i = 0; i < labels.length; i++) {
            minecraft.fontRenderer.drawString(labels[i], 25, 8 + i * 18, TEXT_COLOUR);
        }
        drawTier(minecraft, "Basic", ModBlocks.ASPHALT_MIXER, 80);
        drawTier(minecraft, "Advanced", ModBlocks.ADVANCED_ASPHALT_MIXER, 90);
    }

    private void drawTier(Minecraft minecraft, String tier, AsphaltMixerBlock mixer, int y) {
        int seconds = mixer.getProcessTicks() / 20;
        int energy = mixer.getProcessTicks() * mixer.getEnergyPerTick();
        minecraft.fontRenderer.drawString(tier + ": " + seconds + " s, " + energy + " RF", 2, y, TEXT_COLOUR);
    }

}
