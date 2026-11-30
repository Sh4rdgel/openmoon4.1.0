package com.moon.client.module.impl.visual;

import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.setting.MoonClass_yk_yv;
import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.server.S03PacketTimeUpdate;

public class TimeChangerModule extends Module {
    private final MoonClass_yk_yv vh = MoonClass_yk_yv.bu("time").a("Time", 8000, 0, 24000, 500).yY();

    public TimeChangerModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        if (eb.theWorld != null) {
            eb.theWorld.setWorldTime(this.vh.value().intValue());
        }
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        if (event.dD() instanceof S03PacketTimeUpdate) {
            event.cP(true);
        }
    }
}
