package com.nbg.sloppyroads;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/** Right clicking asphalt takes 2 pixels off the top and drops them as a 2px layer of the same colour. */
public class AsphaltCutterItem extends NamedItem {

    public AsphaltCutterItem(String englishName, int cuts) {
        super(englishName);
        setMaxStackSize(1);
        // an item breaks when its damage goes past the maximum, so this gives exactly that many cuts
        setMaxDamage(cuts - 1);
        setFull3D();
    }

    @Override
    public EnumActionResult onItemUse(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing facing,
            float hitX, float hitY, float hitZ) {
        IBlockState state = world.getBlockState(pos);
        ItemStack cutter = player.getHeldItem(hand);
        if (!(state.getBlock() instanceof AsphaltBlock) || !player.canPlayerEdit(pos, facing, cutter)) {
            return EnumActionResult.PASS;
        }
        if (!world.isRemote) {
            int thinnest = AsphaltBlock.VARIANTS - 1;
            int variant = state.getValue(AsphaltBlock.VARIANT);
            // cutting the thinnest layer takes the whole of it, so a full block always gives eight layers
            if (variant == thinnest) {
                world.setBlockToAir(pos);
            } else {
                world.setBlockState(pos, state.withProperty(AsphaltBlock.VARIANT, variant + 1), 11);
            }
            Block.spawnAsEntity(world, pos.up(), new ItemStack(state.getBlock(), 1, thinnest));
            world.playSound(null, pos, SoundEvents.BLOCK_STONE_BREAK, SoundCategory.BLOCKS, 1.0F, 1.0F);
            cutter.damageItem(1, player);
        }
        return EnumActionResult.SUCCESS;
    }

}
