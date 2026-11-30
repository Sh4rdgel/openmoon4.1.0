package com.moon.client.module.impl.movement;
import lombok.Getter;

import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.network.play.client.C0BPacketEntityAction;

public class SprintModule extends Module {
    @Getter
    private final MoonClass_yk_yp jy = MoonClass_yk_yp.bj("omni").b("Multi-directional (Omni)", false).yK();
    @Getter
    private final MoonClass_yk_yp jz = MoonClass_yk_yp.bj("no-packets").b("No Packets", false).yK();

    public SprintModule(String moduleName, String displayName, String description, CombatEnum_gk category) {
        super(moduleName, displayName, description, category);
    }

    @Override
    public void disable() {
        KeyBinding.setKeyBindState(eb.gameSettings.keyBindSprint.getKeyCode(), false);
    }

    @Subscribe(priority = Priority.LOWEST)
    public void b(MinecraftRunTickEvent4 event) {
        if (eb.theWorld != null && eb.thePlayer != null) {
            if (event.dn() == MinecraftRunTickEvent4.PreType.PRE) {
                KeyBinding.setKeyBindState(eb.gameSettings.keyBindSprint.getKeyCode(), true);
            }
        }
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        if (event.dD() instanceof C0BPacketEntityAction packet
            && this.jz.value()
            && (packet.getAction() == C0BPacketEntityAction.Action.START_SPRINTING || packet.getAction() == C0BPacketEntityAction.Action.STOP_SPRINTING)) {
            event.cP(true);
        }
    }
}
