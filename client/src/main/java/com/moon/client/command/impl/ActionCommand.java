package com.moon.client.command.impl;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.command.AnnotationImpl_by;
import com.moon.client.command.Command;
import com.moon.client.command.CommandExecutionResult;
import com.moon.client.command.MoonClass_bw_ch;
import com.moon.client.command.MoonClass_bw_ci;
import com.moon.client.command.MoonClass_db;
import com.moon.client.command.MoonClass_dc;
import com.moon.client.hud.Notification;
import com.moon.client.hud.SuccessEnum_pc;
import com.moon.client.util.MoonClass_ace;
import com.moon.client.util.MoonClass_ach;
import java.io.IOException;
import java.util.Map;

public class ActionCommand extends Command {
    private final MoonClass_bw_ci<ActionCommand.LoadType> cu = MoonClass_bw_ci.d(ActionCommand.LoadType.class)
        .U("action")
        .V("The action you want to execute, either save config, load config or list all configs.")
        .cj()
        .ck();
    private final MoonClass_bw_ch cv = MoonClass_bw_ch.cn()
        .U("name")
        .V("The config name to load or save. This is required when loading or saving a config even tho it is marked as optional.")
        .ck();

    public ActionCommand(String name, String description, String[] aliases) {
        super(name, description, aliases);
    }

    @Override
    public CommandExecutionResult bS() {
        MoonClass_dc configManager = MoonClass_ah.aJ().aR();
        String configName = this.cv.value();
        switch ((ActionCommand.LoadType)this.cu.value()) {
            case LOAD:
                boolean hasLoadName = configName != null;
                if (!hasLoadName) {
                    MoonClass_ah.aJ()
                        .bc()
                        .a(
                            Notification.builder()
                                .title("Configs")
                                .message("Make sure to provide a config name when loading a config!")
                                .type(SuccessEnum_pc.ERROR)
                                .duration(3000L)
                                .build()
                        );
                    return CommandExecutionResult.builder().success(true).build();
                }

                MoonClass_db config = configManager.aa(configName);
                if (config == null) {
                    MoonClass_ah.aJ()
                        .bc()
                        .a(Notification.builder().title("Configs").message("The provided config could not be found!").type(SuccessEnum_pc.ERROR).duration(3000L).build());
                    return CommandExecutionResult.builder().success(true).build();
                }

                configManager.Y(config.name());
                MoonClass_ah.aJ()
                    .bc()
                    .a(Notification.builder().title("Configs").message("The config " + configName + " was loaded successfully!").type(SuccessEnum_pc.SUCCESS).duration(3000L).build());
                break;
            case SAVE:
                boolean hasSaveName = configName != null;
                if (!hasSaveName) {
                    MoonClass_ah.aJ()
                        .bc()
                        .a(
                            Notification.builder()
                                .title("Configs")
                                .message("Make sure to provide a config name when loading a config!")
                                .type(SuccessEnum_pc.ERROR)
                                .duration(3000L)
                                .build()
                        );
                    return CommandExecutionResult.builder().success(true).build();
                }

                configManager.X(configName);
                MoonClass_ah.aJ()
                    .bc()
                    .a(Notification.builder().title("Configs").message("The config " + configName + " was saved successfully!").type(SuccessEnum_pc.SUCCESS).duration(3000L).build());
                break;
            case DELETE:
                boolean hasDeleteName = configName != null;
                if (!hasDeleteName) {
                    MoonClass_ah.aJ()
                        .bc()
                        .a(
                            Notification.builder()
                                .title("Configs")
                                .message("Make sure to provide a config name when deleting a config!")
                                .type(SuccessEnum_pc.ERROR)
                                .duration(3000L)
                                .build()
                        );
                    return CommandExecutionResult.builder().success(true).build();
                }

                configManager.Z(configName);
                MoonClass_ah.aJ()
                    .bc()
                    .a(Notification.builder().title("Configs").message("The config " + configName + " was deleted successfully!").type(SuccessEnum_pc.SUCCESS).duration(3000L).build());
                break;
            case LIST:
                StringBuilder listBuilder = new StringBuilder();
                Map configs = configManager.getConfigMap();
                listBuilder.append("<aqua>Available Configs <gray>(").append(configs.size()).append("):");

                for (MoonClass_db entry : (Iterable<MoonClass_db>)(Object)configs.values()) {
                    listBuilder.append("\n <gray>- <aqua>").append(entry.name());
                }

                MoonClass_ace.ci(listBuilder.toString());
                break;
            case FOLDER:
                try {
                    MoonClass_ach.n(configManager.getDirectory());
                } catch (IOException exception) {
                }
        }

        return CommandExecutionResult.builder().success(true).build();
    }

    @AnnotationImpl_by(cl = {"load", "save", "delete", "list", "folder"})
    public enum LoadType {
        LOAD,
        SAVE,
        DELETE,
        LIST,
        FOLDER;
    }
}
