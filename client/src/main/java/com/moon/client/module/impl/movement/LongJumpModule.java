package com.moon.client.module.impl.movement;
import lombok.Getter;

import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.module.MoonClass_gl;
import com.moon.client.module.MoonClass_gl_jw;
import com.moon.client.module.MoonClass_gl_jx;
import com.moon.client.setting.MoonClass_yj;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.setting.MoonClass_yk_yx;
import com.moon.client.setting.MoonClass_ym;
import com.moon.events.subscription.Subscribe;
import lombok.Generated;

public class LongJumpModule extends Module {
    @Getter
    private final MoonClass_yk_yx<LongJumpModule.VanillaType> ja = MoonClass_yk_yx.a("mode", LongJumpModule.VanillaType.class, this)
        .b("Mode", LongJumpModule.VanillaType.VULCAN)
        .zd();
    @Getter
    private final MoonClass_yk_yt jb = MoonClass_yk_yt.br("vanilla-height")
        .a("Height", 0.42F, 0.1F, 5.0F, 0.01F)
        .i(() -> this.ja.value() == LongJumpModule.VanillaType.VANILLA)
        .yS();
    @Getter
    private final MoonClass_yk_yt jc = MoonClass_yk_yt.br("vanilla-speed")
        .a("Speed", 1.0F, 0.1F, 10.0F, 0.1F)
        .i(() -> this.ja.value() == LongJumpModule.VanillaType.VANILLA)
        .yS();

    public LongJumpModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        this.ag(this.ja.value().displayName());
    }

    public enum VanillaType implements MoonClass_yj<LongJumpModule>, MoonClass_ym {
        VANILLA("Vanilla", new MoonClass_gl_jw()),
        VULCAN("Vulcan", new MoonClass_gl_jx());

        private final String displayName;
        private final MoonClass_gl<LongJumpModule> mode;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        @Override
        public MoonClass_gl<LongJumpModule> mode() {
            return this.mode;
        }

        @Generated
        VanillaType(String label, MoonClass_gl<LongJumpModule> modeHandler) {
            this.displayName = label;
            this.mode = modeHandler;
        }
    }
}
