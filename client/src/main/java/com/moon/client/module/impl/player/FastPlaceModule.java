package com.moon.client.module.impl.player;

import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.events.subscription.Subscribe;
import net.minecraft.item.ItemBlock;

public class FastPlaceModule extends Module {
    public final MoonClass_yk_yp lT = MoonClass_yk_yp.bj("block-only").b("Block only", true).yK();

    public FastPlaceModule(String moduleName, String displayName, String description, CombatEnum_gk category) {
        super(moduleName, displayName, description, category);
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        if (eb.thePlayer != null) {
            boolean canFastPlace = !this.lT.value() || eb.thePlayer.getHeldItem() != null && eb.thePlayer.getHeldItem().getItem() instanceof ItemBlock;
            if (event.dn() == MinecraftRunTickEvent4.PreType.PRE && canFastPlace) {
                eb.rightClickDelayTimer = 0;
            }
        }
    }
}
