package com.moon.client.ui.imgui;
import lombok.RequiredArgsConstructor;

import com.moon.client.module.Module;
import com.moon.client.setting.MoonClass_yk;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yr;
import com.moon.client.setting.MoonClass_yk_ys;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.setting.MoonClass_yk_yu;
import com.moon.client.setting.MoonClass_yk_yv;
import com.moon.client.setting.MoonClass_yk_yx;
import com.moon.client.setting.MoonClass_yk_yz;
import com.moon.client.setting.MoonClass_yk_za;
import com.moon.client.ui.MoonClass_zn;
import imgui.ImGui;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
public class MoonClass_znImpl_zw implements MoonClass_zn {
    private final Module Qd;
    private final List<MoonClass_zn> Qe = new ArrayList<>();

    @Override
    public void init() {
        for (MoonClass_yk setting : this.Qd.getSettings()) {
            if (!setting.OS()) {
                if (setting instanceof MoonClass_yk_yu groupSetting) {
                    this.Qe.add(new MoonClass_znImpl_zt(groupSetting));
                } else if (setting instanceof MoonClass_yk_yp booleanSetting) {
                    this.Qe.add(new MoonClass_znImpl_zp(booleanSetting));
                } else if (setting instanceof MoonClass_yk_yv rangeSetting) {
                    this.Qe.add(new MoonClass_znImpl_zu(rangeSetting));
                } else if (setting instanceof MoonClass_yk_yt numberSetting) {
                    this.Qe.add(new MoonClass_znImpl_zs(numberSetting));
                } else if (setting instanceof MoonClass_yk_yr colorSetting) {
                    this.Qe.add(new MoonClass_znImpl_zq(colorSetting));
                } else if (setting instanceof MoonClass_yk_ys modeSetting) {
                    this.Qe.add(new MoonClass_znImpl_zr(modeSetting));
                } else if (setting instanceof MoonClass_yk_yx enumSetting) {
                    this.Qe.add(new MoonClass_znImpl_zv(enumSetting));
                } else if (setting instanceof MoonClass_yk_yz multiEnumSetting) {
                    this.Qe.add(new MoonClass_znImpl_zx(multiEnumSetting));
                } else if (setting instanceof MoonClass_yk_za keybindSetting) {
                    this.Qe.add(new MoonClass_znImpl_zy(keybindSetting));
                }
            }
        }

        for (MoonClass_zn widget : this.Qe) {
            widget.init();
        }
    }

    @Override
    public void zO() {
        if (ImGui.collapsingHeader(this.Qd.ec())) {
            ImGui.checkbox("Enabled", this.Qd.cT());
            if (ImGui.isItemClicked()) {
                this.Qd.dX();
            }

            for (MoonClass_zn widget : this.Qe) {
                widget.zO();
            }
        }
    }
}
