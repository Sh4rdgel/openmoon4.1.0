package com.moon.client.command.impl;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.command.Command;
import com.moon.client.command.CommandExecutionResult;
import com.moon.client.command.KeyboardEnum_br;
import com.moon.client.command.MoonClass_bw_ci;
import com.moon.client.command.MoonClass_bw_cm;
import com.moon.client.command.MoonClass_bw_cn;
import com.moon.client.command.PressEnum_bs;
import com.moon.client.hud.Notification;
import com.moon.client.hud.SuccessEnum_pc;
import com.moon.client.module.Module;
import org.lwjgl.input.Keyboard;

public class ModuleCommand extends Command {
    private final MoonClass_bw_cm cr = MoonClass_bw_cm.cs().U("module").V("The module you want to bind").cj().ck();
    private final MoonClass_bw_cn cs = MoonClass_bw_cn.ct().U("key").V("The key / button you want to bind the module to").cj().ck();
    private final MoonClass_bw_ci<PressEnum_bs> ct = MoonClass_bw_ci.d(PressEnum_bs.class)
        .U("action")
        .V("The action type you want to bind the module with, either hold or press.")
        .ck();

    public ModuleCommand(String name, String description, String[] aliases) {
        super(name, description, aliases);
    }

    @Override
    public CommandExecutionResult bS() {
        Module module = this.cr.value();
        String keyName = this.cs.value();
        boolean isMouse = keyName.startsWith("MOUSE");
        module.key(isMouse ? Integer.parseInt(keyName.substring(5)) : Keyboard.getKeyIndex(keyName.toUpperCase()));
        module.ei(isMouse ? KeyboardEnum_br.MOUSE : KeyboardEnum_br.KEYBOARD);
        if (this.ct.value() != null) {
            module.ej(this.ct.value());
        }

        MoonClass_ah.aJ().bc().a(Notification.builder().title("Binds").message("Successfully bound module " + module.ec() + "!").type(SuccessEnum_pc.SUCCESS).duration(3000L).build());
        return CommandExecutionResult.builder().success(true).build();
    }
}
