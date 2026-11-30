package com.moon.client.module.impl.player;

import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.module.MoonClass_gl;
import com.moon.client.module.MoonClass_gl_lr;
import com.moon.client.setting.MoonClass_yj;
import com.moon.client.setting.MoonClass_yk_yx;
import com.moon.client.setting.MoonClass_ym;
import lombok.Generated;

public class PhaseModule extends Module {
    private final MoonClass_yk_yx<PhaseModule.RewoundType> mr = MoonClass_yk_yx.a("mode", PhaseModule.RewoundType.class, this)
        .b("Mode", PhaseModule.RewoundType.REWOUND)
        .zd();

    public PhaseModule(String name, String displayName, String text, CombatEnum_gk category) {
        super(name, displayName, text, category);
    }

    public enum RewoundType implements MoonClass_yj<PhaseModule>, MoonClass_ym {
        REWOUND("Rewound", new MoonClass_gl_lr());

        final String displayName;
        final MoonClass_gl<PhaseModule> mode;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        @Override
        public MoonClass_gl<PhaseModule> mode() {
            return this.mode;
        }

        @Generated
        RewoundType(String name, MoonClass_gl<PhaseModule> moduleMode) {
            this.displayName = name;
            this.mode = moduleMode;
        }
    }
}
