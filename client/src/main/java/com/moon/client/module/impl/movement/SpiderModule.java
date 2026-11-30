package com.moon.client.module.impl.movement;

import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.module.MoonClass_gl;
import com.moon.client.module.MoonClass_gl_kn;
import com.moon.client.setting.MoonClass_yj;
import com.moon.client.setting.MoonClass_yk_yx;
import com.moon.client.setting.MoonClass_ym;
import com.moon.events.subscription.Subscribe;
import lombok.Generated;

public class SpiderModule extends Module {
    private final MoonClass_yk_yx<SpiderModule.VulcanType> jx = MoonClass_yk_yx.a("mode", SpiderModule.VulcanType.class, this)
        .b("Mode", SpiderModule.VulcanType.VULCAN)
        .zd();

    public SpiderModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        this.ag(this.jx.value().displayName());
    }

    public enum VulcanType implements MoonClass_yj<SpiderModule>, MoonClass_ym {
        VULCAN("Vulcan", new MoonClass_gl_kn());

        private final String displayName;
        private final MoonClass_gl<SpiderModule> mode;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        @Override
        public MoonClass_gl<SpiderModule> mode() {
            return this.mode;
        }

        @Generated
        VulcanType(String label, MoonClass_gl<SpiderModule> modeHandler) {
            this.displayName = label;
            this.mode = modeHandler;
        }
    }
}
