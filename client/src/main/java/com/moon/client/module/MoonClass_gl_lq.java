package com.moon.client.module;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.EntityLivingBaseOnLivingUpdateEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.module.impl.player.NoFallModule;
import com.moon.client.module.impl.player.ScaffoldWalkModule;
import com.moon.client.util.MoonClass_act;
import com.moon.events.subscription.Subscribe;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;

public class MoonClass_gl_lq extends MoonClass_gl<NoFallModule> {
    private final List<Packet<?>> oB = new CopyOnWriteArrayList<>();
    private boolean oC;
    private int oD;

    public MoonClass_gl_lq() {
        super(NoFallModule.class);
    }

    @Subscribe
    public void a(EntityLivingBaseOnLivingUpdateEvent event) {
        if (this.oC) {
            this.oC = false;
            this.flush();
        }
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            BlockPos belowPos = new BlockPos(ek.thePlayer.posX, ek.thePlayer.posY - 0.5, ek.thePlayer.posZ);
            boolean isAboveAir = ek.theWorld.isAirBlock(belowPos);
            MovingObjectPosition rayTrace = MoonClass_act.h(90.0F, 90.0F, 255.0F, 1.0F);
            if (ek.thePlayer.onGround && isAboveAir && rayTrace != null) {
                BlockPos hitPos = rayTrace.getBlockPos();
                if (rayTrace.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK && hitPos != null) {
                    double fallHeight = ek.thePlayer.getDistance(hitPos.getX(), hitPos.getY() + 1, hitPos.getZ());
                    boolean noScaffold = !MoonClass_ah.aJ().ak().<Module>f(ScaffoldWalkModule.class).cT();
                    if (fallHeight > 2.9 && !this.oC && noScaffold && !ek.thePlayer.capabilities.allowFlying && !ek.thePlayer.canRenderOnFire()) {
                        this.oC = true;
                        this.oD = 0;
                    }
                }
            }

            if (this.oC) {
                if (ek.thePlayer.fallDistance >= 2.9) {
                    event.dt(true);
                    ek.thePlayer.fallDistance = 0.0F;
                }

                if (ek.thePlayer.onGround && ++this.oD > 15) {
                    this.oC = false;
                    this.flush();
                }
            }
        }
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        if (event.dC()
            && this.oC
            && (
                event.dD() instanceof C03PacketPlayer
                    || event.dD() instanceof C02PacketUseEntity
                    || event.dD() instanceof C07PacketPlayerDigging
                    || event.dD() instanceof C08PacketPlayerBlockPlacement
                    || event.dD() instanceof C0APacketAnimation
            )) {
            this.oB.add(event.dD());
            event.cP(true);
        }
    }

    @Override
    public void ed() {
        if (this.oC && ek.thePlayer != null) {
            this.oC = false;
            this.flush();
        }

        super.ed();
    }

    private void flush() {
        for (Packet packet : this.oB) {
            ek.thePlayer.sendQueue.addToSendQueue(packet);
        }

        this.oB.clear();
    }
}
