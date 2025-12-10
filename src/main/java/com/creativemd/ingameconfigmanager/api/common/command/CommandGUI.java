package com.creativemd.ingameconfigmanager.api.common.command;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;

import com.creativemd.ingameconfigmanager.api.core.InGameConfigManager;

public class CommandGUI extends CommandBase {

    @Override
    public String getCommandName() {
        return "ConfigManager";
    }

    @Override
    public String getCommandUsage(ICommandSender icommandsender) {
        return "/ConfigManager";
    }

    @Override
    public void processCommand(ICommandSender icommandsender, String[] astring) {
        if (icommandsender instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer) icommandsender;
            InGameConfigManager.openModsGui(player);
        }
    }
}
