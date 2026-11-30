package com.moon.client.ui;

public class MoonClass_aai {
    public static final int RJ = -15066598;
    public static final int RK = -870704614;
    public static final int RL = -1;
    public static final int RM = -6052957;
    public static final int RN = -9539986;
    public static final int RO = -12763843;
    public static final int RP = 419430399;
    public static final int RQ = 318767103;
    public static final int RR = 704643072;
    public static final int RS = 1342177280;
    public static final int RT = 1073741824;
    public static final int RU = 486539263;
    public static final int RV = -182707172;
    public static final int RW = -15461354;
    public static final int RX = -16053492;
    public static final int RY = -1610612736;
    public static final int RZ = -1750963;
    public static final int Sa = -27246;
    public static final int Sb = -1644826;
    public static final int Sc = -4934472;
    public static final int Sd = -7566190;
    public static final int Se = 652560461;
    public static final float Sf = 0.42F;
    public static final float Sg = 0.08F;

    public static int d(int startColor, int endColor, float progress) {
        progress = Math.max(0.0F, Math.min(1.0F, progress));
        int alpha = (int)((startColor >>> 24 & 0xFF) + ((endColor >>> 24 & 0xFF) - (startColor >>> 24 & 0xFF)) * progress);
        int red = (int)((startColor >> 16 & 0xFF) + ((endColor >> 16 & 0xFF) - (startColor >> 16 & 0xFF)) * progress);
        int green = (int)((startColor >> 8 & 0xFF) + ((endColor >> 8 & 0xFF) - (startColor >> 8 & 0xFF)) * progress);
        int blue = (int)((startColor & 0xFF) + ((endColor & 0xFF) - (startColor & 0xFF)) * progress);
        return alpha << 24 | red << 16 | green << 8 | blue;
    }

    public static int aE(int color) {
        return d(color | 0xFF000000, -1, 0.25F);
    }

    public static int a(int color, float alpha) {
        int alphaInt = (int)(Math.max(0.0F, Math.min(1.0F, alpha)) * 255.0F);
        return alphaInt << 24 | color & 16777215;
    }
}
