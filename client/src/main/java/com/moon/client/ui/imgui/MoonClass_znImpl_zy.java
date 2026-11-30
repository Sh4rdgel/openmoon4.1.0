package com.moon.client.ui.imgui;
import lombok.RequiredArgsConstructor;

import com.moon.client.setting.MoonClass_yk_za;
import com.moon.client.ui.MoonClass_zn;
import imgui.ImGui;
import imgui.type.ImString;

@RequiredArgsConstructor
public class MoonClass_znImpl_zy implements MoonClass_zn {
    private final MoonClass_yk_za Qh;
    private ImString Qi = new ImString(512);
    private long PP;

    @Override
    public void init() {
        this.Qi.set(this.Qh.value());
        this.PP = Math.round(Math.random() * 1.0E9);
    }

    @Override
    public void zO() {
        if (this.Qh.qL()) {
            ImGui.pushID(this.PP);
            this.Qi.set(this.Qh.value());
            ImGui.inputText(this.Qh.displayName(), this.Qi);
            if (ImGui.isItemEdited()) {
                this.Qh.d(this.Qi.get());
            }

            ImGui.popID();
        }
    }
}
