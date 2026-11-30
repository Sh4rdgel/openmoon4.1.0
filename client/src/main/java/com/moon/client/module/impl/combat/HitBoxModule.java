package com.moon.client.module.impl.combat;

import com.moon.client.event.impl.EntityRendererGetMouseOverEvent;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.util.MathHelper;

public class HitBoxModule extends Module {
    private final MoonClass_yk_yt eQ = MoonClass_yk_yt.br("expansion").a("Expansion", 0.0F, 0.0F, 1.0F, 0.01F).yS();
    public final MoonClass_yk_yp eR = MoonClass_yk_yp.bj("spoof-vector").b("Spoof hit-vector", true).yK();

    public HitBoxModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    @Subscribe
    public void a(EntityRendererGetMouseOverEvent event) {
        event.dd(event.dd() + this.eQ.value());
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        if (event.dC() && event.dD() instanceof C02PacketUseEntity packet) {
            if (!this.eR.value() || packet.action() != C02PacketUseEntity.Action.INTERACT_AT) {
                return;
            }

            packet.getHitVec().xCoord = MathHelper.func_181160_c(packet.getHitVec().xCoord, -0.4F, 0.4F);
            packet.getHitVec().yCoord = MathHelper.func_181160_c(packet.getHitVec().yCoord, 0.01F, 1.9F);
            packet.getHitVec().zCoord = MathHelper.func_181160_c(packet.getHitVec().zCoord, -0.4F, 0.4F);
        }
    }
}
