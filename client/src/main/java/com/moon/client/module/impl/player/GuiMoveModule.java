package com.moon.client.module.impl.player;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.ui.MoonClass_aag;
import com.moon.events.subscription.Subscribe;
import java.util.Arrays;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.network.play.client.C16PacketClientStatus;
import org.lwjgl.input.Keyboard;

public class GuiMoveModule extends Module {
    private final MoonClass_yk_yp lU = MoonClass_yk_yp.bj("allow-in-inventories").b("Allow in inventories", false).yK();
    private final MoonClass_yk_yp lV = MoonClass_yk_yp.bj("cancel-open").b("Cancel open packet", false).e(this.lU::value).yK();
    private final MoonClass_yk_yp lW = MoonClass_yk_yp.bj("watchdog").b("Watchdog", false).yK();
    private final KeyBinding[] lX = new KeyBinding[]{
        eb.gameSettings.keyBindForward,
        eb.gameSettings.keyBindLeft,
        eb.gameSettings.keyBindForward,
        eb.gameSettings.keyBindBack,
        eb.gameSettings.keyBindRight,
        eb.gameSettings.keyBindJump
    };

    public GuiMoveModule(String moduleName, String displayName, String description, CombatEnum_gk category) {
        super(moduleName, displayName, description, category);
    }

    @Override
    public void disable() {
        Arrays.stream(this.lX).forEach(keyBinding -> KeyBinding.setKeyBindState(keyBinding.getKeyCode(), false));
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        if (event.dC()) {
            if (this.lV.value()
                && event.dD() instanceof C16PacketClientStatus packet
                && packet.getStatus() == C16PacketClientStatus.EnumState.OPEN_INVENTORY_ACHIEVEMENT) {
                event.cP(true);
            }
        }
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.BEFORE
            && !(eb.currentScreen instanceof GuiChat)
            && !MoonClass_aag.RH
            && (!(eb.currentScreen instanceof GuiContainer) || this.lU.value())
            && eb.currentScreen != null) {
            Arrays.stream(this.lX).forEach(keyBinding -> KeyBinding.setKeyBindState(keyBinding.getKeyCode(), Keyboard.isKeyDown(keyBinding.getKeyCode())));
            if (this.lW.value() && eb.currentScreen instanceof GuiContainer) {
                eb.thePlayer.motionX *= 0.55;
                eb.thePlayer.motionZ *= 0.55;
            }
        }
    }
}
