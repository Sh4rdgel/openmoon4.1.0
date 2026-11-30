package com.moon.client.module.impl.player;

import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.module.MoonClass_gl;
import com.moon.client.module.MoonClass_gl_ll;
import com.moon.client.module.MoonClass_gl_lm;
import com.moon.client.module.MoonClass_gl_ln;
import com.moon.client.module.MoonClass_gl_lo;
import com.moon.client.module.MoonClass_gl_lp;
import com.moon.client.module.MoonClass_gl_lq;
import com.moon.client.module.PacketNoFallMode;
import com.moon.client.setting.MoonClass_yj;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yx;
import com.moon.client.setting.MoonClass_ym;
import com.moon.events.subscription.Subscribe;
import lombok.Generated;

public class NoFallModule extends Module {
    private final MoonClass_yk_yx<NoFallModule.VanillaType> mq = MoonClass_yk_yx.a("mode", NoFallModule.VanillaType.class, this)
        .b("Mode", NoFallModule.VanillaType.VANILLA)
        .zd();
    public final MoonClass_yk_yp my = MoonClass_yk_yp.bj("nofall-packet-setground")
        .b("Set Ground", true)
        .bk("Sets the packet's ground state to true")
        .e(() -> this.mq.value() == NoFallModule.VanillaType.PACKET)
        .yK();

    public NoFallModule(String name, String displayName, String text, CombatEnum_gk category) {
        super(name, displayName, text, category);
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        this.ag(this.mq.value().displayName());
    }

    public enum VanillaType implements MoonClass_yj<NoFallModule>, MoonClass_ym {
        VANILLA("Vanilla", new MoonClass_gl_lo()),
        PACKET("Packet", new PacketNoFallMode()),
        FLAG("Flag", new MoonClass_gl_ln()),
        VERUS("Verus", new MoonClass_gl_lp()),
        BLINK("Blink", new MoonClass_gl_ll()),
        COLLISION("Collision", new MoonClass_gl_lm()),
        WATCHDOG("Watchdog", new MoonClass_gl_lq());

        final String name;
        final MoonClass_gl<NoFallModule> mode;

        @Override
        public MoonClass_gl<NoFallModule> mode() {
            return this.mode;
        }

        @Override
        public String displayName() {
            return this.name;
        }

        @Generated
        VanillaType(String displayName, MoonClass_gl<NoFallModule> moduleMode) {
            this.name = displayName;
            this.mode = moduleMode;
        }
    }
}
