package com.clussmanproductions.mediacontrol.te;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;

import org.lwjgl.BufferUtils;

import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.relauncher.Side;
import uk.co.caprica.vlcj.factory.MediaPlayerFactory;
import uk.co.caprica.vlcj.player.base.MediaPlayer;
import uk.co.caprica.vlcj.player.embedded.videosurface.CallbackVideoSurface;
import uk.co.caprica.vlcj.player.embedded.videosurface.callback.BufferFormat;
import uk.co.caprica.vlcj.player.embedded.videosurface.callback.BufferFormatCallbackAdapter;
import uk.co.caprica.vlcj.player.embedded.videosurface.callback.RenderCallback;
import uk.co.caprica.vlcj.player.embedded.videosurface.callback.format.RV32BufferFormat;

public abstract class VLCJTileEntity extends BaseTileEntity {

	private static MediaPlayerFactory factory = new MediaPlayerFactory();
	private MediaPlayer player;
	private TileEntityRenderCallback renderCallback;
	private TileEntityBufferFormatCallback formatCallback;
	private CallbackVideoSurface cvs;
	private Object lock = new Object();
	private int[] buffer;
	private boolean textureAllocated = false;
	private int textureId = -1;
	private int width = 0;
	private int height = 0;
	
	@Override
	public void onLoad() {
		super.onLoad();
	}
	
	@Override
	public void onChunkUnload() {
		super.onChunkUnload();
		
		if (FMLCommonHandler.instance().getSide() == Side.CLIENT)
		{
			player.controls().stop();
			player.release();
			factory.release();
		}
	}  
	
	public MediaPlayer getPlayer() {
		return player;
	}
	
	public IntBuffer getBuffer()
	{
		if (player == null)
		{
			renderCallback = new TileEntityRenderCallback();
			formatCallback = new TileEntityBufferFormatCallback();
			
			cvs = factory.videoSurfaces().newVideoSurface(formatCallback, renderCallback, true);
			player = factory.mediaPlayers().newEmbeddedMediaPlayer();
			cvs.attach(player);
			
			player.media().prepare("udp://@127.0.0.1:8082", new String[0]);
			player.controls().play();
		}
		
		if (buffer == null)
		{
			return null;
		}
		synchronized (lock) {
			IntBuffer newBuffer = BufferUtils.createIntBuffer(buffer.length);
			newBuffer.put(buffer);
			newBuffer.flip();
			return newBuffer;
		}
	}
	
	public int getTextureId() {
		return textureId;
	}
	
	public void setTextureId(int textureId) {
		this.textureId = textureId;
	}
	
	public int getWidth() {
		return width;
	}
	
	public int getHeight() {
		return height;
	}
	
	public boolean isTextureAllocated() {
		return textureAllocated;
	}
	
	public void setTextureAllocated(boolean textureAllocated) {
		this.textureAllocated = textureAllocated;
	}
	
	public class TileEntityBufferFormatCallback extends BufferFormatCallbackAdapter
	{

		@Override
		public BufferFormat getBufferFormat(int sourceWidth, int sourceHeight) {
			return new RV32BufferFormat(sourceWidth, sourceHeight);
		}
	}
	
	public class TileEntityRenderCallback implements RenderCallback
	{

		@Override
		public void display(MediaPlayer mediaPlayer, ByteBuffer[] nativeBuffers, BufferFormat bufferFormat) {
			synchronized (lock) {
				IntBuffer intBuff = nativeBuffers[0].asIntBuffer();
				if (buffer == null ||
						intBuff.capacity() != buffer.length ||
						bufferFormat.getWidth() != width || bufferFormat.getHeight() != height)
				{
					width = bufferFormat.getWidth();
					height = bufferFormat.getHeight();
					buffer = new int[width * height];
					textureAllocated = false;
				}
				intBuff.get(buffer);
			}
		}		
		
	}
}
