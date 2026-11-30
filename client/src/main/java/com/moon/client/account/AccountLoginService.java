package com.moon.client.account;

import com.moon.client.hud.Notification;
import com.moon.client.hud.SuccessEnum_pc;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;

public class AccountLoginService implements MoonClass_an {
    @Override
    public void c(MoonClass_aj account) {
        Session session = new Session(account.data().name(), "", "", "mojang");
        Minecraft.getMinecraft().session(session);
        MoonClass_ah.aJ().bd(account);
        MoonClass_ah.aJ()
            .bc()
            .a(
                Notification.builder()
                    .title("Account Manager")
                    .message("Successfully logged into account with name " + session.getUsername())
                    .type(SuccessEnum_pc.SUCCESS)
                    .duration(3000L)
                    .build()
            );
    }
}
