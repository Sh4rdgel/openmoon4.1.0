package com.moon.client.via;
import lombok.Getter;
import lombok.Setter;

public class MoonClass_qd {
    @Getter
    @Setter
    private static float scaleX = 1.0F;
    @Getter
    @Setter
    private static float scaleY = 1.0F;
    @Getter
    @Setter
    private static float scaleZ = 1.0F;
    @Getter
    @Setter
    private static float De;
    @Getter
    @Setter
    private static float Df;
    @Getter
    @Setter
    private static float Dg;
    @Getter
    @Setter
    private static float Dh;
    @Getter
    @Setter
    private static float Di;
    @Getter
    @Setter
    private static float Dj;
    @Getter
    @Setter
    private static float Dk;
    @Getter
    private static float alpha = 1.0F;

    public static void e(float x, float y, float z) {
        scaleX = x;
        scaleY = y;
        scaleZ = z;
    }

    public static void f(float x, float y, float z) {
        De = x;
        Df = y;
        Dg = z;
    }

    public static void a(float x, float y, float z, float w) {
        Dh = x;
        Di = y;
        Dj = z;
        Dk = w;
    }

    public static void X(float alphaValue) {
        alpha = alphaValue;
    }

    public static void sI() {
        scaleZ = 1.0F;
        scaleY = 1.0F;
        scaleX = 1.0F;
    }

    public static void sJ() {
        Dg = 0.0F;
        Df = 0.0F;
        De = 0.0F;
    }

    public static void sK() {
        Dh = 0.0F;
        Dk = 0.0F;
        Dj = 0.0F;
        Di = 0.0F;
    }

    public static void sL() {
        alpha = 1.0F;
    }

    public static boolean sM() {
        return scaleX != 1.0F || scaleY != 1.0F || scaleZ != 1.0F;
    }

    public static boolean sN() {
        return De != 0.0F || Df != 0.0F || Dg != 0.0F;
    }

    public static boolean sO() {
        return Dh != 0.0F || Di != 0.0F || Dj != 0.0F || Dk != 0.0F;
    }
}
