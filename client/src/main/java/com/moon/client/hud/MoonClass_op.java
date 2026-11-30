package com.moon.client.hud;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.impl.visual.HUDModule;
import com.moon.client.setting.MoonClass_zc;
import com.moon.client.util.MoonClass_acf;
import java.awt.Color;

public final class MoonClass_op {
    private static HUDModule pr;

    public static HUDModule qM() {
        if (pr == null) {
            pr = MoonClass_ah.aJ().ak().f(HUDModule.class);
        }

        return pr;
    }

    public static int qV() {
        return qM().sr().value() ? MoonClass_zc.zm().zK() : qM().ss().value();
    }

    public static int qW() {
        return qM().st().value();
    }

    public static HUDModule.StaticType qX() {
        return qM().sq().value();
    }

    public static float qY() {
        return qM().su().value();
    }

    public static int L(float offset) {
        int primaryColor = qV();
        int secondaryColor = qW();
        long cycle = 6750L;
        double progress = (float)((System.currentTimeMillis() + (int)offset * -100L) % cycle) / ((float)cycle / 2.0F);

        return switch (qX()) {
            case GRADIENT -> MoonClass_acf.a(new int[]{primaryColor, secondaryColor, primaryColor, secondaryColor, primaryColor, secondaryColor, primaryColor}, progress);
            case PULSING -> {
                int darkerColor = new Color(primaryColor).darker().darker().getRGB();
                yield MoonClass_acf.a(new int[]{primaryColor, darkerColor, primaryColor, darkerColor, primaryColor, darkerColor, primaryColor}, progress);
            }
            default -> primaryColor;
        };
    }
}
