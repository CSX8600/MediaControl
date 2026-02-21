package com.clussmanproductions.mediacontrol.te;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;

public abstract class BaseTileEntity extends TileEntity {

	public abstract NBTTagCompound writeCommonNBT();
	
	public abstract void readCommonNBT(NBTTagCompound nbt);
	
	public NBTTagCompound writeClientToServerNBT() { return null; }
	
	public void readClientToServerNBT(NBTTagCompound nbt) {}
	
	@Override
	public NBTTagCompound writeToNBT(NBTTagCompound compound) {
		NBTTagCompound commonNBT = writeCommonNBT();
		if (commonNBT != null)
		{
			compound.setTag("common_data", commonNBT);
		}
		
		return super.writeToNBT(compound);
	}
	
	@Override
	public void readFromNBT(NBTTagCompound compound) {
		super.readFromNBT(compound);
		
		if (compound.hasKey("common_data"))
		{
			readCommonNBT(compound.getCompoundTag("common_data"));
		}
	}
	
	@Override
	public SPacketUpdateTileEntity getUpdatePacket() {
		NBTTagCompound commonNBT = writeCommonNBT();
		if (commonNBT != null)
		{
			return new SPacketUpdateTileEntity(getPos(), 0, commonNBT);
		}
		
		return super.getUpdatePacket();
	}
	
	@Override
	public void onDataPacket(NetworkManager net, SPacketUpdateTileEntity pkt) {
		super.onDataPacket(net, pkt);
		
		if (pkt != null && pkt.getNbtCompound() != null)
		{
			readCommonNBT(pkt.getNbtCompound());
		}
	}
	
	@Override
	public NBTTagCompound getUpdateTag() {
		NBTTagCompound tag = super.getUpdateTag();
		NBTTagCompound common_data = writeCommonNBT();
		if (common_data != null)
		{
			tag.setTag("common_data", common_data);
		}
		return tag;
	}
	
	@Override
	public void handleUpdateTag(NBTTagCompound tag) {
		super.handleUpdateTag(tag);
		
		if (tag.hasKey("common_data"))
		{
			readCommonNBT(tag.getCompoundTag("common_data"));
		}
	}
}
