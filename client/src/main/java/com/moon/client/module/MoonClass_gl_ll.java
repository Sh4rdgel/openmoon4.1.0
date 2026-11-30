package com.moon.client.module;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.module.impl.player.NoFallModule;
import com.moon.events.subscription.Subscribe;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.Packet;
import net.minecraft.util.AxisAlignedBB;

public class MoonClass_gl_ll extends MoonClass_gl<NoFallModule> {
    private final List<Packet<?>> oz = new ArrayList<>();

    public MoonClass_gl_ll() {
        super(NoFallModule.class);
    }

    @Override
    public void ed() {
        this.oz.forEach(ek.thePlayer.sendQueue::addToSendQueue);
        this.oz.clear();
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        if (event.dC()) {
            if (ek.thePlayer.fallDistance >= 2.5 && !ek.thePlayer.capabilities.isFlying && !ek.thePlayer.capabilities.allowFlying && this.hv()) {
                this.oz.add(event.dD());
                event.cP(true);
            } else if (ek.thePlayer.onGround
                || ek.thePlayer.fallDistance <= 2.0F
                || ek.thePlayer.posY < 0.0
                || ek.thePlayer.isDead
                || ek.playerController.isSpectator()) {
                this.oz.forEach(ek.thePlayer.sendQueue::addToSendQueue);
                this.oz.clear();
            }
        }
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE && ek.thePlayer.fallDistance >= 2.5 && this.hv()) {
            event.dt(true);
        }
    }

    public boolean hv() {
        if (ek.thePlayer == null) {
            return true;
        }

        for (int offsetY = 0; offsetY < ek.thePlayer.posY + ek.thePlayer.getEyeHeight(); offsetY++) {
            AxisAlignedBB checkBox = ek.thePlayer.getCollisionBoundingBox().offset(0.0, -offsetY, 0.0);
            if (!ek.theWorld.getCollidingBoundingBoxes(ek.thePlayer, checkBox).isEmpty()) {
                return true;
            }
        }

        return false;
    }
}
