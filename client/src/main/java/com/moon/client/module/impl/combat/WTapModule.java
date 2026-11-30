package com.moon.client.module.impl.combat;
import lombok.Getter;

import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.module.MoonClass_gl;
import com.moon.client.module.MoonClass_gl_if;
import com.moon.client.module.MoonClass_gl_ig;
import com.moon.client.setting.MoonClass_yj;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_ys;
import com.moon.client.setting.MoonClass_yk_yv;
import com.moon.client.setting.MoonClass_yk_yx;
import com.moon.client.setting.MoonClass_ym;
import lombok.Generated;

public class WTapModule extends Module {
    @Getter
    private final MoonClass_yk_yx<WTapModule.BlatantType> fX = MoonClass_yk_yx.a("mode", WTapModule.BlatantType.class, this)
        .b("Mode", WTapModule.BlatantType.BLATANT)
        .zd();
    @Getter
    private final MoonClass_yk_yp fY = MoonClass_yk_yp.bj("double-packet")
        .b("Double Packet", false)
        .e(() -> this.fX.value() == WTapModule.BlatantType.BLATANT)
        .yK();
    @Getter
    private final MoonClass_yk_ys<WTapModule.HurtTimeType> fZ = MoonClass_yk_ys.b("tap-timing", WTapModule.HurtTimeType.class)
        .a("Tap timing", WTapModule.HurtTimeType.HURT_TIME)
        .h(() -> this.fX.value() == WTapModule.BlatantType.LEGIT)
        .yO();
    @Getter
    private final MoonClass_yk_yv ga = MoonClass_yk_yv.bu("tick-delay").a("Tick delay", 9, 0, 10, 1).k(() -> this.fX.value() == WTapModule.BlatantType.LEGIT).yY();
    @Getter
    private final MoonClass_yk_yp gb = MoonClass_yk_yp.bj("randomize-delay")
        .b("Randomize tick delay", false)
        .e(() -> this.fX.value() == WTapModule.BlatantType.LEGIT)
        .yK();
    @Getter
    private final MoonClass_yk_yv gc = MoonClass_yk_yv.bu("randomize-amount")
        .a("Randomize amount", 1, 0, 5, 1)
        .k(() -> this.fX.value() == WTapModule.BlatantType.LEGIT && this.gb.value())
        .yY();

    public WTapModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    public enum BlatantType implements MoonClass_yj<WTapModule>, MoonClass_ym {
        BLATANT("Blatant", new MoonClass_gl_if()),
        LEGIT("Legit", new MoonClass_gl_ig());

        private final String displayName;
        private final MoonClass_gl<WTapModule> mode;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        @Override
        public MoonClass_gl<WTapModule> mode() {
            return this.mode;
        }

        @Generated
        BlatantType(String displayName, MoonClass_gl<WTapModule> mode) {
            this.displayName = displayName;
            this.mode = mode;
        }
    }

    public enum HurtTimeType implements MoonClass_ym {
        HURT_TIME("Hurt-time"),
        PAST_ATTACK("Past attack");

        private final String displayName;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        HurtTimeType(String displayName) {
            this.displayName = displayName;
        }
    }
}
