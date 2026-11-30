package com.moon.client.ui.imgui;
import lombok.RequiredArgsConstructor;

import com.moon.client.setting.MoonClass_yk_yx;
import com.moon.client.setting.MoonClass_ym;
import com.moon.client.ui.MoonClass_zn;
import imgui.ImGui;
import imgui.type.ImInt;
import java.util.ArrayList;

@RequiredArgsConstructor
public class MoonClass_znImpl_zv implements MoonClass_zn {
    private final MoonClass_yk_yx Qb;
    private final ImInt Qc = new ImInt();
    private String[] PU;
    private long PP;

    @Override
    public void init() {
        ArrayList labels = new ArrayList();

        for (Enum constant : this.Qb.yN()) {
            if (constant instanceof MoonClass_ym namedEnum) {
                labels.add(namedEnum.displayName());
            }
        }

        this.PU = (String[])labels.toArray(new String[0]);
        this.PP = Math.round(Math.random() * 1.0E9);
    }

    @Override
    public void zO() {
        if (this.Qb.qL()) {
            int selectedIndex = ((Enum)this.Qb.value()).ordinal();
            this.Qc.set(selectedIndex);
            ImGui.pushID(this.PP);
            ImGui.combo(this.Qb.displayName(), this.Qc, this.PU);
            if (ImGui.isItemEdited()) {
                this.Qb.d(this.Qb.yN()[this.Qc.get()]);
            }

            ImGui.popID();
        }
    }
}
