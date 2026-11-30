package com.moon.client.util;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.impl.combat.AntiBotModule;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;

public class MoonClass_acg {
    private static final Minecraft Zk = Minecraft.getMinecraft();
    public static float PI = (float) Math.PI;
    public static float DEG_TO_RAD = PI / 180.0F;
    public static float gz = 180.0F / PI;
    private AntiBotModule gK = MoonClass_ah.aJ().ak().f(AntiBotModule.class);

    public static double i(EntityLivingBase entity) {
        if (entity != null) {
            Vec3 delta = entity.getPositionVector()
                .addVector(0.0, entity.getEyeHeight() / 2.0F, 0.0)
                .subtract(Minecraft.getMinecraft().thePlayer.getPositionVector().addVector(0.0, Minecraft.getMinecraft().thePlayer.getEyeHeight(), 0.0));
            double yawDiff = Math.abs(Minecraft.getMinecraft().thePlayer.rotationYaw - (Math.toDegrees(Math.atan2(delta.zCoord, delta.xCoord)) - 90.0)) % 360.0;
            return yawDiff > 180.0 ? 360.0 - yawDiff : yawDiff;
        } else {
            return 0.0;
        }
    }

    public static double j(EntityLivingBase entity) {
        if (entity != null) {
            Vec3 delta = entity.getPositionVector()
                .addVector(0.0, entity.getEyeHeight() / 2.0F, 0.0)
                .subtract(Minecraft.getMinecraft().thePlayer.getPositionVector().addVector(0.0, Minecraft.getMinecraft().thePlayer.getEyeHeight(), 0.0));
            double yawDiff = Math.abs(Minecraft.getMinecraft().thePlayer.rotationYaw - (Math.toDegrees(Math.atan2(delta.zCoord, delta.xCoord)) - 90.0)) % 360.0;
            return yawDiff > 180.0 ? 360.0 - yawDiff : yawDiff;
        } else {
            return 0.0;
        }
    }

    public static double k(EntityLivingBase entity) {
        if (entity != null) {
            Vec3 delta = entity.getPositionVector()
                .addVector(0.0, entity.getEyeHeight() / 2.0F, 0.0)
                .subtract(Minecraft.getMinecraft().thePlayer.getPositionVector().addVector(0.0, Minecraft.getMinecraft().thePlayer.getEyeHeight(), 0.0));
            double yawDiff = Math.abs(Minecraft.getMinecraft().thePlayer.lastReportedYaw - (Math.toDegrees(Math.atan2(delta.zCoord, delta.xCoord)) - 90.0)) % 360.0;
            return yawDiff > 180.0 ? 360.0 - yawDiff : yawDiff;
        } else {
            return 0.0;
        }
    }

    public static float a(float currentAngle, float targetAngle, float maxDelta) {
        float delta = MathHelper.wrapAngleTo180_float(targetAngle - currentAngle);
        if (delta > maxDelta) {
            delta = maxDelta;
        }

        if (delta < -maxDelta) {
            delta = -maxDelta;
        }

        return currentAngle + delta;
    }

    public static float[] s(float playerYaw, float targetYaw) {
        float forwardInput = Zk.thePlayer.movementInput.moveForward > 0.0F ? 1.0F : (Zk.thePlayer.movementInput.moveForward < 0.0F ? -1.0F : 0.0F);
        float strafeInput = Zk.thePlayer.movementInput.moveStrafe > 0.0F ? 1.0F : (Zk.thePlayer.movementInput.moveStrafe < 0.0F ? -1.0F : 0.0F);
        double desiredMotionX = strafeInput * Math.cos(Math.toRadians(playerYaw)) - forwardInput * Math.sin(Math.toRadians(playerYaw));
        double desiredMotionZ = forwardInput * Math.cos(Math.toRadians(playerYaw)) + strafeInput * Math.sin(Math.toRadians(playerYaw));
        double[] bestMatch = a(targetYaw, desiredMotionX, desiredMotionZ);
        return new float[]{(float)bestMatch[1], (float)bestMatch[2]};
    }

    private static double[] a(float targetYaw, double desiredX, double desiredZ) {
        double[] best = null;

        for (int forward = -1; forward <= 1; forward++) {
            for (int strafe = -1; strafe <= 1; strafe++) {
                double motionX = strafe * Math.cos(Math.toRadians(targetYaw)) - forward * Math.sin(Math.toRadians(targetYaw));
                double motionZ = forward * Math.cos(Math.toRadians(targetYaw)) + strafe * Math.sin(Math.toRadians(targetYaw));
                double diffX = motionX - desiredX;
                double diffZ = motionZ - desiredZ;
                double error = Math.sqrt(diffX * diffX + diffZ * diffZ);
                if (best == null || best[0] > error) {
                    best = new double[]{error, forward, strafe};
                }
            }
        }

        return best;
    }

    public static float DQ() {
        float sinYaw = MathHelper.sin(Zk.thePlayer.rotationYaw * DEG_TO_RAD);
        float cosYaw = MathHelper.cos(Zk.thePlayer.rotationYaw * DEG_TO_RAD);
        float motionX = Zk.thePlayer.moveStrafing * cosYaw - Zk.thePlayer.moveForward * sinYaw;
        float motionZ = Zk.thePlayer.moveForward * cosYaw + Zk.thePlayer.moveStrafing * sinYaw;
        return MathHelper.O(motionZ, motionX) * gz - 90.0F;
    }

    public static float DR() {
        float sensitivityFactor = Zk.gameSettings.mouseSensitivity * 0.6F + 0.2F;
        return sensitivityFactor * sensitivityFactor * sensitivityFactor * 8.0F;
    }

    public double l(EntityLivingBase entity) {
        if (entity != null) {
            Vec3 delta = entity.getPositionVector()
                .addVector(0.0, entity.getEyeHeight() / 2.0F, 0.0)
                .subtract(Minecraft.getMinecraft().thePlayer.getPositionVector().addVector(0.0, Minecraft.getMinecraft().thePlayer.getEyeHeight(), 0.0));
            double yawDiff = Math.abs(Minecraft.getMinecraft().thePlayer.rotationYaw - (Math.toDegrees(Math.atan2(delta.zCoord, delta.xCoord)) - 90.0)) % 360.0;
            return yawDiff > 180.0 ? 360.0 - yawDiff : yawDiff;
        } else {
            return 0.0;
        }
    }
}
