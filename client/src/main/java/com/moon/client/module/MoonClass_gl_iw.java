package com.moon.client.module;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.event.impl.TimerUpdateTimerEvent;
import com.moon.client.event.impl.ivEvent;
import com.moon.client.event.impl.ivEvent2;
import com.moon.client.module.impl.exploit.TickbaseModule;
import com.moon.client.util.MoonClass_acl;
import com.moon.client.util.MoonClass_act;
import com.moon.client.util.MoonClass_acy;
import com.moon.client.util.MoonClass_adg;
import com.moon.client.util.MoonClass_adk;
import com.moon.events.subscription.Subscribe;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public class MoonClass_gl_iw extends MoonClass_gl<TickbaseModule> {
    private Entity target;
    private long iD;
    private long iE;
    private double iA;
    private boolean iB;
    private int iF;
    private int iG = 0;
    private final MoonClass_acy iH = new MoonClass_acy();

    public MoonClass_gl_iw() {
        super(TickbaseModule.class);
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        if (event.dn() == MinecraftRunTickEvent4.PreType.PRE) {
            if (ek.timer.timerSpeed != 1.0) {
                return;
            }

            this.iG--;
        }
    }

    @Subscribe
    public void a(TimerUpdateTimerEvent event) {
        if (ek.thePlayer == null || ek.thePlayer.ticksExisted <= 1) {
            this.iD = 0L;
        } else if (this.target != null) {
            if (ek.timer.timerSpeed == 1.0) {
                ivEvent2 rotationEvent = new ivEvent2(ek.thePlayer.lastReportedYaw, ek.thePlayer.lastReportedPitch);
                MoonClass_ah.aJ().aj().publish(rotationEvent);
                MoonClass_adg rotations = new MoonClass_adg(rotationEvent.yaw(), rotationEvent.pitch());
                Vec3 eyePos = ek.thePlayer.getPositionEyes(1.0F);
                MovingObjectPosition raycast = MoonClass_act.h(rotations.x(), rotations.y(), 20.0F, 1.0F);
                if (raycast != null && raycast.entityHit != null && raycast.entityHit.getMaxFallHeight() != -84 && !(raycast.entityHit instanceof EntityArmorStand)) {
                    double hitDistance = raycast.hitVec.distanceTo(eyePos);
                    if (!(hitDistance > 3.0)) {
                        if (!this.iB) {
                            this.iF = -1;
                        }
                    } else if (!this.iB && this.iH.u(this.module().getIl().value().intValue())) {
                        int maxTicks = this.module().getIk().value();
                        this.iF = -1;

                        for (int tick = 1; tick < maxTicks + 1; tick++) {
                            MoonClass_adk playerSim = new MoonClass_adk(ek.thePlayer, ek.thePlayer.moveForward, ek.thePlayer.moveStrafing);
                            Vec3 playerPos = playerSim.bb(tick - 1);
                            float targetWidth = this.target.width;
                            float targetHeight = this.target.height;
                            float halfWidth = targetWidth / 2.0F;
                            Vec3 targetPos = raycast.entityHit.getPositionVector();
                            AxisAlignedBB targetBox = new AxisAlignedBB(
                                    targetPos.xCoord - halfWidth, targetPos.yCoord, targetPos.zCoord - halfWidth, targetPos.xCoord + halfWidth, targetPos.yCoord + targetHeight, targetPos.zCoord + halfWidth
                                )
                                .expand(0.1, 0.1, 0.1);
                            Vec3 simEyePos = playerPos.addVector(0.0, ek.thePlayer.getEyeHeight(), 0.0);
                            Vec3 lookVec = this.c(rotationEvent.pitch(), rotationEvent.yaw());
                            Vec3 rayEnd = simEyePos.addVector(lookVec.xCoord * 20.0, lookVec.yCoord * 20.0, lookVec.zCoord * 20.0);
                            MovingObjectPosition intercept = targetBox.calculateIntercept(simEyePos, rayEnd);
                            if (intercept != null) {
                                double interceptDistance = MoonClass_acl.a(intercept.hitVec.distanceTo(simEyePos), 3);
                                if (interceptDistance <= 3.0 && tick > 1) {
                                    this.iF = tick;
                                    break;
                                }
                            }
                        }

                        this.iG = this.iF;
                    }

                    if (this.iG > 0 && this.iH.u(this.module().getIl().value().intValue())) {
                        event.dp(1);
                        this.iB = true;
                        if (this.iG == 1) {
                            MoonClass_ah.aJ().aj().publish(new ivEvent());
                            this.iH.si();
                            this.iB = false;
                            event.dq(this.iF);
                        }
                    }

                    if (this.iG <= 0 && this.iB) {
                        MoonClass_ah.aJ().aj().publish(new ivEvent());
                        this.iH.si();
                        this.iB = false;
                        event.dq(this.iF);
                    }
                }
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
                this.iD = Math.max(this.iD, -this.gK());
                if (this.iD >= 50L && !this.iB && this.iA == 0.0) {
                    int storedTicks = (int)this.iD / 50;
                    if (storedTicks > 0 && this.iD - storedTicks * 50 > 0L) {
                        storedTicks++;
                    }

                    if (storedTicks > 0) {
                        this.iA = storedTicks;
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
    }

    private long gK() {
        return this.module().getIk().value().intValue() * 50L;
    }

    @Override
    public void ec() {
        this.iD = 0L;
        this.iE = 0L;
    }

    private Vec3 c(float pitch, float yaw) {
        float cosYaw = MathHelper.cos(-yaw * MoonClass_act.DEG_TO_RAD - (float) Math.PI);
        float sinYaw = MathHelper.sin(-yaw * MoonClass_act.DEG_TO_RAD - (float) Math.PI);
        float negCosPitch = -MathHelper.cos(-pitch * MoonClass_act.DEG_TO_RAD);
        float sinPitch = MathHelper.sin(-pitch * MoonClass_act.DEG_TO_RAD);
        return new Vec3(sinYaw * negCosPitch, sinPitch, cosYaw * negCosPitch);
    }

    @Override
    public void ed() {
        if (ek.thePlayer != null) {
            ek.timer.timerSpeed = 1.0F;
        }
    }
}
