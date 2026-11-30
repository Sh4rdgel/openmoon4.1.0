package com.moon.client.module;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent.PreType;
import com.moon.client.module.impl.player.FastUseModule;
import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer;

public class TestFastUseMode extends MoonClass_gl<FastUseModule> {
    public TestFastUseMode() {
        super(FastUseModule.class);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == PreType.PRE && this.module().hO() && ek.thePlayer.onGround && ek.thePlayer.getItemInUseDuration() >= 16) {
            for (int index = 0; index < 40; index++) {
                ek.getNetHandler().addToSendQueue(new C03PacketPlayer(true));
            }

            ek.thePlayer.stopUsingItem();
        }
    }
}
