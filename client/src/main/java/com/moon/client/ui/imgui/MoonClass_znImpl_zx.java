package com.moon.client.ui.imgui;
import lombok.RequiredArgsConstructor;

import com.moon.client.setting.MoonClass_yk_yz;
import com.moon.client.setting.MoonClass_ym;
import com.moon.client.ui.MoonClass_zn;
import imgui.ImGui;
import imgui.type.ImInt;
import java.util.ArrayList;

@RequiredArgsConstructor
public class MoonClass_znImpl_zx implements MoonClass_zn {
    private final MoonClass_yk_yz Qf;
    private final ImInt Qg = new ImInt();
    private String[] PU;
    private long PP;

    @Override
    public void init() {
        ArrayList labels = new ArrayList();

        for (Enum constant : this.Qf.yN()) {
            if (constant instanceof MoonClass_ym namedEnum) {
                labels.add(namedEnum.displayName());
            }
        }

        this.PU = (String[])labels.toArray(new String[0]);
        this.PP = Math.round(Math.random() * 1.0E9);
    }

    @Override
    public void zO() {
        if (this.Qf.qL()) {
            ImGui.pushID(this.PP);
            if (ImGui.beginListBox(this.Qf.displayName(), ImGui.calcItemWidth(), 85.0F)) {
                for (int i = 0; i < this.PU.length; i++) {
                    String label = this.PU[i];
                    Enum constant = this.Qf.yN()[i];
                    boolean selected = this.Qf.b(constant);
                    if (ImGui.selectable(label, selected)) {
                        this.Qf.a(constant);
                    }
                }

                ImGui.endListBox();
            }

            ImGui.popID();
        }
    }
}
