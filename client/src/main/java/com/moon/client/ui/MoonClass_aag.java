package com.moon.client.ui;

import com.moon.client.util.MoonClass_acv;
import net.minecraft.client.gui.ScaledResolution;

public class MoonClass_aag {
    public static boolean RE;
    public static float RF;
    public static boolean RH;
    public static String RI = "";

    public static float Az() {
        ScaledResolution scaledResolution = MoonClass_acv.getAaf();
        return scaledResolution.getScaledWidth() / AB();
    }

    public static float AA() {
        ScaledResolution scaledResolution = MoonClass_acv.getAaf();
        return scaledResolution.getScaledHeight() / AB();
    }

    private static float AB() {
        return RF <= 0.0F ? 1.0F : RF;
    }
}
