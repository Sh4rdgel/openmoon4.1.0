package com.moon.client.module;

import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.module.impl.exploit.DisablerModule;
import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer;

public class MoonClass_gl_iq extends MoonClass_gl<DisablerModule> {
    private int counter;

    public MoonClass_gl_iq() {
        super(DisablerModule.class);
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        if (event.dD() instanceof C03PacketPlayer) {
        }
    }
}
