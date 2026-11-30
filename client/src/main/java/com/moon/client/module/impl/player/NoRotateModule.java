package com.moon.client.module.impl.player;

import com.moon.client.event.impl.NetHandlerPlayClientHandlePlayerPosLookEvent;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.events.subscription.Subscribe;

public class NoRotateModule extends Module {
    public NoRotateModule(String name, String displayName, String text, CombatEnum_gk category) {
        super(name, displayName, text, category);
    }

    @Subscribe
    public void a(NetHandlerPlayClientHandlePlayerPosLookEvent event) {
        event.dF(true);
    }
}
