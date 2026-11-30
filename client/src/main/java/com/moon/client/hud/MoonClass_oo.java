package com.moon.client.hud;

import com.moon.client.module.impl.visual.HUDModule;
import com.moon.client.util.MoonClass_acf;
import com.moon.client.via.MoonClass_qg;
import java.awt.Color;
import net.minecraft.client.Minecraft;

public interface MoonClass_oo {
    Minecraft yM = Minecraft.getMinecraft();

    void e(MoonClass_qg renderer);

    void f(MoonClass_qg renderer);

    void g(MoonClass_qg renderer);

    void h(MoonClass_qg renderer);

    void qJ();

    default int a(float offset, HUDModule hudModule, HUDModule.SyncType syncType, int primaryColor, int secondaryColor) {
        return this.a(offset, 4500.0, hudModule, syncType, primaryColor, secondaryColor);
    }

    default int a(float offset, double speed, HUDModule hudModule, HUDModule.SyncType syncType, int primaryColor, int secondaryColor) {
        int modeIndex = syncType.ordinal();
        if (syncType == HUDModule.SyncType.SYNC) {
            primaryColor = MoonClass_op.qV();
            secondaryColor = MoonClass_op.qW();
            modeIndex = MoonClass_op.qX().ordinal() + 1;
        }

        int color = -1;
        long now = System.currentTimeMillis();
        switch (modeIndex) {
            case 2:
                long cycleDuration = (long)(1.5 * speed);
                int[] gradientColors = new int[]{primaryColor, secondaryColor, primaryColor, secondaryColor, primaryColor, secondaryColor, primaryColor};
                color = MoonClass_acf.a(gradientColors, (float)((now + (int)offset * -100L) % cycleDuration) / ((float)cycleDuration / 2.0F));
                break;
            case 3:
                long fadeDuration = (long)(1.5 * speed);
                int darkerColor = new Color(primaryColor).darker().darker().getRGB();
                int[] fadeColors = new int[]{primaryColor, darkerColor, primaryColor, darkerColor, primaryColor, darkerColor, primaryColor};
                color = MoonClass_acf.a(fadeColors, (float)((now + (int)offset * -100L) % fadeDuration) / ((float)fadeDuration / 2.0F));
                break;
            default:
                return primaryColor;
        }

        return color;
    }
}
