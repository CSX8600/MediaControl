package com.clussmanproductions.mediacontrol.te.renderer;

import java.nio.IntBuffer;

import org.lwjgl.opengl.GL11;

import com.clussmanproductions.mediacontrol.te.VLCJTileEntity;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;

public abstract class VLCJTileEntityRenderer<T extends VLCJTileEntity> extends TileEntitySpecialRenderer<T> {
	protected void drawVideo(T te)
	{
		Tessellator tess = Tessellator.getInstance();
		BufferBuilder builder = tess.getBuffer();
		
		IntBuffer buffer = te.getBuffer();
		if (buffer != null && buffer.capacity() > 0)
		{
			int textureId = te.getTextureId();
			if (textureId == -1)
			{
				textureId = GlStateManager.generateTexture();
				te.setTextureId(textureId);
			}
			else if (!te.isTextureAllocated())
			{
				GlStateManager.deleteTexture(textureId);
				textureId = GlStateManager.generateTexture();
				te.setTextureId(textureId);
			}
			
			GlStateManager.bindTexture(textureId);
			
			if (!te.isTextureAllocated())
			{
				GlStateManager.glTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGBA8, te.getWidth(), te.getHeight(), 0, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, buffer);
				te.setTextureAllocated(true);
			}
			else
			{
				GlStateManager.glTexSubImage2D(GL11.GL_TEXTURE_2D, 0, 0, 0, te.getWidth(), te.getHeight(), GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, buffer);
			}
			
			
			GlStateManager.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
			GlStateManager.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
			
			// Save previous lightmap
			float prevLightX = OpenGlHelper.lastBrightnessX;
			float prevLightY = OpenGlHelper.lastBrightnessY;

			// Force full bright
			OpenGlHelper.setLightmapTextureCoords(
			    OpenGlHelper.lightmapTexUnit,
			    240f,
			    240f
			);
			
			builder.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION_TEX);
			builder.pos(0, 1, 0).tex(1, 0).endVertex();
			builder.pos(1, 1, 0).tex(0, 0).endVertex();
			builder.pos(1, 0, 0).tex(0, 1).endVertex();
			builder.pos(0, 0, 0).tex(1, 1).endVertex();
			
			tess.draw();
			// Restore lightmap
			OpenGlHelper.setLightmapTextureCoords(
			    OpenGlHelper.lightmapTexUnit,
			    prevLightX,
			    prevLightY
			);

		}
		
	}
}
