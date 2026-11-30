package com.moon.client.module.impl.player;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.hud.Notification;
import com.moon.client.hud.SuccessEnum_pc;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.util.MoonClass_acr;
import com.moon.events.subscription.Subscribe;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.event.ClickEvent;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.util.IChatComponent;

public class AutoPlayModule extends Module {
    private final Queue<String> kZ = new ConcurrentLinkedQueue<>();

    public AutoPlayModule(String moduleName, String displayName, String description, CombatEnum_gk category) {
        super(moduleName, displayName, description, category);
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        Packet packet = event.dD();
        if (!this.kZ.isEmpty()) {
            String queuedCommand = this.kZ.poll();
            if (queuedCommand != null) {
                MoonClass_acr.ci(queuedCommand);
            }
        }

        if (!event.dC() && packet instanceof S02PacketChat) {
            IChatComponent chatComponent = ((S02PacketChat)packet).getChatComponent();
            if (chatComponent != null && chatComponent.getUnformattedText().toLowerCase().contains("click") && chatComponent.getUnformattedText().toLowerCase().contains("play")) {
                for (IChatComponent siblingComponent : chatComponent) {
                    if (siblingComponent.getChatStyle() != null) {
                        ClickEvent clickEvent = siblingComponent.getChatStyle().getChatClickEvent();
                        if (clickEvent != null && clickEvent.getAction() == ClickEvent.Action.RUN_COMMAND && clickEvent.getValue() != null) {
                            String command = clickEvent.getValue().trim();
                            if (command.toLowerCase().startsWith("/play ")) {
                                if (!this.kZ.contains(command)) {
                                    MoonClass_ah.aJ()
                                        .bc()
                                        .a(Notification.builder().title("Auto Play").message("Sending you to a new game.").type(SuccessEnum_pc.INFO).duration(5000L).build());
                                    this.kZ.add(command);
                                }
                                break;
                            }
                        }
                    }
                }
            }
        }
    }
}
