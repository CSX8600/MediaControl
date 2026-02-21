package com.clussmanproductions.mediacontrol.block;

import com.clussmanproductions.mediacontrol.BlockConfig;
import com.clussmanproductions.mediacontrol.te.TileEntityProjector;
import com.clussmanproductions.mediacontrol.te.renderer.TileEntityProjectorRenderer;

import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BlockProjector extends BaseBlock {

	public BlockProjector() {
		super(new BlockConfig.Builder("projector")
				.disableCulling()
				.enableTileEntity(TileEntityProjector.class, options -> handleTileEntityOptions(options))
				.build());
	}
	
	private static void handleTileEntityOptions(BlockConfig.TileEntityOptions<TileEntityProjector> e)
	{
		if (FMLCommonHandler.instance().getSide() == Side.CLIENT)
		{
			addRendererToOptions(e);
		}
	}
	
	@SideOnly(Side.CLIENT)
	private static void addRendererToOptions(BlockConfig.TileEntityOptions<TileEntityProjector> e)
	{
		e.enableTileEntitySpecialRenderer(() -> new TileEntityProjectorRenderer());
	}
	
	@Override
	protected boolean isRotatable() { return true; }
}
