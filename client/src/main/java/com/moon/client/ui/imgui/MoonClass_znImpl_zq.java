package com.moon.client.ui.imgui;
import lombok.RequiredArgsConstructor;

import com.moon.client.setting.MoonClass_yk_yr;
import com.moon.client.ui.MoonClass_zn;
import imgui.ImGui;
import java.awt.Color;

@RequiredArgsConstructor
public class MoonClass_znImpl_zq implements MoonClass_zn {
    private final MoonClass_yk_yr PQ;
    private final float[] PR = new float[4];
    private long PP;

    @Override
    public void init() {
        Color color = new Color(this.PQ.value());
        this.PR[0] = color.getRed() / 255.0F;
        this.PR[1] = color.getGreen() / 255.0F;
        this.PR[2] = color.getBlue() / 255.0F;
        this.PR[3] = color.getAlpha() / 255.0F;
        this.PP = Math.round(Math.random() * 1.0E9);
    }

    @Override
    public void zO() {
        if (this.PQ.qL()) {
            ImGui.pushID(this.PP);
            Color color = new Color(this.PQ.value());
            this.PR[0] = color.getRed() / 255.0F;
            this.PR[1] = color.getGreen() / 255.0F;
            this.PR[2] = color.getBlue() / 255.0F;
            this.PR[3] = color.getAlpha() / 255.0F;
            ImGui.colorEdit4(this.PQ.displayName(), this.PR, 2);
            if (ImGui.isItemEdited()) {
                this.PQ.d(new Color(this.PR[0], this.PR[1], this.PR[2], this.PR[3]).getRGB());
            }

            ImGui.popID();
        }
    }
}
