package com.nbg.sloppyroads;

import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/** A grid of paint icons to pick from, with a button that switches between white and yellow. */
@SideOnly(Side.CLIENT)
public class PaintBenchGui extends GuiContainer {

    private static final ResourceLocation TEXTURE = new ResourceLocation(SloppyRoads.MOD_ID,
            "textures/gui/paint_bench.png");

    private static final int GRID_X = 7;
    private static final int GRID_Y = 26;
    private static final int COLUMNS = 9;
    private static final int ROWS = 4;
    private static final int CELL = 18;
    private static final int TEXT_COLOUR = 0x404040;

    private static final int COLOUR_BUTTON = 0;
    private static final int PREVIOUS_BUTTON = 1;
    private static final int NEXT_BUTTON = 2;

    private final PaintBenchContainer container;
    private boolean yellow;
    private int page;
    private GuiButton colourButton;

    public PaintBenchGui(PaintBenchContainer container) {
        super(container);
        this.container = container;
        this.xSize = 176;
        this.ySize = 218;
    }

    @Override
    public void initGui() {
        super.initGui();
        colourButton = addButton(new GuiButton(COLOUR_BUTTON, guiLeft + 119, guiTop + 4, 50, 20, colourName()));
        // only needed once there are more shapes than fit on one page
        if (pageCount() > 1) {
            addButton(new GuiButton(PREVIOUS_BUTTON, guiLeft + 75, guiTop + 4, 20, 20, "<"));
            addButton(new GuiButton(NEXT_BUTTON, guiLeft + 97, guiTop + 4, 20, 20, ">"));
        }
    }

    /** Indexes into {@link ModBlocks#PAINTS} of the paints in the colour being shown. */
    private List<Integer> shown() {
        List<Integer> indexes = new ArrayList<>();
        for (int i = 0; i < ModBlocks.PAINTS.size(); i++) {
            if (ModBlocks.PAINTS.get(i).isYellow() == yellow) {
                indexes.add(i);
            }
        }
        return indexes;
    }

    private int pageCount() {
        return Math.max(1, (shown().size() + COLUMNS * ROWS - 1) / (COLUMNS * ROWS));
    }

    private String colourName() {
        return yellow ? Lang.translate("gui.sloppyroads.paint_bench.yellow", "Yellow")
                : Lang.translate("gui.sloppyroads.paint_bench.white", "White");
    }

    private void select(int index) {
        if (container.enchantItem(mc.player, index)) {
            mc.playerController.sendEnchantPacket(container.windowId, index);
        }
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button.id == COLOUR_BUTTON) {
            int selected = container.getSelected();
            yellow = !yellow;
            page = Math.min(page, pageCount() - 1);
            colourButton.displayString = colourName();
            if (selected >= 0) {
                select(counterpart(ModBlocks.PAINTS.get(selected)));
            }
        } else if (button.id == PREVIOUS_BUTTON) {
            page = (page + pageCount() - 1) % pageCount();
        } else if (button.id == NEXT_BUTTON) {
            page = (page + 1) % pageCount();
        }
    }

    /** The same shape in the other colour, or -1 when that colour does not have it. */
    private int counterpart(RoadPaintBlock paint) {
        String name = paint.getRegistryName().getPath();
        String other = name.substring(0, name.lastIndexOf('_')) + (paint.isYellow() ? "_white" : "_yellow");
        for (int i = 0; i < ModBlocks.PAINTS.size(); i++) {
            if (ModBlocks.PAINTS.get(i).getRegistryName().getPath().equals(other)) {
                return i;
            }
        }
        return -1;
    }

    /** The paint under the mouse, or -1. */
    private int paintAt(int mouseX, int mouseY) {
        List<Integer> indexes = shown();
        for (int cell = 0; cell < COLUMNS * ROWS; cell++) {
            int entry = page * COLUMNS * ROWS + cell;
            if (entry < indexes.size() && isPointInRegion(GRID_X + cell % COLUMNS * CELL + 1,
                    GRID_Y + cell / COLUMNS * CELL + 1, 16, 16, mouseX, mouseY)) {
                return indexes.get(entry);
            }
        }
        return -1;
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        int paint = mouseButton == 0 ? paintAt(mouseX, mouseY) : -1;
        if (paint >= 0) {
            mc.getSoundHandler().playSound(PositionedSoundRecord.getMasterRecord(SoundEvents.UI_BUTTON_CLICK, 1.0F));
            select(paint);
            return;
        }
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        super.drawScreen(mouseX, mouseY, partialTicks);
        int paint = paintAt(mouseX, mouseY);
        if (paint >= 0) {
            renderToolTip(new ItemStack(ModBlocks.PAINTS.get(paint)), mouseX, mouseY);
        }
        renderHoveredToolTip(mouseX, mouseY);
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        mc.getTextureManager().bindTexture(TEXTURE);
        drawTexturedModalRect(guiLeft, guiTop, 0, 0, xSize, ySize);
        List<Integer> indexes = shown();
        int first = page * COLUMNS * ROWS;
        int hovered = paintAt(mouseX, mouseY);
        for (int cell = 0; cell < COLUMNS * ROWS; cell++) {
            int index = first + cell < indexes.size() ? indexes.get(first + cell) : -1;
            // the three cell pictures are stacked in the texture: normal, selected, hovered
            int picture = 0;
            if (index >= 0 && index == container.getSelected()) {
                picture = 1;
            } else if (index >= 0 && index == hovered) {
                picture = 2;
            }
            drawTexturedModalRect(guiLeft + GRID_X + cell % COLUMNS * CELL, guiTop + GRID_Y + cell / COLUMNS * CELL,
                    176, picture * CELL, CELL, CELL);
        }
        RenderHelper.enableGUIStandardItemLighting();
        for (int cell = 0; cell < COLUMNS * ROWS && first + cell < indexes.size(); cell++) {
            itemRender.renderItemAndEffectIntoGUI(new ItemStack(ModBlocks.PAINTS.get(indexes.get(first + cell))),
                    guiLeft + GRID_X + cell % COLUMNS * CELL + 1, guiTop + GRID_Y + cell / COLUMNS * CELL + 1);
        }
        RenderHelper.disableStandardItemLighting();
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
        fontRenderer.drawString(Lang.translate("tile.sloppyroads.paint_bench.name", "Paint Bench"), 8, 10,
                TEXT_COLOUR);
        String needed = yellow ? Lang.translate("gui.sloppyroads.paint_bench.yellow_dye", "Yellow dye")
                : Lang.translate("gui.sloppyroads.paint_bench.white_dye", "White dye");
        fontRenderer.drawString(needed, 6, PaintBenchContainer.BENCH_Y + 4, TEXT_COLOUR);
        fontRenderer.drawString(Lang.translate("container.inventory", "Inventory"), 8,
                PaintBenchContainer.PLAYER_INVENTORY_Y - 11, TEXT_COLOUR);
    }

}
