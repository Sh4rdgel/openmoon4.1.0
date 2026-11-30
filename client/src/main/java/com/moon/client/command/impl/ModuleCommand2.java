package com.moon.client.command.impl;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.command.Command;
import com.moon.client.command.CommandExecutionResult;
import com.moon.client.command.MoonClass_bw_cm;
import com.moon.client.hud.Notification;
import com.moon.client.hud.SuccessEnum_pc;
import com.moon.client.module.Module;

public class ModuleCommand2 extends Command {
    private final MoonClass_bw_cm cz = MoonClass_bw_cm.cs().U("module").V("The module you want to hide or unhide").cj().ck();

    public ModuleCommand2(String name, String description, String[] aliases) {
        super(name, description, aliases);
    }

    @Override
    public CommandExecutionResult bS() {
        Module module = this.cz.value();
        module.s(!module.eh());
        MoonClass_ah.aJ()
            .bc()
            .a(Notification.builder().title("Hiding").message("Toggled the hiding state of the module " + module.ec() + "!").type(SuccessEnum_pc.SUCCESS).duration(3000L).build());
        return CommandExecutionResult.builder().success(true).build();
    }
}
