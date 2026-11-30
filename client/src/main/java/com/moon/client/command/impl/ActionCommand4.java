package com.moon.client.command.impl;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.command.AnnotationImpl_by;
import com.moon.client.command.Command;
import com.moon.client.command.CommandExecutionResult;
import com.moon.client.command.MoonClass_bw_ci;
import com.moon.client.command.MoonClass_bw_cn;
import com.moon.client.hud.Notification;
import com.moon.client.hud.SuccessEnum_pc;
import com.moon.client.render.MoonClass_vo;
import com.moon.client.render.MoonClass_vq;
import com.moon.client.util.MoonClass_ace;
import com.moon.client.util.MoonClass_ach;
import java.io.IOException;
import java.util.Map;

public class ActionCommand4 extends Command {
    private final MoonClass_bw_ci<ActionCommand4.LoadType> cD = MoonClass_bw_ci.d(ActionCommand4.LoadType.class)
        .U("action")
        .V("The action you want to execute: list, load, unload or reload.")
        .cj()
        .ck();
    private final MoonClass_bw_cn cE = MoonClass_bw_cn.ct()
        .U("name")
        .V("The script name to load, unload or reload. This is required when loading, unloading or reloading a script even tho it is marked as optional.")
        .ck();

    public ActionCommand4(String name, String description, String[] aliases) {
        super(name, description, aliases);
    }

    @Override
    public CommandExecutionResult bS() {
        MoonClass_vq scriptManager = MoonClass_ah.aJ().aZ();
        String scriptName = this.cE.value();
        switch ((ActionCommand4.LoadType)this.cD.value()) {
            case LOAD:
                boolean hasLoadName = scriptName != null;
                if (!hasLoadName) {
                    MoonClass_ah.aJ()
                        .bc()
                        .a(
                            Notification.builder()
                                .title("Scripts")
                                .message("Make sure to provide a script name when loading a script!")
                                .type(SuccessEnum_pc.ERROR)
                                .duration(3000L)
                                .build()
                        );
                    return CommandExecutionResult.builder().success(true).build();
                }

                MoonClass_vo scriptToLoad = scriptManager.aZ(scriptName);
                if (scriptToLoad == null) {
                    MoonClass_ah.aJ()
                        .bc()
                        .a(Notification.builder().title("Scripts").message("The script " + scriptName + " could not be found!").type(SuccessEnum_pc.ERROR).duration(3000L).build());
                    return CommandExecutionResult.builder().success(true).build();
                }

                if (scriptToLoad.enabled()) {
                    MoonClass_ah.aJ()
                        .bc()
                        .a(Notification.builder().title("Scripts").message("The script " + scriptName + " is loaded already!").type(SuccessEnum_pc.ERROR).duration(3000L).build());
                    return CommandExecutionResult.builder().success(true).build();
                }

                this.a(scriptToLoad);
                MoonClass_ah.aJ()
                    .bc()
                    .a(Notification.builder().title("Scripts").message("The script " + scriptName + " was loaded successfully!").type(SuccessEnum_pc.SUCCESS).duration(3000L).build());
                break;
            case UNLOAD:
                boolean hasUnloadName = scriptName != null;
                if (!hasUnloadName) {
                    MoonClass_ah.aJ()
                        .bc()
                        .a(
                            Notification.builder()
                                .title("Scripts")
                                .message("Make sure to provide a script name when unloading a script!")
                                .type(SuccessEnum_pc.ERROR)
                                .duration(3000L)
                                .build()
                        );
                    return CommandExecutionResult.builder().success(true).build();
                }

                MoonClass_vo scriptToUnload = scriptManager.aZ(scriptName);
                if (scriptToUnload == null) {
                    MoonClass_ah.aJ()
                        .bc()
                        .a(Notification.builder().title("Scripts").message("The script " + scriptName + " could not be found!").type(SuccessEnum_pc.ERROR).duration(3000L).build());
                    return CommandExecutionResult.builder().success(true).build();
                }

                if (!scriptToUnload.enabled()) {
                    MoonClass_ah.aJ()
                        .bc()
                        .a(Notification.builder().title("Scripts").message("The script " + scriptName + " is not loaded!").type(SuccessEnum_pc.ERROR).duration(3000L).build());
                    return CommandExecutionResult.builder().success(true).build();
                }

                this.b(scriptToUnload);
                MoonClass_ah.aJ()
                    .bc()
                    .a(Notification.builder().title("Scripts").message("The script " + scriptName + " was unloaded successfully!").type(SuccessEnum_pc.SUCCESS).duration(3000L).build());
                break;
            case RELOAD:
                boolean hasReloadName = scriptName != null;
                if (!hasReloadName) {
                    MoonClass_ah.aJ()
                        .bc()
                        .a(
                            Notification.builder()
                                .title("Scripts")
                                .message("Make sure to provide a script name when reloading a script!")
                                .type(SuccessEnum_pc.ERROR)
                                .duration(3000L)
                                .build()
                        );
                    return CommandExecutionResult.builder().success(true).build();
                }

                MoonClass_vo scriptToReload = scriptManager.aZ(scriptName);
                if (scriptToReload == null) {
                    MoonClass_ah.aJ()
                        .bc()
                        .a(Notification.builder().title("Scripts").message("The script " + scriptName + " could not be found!").type(SuccessEnum_pc.ERROR).duration(3000L).build());
                    return CommandExecutionResult.builder().success(true).build();
                }

                if (!scriptToReload.enabled()) {
                    MoonClass_ah.aJ()
                        .bc()
                        .a(Notification.builder().title("Scripts").message("The script " + scriptName + " is not loaded!").type(SuccessEnum_pc.ERROR).duration(3000L).build());
                    return CommandExecutionResult.builder().success(true).build();
                }

                this.b(scriptToReload);
                this.a(scriptToReload);
                MoonClass_ah.aJ()
                    .bc()
                    .a(Notification.builder().title("Scripts").message("The script " + scriptName + " was reloaded successfully!").type(SuccessEnum_pc.SUCCESS).duration(3000L).build());
                break;
            case DELETE:
                boolean hasDeleteName = scriptName != null;
                if (!hasDeleteName) {
                    MoonClass_ah.aJ()
                        .bc()
                        .a(
                            Notification.builder()
                                .title("Scripts")
                                .message("Make sure to provide a script name when deleting a script!")
                                .type(SuccessEnum_pc.ERROR)
                                .duration(3000L)
                                .build()
                        );
                    return CommandExecutionResult.builder().success(true).build();
                }

                scriptManager.aY(scriptName);
                MoonClass_ah.aJ()
                    .bc()
                    .a(Notification.builder().title("Scripts").message("The script " + scriptName + " was deleted successfully!").type(SuccessEnum_pc.SUCCESS).duration(3000L).build());
                break;
            case LIST:
                StringBuilder listBuilder = new StringBuilder();
                Map scripts = scriptManager.getKQ();
                listBuilder.append("<aqua>Available Scripts <gray>(").append(scripts.size()).append("):");

                for (MoonClass_vo script : (Iterable<MoonClass_vo>)(Object)scripts.values()) {
                    listBuilder.append("\n <gray>- <aqua>").append(script.KM());
                }

                MoonClass_ace.ci(listBuilder.toString());
                break;
            case FOLDER:
                try {
                    MoonClass_ach.n(scriptManager.getDirectory());
                } catch (IOException exception) {
                }
        }

        return CommandExecutionResult.builder().success(true).build();
    }

    private void a(MoonClass_vo script) {
        MoonClass_ah.aJ().aZ().e(script);
    }

    private void b(MoonClass_vo script) {
        MoonClass_ah.aJ().aZ().f(script);
    }

    @AnnotationImpl_by(cl = {"load", "unload", "reload", "delete", "list", "folder"})
    public enum LoadType {
        LOAD,
        UNLOAD,
        RELOAD,
        DELETE,
        LIST,
        FOLDER;
    }
}
