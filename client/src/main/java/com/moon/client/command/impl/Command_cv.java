package com.moon.client.command.impl;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.command.Command;
import com.moon.client.command.CommandExecutionResult;
import com.moon.client.hud.Notification;
import com.moon.client.hud.SuccessEnum_pc;
import net.minecraft.client.gui.GuiScreen;

public class Command_cv extends Command {
    public Command_cv(String name, String description, String[] aliases) {
        super(name, description, aliases);
    }

    @Override
    public CommandExecutionResult bS() {
        String playerName = bV.thePlayer.getName();
        GuiScreen.setClipboardString(playerName);
        MoonClass_ah.aJ().bc().a(Notification.builder().title("IGN").message("Copied IGN to your clipboard!").type(SuccessEnum_pc.SUCCESS).duration(3000L).build());
        return CommandExecutionResult.builder().success(true).build();
    }
}
