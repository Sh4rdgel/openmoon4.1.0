package com.moon.client.module;

import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.module.impl.player.PhaseModule;
import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer;

public class MoonClass_gl_lr extends MoonClass_gl<PhaseModule> {
    public MoonClass_gl_lr() {
        super(PhaseModule.class);
    }

    @Subscribe
    public void a(EntityMoveEntityEvent event) {
        if (ek.thePlayer.isCollidedHorizontally && ek.thePlayer.isMoving() && ek.thePlayer.onGround && ek.thePlayer.canRenderOnFire()) {
            float yaw = ek.thePlayer.rotationYaw;
            double yawRad = Math.toRadians(yaw);
            double dirX = -Math.sin(yawRad);
            double dirZ = Math.cos(yawRad);
            double stepDistance = 0.8;
            ek.thePlayer
                .sendQueue
                .l(
                    new C03PacketPlayer.C04PacketPlayerPosition(
                        ek.thePlayer.posX + ek.thePlayer.motionX * (stepDistance / 2.0),
                        ek.thePlayer.posY,
                        ek.thePlayer.posZ + ek.thePlayer.motionZ * (stepDistance / 2.0),
                        true
                    )
                );

            for (int i = 0; i < 2; i++) {
                ek.thePlayer.setPosition(ek.thePlayer.posX + stepDistance * dirX, ek.thePlayer.posY, ek.thePlayer.posZ + stepDistance * dirZ);
            }
        }
    }
}
