package com.clussmanproductions.mediacontrol.proxy;

import com.clussmanproductions.mediacontrol.BlockConfig;
import com.clussmanproductions.mediacontrol.block.BaseBlock;
import com.clussmanproductions.mediacontrol.init.ModBlocks;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;

@EventBusSubscriber
public class CommonProxy {

	@SubscribeEvent
	public static void registerBlocks(RegistryEvent.Register<Block> e)
	{
		for(Block block : ModBlocks.ALL_BLOCKS)
		{
			e.getRegistry().register(block);
			
			if (block instanceof BaseBlock)
			{
				BaseBlock baseBlock = (BaseBlock) block;
				BlockConfig.TileEntityOptions<?> options = baseBlock.getTileEntityOptions();
				
				if (options != null)
				{
					GameRegistry.registerTileEntity(options.getTileEntityClass(), baseBlock.getRegistryName().toString());
				}
			}
		}
	}
	
	@SubscribeEvent
	public static void registerItems(RegistryEvent.Register<Item> e)
	{
		for(Block block : ModBlocks.ALL_BLOCKS)
		{
			e.getRegistry().register(new ItemBlock(block).setRegistryName(block.getRegistryName()));
		}
	}
}
