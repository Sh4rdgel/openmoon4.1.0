package com.moon.client.util;
import lombok.Getter;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.events.subscription.Subscribe;
import java.util.LinkedList;
import net.minecraft.client.Minecraft;
import net.minecraft.network.play.client.C0APacketAnimation;

public class MoonClass_acq {
    private static final Minecraft ZZ = Minecraft.getMinecraft();
    @Getter
    private float aaa;
    @Getter
    private final LinkedList<Long> aab = new LinkedList<>();

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        this.Ep();
        if (ZZ.thePlayer != null && ZZ.theWorld != null) {
            float distance = (float)Math.sqrt(
                (ZZ.thePlayer.posX - ZZ.thePlayer.prevPosX) * (ZZ.thePlayer.posX - ZZ.thePlayer.prevPosX)
                    + (ZZ.thePlayer.posZ - ZZ.thePlayer.prevPosZ) * (ZZ.thePlayer.posZ - ZZ.thePlayer.prevPosZ)
            );
            this.aaa = distance * 20.0F * ZZ.timer.timerSpeed;
        }
    }

    public int Eo() {
        return this.aab.size();
    }

    private void Ep() {
        long now = System.currentTimeMillis();

        while (this.aab.peek() != null && now > this.aab.peek() + 1000L) {
            this.aab.poll();
        }
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        if (event.dD() instanceof C0APacketAnimation) {
            this.aab.add(System.currentTimeMillis());
        }
    }
}
