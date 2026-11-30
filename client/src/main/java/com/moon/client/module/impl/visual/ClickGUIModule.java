package com.moon.client.module.impl.visual;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yq;
import com.moon.client.setting.MoonClass_yk_yr;
import com.moon.client.setting.MoonClass_yk_ys;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.setting.MoonClass_ym;
import com.moon.client.setting.MoonClass_zc;
import com.moon.client.ui.GuiScreen_aac;
import lombok.Generated;

public class ClickGUIModule extends Module {
    @Accessors(fluent = true)
    @Setter
    @Getter
    private GuiScreen_aac qn = null;
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yp qo = MoonClass_yk_yp.bj("post-processing").b("Post processing", true).yK();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_ys<ClickGUIModule.ScaleType> qp = MoonClass_yk_ys.b("modern-animation", ClickGUIModule.ScaleType.class)
        .a("Animation", ClickGUIModule.ScaleType.BLUR)
        .bq("This setting only applies on re-open")
        .yO();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yp qq = MoonClass_yk_yp.bj("grayscale").b("Grayscale Game", false).bk("Turns the game behind the gui gray").yK();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yp qr = MoonClass_yk_yp.bj("blur-game").b("Blur Game", false).bk("Blurs the game behind the gui").yK();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yt qs = MoonClass_yk_yt.br("blur-game-strength").a("Blur Strength", 4.0F, 1.0F, 8.0F, 0.5F).i(this.qr::value).yS();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yt qt = MoonClass_yk_yt.br("scale").a("Scale", 1.0F, 0.5F, 2.0F, 0.1F).bs("This setting only applies on re-open").yS();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yq qu = MoonClass_yk_yq.bl("reset-layout")
        .bm("Reset Panel Layout")
        .bn("Moves all panels back to their default position")
        .d((oldValue, newValue) -> {
            if (this.qn != null) {
                this.qn.zV();
            }
        })
        .yL();

    public ClickGUIModule(String name, String label, String description, CombatEnum_gk category) {
        super(name, label, description, category);
    }

    @Override
    public void dW() {
        if (this.qn == null) {
            this.qn = new GuiScreen_aac();
            this.qn.init();
        }

        eb.displayGuiScreen(this.qn);
        this.dX();
    }

    public MoonClass_yk_yr kK() {
        return MoonClass_zc.zm().getAccent();
    }

    public enum ScaleType implements MoonClass_ym {
        SCALE("Scale"),
        BLUR("Blur");

        private final String displayName;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        ScaleType(String label) {
            this.displayName = label;
        }
    }
}
