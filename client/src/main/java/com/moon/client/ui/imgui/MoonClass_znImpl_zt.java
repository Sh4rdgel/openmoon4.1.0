package com.moon.client.ui.imgui;
import lombok.RequiredArgsConstructor;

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
public class MoonClass_znImpl_zt implements MoonClass_zn {
    private final MoonClass_yk_yu PX;
    private final List<MoonClass_zn> PY = new ArrayList<>();
    private long PP;

    @Override
    public void init() {
        for (MoonClass_yk setting : this.PX.value()) {
            if (setting instanceof MoonClass_yk_yu groupSetting) {
                this.PY.add(new MoonClass_znImpl_zt(groupSetting));
            } else if (setting instanceof MoonClass_yk_yp booleanSetting) {
                this.PY.add(new MoonClass_znImpl_zp(booleanSetting));
            } else if (setting instanceof MoonClass_yk_yv rangeSetting) {
                this.PY.add(new MoonClass_znImpl_zu(rangeSetting));
            } else if (setting instanceof MoonClass_yk_yt numberSetting) {
                this.PY.add(new MoonClass_znImpl_zs(numberSetting));
            } else if (setting instanceof MoonClass_yk_yr colorSetting) {
                this.PY.add(new MoonClass_znImpl_zq(colorSetting));
            } else if (setting instanceof MoonClass_yk_ys modeSetting) {
                this.PY.add(new MoonClass_znImpl_zr(modeSetting));
            } else if (setting instanceof MoonClass_yk_yx enumSetting) {
                this.PY.add(new MoonClass_znImpl_zv(enumSetting));
            } else if (setting instanceof MoonClass_yk_yz multiEnumSetting) {
                this.PY.add(new MoonClass_znImpl_zx(multiEnumSetting));
            } else if (setting instanceof MoonClass_yk_za keybindSetting) {
                this.PY.add(new MoonClass_znImpl_zy(keybindSetting));
            }
        }

        for (MoonClass_zn widget : this.PY) {
            widget.init();
        }

        this.PP = Math.round(Math.random() * 1.0E9);
    }

    @Override
    public void zO() {
        if (this.PX.qL()) {
            if (ImGui.treeNode(this.PX.displayName())) {
                for (MoonClass_zn widget : this.PY) {
                    widget.zO();
                }

                ImGui.treePop();
            }
        }
    }
}
