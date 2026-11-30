package com.moon.client.module.impl.movement;

import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.module.MoonClass_gl;
import com.moon.client.module.MoonClass_gl_ko;
import com.moon.client.module.MoonClass_gl_kp;
import com.moon.client.setting.MoonClass_yj;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.setting.MoonClass_yk_yx;
import com.moon.client.setting.MoonClass_ym;
import com.moon.events.subscription.Subscribe;
import lombok.Generated;

public class StepModule extends Module {
    public final MoonClass_yk_yx<StepModule.WatchdogType> jA = MoonClass_yk_yx.a("mode", StepModule.WatchdogType.class, this)
        .b("Mode", StepModule.WatchdogType.WATCHDOG)
        .zd();
    public final MoonClass_yk_yt jB = MoonClass_yk_yt.br("ncpHeight")
        .a("Height", 1.5F, 1.0F, 3.0F, 0.5F)
        .i(() -> this.jA.value() == StepModule.WatchdogType.NCP)
        .yS();
    public final MoonClass_yk_yp jC = MoonClass_yk_yp.bj("ncpSmooth").b("Smooth", true).e(() -> this.jA.value() == StepModule.WatchdogType.NCP).yK();

    public StepModule(String moduleName, String displayName, String description, CombatEnum_gk category) {
        super(moduleName, displayName, description, category);
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        this.ag(this.jA.value().displayName());
    }

    private enum WatchdogType implements MoonClass_yj<StepModule>, MoonClass_ym {
        WATCHDOG("Watchdog", new MoonClass_gl_kp()),
        NCP("NCP", new MoonClass_gl_ko());

        private final String name;
        private final MoonClass_gl<StepModule> mode;

        @Override
        public String displayName() {
            return this.name;
        }

        @Override
        public MoonClass_gl<StepModule> mode() {
            return this.mode;
        }

        @Generated
        WatchdogType(String name, MoonClass_gl<StepModule> mode) {
            this.name = name;
            this.mode = mode;
        }
    }
}
