package com.moon.client.module;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import com.moon.client.module.impl.combat.KillAuraModule;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.setting.MoonClass_yk_yz;
import com.moon.client.util.MoonClass_acg;
import com.moon.client.util.MoonClass_acl;
import com.moon.client.util.MoonClass_act;
import com.moon.client.util.Vec3f;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.lwjgl.util.vector.Vector2f;

@RequiredArgsConstructor
public class MoonClass_hg {
    public static float PI = (float) Math.PI;
    public static float DEG_TO_RAD = PI / 180.0F;
    public static float gz = 180.0F / PI;
    private static final Minecraft gA = Minecraft.getMinecraft();
    @Getter
    private final KillAuraModule gB;
    @Getter
    private Vector2f gC;
    @Getter
    private Vector2f gD;
    @Getter
    private final float[][] gE = new float[360][2];
    @Getter
    private int gF;
    @Getter
    private boolean gG = false;

    public void dW() {
        EntityPlayerSP player = gA.thePlayer;
        float yaw = player == null ? 0.0F : player.rotationYaw;
        float pitch = player == null ? 0.0F : player.rotationPitch;
        float lastYaw = player == null ? 0.0F : player.lastRenderYaw;
        float lastPitch = player == null ? 0.0F : player.lastRenderPitch;
        this.gC = new Vector2f(lastYaw, lastPitch);
        this.gD = new Vector2f(yaw, pitch);

        for (int angle = 0; angle < 360; angle++) {
            float yawJitter = (float)Math.sin(Math.toRadians(angle)) * MoonClass_acl.u(1.25F, 6.0F);
            float pitchJitter = (float)Math.cos(Math.toRadians(angle)) * MoonClass_acl.u(1.25F, 6.0F);
            this.gE[angle] = new float[]{yawJitter, pitchJitter};
        }
    }

    public void disable() {
    }

    public void a(EntityLivingBase target) {
        if (target == null) {
            if (this.gB.getFh().value() && this.gD != null && this.gC != null) {
                Vector2f resetRotation = new Vector2f(
                    this.a(this.gC.x, gA.thePlayer.rotationYaw, this.gB.getFe().value()), this.a(this.gC.y, gA.thePlayer.rotationPitch, this.gB.getFe().value())
                );
                if (this.gG) {
                    if (resetRotation.getX() == gA.thePlayer.rotationYaw && gA.thePlayer.rotationPitch == gA.thePlayer.rotationPitch) {
                        this.gG = false;
                    }
                } else {
                    resetRotation.set(gA.thePlayer.rotationYaw, gA.thePlayer.rotationPitch);
                }

                this.gC = this.gD;
                this.gD = resetRotation;
            } else {
                this.gC = new Vector2f(gA.thePlayer.rotationYaw, gA.thePlayer.rotationPitch);
                this.gD = new Vector2f(gA.thePlayer.rotationYaw, gA.thePlayer.rotationPitch);
            }
        } else {
            if (this.gB.getFf().value()) {
                MovingObjectPosition raycastHit = MoonClass_act.h(this.gD.getX(), this.gD.getY(), 6.0F, 1.0F);
                if (raycastHit != null && raycastHit.typeOfHit == MovingObjectPosition.MovingObjectType.ENTITY && raycastHit.entityHit == target) {
                    this.gC = new Vector2f(this.gD.x, this.gD.y);
                    return;
                }
            }

            if (this.gB.getFg().value()) {
                Vec3 eyePosCheck = gA.thePlayer.getPositionEyes(1.0F);
                AxisAlignedBB targetBox = target.getCollisionBoundingBox();
                if (targetBox.isVecInYZ(eyePosCheck)) {
                    this.gC = new Vector2f(this.gD.x, this.gD.y);
                    return;
                }
            }

            EntityPlayerSP player = gA.thePlayer;
            Vec3f eyeVec = new Vec3f((float)player.posX, (float)player.posY + player.getEyeHeight(), (float)player.posZ);
            Vec3 aimPoint = gA.thePlayer.getPositionEyes(1.0F);
            AxisAlignedBB clampedBox = new AxisAlignedBB(target.posX - 0.4F, target.posY, target.posZ - 0.4F, target.posX + 0.4F, target.posY + target.height, target.posZ + 0.4F);
            if (aimPoint.xCoord > clampedBox.maxX) {
                aimPoint.xCoord = clampedBox.maxX;
            } else {
                aimPoint.xCoord = Math.max(aimPoint.xCoord, clampedBox.minX);
            }

            if (aimPoint.yCoord > clampedBox.maxY) {
                aimPoint.yCoord = clampedBox.maxY;
            } else {
                aimPoint.yCoord = Math.max(aimPoint.yCoord, clampedBox.minY);
            }

            if (aimPoint.zCoord > clampedBox.maxZ) {
                aimPoint.zCoord = clampedBox.maxZ;
            } else {
                aimPoint.zCoord = Math.max(aimPoint.zCoord, clampedBox.minZ);
            }

            this.gC = this.gD;
            this.gD = this.a(eyeVec, new Vec3f((float)aimPoint.xCoord, (float)aimPoint.yCoord, (float)aimPoint.zCoord));
            this.gG = true;
        }
    }

    private Vector2f a(Vec3f origin, Vec3f targetPos) {
        MoonClass_yk_yz rotationModes = this.gB.getFi();
        if (rotationModes.b(KillAuraModule.NormalType.ATTACK_POINT)) {
            targetPos = targetPos.add(new Vec3f((float)MoonClass_acl.c(-0.1, 0.1), (float)MoonClass_acl.c(-0.25, 0.25), (float)MoonClass_acl.c(-0.1, 0.1)));
        }

        Vec3f delta = targetPos.sub(origin);
        float horizontalDist = MathHelper.sqrt_float(delta.x() * delta.x() + delta.z() * delta.z());
        float yaw = MathHelper.O(delta.z(), delta.x()) * gz - 90.0F;
        float pitch = -MathHelper.O(delta.y(), horizontalDist) * gz;
        yaw = this.a(this.gC.x, yaw, this.gB.getFe().value());
        pitch = this.a(this.gC.y, pitch, this.gB.getFe().value());
        if (rotationModes.b(KillAuraModule.NormalType.NORMAL)) {
            MoonClass_yk_yt randomStrength = this.gB.getFk();
            yaw += MoonClass_acl.u(-randomStrength.value(), randomStrength.value());
            pitch += MoonClass_acl.u(-randomStrength.value(), randomStrength.value());
        }

        if (rotationModes.b(KillAuraModule.NormalType.CIRCULAR)) {
            this.gF = (int)(this.gF + 36.0F * this.gB.getFj().value());
            int tableIndex = this.gF % 360;
            if (this.gF > 2147483287) {
                this.gF = 0;
            }

            float[] circularOffset = this.gE[tableIndex];
            yaw += circularOffset[0];
            pitch += circularOffset[1];
        }

        float prevYaw = this.gC.getX();
        float prevPitch = this.gC.getY();
        float deltaYaw = MathHelper.wrapAngleTo180_float(yaw - prevYaw);
        float deltaPitch = MathHelper.wrapAngleTo180_float(pitch - prevPitch);
        float gcd = MoonClass_acg.DR();
        int yawSteps = (int)(deltaYaw / 0.15);
        int pitchSteps = (int)(deltaPitch / 0.15);
        float quantizedYaw = yawSteps * gcd;
        float quantizedPitch = pitchSteps * gcd;
        yaw = (float)(prevYaw + quantizedYaw * 0.15 / gcd);
        pitch = (float)(prevPitch + quantizedPitch * 0.15 / gcd);
        pitch = MathHelper.clamp_float(pitch, -90.0F, 90.0F);
        return new Vector2f(yaw, pitch);
    }

    private float a(float currentAngle, float targetAngle, float maxTurnSpeed) {
        float delta = MathHelper.wrapAngleTo180_float(targetAngle - currentAngle);
        if (delta > maxTurnSpeed) {
            delta = maxTurnSpeed;
        }

        if (delta < -maxTurnSpeed) {
            delta = -maxTurnSpeed;
        }

        return currentAngle + delta;
    }

    public boolean gb() {
        return this.gD != null;
    }

    public boolean gc() {
        return this.gC != null;
    }
}
