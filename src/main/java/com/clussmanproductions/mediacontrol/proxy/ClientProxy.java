package com.clussmanproductions.mediacontrol.proxy;

import java.util.stream.Collectors;

import com.clussmanproductions.mediacontrol.BlockConfig;
import com.clussmanproductions.mediacontrol.block.BaseBlock;
import com.clussmanproductions.mediacontrol.init.ModBlocks;

import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@EventBusSubscriber(Side.CLIENT)
public class ClientProxy extends CommonProxy {

	@SubscribeEvent
	public static void registerModels(ModelRegistryEvent e)
	{
		for(BaseBlock block : ModBlocks.ALL_BLOCKS.stream().filter(b -> b instanceof BaseBlock).map(b -> (BaseBlock)b).collect(Collectors.toList()))
		{
			block.initModel();
			
			BlockConfig.TileEntityOptions<? extends TileEntity> options = block.getTileEntityOptions();
			
			if (options != null)
			{
				registerTESR(block);
			}
		}
	}
	
	private static <T extends TileEntity> void registerTESR(BaseBlock block)
	{
		@SuppressWarnings("unchecked")
		BlockConfig.TileEntityOptions<T> options = (BlockConfig.TileEntityOptions<T>)block.getTileEntityOptions();
		
		ClientRegistry.bindTileEntitySpecialRenderer(options.getTileEntityClass(), options.getRenderer());
	}
}
