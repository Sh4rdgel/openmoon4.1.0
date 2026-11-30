package com.moon.client.module;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.event.impl.TimerUpdateTimerEvent;
import com.moon.client.event.impl.ivEvent;
import com.moon.client.event.impl.ivEvent2;
import com.moon.client.module.impl.exploit.TickbaseModule;
import com.moon.client.util.MoonClass_acl;
import com.moon.client.util.MoonClass_act;
import com.moon.client.util.MoonClass_acy;
import com.moon.client.util.MoonClass_adk;
import com.moon.events.subscription.Subscribe;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public class MoonClass_gl_iv extends MoonClass_gl<TickbaseModule> {
    private EntityLivingBase target;
    private int iy;
    private double iz;
    private double iA;
    private boolean iB;
    private final MoonClass_acy iC = new MoonClass_acy();

    public MoonClass_gl_iv() {
        super(TickbaseModule.class);
    }

    @Subscribe
    public void a(TimerUpdateTimerEvent event) {
        if (ek.thePlayer != null && ek.thePlayer.ticksExisted > 1) {
            if (ek.timer.timerSpeed == 1.0) {
                if (this.iA > 0.0) {
                    this.iB = true;
                    event.dq(this.iA);
                    this.iz = this.iA;
                    this.iy = (int)this.iA;
                    this.iA = -this.iA;
                } else if (this.iB && event.dr() == 0.0) {
                    event.dp((int)this.iz);
                }
            }
        }
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        if (event.dn() == MinecraftRunTickEvent4.PreType.PRE) {
            if (ek.timer.timerSpeed != 1.0) {
                return;
            }

            if (--this.iy == 0 && this.iB) {
                MoonClass_ah.aJ().aj().publish(new ivEvent());
                this.iB = false;
            }
        }
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.BEFORE) {
            if (ek.timer.timerSpeed != 1.0) {
                return;
            }

            float pitch = ek.thePlayer.rotationPitch;
            float yaw = ek.thePlayer.rotationYaw;
            ivEvent2 rotationEvent = new ivEvent2(yaw, pitch);
            MoonClass_ah.aJ().aj().publish(rotationEvent);
            yaw = rotationEvent.yaw();
            pitch = rotationEvent.pitch();
            Vec3 eyePos = ek.thePlayer.getPositionEyes(1.0F);
            MovingObjectPosition raycast = MoonClass_act.h(yaw, pitch, 10.0F, 1.0F);
            if (raycast != null && raycast.entityHit != null && raycast.entityHit instanceof EntityLivingBase hitEntity) {
                double hitDistance = raycast.hitVec.distanceTo(eyePos);
                if (hitDistance > 3.0) {
                    this.target = hitEntity;
                } else {
                    this.target = null;
                }
            }

            if (this.target != null && !this.iB && ek.thePlayer.onGround) {
                int maxTicks = this.module().getIk().value();

                for (int tick = 1; tick < maxTicks + 1; tick++) {
                    MoonClass_adk playerSim = new MoonClass_adk(ek.thePlayer, ek.thePlayer.moveForward, ek.thePlayer.moveStrafing);
                    MoonClass_adk targetSim = new MoonClass_adk(this.target);
                    Vec3 playerPos = playerSim.bb(tick - 1);
                    float targetWidth = this.target.width;
                    float targetHeight = this.target.height;
                    float halfWidth = targetWidth / 2.0F;
                    Vec3 targetPos = targetSim.bb(tick);
                    AxisAlignedBB targetBox = new AxisAlignedBB(
                            targetPos.xCoord - halfWidth, targetPos.yCoord, targetPos.zCoord - halfWidth, targetPos.xCoord + halfWidth, targetPos.yCoord + targetHeight, targetPos.zCoord + halfWidth
                        )
                        .expand(0.1, 0.1, 0.1);
                    Vec3 simEyePos = playerPos.addVector(0.0, ek.thePlayer.getEyeHeight(), 0.0);
                    Vec3 lookVec = this.c(pitch, yaw);
                    Vec3 rayEnd = simEyePos.addVector(lookVec.xCoord * 20.0, lookVec.yCoord * 20.0, lookVec.zCoord * 20.0);
                    MovingObjectPosition intercept = targetBox.calculateIntercept(simEyePos, rayEnd);
                    if (intercept != null) {
                        double interceptDistance = MoonClass_acl.a(intercept.hitVec.distanceTo(simEyePos), 3);
                        if (interceptDistance <= 3.0 && tick > 1) {
                            this.iA = tick - 1;
                            this.iy = -1;
                            break;
                        }
                    }
                }
            }
        }
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
    }

    private Vec3 c(float pitch, float yaw) {
        float cosYaw = MathHelper.cos(-yaw * MoonClass_act.DEG_TO_RAD - (float) Math.PI);
        float sinYaw = MathHelper.sin(-yaw * MoonClass_act.DEG_TO_RAD - (float) Math.PI);
        float negCosPitch = -MathHelper.cos(-pitch * MoonClass_act.DEG_TO_RAD);
        float sinPitch = MathHelper.sin(-pitch * MoonClass_act.DEG_TO_RAD);
        return new Vec3(sinYaw * negCosPitch, sinPitch, cosYaw * negCosPitch);
    }

    @Override
    public void ec() {
    }

    @Override
    public void ed() {
        if (ek.thePlayer != null) {
            ek.timer.timerSpeed = 1.0F;
        }
    }
}
