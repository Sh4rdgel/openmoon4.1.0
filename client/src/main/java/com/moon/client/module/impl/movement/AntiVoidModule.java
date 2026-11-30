package com.moon.client.module.impl.movement;
import lombok.Getter;

import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.module.MoonClass_gl;
import com.moon.client.module.MoonClass_gl_jm_jn;
import com.moon.client.module.MoonClass_jj;
import com.moon.client.module.MoonClass_jk;
import com.moon.client.module.MoonClass_jl;
import com.moon.client.setting.MoonClass_yj;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.setting.MoonClass_yk_yx;
import com.moon.client.setting.MoonClass_ym;
import com.moon.events.subscription.Subscribe;
import lombok.Generated;

public class AntiVoidModule extends Module {
    @Getter
    private MoonClass_yk_yx<AntiVoidModule.PositionType> eO = MoonClass_yk_yx.a("mode", AntiVoidModule.PositionType.class, this)
        .b("Mode", AntiVoidModule.PositionType.POSITION)
        .zd();
    @Getter
    private MoonClass_yk_yt iJ = MoonClass_yk_yt.br("fall-distance").a("Fall distance", 5.0F, 3.0F, 20.0F, 0.5F).yS();

    public AntiVoidModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        this.ag(this.eO.value().displayName());
    }

    public enum PositionType implements MoonClass_yj<AntiVoidModule>, MoonClass_ym {
        POSITION("Position", new MoonClass_jl()),
        PACKET("Packet", new MoonClass_jk()),
        WATCHDOG("Watchdog", new MoonClass_gl_jm_jn()),
        BOOST("Boost", new MoonClass_jj());

        private final String displayName;
        private final MoonClass_gl<AntiVoidModule> mode;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        @Override
        public MoonClass_gl<AntiVoidModule> mode() {
            return this.mode;
        }

        @Generated
        PositionType(String label, MoonClass_gl<AntiVoidModule> modeHandler) {
            this.displayName = label;
            this.mode = modeHandler;
        }
    }
}
