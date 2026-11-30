package com.moon.client.ui.imgui;
import lombok.RequiredArgsConstructor;

import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.ui.MoonClass_zn;
import imgui.ImGui;

@RequiredArgsConstructor
public class MoonClass_znImpl_zp implements MoonClass_zn {
    private final MoonClass_yk_yp PO;
    private long PP;

    @Override
    public void init() {
        this.PP = Math.round(Math.random() * 1.0E9);
    }

    @Override
    public void zO() {
        if (this.PO.qL()) {
            ImGui.pushID(this.PP);
            ImGui.checkbox(this.PO.displayName(), this.PO.value());
            if (ImGui.isItemClicked()) {
                this.PO.d(!this.PO.value());
            }

            ImGui.popID();
        }
    }
}
