package com.moon.client.util;

import net.minecraft.client.Minecraft;
import net.minecraft.util.MathHelper;

public final class MoonClass_adl {
    private static final float[] aba = new float[]{1.0F, MoonClass_acl.Zt};
    private static final float[] abb = new float[]{0.98F, 0.29400003F, 0.19600001F, 0.05880001F};
    private static final Minecraft abc = Minecraft.getMinecraft();

    private MoonClass_adl() {
    }

    public static float[] i(float yawRadians, float forward, float strafe, float friction) {
        float motionX = 0.0F;
        float motionZ = 0.0F;
        float distance = strafe * strafe + forward * forward;
        if (distance >= 1.0E-4F) {
            distance = MathHelper.sqrt_float(distance);
            if (distance < 1.0F) {
                distance = 1.0F;
            }

            distance = friction / distance;
            strafe *= distance;
            forward *= distance;
            float sinYaw = MathHelper.sin(yawRadians);
            float cosYaw = MathHelper.cos(yawRadians);
            motionX = strafe * cosYaw - forward * sinYaw;
            motionZ = forward * cosYaw + strafe * sinYaw;
        }

        return new float[]{motionX, motionZ};
    }

    public static float[] a(float yawRadians, float motionX, float motionZ, float speedFactor, float inputScale) {
        float sinYaw = MathHelper.sin(yawRadians);
        float cosYaw = MathHelper.cos(yawRadians);
        float bestForward = 0.0F;
        float bestStrafe = 0.0F;
        float bestDiff = Float.MAX_VALUE;

        for (float multiplier : aba) {
            float scale = Math.max(1.0F, inputScale * multiplier) / speedFactor;
            float forward = scale * (motionZ * cosYaw - motionX * sinYaw);
            float strafe = scale * (motionX * cosYaw + motionZ * sinYaw);
            float diff = Math.abs(Math.max(Math.abs(forward), Math.abs(strafe)) - inputScale);
            if (diff < bestDiff) {
                bestDiff = diff;
                bestForward = forward;
                bestStrafe = strafe;
            }
        }

        return new float[]{bestForward, bestStrafe};
    }
}
