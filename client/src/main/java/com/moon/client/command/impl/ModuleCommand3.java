package com.moon.client.command.impl;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.command.Command;
import com.moon.client.command.CommandExecutionResult;
import com.moon.client.command.MoonClass_bw_cm;
import com.moon.client.hud.Notification;
import com.moon.client.hud.SuccessEnum_pc;

public class ModuleCommand3 extends Command {
    private final MoonClass_bw_cm cH = MoonClass_bw_cm.cs().U("module").V("The module you want to toggle").cj().ck();

    public ModuleCommand3(String name, String description, String[] aliases) {
        super(name, description, aliases);
    }

    @Override
    public CommandExecutionResult bS() {
        this.cH.value().dX();
        MoonClass_ah.aJ().bc().a(Notification.builder().title("Toggle").message("Toggled the module " + this.cH.value().ec() + "!").type(SuccessEnum_pc.SUCCESS).duration(3000L).build());
        return CommandExecutionResult.builder().success(true).build();
    }
}
