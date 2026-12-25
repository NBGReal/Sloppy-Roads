package com.nbg.sloppyroads;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler {

    public static final int ASPHALT_MIXER = 0;
    public static final int PAINT_BENCH = 1;

    @Override
    public Object getServerGuiElement(int id, EntityPlayer player, World world, int x, int y, int z) {
        if (id == PAINT_BENCH) {
            return new PaintBenchContainer(player.inventory, world, new BlockPos(x, y, z));
        }
        TileEntity tile = world.getTileEntity(new BlockPos(x, y, z));
        if (id == ASPHALT_MIXER && tile instanceof AsphaltMixerTileEntity) {
            return new AsphaltMixerContainer(player.inventory, (AsphaltMixerTileEntity) tile);
        }
        return null;
    }

    @Override
    public Object getClientGuiElement(int id, EntityPlayer player, World world, int x, int y, int z) {
        if (id == PAINT_BENCH) {
            return new PaintBenchGui(new PaintBenchContainer(player.inventory, world, new BlockPos(x, y, z)));
        }
        TileEntity tile = world.getTileEntity(new BlockPos(x, y, z));
        if (id == ASPHALT_MIXER && tile instanceof AsphaltMixerTileEntity) {
            return new AsphaltMixerGui(new AsphaltMixerContainer(player.inventory, (AsphaltMixerTileEntity) tile));
        }
        return null;
    }

}
