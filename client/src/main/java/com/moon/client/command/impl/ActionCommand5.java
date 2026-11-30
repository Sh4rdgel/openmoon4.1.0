package com.moon.client.command.impl;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.command.AnnotationImpl_by;
import com.moon.client.command.Command;
import com.moon.client.command.CommandExecutionResult;
import com.moon.client.command.MoonClass_bw_ci;
import com.moon.client.command.MoonClass_bw_cn;
import com.moon.client.hud.Notification;
import com.moon.client.hud.SuccessEnum_pc;
import com.moon.client.target.MoonClass_zk;
import com.moon.client.target.MoonClass_zl;
import com.moon.client.util.MoonClass_ace;
import java.util.Map;

public class ActionCommand5 extends Command {
    private final MoonClass_bw_ci<ActionCommand5.AddType> cF = MoonClass_bw_ci.d(ActionCommand5.AddType.class)
        .U("action")
        .V("The action you want to execute, either add, remove a target or list all targets.")
        .cj()
        .ck();
    private final MoonClass_bw_cn cG = MoonClass_bw_cn.ct()
        .U("name")
        .V("The name of the target you want to add or remove. (Required when adding or removing targets)")
        .ck();

    public ActionCommand5(String name, String description, String[] aliases) {
        super(name, description, aliases);
    }

    @Override
    public CommandExecutionResult bS() {
        MoonClass_zl targetManager = MoonClass_ah.aJ().aT();
        String targetName = this.cG.value();
        switch ((ActionCommand5.AddType)this.cF.value()) {
            case ADD:
                boolean hasAddName = targetName != null;
                if (!hasAddName) {
                    MoonClass_ah.aJ()
                        .bc()
                        .a(Notification.builder().title("Toggle").message("Make sure to provide a player name when adding a target!").type(SuccessEnum_pc.ERROR).duration(3000L).build());
                    return CommandExecutionResult.builder().success(true).build();
                }

                targetManager.bM(targetName);
                MoonClass_ah.aJ()
                    .bc()
                    .a(Notification.builder().title("Targets").message("The target " + targetName + " was added successfully!").type(SuccessEnum_pc.SUCCESS).duration(3000L).build());
                break;
            case REMOVE:
                boolean hasRemoveName = targetName != null;
                if (!hasRemoveName) {
                    MoonClass_ah.aJ()
                        .bc()
                        .a(
                            Notification.builder()
                                .title("Toggle")
                                .message("Make sure to provide a player name when removing a target!")
                                .type(SuccessEnum_pc.ERROR)
                                .duration(3000L)
                                .build()
                        );
                    return CommandExecutionResult.builder().success(true).build();
                }

                targetManager.remove(targetName);
                MoonClass_ace.ci("<aqua>The target " + targetName + " was removed successfully!");
                MoonClass_ah.aJ()
                    .bc()
                    .a(Notification.builder().title("Targets").message("The target " + targetName + " was removed successfully!").type(SuccessEnum_pc.SUCCESS).duration(3000L).build());
                break;
            case CLEAR:
                targetManager.getPG().clear();
                MoonClass_ah.aJ().bc().a(Notification.builder().title("Targets").message("Your targets were cleared successfully!").type(SuccessEnum_pc.SUCCESS).duration(3000L).build());
                break;
            case LIST:
                StringBuilder messageBuilder = new StringBuilder();
                Map targets = targetManager.getPG();
                messageBuilder.append("<aqua>Targets <gray>(").append(targets.size()).append("):");

                for (MoonClass_zk target : (Iterable<MoonClass_zk>)(Object)targets.values()) {
                    messageBuilder.append("\n <gray>- <aqua>").append(target.name());
                }

                MoonClass_ace.ci(messageBuilder.toString());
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
