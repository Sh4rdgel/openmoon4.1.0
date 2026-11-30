package com.moon.client.module.impl.movement;
import lombok.Getter;

import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.module.MoonClass_gl;
import com.moon.client.module.MoonClass_gl_ke;
import com.moon.client.module.MoonClass_gl_kf;
import com.moon.client.module.MoonClass_gl_kg;
import com.moon.client.module.MoonClass_gl_kh;
import com.moon.client.module.MoonClass_gl_ki;
import com.moon.client.module.MoonClass_gl_kj;
import com.moon.client.module.MoonClass_gl_kk;
import com.moon.client.module.MoonClass_gl_kl;
import com.moon.client.module.MoonClass_gl_km;
import com.moon.client.module.NcpHClipSpeedMode;
import com.moon.client.setting.MoonClass_yj;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_ys;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.setting.MoonClass_yk_yx;
import com.moon.client.setting.MoonClass_ym;
import com.moon.events.subscription.Subscribe;
import lombok.Generated;

public class SpeedModule extends Module {
    @Getter
    private final MoonClass_yk_yx<SpeedModule.VanillaType> jj = MoonClass_yk_yx.a("mode", SpeedModule.VanillaType.class, this)
        .b("Mode", SpeedModule.VanillaType.VANILLA)
        .zd();
    @Getter
    private final MoonClass_yk_yp jk = MoonClass_yk_yp.bj("lower-jump-motion")
        .b("Lower Jump Motion", false)
        .e(() -> this.jj.value() == SpeedModule.VanillaType.NCP || this.jj.value() == SpeedModule.VanillaType.NCPHCLIP)
        .yK();
    @Getter
    public final MoonClass_yk_yp jl = MoonClass_yk_yp.bj("wd-damage-boost")
        .b("Damage Boost", false)
        .e(() -> this.jj.value() == SpeedModule.VanillaType.WATCHDOG)
        .yK();
    @Getter
    public final MoonClass_yk_yt jm = MoonClass_yk_yt.br("wd-damage-boost-amount")
        .a("Damage Boost Amount", 2.5F, 1.0F, 3.0F, 0.25F)
        .i(() -> this.jj.value() == SpeedModule.VanillaType.WATCHDOG && this.jl.value())
        .yS();
    @Getter
    private final MoonClass_yk_ys<SpeedModule.GroundType> jn = MoonClass_yk_ys.b("verus-mode", SpeedModule.GroundType.class)
        .a("Verus Mode", SpeedModule.GroundType.HOP)
        .h(() -> this.jj.value() == SpeedModule.VanillaType.VERUS)
        .yO();
    @Getter
    private final MoonClass_yk_yp jo = MoonClass_yk_yp.bj("strafe-fast").b("Fast", true).e(() -> this.jj.value() == SpeedModule.VanillaType.STRAFE).yK();
    @Getter
    private final MoonClass_yk_yp jp = MoonClass_yk_yp.bj("hurt-time-boost")
        .b("Hurt Time Boost", false)
        .e(() -> this.jj.value() == SpeedModule.VanillaType.STRAFE && !this.jo.value())
        .yK();
    @Getter
    private final MoonClass_yk_yt jq = MoonClass_yk_yt.br("hurt-time-boost-amount")
        .a("Hurt Time Boost Amount", 1.0F, 1.0F, 10.0F, 0.25F)
        .i(() -> this.jj.value() == SpeedModule.VanillaType.STRAFE && this.jp.value() && !this.jo.value())
        .yS();
    @Getter
    public final MoonClass_yk_yp jr = MoonClass_yk_yp.bj("universo-damage-boost")
        .b("Damage Boost", false)
        .e(() -> this.jj.value() == SpeedModule.VanillaType.UNIVERSO)
        .yK();
    @Getter
    public final MoonClass_yk_yt js = MoonClass_yk_yt.br("universo-damage-boost-amount")
        .a("Damage Boost Amount", 2.5F, 1.0F, 3.0F, 0.25F)
        .i(() -> this.jj.value() == SpeedModule.VanillaType.UNIVERSO && this.jr.value())
        .yS();
    @Getter
    public final MoonClass_yk_yp jt = MoonClass_yk_yp.bj("vanilla-jump").b("Jump", true).e(() -> this.jj.value() == SpeedModule.VanillaType.VANILLA).yK();
    @Getter
    public final MoonClass_yk_yt ju = MoonClass_yk_yt.br("vanilla-speed")
        .a("Speed", 0.5F, 0.1F, 10.0F, 0.1F)
        .i(() -> this.jj.value() == SpeedModule.VanillaType.VANILLA)
        .yS();
    @Getter
    public final MoonClass_yk_yp jv = MoonClass_yk_yp.bj("old-ncp-damage-boost")
        .b("Damage Boost", false)
        .e(() -> this.jj.value() == SpeedModule.VanillaType.OLD_NCP)
        .yK();
    @Getter
    public final MoonClass_yk_yt jw = MoonClass_yk_yt.br("old-ncp-damage-boost-strength")
        .a("Damage Boost Strength", 0.6F, 0.1F, 2.0F, 0.1F)
        .i(() -> this.jj.value() == SpeedModule.VanillaType.OLD_NCP && this.jv.value())
        .yS();

    public SpeedModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        this.ag(this.jj.value().displayName());
    }

    public enum GroundType implements MoonClass_ym {
        GROUND("Ground"),
        HOP("Hop");

        private final String displayName;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        GroundType(String label) {
            this.displayName = label;
        }
    }

    public enum VanillaType implements MoonClass_yj<SpeedModule>, MoonClass_ym {
        VANILLA("Vanilla", new MoonClass_gl_kj()),
        NCP("NCP", new MoonClass_gl_kf()),
        NCPHCLIP("NCP hClip", new NcpHClipSpeedMode()),
        WATCHDOG("Watchdog", new MoonClass_gl_km()),
        LEGIT("Legit", new MoonClass_gl_ke()),
        VULCAN("Vulcan", new MoonClass_gl_kl()),
        VERUS("Verus", new MoonClass_gl_kk()),
        STRAFE("Strafe", new MoonClass_gl_kh()),
        UNIVERSO("Universo", new MoonClass_gl_ki()),
        OLD_NCP("Old NCP", new MoonClass_gl_kg());

        final String name;
        final MoonClass_gl<SpeedModule> mode;

        @Override
        public MoonClass_gl<SpeedModule> mode() {
            return this.mode;
        }

        @Override
        public String displayName() {
            return this.name;
        }

        @Generated
        VanillaType(String label, MoonClass_gl<SpeedModule> modeHandler) {
            this.name = label;
            this.mode = modeHandler;
        }
    }
}
