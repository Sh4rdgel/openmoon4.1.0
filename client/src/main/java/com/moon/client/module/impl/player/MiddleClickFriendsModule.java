package com.moon.client.module.impl.player;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.MinecraftRunTickEvent6;
import com.moon.client.friend.MoonClass_gh;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.util.MoonClass_ace;
import com.moon.events.subscription.Subscribe;
import net.minecraft.entity.player.EntityPlayer;

public class MiddleClickFriendsModule extends Module {
    public MiddleClickFriendsModule(String name, String displayName, String text, CombatEnum_gk category) {
        super(name, displayName, text, category);
    }

    @Subscribe
    public void b(MinecraftRunTickEvent6 event) {
        if (event.getDA() == 2 && event.isDB() && eb.objectMouseOver != null && eb.objectMouseOver.entityHit instanceof EntityPlayer player) {
            String playerName = player.getName();
            MoonClass_gh friendManager = MoonClass_ah.aJ().aS();
            if (friendManager.c(player)) {
                friendManager.remove(playerName);
                MoonClass_ace.ci("<red>Removed " + playerName + " as a friend!");
            } else {
                friendManager.f(playerName, "");
                MoonClass_ace.ci("<green>Added " + playerName + " as a friend.");
            }
        }
    }
}
