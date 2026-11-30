package com.moon.client.ui.imgui;
import lombok.RequiredArgsConstructor;

import com.moon.client.setting.MoonClass_yk_ys;
import com.moon.client.setting.MoonClass_ym;
import com.moon.client.ui.MoonClass_zn;
import imgui.ImGui;
import imgui.type.ImInt;
import java.util.ArrayList;

@RequiredArgsConstructor
public class MoonClass_znImpl_zr implements MoonClass_zn {
    private final MoonClass_yk_ys PS;
    private final ImInt PT = new ImInt();
    private String[] PU;
    private long PP;

    @Override
    public void init() {
        ArrayList labels = new ArrayList();

        for (Enum constant : this.PS.yN()) {
            if (constant instanceof MoonClass_ym namedEnum) {
                labels.add(namedEnum.displayName());
            }
        }

        this.PU = (String[])labels.toArray(new String[0]);
        this.PP = Math.round(Math.random() * 1.0E9);
    }

    @Override
    public void zO() {
        if (this.PS.qL()) {
            ImGui.pushID(this.PP);
            int selectedIndex = ((Enum)this.PS.value()).ordinal();
            this.PT.set(selectedIndex);
            ImGui.combo(this.PS.displayName(), this.PT, this.PU);
            if (ImGui.isItemEdited()) {
                this.PS.d(this.PS.yN()[this.PT.get()]);
            }

            ImGui.popID();
        }
    }
}
