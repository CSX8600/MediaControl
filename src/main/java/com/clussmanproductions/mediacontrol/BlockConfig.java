package com.clussmanproductions.mediacontrol;

import java.util.function.Consumer;
import java.util.function.Supplier;

import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BlockConfig {
	private TileEntityOptions<? extends TileEntity> tileEntityOptions = null;
	private String blockName;
	private String toolClass = "pickaxe";
	private int harvestLevel = 1;
	private float hardness = 1F;
	private Material material = Material.IRON;
	private boolean culling = true;
	
	public TileEntityOptions<? extends TileEntity> getTileEntityOptions() {
		return tileEntityOptions;
	}

	public String getBlockName() {
		return blockName;
	}

	public String getToolClass() {
		return toolClass;
	}

	public int getHarvestLevel() {
		return harvestLevel;
	}

	public float getHardness() {
		return hardness;
	}

	public Material getMaterial() {
		return material;
	}
	
	public boolean isCulling() {
		return culling;
	}

	public static class Builder
	{
		private boolean isBuilt = false;
		private BlockConfig config = new BlockConfig();
		
		public Builder(String blockName)
		{
			config.blockName = blockName;
		}
		
		public <T extends TileEntity> Builder enableTileEntity(Class<T> tileEntityClass, Consumer<TileEntityOptions<T>> optionsBuilder)
		{
			TileEntityOptions<T> options = config.new TileEntityOptions<T>(tileEntityClass);
			config.tileEntityOptions = options;
			optionsBuilder.accept(options);
			return this;
		}
		
		public Builder disableCulling()
		{
			config.culling = false;
			return this;
		}
		
		public BlockConfig build()
		{
			if (isBuilt)
			{
				throw new IllegalStateException("BlockConfig is already built!");
			}
			
			isBuilt = true;
			return config; // TODO: Need to return a copy
		}
	}
		
	public class TileEntityOptions<T extends TileEntity>
	{

		private final Class<T> tileEntityClass;
		public TileEntityOptions(Class<T> tileEntityClass)
		{
			this.tileEntityClass = tileEntityClass;
		}
		
		public Class<T> getTileEntityClass() { return tileEntityClass; }
		
		@SideOnly(Side.CLIENT)
		private Supplier<TileEntitySpecialRenderer<? super T>> tileEntityRendererFactory;
		
		@SideOnly(Side.CLIENT)
		public TileEntityOptions<T> enableTileEntitySpecialRenderer(Supplier<TileEntitySpecialRenderer<? super T>> rendererFactory)
		{
			tileEntityRendererFactory = rendererFactory;
			return this;
		}
		
		@SideOnly(Side.CLIENT)
		private TileEntitySpecialRenderer<? super T> builtRenderer;
		@SideOnly(Side.CLIENT)
		public TileEntitySpecialRenderer<? super T> getRenderer()
		{
			if (tileEntityRendererFactory == null)
			{
				return null;
			}
			
			if (builtRenderer != null)
			{
				return builtRenderer;
			}
			builtRenderer = tileEntityRendererFactory.get();
			return builtRenderer;
		}
	}
}
