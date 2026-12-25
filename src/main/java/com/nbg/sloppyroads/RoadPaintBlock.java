package com.nbg.sloppyroads;

import net.minecraft.block.Block;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/**
 * Paint that lies on any asphalt block. It takes up the space above the asphalt, and on the shorter variants it is
 * drawn, and can be targeted, below its own space so that it rests on the surface.
 */
public class RoadPaintBlock extends Block {

    public static final PropertyDirection FACING = BlockHorizontal.FACING;

    /** The variant of the asphalt underneath. It is read from the world and never stored. */
    public static final PropertyInteger LAYER = PropertyInteger.create("layer", 0, AsphaltBlock.VARIANTS - 1);

    /** A quarter of a pixel. */
    private static final double THICKNESS = 1.0 / 64.0;

    private final String englishName;

    public RoadPaintBlock(String englishName) {
        super(Material.CIRCUITS);
        this.englishName = englishName;
        setDefaultState(blockState.getBaseState().withProperty(FACING, EnumFacing.NORTH).withProperty(LAYER, 0));
    }

    /** Paints come in white and yellow, told apart by the end of the registry name. */
    public boolean isYellow() {
        return getRegistryName().getPath().endsWith("_yellow");
    }

    public String getEnglishName() {
        return englishName;
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new BlockStateContainer(this, FACING, LAYER);
    }

    @Override
    @SuppressWarnings("deprecation")
    public IBlockState getStateFromMeta(int meta) {
        return getDefaultState().withProperty(FACING, EnumFacing.byHorizontalIndex(meta & 3));
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return state.getValue(FACING).getHorizontalIndex();
    }

    @Override
    @SuppressWarnings("deprecation")
    public IBlockState getActualState(IBlockState state, IBlockAccess world, BlockPos pos) {
        return state.withProperty(LAYER, layerBelow(world, pos));
    }

    private static int layerBelow(IBlockAccess world, BlockPos pos) {
        IBlockState below = world.getBlockState(pos.down());
        return below.getBlock() instanceof AsphaltBlock ? below.getValue(AsphaltBlock.VARIANT) : 0;
    }

    /** The paint points the way the player who places it is looking. */
    @Override
    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY,
            float hitZ, int meta, EntityLivingBase placer) {
        return getDefaultState().withProperty(FACING, placer.getHorizontalFacing());
    }

    @Override
    @SuppressWarnings("deprecation")
    public IBlockState withRotation(IBlockState state, Rotation rotation) {
        return state.withProperty(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    @SuppressWarnings("deprecation")
    public IBlockState withMirror(IBlockState state, Mirror mirror) {
        return state.withRotation(mirror.toRotation(state.getValue(FACING)));
    }

    @Override
    public boolean canPlaceBlockAt(World world, BlockPos pos) {
        return super.canPlaceBlockAt(world, pos) && world.getBlockState(pos.down()).getBlock() instanceof AsphaltBlock;
    }

    /** Drops as an item once the asphalt under it is gone. */
    @Override
    @SuppressWarnings("deprecation")
    public void neighborChanged(IBlockState state, World world, BlockPos pos, Block block, BlockPos fromPos) {
        if (!(world.getBlockState(pos.down()).getBlock() instanceof AsphaltBlock)) {
            dropBlockAsItem(world, pos, state, 0);
            world.setBlockToAir(pos);
        }
    }

    @Override
    @SuppressWarnings("deprecation")
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess world, BlockPos pos) {
        double bottom = AsphaltBlock.heightInPixels(layerBelow(world, pos)) / 16.0 - 1.0;
        return new AxisAlignedBB(0.0, bottom, 0.0, 1.0, bottom + THICKNESS, 1.0);
    }

    /** Paint has no collision at all, so nothing trips over it. */
    @Override
    @SuppressWarnings("deprecation")
    public AxisAlignedBB getCollisionBoundingBox(IBlockState state, IBlockAccess world, BlockPos pos) {
        return NULL_AABB;
    }

    @Override
    @SuppressWarnings("deprecation")
    public boolean isOpaqueCube(IBlockState state) {
        return false;
    }

    @Override
    @SuppressWarnings("deprecation")
    public boolean isFullCube(IBlockState state) {
        return false;
    }

    @Override
    @SuppressWarnings("deprecation")
    public BlockFaceShape getBlockFaceShape(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer getRenderLayer() {
        return BlockRenderLayer.CUTOUT;
    }

}
