package com.moon.client.module.impl.player;

import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.module.MoonClass_gl;
import com.moon.client.module.TestFastUseMode;
import com.moon.client.module.TimerFastUseMode;
import com.moon.client.module.VanillaFastUseMode;
import com.moon.client.setting.MoonClass_yj;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.setting.MoonClass_yk_yx;
import com.moon.client.setting.MoonClass_ym;
import com.moon.events.subscription.Subscribe;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;

public class FastUseModule extends Module {
    private final MoonClass_yk_yx<FastUseModule.Mode> lZ = MoonClass_yk_yx.a("mode", FastUseModule.Mode.class, this)
        .b("Mode", FastUseModule.Mode.VANILLA)
        .zd();
    public final MoonClass_yk_yt ma = MoonClass_yk_yt.br("fastuse-timer-amount")
        .a("Timer amount", 1.3F, 1.1F, 5.0F, 0.1F)
        .i(() -> this.lZ.value() == FastUseModule.Mode.TIMER)
        .yS();

    public FastUseModule(String name, String alias, String description, CombatEnum_gk category) {
        super(name, alias, description, category);
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        this.ag(this.lZ.value().displayName());
    }

    public boolean hO() {
        ItemStack heldItem = eb.thePlayer.getCurrentEquippedItem();
        return heldItem == null ? false : eb.thePlayer.isUsingItem() && !(heldItem.getItem() instanceof ItemSword) && !(heldItem.getItem() instanceof ItemBow);
    }

    @AllArgsConstructor(access = AccessLevel.PACKAGE)
    public enum Mode implements MoonClass_yj<FastUseModule>, MoonClass_ym {
        VANILLA("Vanilla", new VanillaFastUseMode()),
        TIMER("Timer", new TimerFastUseMode()),
        TEST("Test", new TestFastUseMode());

        final String name;
        final MoonClass_gl<FastUseModule> mode;

        @Override
        public MoonClass_gl<FastUseModule> mode() {
            return this.mode;
        }

        @Override
        public String displayName() {
            return this.name;
        }
    }
}
