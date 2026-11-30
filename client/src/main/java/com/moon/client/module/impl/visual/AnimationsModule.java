package com.moon.client.module.impl.visual;
import lombok.Getter;

import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_ys;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.setting.MoonClass_yk_yv;
import com.moon.client.setting.MoonClass_ym;
import lombok.Generated;

public class AnimationsModule extends Module {
    @Getter
    private final MoonClass_yk_ys<AnimationsModule.V18Type> pC = MoonClass_yk_ys.b("mode", AnimationsModule.V18Type.class)
        .a("Mode", AnimationsModule.V18Type.V1_7)
        .yO();
    @Getter
    private final MoonClass_yk_yp pD = MoonClass_yk_yp.bj("slow-animation-down").b("Slow animation down", true).yK();
    @Getter
    private final MoonClass_yk_yv pE = MoonClass_yk_yv.bu("slow-down-strength").a("Slow down strength", 5, 1, 15, 1).k(this.pD::value).yY();
    @Getter
    private final MoonClass_yk_yp pF = MoonClass_yk_yp.bj("always-translate").b("Always translate", false).yK();
    @Getter
    private final MoonClass_yk_yt pG = MoonClass_yk_yt.br("x-pos").a("X Position", 0.0F, -1.5F, 1.0F, 0.025F).yS();
    @Getter
    private final MoonClass_yk_yt pH = MoonClass_yk_yt.br("y-pos").a("Y Position", 0.0F, -0.5F, 1.0F, 0.025F).yS();
    @Getter
    private final MoonClass_yk_yt pI = MoonClass_yk_yt.br("scale").a("Scale", 1.0F, 0.1F, 3.0F, 0.025F).yS();

    public AnimationsModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    public enum V18Type implements MoonClass_ym {
        V1_8("1.8"),
        V1_7("1.7"),
        SLIDE("Slide"),
        XIV("XIV"),
        EXHIBITION("Exhibition"),
        OLD_EXHIBITION("Old Exhibition"),
        WINGY("Wingy");

        private final String name;

        @Override
        public String displayName() {
            return this.name;
        }

        @Generated
        V18Type(String name) {
            this.name = name;
        }
    }
}
