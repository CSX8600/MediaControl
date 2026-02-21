package com.clussmanproductions.mediacontrol.init;

import java.util.HashSet;

import com.clussmanproductions.mediacontrol.ModMediaControl;
import com.clussmanproductions.mediacontrol.block.BlockProjector;

import net.minecraft.block.Block;
import net.minecraftforge.fml.common.registry.GameRegistry.ObjectHolder;

@ObjectHolder(ModMediaControl.MODID)
public class ModBlocks {
	public static HashSet<Block> ALL_BLOCKS = new HashSet<>();
	
	@ObjectHolder("projector")
	public static BlockProjector PROJECTOR = new BlockProjector();
}
