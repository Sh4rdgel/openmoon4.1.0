package com.moon.client.module.impl.combat;

import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.module.MoonClass_gl;
import com.moon.client.module.MoonClass_gl_ia;
import com.moon.client.module.MoonClass_gl_ib;
import com.moon.client.module.MoonClass_gl_ic;
import com.moon.client.module.MoonClass_gl_id;
import com.moon.client.module.MoonClass_gl_ie;
import com.moon.client.setting.MoonClass_yj;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yv;
import com.moon.client.setting.MoonClass_yk_yx;
import com.moon.client.setting.MoonClass_ym;
import lombok.Generated;

public class VelocityModule extends Module {
    private final MoonClass_yk_yx<VelocityModule.NormalType> fM = MoonClass_yk_yx.a("mode", VelocityModule.NormalType.class, this)
        .b("Mode", VelocityModule.NormalType.NORMAL)
        .zd();
    public final MoonClass_yk_yv fN = MoonClass_yk_yv.bu("horizontal-mod")
        .a("Horizontal modifier", 50, 0, 100, 1)
        .k(() -> this.fM.value() == VelocityModule.NormalType.NORMAL)
        .yY();
    public final MoonClass_yk_yv fO = MoonClass_yk_yv.bu("vertical-mod")
        .a("Vertical modifier", 50, 0, 100, 1)
        .k(() -> this.fM.value() == VelocityModule.NormalType.NORMAL)
        .yY();
    public final MoonClass_yk_yv fP = MoonClass_yk_yv.bu("vertical-delay")
        .a("Delay", 0, 0, 10, 1)
        .k(() -> this.fM.value() == VelocityModule.NormalType.NORMAL)
        .yY();
    public final MoonClass_yk_yv fQ = MoonClass_yk_yv.bu("modifier-duration")
        .a("Modifier duration", 0, 1, 10, 1)
        .k(() -> this.fM.value() == VelocityModule.NormalType.NORMAL)
        .yY();
    public final MoonClass_yk_yp fR = MoonClass_yk_yp.bj("reverse-horizontal")
        .b("Reverse horizontal", false)
        .e(() -> this.fM.value() == VelocityModule.NormalType.NORMAL)
        .yK();
    public final MoonClass_yk_yp fS = MoonClass_yk_yp.bj("reverse-vertical")
        .b("Reverse vertical", false)
        .e(() -> this.fM.value() == VelocityModule.NormalType.NORMAL)
        .yK();
    public final MoonClass_yk_yp fT = MoonClass_yk_yp.bj("allow-cancel")
        .b("Allow cancel", false)
        .e(() -> this.fM.value() == VelocityModule.NormalType.NORMAL)
        .yK();
    public final MoonClass_yk_yp fU = MoonClass_yk_yp.bj("delayed-stack-velocities")
        .b("Stack velocities", true)
        .e(() -> this.fM.value() == VelocityModule.NormalType.DELAYED)
        .yK();
    public final MoonClass_yk_yv fV = MoonClass_yk_yv.bu("delayed-timeout-ticks")
        .a("Time-out", 12, 1, 60, 1)
        .k(() -> this.fM.value() == VelocityModule.NormalType.DELAYED)
        .yY();
    public final MoonClass_yk_yp fW = MoonClass_yk_yp.bj("modify-explosions").b("Modify explosions", true).yK();

    public VelocityModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    public enum NormalType implements MoonClass_yj<VelocityModule>, MoonClass_ym {
        NORMAL("Normal", new MoonClass_gl_id()),
        DELAYED("Delayed", new MoonClass_gl_ia()),
        JUMP("Jump", new MoonClass_gl_ic()),
        GRIM("Grim (2.0)", new MoonClass_gl_ib()),
        WATCHDOG("Watchdog", new MoonClass_gl_ie());

        final String name;
        final MoonClass_gl<VelocityModule> mode;

        @Override
        public MoonClass_gl<VelocityModule> mode() {
            return this.mode;
        }

        @Override
        public String displayName() {
            return this.name;
        }

        @Generated
        NormalType(String name, MoonClass_gl<VelocityModule> mode) {
            this.name = name;
            this.mode = mode;
        }
    }
}
