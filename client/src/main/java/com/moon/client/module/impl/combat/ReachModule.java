package com.moon.client.module.impl.combat;

import com.moon.client.event.impl.EntityRendererGetMouseOverEvent2;
import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.util.MoonClass_acl;
import com.moon.events.subscription.Subscribe;

public class ReachModule extends Module {
    private final MoonClass_yk_yt fG = MoonClass_yk_yt.br("min-reach").a("Min reach", 3.0F, 3.0F, 6.0F, 0.05F).yS();
    private final MoonClass_yk_yt fH = MoonClass_yk_yt.br("max-reach").a("Max reach", 3.0F, 3.0F, 6.0F, 0.05F).g((oldValue, newValue) -> {
        if (newValue < this.fG.value()) {
            this.fG.d(newValue - this.fG.yQ());
        }
    }).yS();
    public final MoonClass_yk_yp fI = MoonClass_yk_yp.bj("target-hurt-time-sync").b("Target hurt-time sync", false).yK();

    public ReachModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        this.fH.d(Math.max(this.fH.value(), this.fG.value()));
    }

    @Subscribe
    public void a(EntityRendererGetMouseOverEvent2 event) {
        if (!this.fI.value() || event.pointedEntity() == null || event.pointedEntity().hurtResistantTime < 12) {
            event.dk(MoonClass_acl.u(this.fG.value(), this.fH.value()));
        }
    }
}
