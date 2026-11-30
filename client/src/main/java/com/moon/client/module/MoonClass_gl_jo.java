package com.moon.client.module;

import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.module.impl.movement.FlightModule;
import com.moon.client.util.MoonClass_acn;
import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer;

public class MoonClass_gl_jo extends MoonClass_gl<FlightModule> {
    public MoonClass_gl_jo() {
        super(FlightModule.class);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.POST) {
            double offsetX = -Math.sin(MoonClass_acn.Ed()) * 24.0;
            double offsetY = ek.gameSettings.keyBindSneak.isKeyDown() ? -4.0 : (ek.gameSettings.keyBindJump.isKeyDown() ? 4.0 : 0.0);
            double offsetZ = Math.cos(MoonClass_acn.Ed()) * 24.0;
            ek.thePlayer
                .sendQueue
                .addToSendQueue(
                    new C03PacketPlayer.C04PacketPlayerPosition(ek.thePlayer.posX + offsetX, ek.thePlayer.posY + offsetY, ek.thePlayer.posZ + offsetZ, false)
                );
        } else if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            for (int i = 0; i < 3; i++) {
                ek.thePlayer
                    .sendQueue
                    .addToSendQueue(
                        new C03PacketPlayer.C06PacketPlayerPosLook(
                            ek.thePlayer.posX, ek.thePlayer.posY, ek.thePlayer.posZ, ek.thePlayer.rotationYaw, ek.thePlayer.rotationPitch, false
                        )
                    );
            }

            ek.thePlayer.motionY = 0.0;
        }
    }

    @Subscribe
    public void a(EntityMoveEntityEvent event) {
        event.b(0.0);
    }
}
