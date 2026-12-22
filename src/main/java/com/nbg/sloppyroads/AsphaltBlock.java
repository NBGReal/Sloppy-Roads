package com.nbg.sloppyroads;

import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

/**
 * One block with eight metadata variants. Variant 0 is the full block, every following variant is 2 pixels shorter,
 * down to variant 7 at 2 pixels.
 */
public class AsphaltBlock extends Block {

    public static final int VARIANTS = 8;

    public static final PropertyInteger VARIANT = PropertyInteger.create("variant", 0, VARIANTS - 1);

    private static final AxisAlignedBB[] BOUNDS = createBounds();

    private final String englishName;

    public AsphaltBlock(MapColor color, String englishName) {
        super(Material.ROCK, color);
        this.englishName = englishName;
        setDefaultState(blockState.getBaseState().withProperty(VARIANT, 0));
    }

    /** The name shown when the language file has no entry for this block. */
    public String getEnglishName() {
        return englishName;
    }

    public static int heightInPixels(int variant) {
        return 16 - variant * 2;
    }

    /** Name of the block and item models for a variant of the block called {@code baseName}, without the mod id. */
    public static String modelName(String baseName, int variant) {
        return variant == 0 ? baseName : baseName + "_" + heightInPixels(variant) + "px";
    }

    private static AxisAlignedBB[] createBounds() {
        AxisAlignedBB[] bounds = new AxisAlignedBB[VARIANTS];
        for (int variant = 0; variant < VARIANTS; variant++) {
            bounds[variant] = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, heightInPixels(variant) / 16.0, 1.0);
        }
        return bounds;
    }

    private static boolean isFull(IBlockState state) {
        return state.getValue(VARIANT) == 0;
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new BlockStateContainer(this, VARIANT);
    }

    @Override
    @SuppressWarnings("deprecation")
    public IBlockState getStateFromMeta(int meta) {
        return getDefaultState().withProperty(VARIANT, Math.min(Math.max(meta, 0), VARIANTS - 1));
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return state.getValue(VARIANT);
    }

    @Override
    public int damageDropped(IBlockState state) {
        return getMetaFromState(state);
    }

    @Override
    public void getSubBlocks(CreativeTabs tab, NonNullList<ItemStack> items) {
        for (int variant = 0; variant < VARIANTS; variant++) {
            items.add(new ItemStack(this, 1, variant));
        }
    }

    @Override
    @SuppressWarnings("deprecation")
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess source, BlockPos pos) {
        return BOUNDS[state.getValue(VARIANT)];
    }

    @Override
    @SuppressWarnings("deprecation")
    public boolean isOpaqueCube(IBlockState state) {
        return isFull(state);
    }

    @Override
    @SuppressWarnings("deprecation")
    public boolean isFullCube(IBlockState state) {
        return isFull(state);
    }

    @Override
    public int getLightOpacity(IBlockState state, IBlockAccess world, BlockPos pos) {
        return isFull(state) ? 255 : 0;
    }

    @Override
    @SuppressWarnings("deprecation")
    public BlockFaceShape getBlockFaceShape(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return face == EnumFacing.DOWN || isFull(state) ? BlockFaceShape.SOLID : BlockFaceShape.UNDEFINED;
    }

}
