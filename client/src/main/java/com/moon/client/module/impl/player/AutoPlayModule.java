package com.moon.client.module.impl.player;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.hud.Notification;
import com.moon.client.hud.SuccessEnum_pc;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.setting.MoonClass_yk_yv;
import com.moon.client.util.MoonClass_acr;
import com.moon.client.util.MoonClass_acy;
import com.moon.events.subscription.Subscribe;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.ClickEvent.Action;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.util.IChatComponent;

public class AutoPlayModule extends Module {
    private final MoonClass_yk_yv lc = MoonClass_yk_yv.bu("delay").a("Delay", 2000, 0, 5000, 100).yY();
    private final Queue<String> kZ = new ConcurrentLinkedQueue<>();
    private final MoonClass_acy le = new MoonClass_acy();

    public AutoPlayModule(String name, String alias, String description, CombatEnum_gk category) {
        super(name, alias, description, category);
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        Packet packet = event.dD();
        if (!this.kZ.isEmpty() && this.le.u(this.lc.value().intValue())) {
            String command = this.kZ.poll();
            if (command != null) {
                MoonClass_acr.ci(command);
            }

            this.le.si();
        }

        if (!event.dC() && packet instanceof S02PacketChat) {
            IChatComponent chatComponent = ((S02PacketChat) packet).getChatComponent();
            if (chatComponent != null && chatComponent.getUnformattedText().toLowerCase().contains("click") && chatComponent.getUnformattedText().toLowerCase().contains("play")) {
                for (IChatComponent sibling : chatComponent) {
                    if (sibling.getChatStyle() != null) {
                        ClickEvent clickEvent = sibling.getChatStyle().getChatClickEvent();
                        if (clickEvent != null && clickEvent.getAction() == Action.RUN_COMMAND && clickEvent.getValue() != null) {
                            String command = clickEvent.getValue().trim();
                            if (command.toLowerCase().startsWith("/play ")) {
                                if (!this.kZ.contains(command)) {
                                    MoonClass_ah.aJ()
                                        .bc()
                                        .a(
                                            Notification.builder()
                                                .title("Auto Play")
                                                .message("Sending you to a new game.")
                                                .type(SuccessEnum_pc.INFO)
                                                .duration(5000L)
                                                .build()
                                        );
                                    this.le.si();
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
