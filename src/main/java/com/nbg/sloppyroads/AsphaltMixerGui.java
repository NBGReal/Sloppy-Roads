package com.nbg.sloppyroads;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class AsphaltMixerGui extends GuiContainer {

    private static final ResourceLocation TEXTURE = new ResourceLocation(SloppyRoads.MOD_ID,
            "textures/gui/asphalt_mixer.png");

    /** The progress arrow sits between the labels and the output, and its filled copy is in the texture sheet. */
    private static final int ARROW_X = 92;
    private static final int ARROW_Y = 47;
    private static final int ARROW_WIDTH = 24;
    private static final int ARROW_HEIGHT = 17;
    private static final int ARROW_FILLED_U = 176;
    private static final int ARROW_FILLED_V = 0;

    private static final int TEXT_COLOUR = 0x404040;

    private final AsphaltMixerContainer container;

    public AsphaltMixerGui(AsphaltMixerContainer container) {
        super(container);
        this.container = container;
        this.xSize = 176;
        this.ySize = AsphaltMixerContainer.GUI_HEIGHT;
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        super.drawScreen(mouseX, mouseY, partialTicks);
        renderHoveredToolTip(mouseX, mouseY);
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        mc.getTextureManager().bindTexture(TEXTURE);
        drawTexturedModalRect(guiLeft, guiTop, 0, 0, xSize, ySize);
        AsphaltMixerTileEntity tile = container.getTile();
        int total = Math.max(1, tile.getProcessTicks());
        int width = Math.min(ARROW_WIDTH, tile.getProgress() * ARROW_WIDTH / total);
        drawTexturedModalRect(guiLeft + ARROW_X, guiTop + ARROW_Y, ARROW_FILLED_U, ARROW_FILLED_V, width,
                ARROW_HEIGHT);
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
        fontRenderer.drawString(Lang.translate("tile.sloppyroads.asphalt_mixer.name", "Asphalt Mixer"), 8, 6,
                TEXT_COLOUR);
        drawInputLabel(0, Lang.translate("gui.sloppyroads.asphalt_mixer.gravel", "Gravel"));
        drawInputLabel(1, Lang.translate("gui.sloppyroads.asphalt_mixer.sand", "Sand"));
        drawInputLabel(2, Lang.translate("gui.sloppyroads.asphalt_mixer.coal", "Coal"));
        drawInputLabel(3, Lang.translate("gui.sloppyroads.asphalt_mixer.dye", "Dye"));
        fontRenderer.drawString(Lang.translate("container.inventory", "Inventory"), 8, ySize - 96 + 2, TEXT_COLOUR);
    }

    private void drawInputLabel(int index, String text) {
        fontRenderer.drawString(text, AsphaltMixerContainer.INPUT_X + 22, AsphaltMixerContainer.INPUT_Y[index] + 4,
                TEXT_COLOUR);
    }

}
