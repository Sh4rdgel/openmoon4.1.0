package com.moon.client.command.impl;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.command.AnnotationImpl_by;
import com.moon.client.command.Command;
import com.moon.client.command.CommandExecutionResult;
import com.moon.client.command.MoonClass_bw_ci;
import com.moon.client.command.MoonClass_bw_cn;
import com.moon.client.friend.MoonClass_gg;
import com.moon.client.friend.MoonClass_gh;
import com.moon.client.hud.Notification;
import com.moon.client.hud.SuccessEnum_pc;
import com.moon.client.util.MoonClass_ace;
import java.util.Map;
import java.util.Objects;

public class ActionCommand2 extends Command {
    private final MoonClass_bw_ci<ActionCommand2.AddType> cw = MoonClass_bw_ci.d(ActionCommand2.AddType.class)
        .U("action")
        .V("The action you want to execute, either add, remove a friend or list all friends.")
        .cj()
        .ck();
    private final MoonClass_bw_cn cx = MoonClass_bw_cn.ct()
        .U("name")
        .V("The name of the friend you want to add or remove. (Required when adding or removing friends)")
        .ck();
    private final MoonClass_bw_cn cy = MoonClass_bw_cn.ct().U("alias").V("The alias of the friend you want to add. (Optional)").ck();

    public ActionCommand2(String name, String description, String[] aliases) {
        super(name, description, aliases);
    }

    @Override
    public CommandExecutionResult bS() {
        MoonClass_gh friendManager = MoonClass_ah.aJ().aS();
        String playerName = this.cx.value();
        String alias = Objects.requireNonNullElse(this.cy.value(), "");
        switch ((ActionCommand2.AddType)this.cw.value()) {
            case ADD:
                boolean hasAddName = playerName != null;
                if (!hasAddName) {
                    MoonClass_ah.aJ()
                        .bc()
                        .a(Notification.builder().title("Friends").message("Make sure to provide a player name when adding a friend!").type(SuccessEnum_pc.ERROR).duration(3000L).build());
                    return CommandExecutionResult.builder().success(true).build();
                }

                friendManager.f(playerName, alias);
                MoonClass_ah.aJ()
                    .bc()
                    .a(Notification.builder().title("Friends").message("The friend " + playerName + " was added successfully!").type(SuccessEnum_pc.SUCCESS).duration(3000L).build());
                break;
            case REMOVE:
                boolean hasRemoveName = playerName != null;
                if (!hasRemoveName) {
                    MoonClass_ah.aJ()
                        .bc()
                        .a(
                            Notification.builder()
                                .title("Friends")
                                .message("Make sure to provide a player name when removing a friend!")
                                .type(SuccessEnum_pc.ERROR)
                                .duration(3000L)
                                .build()
                        );
                    return CommandExecutionResult.builder().success(true).build();
                }

                friendManager.remove(playerName);
                MoonClass_ah.aJ()
                    .bc()
                    .a(Notification.builder().title("Friends").message("The friend " + playerName + " was removed successfully!").type(SuccessEnum_pc.SUCCESS).duration(3000L).build());
                break;
            case CLEAR:
                friendManager.getDZ().clear();
                MoonClass_ah.aJ().bc().a(Notification.builder().title("Friends").message("Your friends were cleared successfully!").type(SuccessEnum_pc.SUCCESS).duration(3000L).build());
                break;
            case LIST:
                StringBuilder listBuilder = new StringBuilder();
                Map friends = friendManager.getDZ();
                listBuilder.append("<aqua>Friends <gray>(").append(friends.size()).append("):");

                for (MoonClass_gg friend : (Iterable<MoonClass_gg>)(Object)friends.values()) {
                    listBuilder.append("\n <gray>- <aqua>").append(friend.name());
                    if (!friend.alias().isEmpty()) {
                        listBuilder.append(" <gray>(").append(friend.alias()).append(")");
                    }
                }

                MoonClass_ace.ci(listBuilder.toString());
        }

        return CommandExecutionResult.builder().success(true).build();
    }

    @AnnotationImpl_by(cl = {"add", "remove", "clear", "list"})
    public enum AddType {
        ADD,
        REMOVE,
        CLEAR,
        LIST;
    }
}
