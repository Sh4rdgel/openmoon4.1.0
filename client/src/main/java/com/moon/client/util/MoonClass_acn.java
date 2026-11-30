package com.moon.client.util;

import net.minecraft.client.Minecraft;
import net.minecraft.potion.Potion;

public class MoonClass_acn {
    private static final Minecraft ZA = Minecraft.getMinecraft();

    public static double b(double initialMotionY, int ticks) {
        double motionY = initialMotionY;

        for (int i = 0; i < ticks; i++) {
            motionY = (motionY - 0.08) * 0.98F;
        }

        return motionY;
    }

    public static double Ec() {
        return Math.hypot(ZA.thePlayer.motionX, ZA.thePlayer.motionZ);
    }

    public static void b(double speed) {
        ZA.thePlayer.motionX = -Math.sin(Ed()) * speed;
        ZA.thePlayer.motionZ = Math.cos(Ed()) * speed;
    }

    public static void a(double speed, float yawRadians) {
        ZA.thePlayer.motionX = -Math.sin(yawRadians) * speed;
        ZA.thePlayer.motionZ = Math.cos(yawRadians) * speed;
    }

    public static void a(double speed, float yaw, float forward, float strafe) {
        ZA.thePlayer.motionX = -Math.sin(j(yaw, forward, strafe)) * speed;
        ZA.thePlayer.motionZ = Math.cos(j(yaw, forward, strafe)) * speed;
    }

    public static float Ed() {
        if (ZA.thePlayer == null) {
            return 0.0F;
        }

        float yaw = ZA.thePlayer.rotationYaw;
        float forward = ZA.thePlayer.moveForward;
        float strafe = ZA.thePlayer.moveStrafing;
        int angleOffset = forward < 0.0F ? -45 : (forward == 0.0F ? 90 : 45);
        yaw += forward < 0.0F ? 180.0F : 0.0F;
        if (strafe < 0.0F) {
            yaw += angleOffset;
        }

        if (strafe > 0.0F) {
            yaw -= angleOffset;
        }

        return (float)(yaw * (Math.PI / 180.0));
    }

    public static float cv(float yaw) {
        if (ZA.thePlayer == null) {
            return 0.0F;
        }

        float forward = ZA.thePlayer.moveForward;
        float strafe = ZA.thePlayer.moveStrafing;
        int angleOffset = forward < 0.0F ? -45 : (forward == 0.0F ? 90 : 45);
        yaw += forward < 0.0F ? 180.0F : 0.0F;
        if (strafe < 0.0F) {
            yaw += angleOffset;
        }

        if (strafe > 0.0F) {
            yaw -= angleOffset;
        }

        return (float)(yaw * (Math.PI / 180.0));
    }

    public static float j(float yaw, float forward, float strafe) {
        if (ZA.thePlayer == null) {
            return 0.0F;
        }

        int angleOffset = forward < 0.0F ? -45 : (forward == 0.0F ? 90 : 45);
        yaw += forward < 0.0F ? 180.0F : 0.0F;
        if (strafe < 0.0F) {
            yaw += angleOffset;
        }

        if (strafe > 0.0F) {
            yaw -= angleOffset;
        }

        return (float)(yaw * (Math.PI / 180.0));
    }

    public static double hz() {
        double baseSpeed = ZA.thePlayer.getAlwaysRenderNameTagForRender() ? 0.2873 : 0.216;
        if (ZA.thePlayer.isPotionActive(Potion.moveSpeed)) {
            baseSpeed *= 1.0 + 0.2 * ZA.thePlayer.getActivePotionEffect(Potion.moveSpeed).deincrementDuration();
        }

        return baseSpeed;
    }

    public static double aA(boolean forceSprint) {
        double baseSpeed = !ZA.thePlayer.getAlwaysRenderNameTagForRender() && !forceSprint ? 0.216 : 0.2873;
        if (ZA.thePlayer.isPotionActive(Potion.moveSpeed)) {
            baseSpeed *= 1.0 + 0.2 * ZA.thePlayer.getActivePotionEffect(Potion.moveSpeed).deincrementDuration();
        }

        return baseSpeed;
    }

    public static double v(double potionMultiplier) {
        double baseSpeed = ZA.thePlayer.getAlwaysRenderNameTagForRender() ? 0.2873 : 0.216;
        if (ZA.thePlayer.isPotionActive(Potion.moveSpeed)) {
            baseSpeed *= 1.0 + potionMultiplier * ZA.thePlayer.getActivePotionEffect(Potion.moveSpeed).deincrementDuration();
        }

        return baseSpeed;
    }
}
