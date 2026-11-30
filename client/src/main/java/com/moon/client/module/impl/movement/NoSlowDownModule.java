package com.moon.client.module.impl.movement;

import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.event.impl.gtEvent2;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.module.MoonClass_gl;
import com.moon.client.module.MoonClass_gl_jy;
import com.moon.client.module.MoonClass_gl_jz;
import com.moon.client.module.MoonClass_gl_ka;
import com.moon.client.module.MoonClass_gl_kb;
import com.moon.client.module.MoonClass_gl_kc;
import com.moon.client.module.MoonClass_gl_kd;
import com.moon.client.setting.MoonClass_yj;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yx;
import com.moon.client.setting.MoonClass_yk_yz;
import com.moon.client.setting.MoonClass_ym;
import com.moon.events.subscription.Subscribe;
import lombok.Generated;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemSword;

public class NoSlowDownModule extends Module {
    public final MoonClass_yk_yz<NoSlowDownModule.SwordsType> jd = MoonClass_yk_yz.c("features", NoSlowDownModule.SwordsType.class)
        .a(
            "Features",
            NoSlowDownModule.SwordsType.SNEAKING,
            NoSlowDownModule.SwordsType.SWORDS,
            NoSlowDownModule.SwordsType.CONSUMABLE,
            NoSlowDownModule.SwordsType.SPRINTING,
            NoSlowDownModule.SwordsType.BLOCKS
        )
        .zi();
    public final MoonClass_yk_yx<NoSlowDownModule.VanillaType> je = MoonClass_yk_yx.a("bypass-mode", NoSlowDownModule.VanillaType.class, this)
        .b("Bypass Mode", NoSlowDownModule.VanillaType.VANILLA)
        .zd();
    public final MoonClass_yk_yp jf = MoonClass_yk_yp.bj("re-block").b("Re-block", false).e(() -> this.je.value() == NoSlowDownModule.VanillaType.SPOOF).yK();

    public NoSlowDownModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        if (event.dn() == MinecraftRunTickEvent4.PreType.POST) {
            this.ag(this.je.value().displayName());
        }
    }

    @Subscribe
    public void a(gtEvent2 event) {
        switch (event.getDl()) {
            case ITEM:
                if (eb.thePlayer.getHeldItem() == null) {
                    return;
                }

                Item heldItem = eb.thePlayer.getHeldItem().getItem();
                if (heldItem instanceof ItemSword) {
                    event.cP(this.jd.b(NoSlowDownModule.SwordsType.SWORDS));
                } else if (heldItem instanceof ItemBow) {
                    event.cP(this.jd.b(NoSlowDownModule.SwordsType.BOW));
                } else {
                    event.cP(this.jd.b(NoSlowDownModule.SwordsType.CONSUMABLE));
                }

                if (eb.gameSettings.keyBindSprint.isKeyDown() && eb.thePlayer.movementInput.moveForward > 0.0F) {
                    eb.thePlayer.setSprinting(true);
                }
                break;
            case SNEAKING:
                if (this.jd.b(NoSlowDownModule.SwordsType.SNEAKING)) {
                    event.cP(true);
                }
                break;
            case SPRINTING:
                if (this.jd.b(NoSlowDownModule.SwordsType.SPRINTING)) {
                    event.cP(true);
                }
                break;
            case BLOCKS:
                if (this.jd.b(NoSlowDownModule.SwordsType.BLOCKS)) {
                    event.cP(true);
                }
        }
    }

    public enum SwordsType implements MoonClass_ym {
        SWORDS("Swords"),
        CONSUMABLE("Consumable"),
        BOW("Bow"),
        SNEAKING("Sneaking"),
        SPRINTING("Sprinting"),
        BLOCKS("Blocks");

        private final String name;

        @Override
        public String displayName() {
            return this.name;
        }

        @Generated
        SwordsType(String label) {
            this.name = label;
        }
    }

    private enum VanillaType implements MoonClass_yj<NoSlowDownModule>, MoonClass_ym {
        VANILLA("Vanilla", new MoonClass_gl_kc()),
        NCP("NCP", new MoonClass_gl_jz()),
        UPDATED_NCP("Updated NCP", new MoonClass_gl_kb()),
        WATCHDOG("Watchdog", new MoonClass_gl_kd()),
        SPOOF("Spoof", new MoonClass_gl_ka()),
        INVALID("Invalid", new MoonClass_gl_jy());

        private final String name;
        private final MoonClass_gl<NoSlowDownModule> mode;

        @Override
        public String displayName() {
            return this.name;
        }

        @Override
        public MoonClass_gl<NoSlowDownModule> mode() {
            return this.mode;
        }

        @Generated
        VanillaType(String label, MoonClass_gl<NoSlowDownModule> modeHandler) {
            this.name = label;
            this.mode = modeHandler;
        }
    }
}
