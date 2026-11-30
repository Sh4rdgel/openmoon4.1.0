package com.moon.client.ui.imgui;
import lombok.RequiredArgsConstructor;

import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.ui.MoonClass_zn;
import imgui.ImGui;

@RequiredArgsConstructor
public class MoonClass_znImpl_zs implements MoonClass_zn {
    private final MoonClass_yk_yt PV;
    private final float[] PW = new float[1];
    private long PP;

    @Override
    public void init() {
        this.PW[0] = this.PV.value();
        this.PP = Math.round(Math.random() * 1.0E9);
    }

    @Override
    public void zO() {
        if (this.PV.qL()) {
            ImGui.pushID(this.PP);
            this.PW[0] = this.PV.value();
            ImGui.sliderFloat(this.PV.displayName(), this.PW, this.PV.yD(), this.PV.yE());
            if (ImGui.isItemEdited()) {
                this.PV.d(this.PW[0]);
            }

            ImGui.popID();
        }
    }
}
