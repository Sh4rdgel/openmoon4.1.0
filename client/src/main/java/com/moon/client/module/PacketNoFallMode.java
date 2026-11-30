package com.moon.client.module;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent.PreType;
import com.moon.client.module.impl.player.NoFallModule;
import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.util.AxisAlignedBB;

public class PacketNoFallMode extends MoonClass_gl<NoFallModule> {
    public PacketNoFallMode() {
        super(NoFallModule.class);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == PreType.PRE && ek.thePlayer.fallDistance >= 2.9 && this.hz()) {
            ek.getNetHandler().addToSendQueue(new C03PacketPlayer(this.module().my.value()));
        }
    }

    private boolean hz() {
        if (ek.thePlayer == null) {
            return true;
        }

        for (int depth = 0; depth < ek.thePlayer.posY + ek.thePlayer.getEyeHeight(); depth++) {
            AxisAlignedBB box = ek.thePlayer.getCollisionBoundingBox().offset(0.0, -depth, 0.0);
            if (!ek.theWorld.getCollidingBoundingBoxes(ek.thePlayer, box).isEmpty()) {
                return true;
            }
        }

        return false;
    }
}
