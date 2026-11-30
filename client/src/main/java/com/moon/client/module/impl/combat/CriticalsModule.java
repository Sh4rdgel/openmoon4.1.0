package com.moon.client.module.impl.combat;
import lombok.Getter;

import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.module.MoonClass_gl;
import com.moon.client.module.MoonClass_gl_hb;
import com.moon.client.module.MoonClass_gl_hc;
import com.moon.client.module.MoonClass_gl_hd;
import com.moon.client.setting.MoonClass_yj;
import com.moon.client.setting.MoonClass_yk_yv;
import com.moon.client.setting.MoonClass_yk_yx;
import com.moon.client.setting.MoonClass_ym;
import com.moon.events.subscription.Subscribe;
import lombok.Generated;

public class CriticalsModule extends Module {
    @Getter
    private final MoonClass_yk_yx<CriticalsModule.VulcanType> eO = MoonClass_yk_yx.a("mode", CriticalsModule.VulcanType.class, this)
        .b("Mode", CriticalsModule.VulcanType.VULCAN)
        .zd();
    @Getter
    private final MoonClass_yk_yv eP = MoonClass_yk_yv.bu("delay").a("Delay", 100, 0, 500, 10).yY();

    public CriticalsModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        this.ag(this.eO.value().displayName());
    }

    public enum VulcanType implements MoonClass_yj<CriticalsModule>, MoonClass_ym {
        VULCAN("Vulcan", new MoonClass_gl_hd()),
        VERUS("Verus", new MoonClass_gl_hc()),
        NCP("NCP", new MoonClass_gl_hb());

        private final String displayName;
        private final MoonClass_gl<CriticalsModule> mode;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        @Override
        public MoonClass_gl<CriticalsModule> mode() {
            return this.mode;
        }

        @Generated
        VulcanType(String label, MoonClass_gl<CriticalsModule> handler) {
            this.displayName = label;
            this.mode = handler;
        }
    }
}
