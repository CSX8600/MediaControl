package com.clussmanproductions.mediacontrol.block;

import com.clussmanproductions.mediacontrol.BlockConfig;
import com.clussmanproductions.mediacontrol.ModMediaControl;
import com.clussmanproductions.mediacontrol.init.ModBlocks;

import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BaseBlock extends Block {

	private BlockConfig config;	
	public static PropertyDirection FACING = PropertyDirection.create("facing", EnumFacing.Plane.HORIZONTAL);
	
	public BaseBlock(BlockConfig config) {
		super(config.getMaterial());
		this.config = config;
		
		setRegistryName(config.getBlockName());
		setUnlocalizedName(ModMediaControl.MODID + "." + config.getBlockName());
		setHardness(config.getHardness());
		setHarvestLevel(config.getToolClass(), config.getHarvestLevel());
		
		ModBlocks.ALL_BLOCKS.add(this);
	}
	
	@Override
	public boolean hasTileEntity(IBlockState state) {
		return config.getTileEntityOptions() != null;
	}
	
	@Override
	public TileEntity createTileEntity(World world, IBlockState state) {
		if (config.getTileEntityOptions() == null)
		{
			return null;
		}
		
		try {
			return config.getTileEntityOptions().getTileEntityClass().getConstructor().newInstance();
		} catch (Exception e) {
			ModMediaControl.logger.error("Failed to create tile entity for block " + config.getBlockName(), e);
		}
		return null;
	}
	
	@Override
	protected BlockStateContainer createBlockState() {		
		if (!isRotatable())
		{
			return super.createBlockState();
		}
		
		return new BlockStateContainer(this, FACING);
	}
	
	protected boolean isRotatable() { return false; }
	
	@Override
	public IBlockState getStateFromMeta(int meta) {
		if (!isRotatable())
		{
			return super.getStateFromMeta(meta);
		}
		
		return getDefaultState().withProperty(FACING, EnumFacing.getHorizontal(meta));
	}
	
	@Override
	public int getMetaFromState(IBlockState state) {
		if (!isRotatable())
		{
			return super.getMetaFromState(state);
		}
		
		return state.getValue(FACING).getHorizontalIndex();
	}
	
	public BlockConfig.TileEntityOptions<? extends TileEntity> getTileEntityOptions()
	{
		return config.getTileEntityOptions(); 
	}
	
	@SideOnly(Side.CLIENT)
	public void initModel()
	{
		ModelLoader.setCustomModelResourceLocation(Item.getItemFromBlock(this), 0, new ModelResourceLocation(getRegistryName(), "inventory"));
	}
	
	@Override
	public boolean isFullBlock(IBlockState state) {
		return config.isCulling();
	}
	
	@Override
	public boolean isFullCube(IBlockState state) {
		return config.isCulling();
	}
	
	@Override
	public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY,
			float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
		if (isRotatable())
		{
			return getDefaultState().withProperty(FACING, placer.getHorizontalFacing());
		}
		
		return super.getStateForPlacement(world, pos, facing, hitX, hitY, hitZ, meta, placer, hand);
	}
}
