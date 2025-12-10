package com.creativemd.ingameconfigmanager.api.common.packets;

import net.minecraft.entity.player.EntityPlayer;

import com.creativemd.creativecore.common.packet.CreativeCorePacket;
import com.creativemd.ingameconfigmanager.api.common.branch.ConfigBranch;
import com.creativemd.ingameconfigmanager.api.core.InGameConfigManager;

import io.netty.buffer.ByteBuf;

public class RequestInformationPacket extends CreativeCorePacket {

    public RequestInformationPacket() {
        this.id = -1;
    }

    public int id;

    public RequestInformationPacket(ConfigBranch branch) {
        this.id = branch.id;
    }

    @Override
    public void writeBytes(ByteBuf buf) {
        buf.writeInt(id);
    }

    @Override
    public void readBytes(ByteBuf buf) {
        id = buf.readInt();
    }

    @Override
    public void executeClient(EntityPlayer player) {

    }

    @Override
    public void executeServer(EntityPlayer player) {
        ConfigBranch branch = ConfigBranch.getBranchByID(id);
        if (branch != null) {
            InGameConfigManager.sendUpdatePacket(branch, player);
        } else {
            InGameConfigManager.sendAllUpdatePackets(player);
        }
    }

}
