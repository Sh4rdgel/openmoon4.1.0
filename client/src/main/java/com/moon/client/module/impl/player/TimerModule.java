package com.moon.client.module.impl.player;
import lombok.Getter;

import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.module.MoonClass_gl;
import com.moon.client.module.MoonClass_gl_ml;
import com.moon.client.module.MoonClass_gl_mm;
import com.moon.client.setting.MoonClass_yj;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.setting.MoonClass_yk_yx;
import com.moon.client.setting.MoonClass_ym;
import lombok.Generated;

public class TimerModule extends Module {
    @Getter
    private final MoonClass_yk_yx<TimerModule.NormalType> os = MoonClass_yk_yx.a("mode", TimerModule.NormalType.class, this)
        .b("Mode", TimerModule.NormalType.NORMAL)
        .zd();
    @Getter
    private final MoonClass_yk_yt ot = MoonClass_yk_yt.br("speed").a("Speed", 1.0F, 0.1F, 10.0F, 0.05F).yS();
    @Getter
    private final MoonClass_yk_yt ou = MoonClass_yk_yt.br("charge-speed")
        .a("Charge speed", 0.3F, 0.1F, 0.9F, 0.05F)
        .i(() -> this.os.value() == TimerModule.NormalType.BALANCE)
        .yS();
    @Getter
    private final MoonClass_yk_yp ov = MoonClass_yk_yp.bj("tick-delay").b("Tick delay", false).yK();
    @Getter
    private final MoonClass_yk_yt ow = MoonClass_yk_yt.br("ticks").a("Ticks", 1.0F, 1.0F, 40.0F, 1.0F).i(this.ov::value).yS();
    @Getter
    private final MoonClass_yk_yp ox = MoonClass_yk_yp.bj("balance-overlay").b("Overlay", false).e(() -> this.os.value() == TimerModule.NormalType.BALANCE).yK();
    @Getter
    private final MoonClass_yk_yp oy = MoonClass_yk_yp.bj("colorful-background")
        .b("Colorful background", true)
        .e(() -> this.os.value() == TimerModule.NormalType.BALANCE && this.ox.value())
        .yK();

    public TimerModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    public enum NormalType implements MoonClass_yj<TimerModule>, MoonClass_ym {
        NORMAL("Normal", new MoonClass_gl_mm()),
        BALANCE("Balance", new MoonClass_gl_ml());

        private final String displayName;
        private final MoonClass_gl<TimerModule> mode;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        @Override
        public MoonClass_gl<TimerModule> mode() {
            return this.mode;
        }

        @Generated
        NormalType(String displayName, MoonClass_gl<TimerModule> mode) {
            this.displayName = displayName;
            this.mode = mode;
        }
    }
}
