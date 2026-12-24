package com.nbg.sloppyroads;

import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.MovingSound;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.util.SoundCategory;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/** The mixing noise of one mixer, looping for as long as that mixer is on. */
@SideOnly(Side.CLIENT)
public final class MixerSound extends MovingSound {

    private final AsphaltMixerTileEntity tile;

    private MixerSound(AsphaltMixerTileEntity tile) {
        super(ModSounds.ASPHALT_MIXING, SoundCategory.BLOCKS);
        this.tile = tile;
        this.repeat = true;
        this.repeatDelay = 0;
        this.volume = 0.6F;
        this.xPosF = tile.getPos().getX() + 0.5F;
        this.yPosF = tile.getPos().getY() + 0.5F;
        this.zPosF = tile.getPos().getZ() + 0.5F;
    }

    /** Called every client tick by the mixer. Starts the sound when the mixer is on and has none playing. */
    public static void tick(AsphaltMixerTileEntity tile) {
        if (!tile.isActive()) {
            return;
        }
        SoundHandler handler = Minecraft.getMinecraft().getSoundHandler();
        MixerSound current = (MixerSound) tile.soundHandle;
        // the second check restarts a sound the game dropped, such as after a resource reload
        if (current == null || current.isDonePlaying()
                || tile.getWorld().getTotalWorldTime() % 20 == 0 && !handler.isSoundPlaying(current)) {
            MixerSound sound = new MixerSound(tile);
            tile.soundHandle = sound;
            handler.playSound(sound);
        }
    }

    @Override
    public void update() {
        if (tile.isInvalid() || tile.getWorld().getTileEntity(tile.getPos()) != tile || !tile.isActive()) {
            donePlaying = true;
        }
    }

}
