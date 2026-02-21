package com.clussmanproductions.mediacontrol.te.renderer;

import com.clussmanproductions.mediacontrol.te.TileEntityProjector;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class TileEntityProjectorRenderer extends VLCJTileEntityRenderer<TileEntityProjector> {

	@Override
	public void render(TileEntityProjector te, double x, double y, double z, float partialTicks, int destroyStage,
			float alpha) {
		super.render(te, x, y, z, partialTicks, destroyStage, alpha);
		
		GlStateManager.pushMatrix();
		GlStateManager.translate(x + 2, y, z);
		
		drawVideo(te);
		
		GlStateManager.popMatrix();
	}
}
