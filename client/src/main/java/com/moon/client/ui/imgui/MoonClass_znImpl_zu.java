package com.moon.client.ui.imgui;
import lombok.RequiredArgsConstructor;

import com.moon.client.setting.MoonClass_yk_yv;
import com.moon.client.ui.MoonClass_zn;
import imgui.ImGui;

@RequiredArgsConstructor
public class MoonClass_znImpl_zu implements MoonClass_zn {
    private final MoonClass_yk_yv PZ;
    private final int[] Qa = new int[1];
    private long PP;

    @Override
    public void init() {
        this.Qa[0] = this.PZ.value();
        this.PP = Math.round(Math.random() * 1.0E9);
    }

    @Override
    public void zO() {
        if (this.PZ.qL()) {
            ImGui.pushID(this.PP);
            this.Qa[0] = this.PZ.value();
            ImGui.sliderInt(this.PZ.displayName(), this.Qa, this.PZ.yV(), this.PZ.yW());
            if (ImGui.isItemEdited()) {
                this.PZ.bv(this.Qa[0]);
            }

            ImGui.popID();
        }
    }
}
