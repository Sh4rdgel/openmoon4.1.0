package com.moon.client.module;

import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.event.impl.TimerUpdateTimerEvent;
import com.moon.client.module.impl.exploit.TickbaseModule;
import com.moon.client.util.MoonClass_act;
import com.moon.client.util.MoonClass_adg;
import com.moon.events.subscription.Subscribe;
import net.minecraft.entity.Entity;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public class MoonClass_gl_ix extends MoonClass_gl<TickbaseModule> {
    private Entity target;
    private long iD;
    private long iE;
    private double iA;
    private long iI;
    private boolean iB;

    public MoonClass_gl_ix() {
        super(TickbaseModule.class);
    }

    @Subscribe
    public void b(TimerUpdateTimerEvent event) {
        if (ek.thePlayer == null || ek.thePlayer.ticksExisted <= 1) {
            this.iD = 0L;
        } else if (this.target != null) {
            if (ek.timer.timerSpeed == 1.0) {
                MoonClass_adg rotations = new MoonClass_adg(ek.thePlayer.lastReportedYaw, ek.thePlayer.lastReportedPitch);
                Vec3 eyePos = ek.thePlayer.getPositionEyes(1.0F);
                MovingObjectPosition raycast = MoonClass_act.h(rotations.x(), rotations.y(), 8.0F, 1.0F);
                if (raycast != null && raycast.entityHit != null) {
                    double hitDistance = raycast.hitVec.distanceTo(eyePos);
                    int balanceTicks = (int)(-this.iD / 50.0);
                    if (balanceTicks < 1) {
                        this.iB = false;
                    }

                    boolean recentlyHit = System.currentTimeMillis() - this.iI <= 25L;
                    if (recentlyHit) {
                    }

                    boolean shouldFreeze = hitDistance > 3.0 && hitDistance <= 4.8F && (ek.thePlayer.hurtResistantTime < 8 || ek.thePlayer.hurtTime == 0);
                    if (shouldFreeze && balanceTicks >= 1) {
                        event.dp(1);
                        this.iB = true;
                    }
                }

                if (this.iA > 0.0) {
                }

                event.dq(this.iA);
                this.iA = 0.0;
            }
        }
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        if (event.dD() instanceof C02PacketUseEntity useEntityPacket) {
            this.a(useEntityPacket);
        }

        if (!event.dC() && event.dD() instanceof S08PacketPlayerPosLook) {
            this.iD -= 49L;
        }

        if (event.dC() && event.dD() instanceof C03PacketPlayer) {
            long now = System.currentTimeMillis();
            if (this.iE != 0L) {
                long elapsed = now - this.iE;
                if (Math.abs(elapsed - 50L) <= 2L) {
                    elapsed = 50L;
                }

                this.iD += 50L - elapsed;
                this.iD = Math.min(this.iD, 0L);
                this.iD = Math.max(this.iD, -this.gK());
                if (this.iA == 0.0) {
                    int availableTicks = (int)((this.gK() + this.iD) / 50.0);
                    int hurtTicks = ek.thePlayer.hurtResistantTime - 12;
                    int ticksToRelease = Math.min(availableTicks, Math.max(hurtTicks, 0));
                    if (ticksToRelease > 0) {
                        this.iA = ticksToRelease;
                    }
                }
            }

            this.iE = now;
        }
    }

    private void a(C02PacketUseEntity packet) {
        if (this.target == null || this.target.getMaxFallHeight() != packet.entityId()) {
            this.target = packet.getEntityFromWorld(ek.theWorld);
        }

        if (this.iB && this.target.hurtResistantTime <= 11) {
            this.iI = System.currentTimeMillis();
        }

        if (this.target.hurtResistantTime <= 10 && (ek.thePlayer.hurtResistantTime > 12 || ek.thePlayer.hurtResistantTime == 0) && this.iA == 0.0) {
            int availableTicks = (int)((this.gK() + this.iD) / 50.0);
            int clampedTicks = Math.min(availableTicks, 8);
            if (clampedTicks > 0) {
            }
        }
    }

    private long gK() {
        return this.module().getIk().value().intValue() * 50L;
    }

    @Override
    public void ec() {
        this.iD = 0L;
        this.iE = 0L;
    }

    @Override
    public void ed() {
        if (ek.thePlayer != null) {
            ek.timer.timerSpeed = 1.0F;
        }
    }
}
