package com.moon.client.util;

import java.util.Random;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;

public class MoonClass_acl {
    public static float PI = (float) Math.PI;
    public static float Zr = 2.0F * PI;
    public static float Zs = (float)((1.0 + Math.sqrt(5.0)) / 2.0);
    public static float Zt = (float)Math.sqrt(2.0);
    public static float DEG_TO_RAD = PI / 180.0F;
    public static float gz = 180.0F / PI;
    public static final float Zu = 0.91F;
    public static final float Zv = 0.08F;
    public static final float Zw = 0.02F;
    public static final float Zx = 0.8F;
    public static final float Zy = 0.5F;
    private static final Random Zz = new Random();

    public static float b(float... values) {
        return MathHelper.sqrt_float(c(values));
    }

    public static float a(double... values) {
        return MathHelper.sqrt_float(b(values));
    }

    public static float c(float... values) {
        float sum = 0.0F;

        for (float value : values) {
            sum += value * value;
        }

        return sum;
    }

    public static float b(double... values) {
        float sum = 0.0F;

        for (double value : values) {
            sum = (float)(sum + value * value);
        }

        return sum;
    }

    public static float[] b(Vec3f from, Vec3f to) {
        Vec3f delta = to.sub(from);
        float horizDist = MathHelper.sqrt_float(delta.x() * delta.x() + delta.z() * delta.z());
        float yaw = MathHelper.O(delta.z(), delta.x()) * gz - 90.0F;
        float pitch = -MathHelper.O(delta.y(), horizDist) * gz;
        return new float[]{yaw, pitch};
    }

    public static Vec3 t(float yaw, float pitch) {
        float cosYaw = MathHelper.cos(-yaw * MoonClass_acg.DEG_TO_RAD - MoonClass_acg.PI);
        float sinYaw = MathHelper.sin(-yaw * MoonClass_acg.DEG_TO_RAD - MoonClass_acg.PI);
        float cosPitch = -MathHelper.cos(-pitch * MoonClass_acg.DEG_TO_RAD);
        float sinPitch = MathHelper.sin(-pitch * MoonClass_acg.DEG_TO_RAD);
        return new Vec3(sinYaw * cosPitch, sinPitch, cosYaw * cosPitch);
    }

    public static double a(double value, int places) {
        double scale = Math.pow(10.0, places);
        return Math.round(value * scale) / scale;
    }

    public static float cr(float value) {
        return Math.round(value * 2.0F) / 2.0F;
    }

    public static float u(float min, float max) {
        return (max - min) * Zz.nextFloat() + min;
    }

    public static double c(double min, double max) {
        return (max - min) * Zz.nextDouble() + min;
    }

    public static int P(int min, int max) {
        return Zz.nextInt(max - min + 1) + min;
    }
}
