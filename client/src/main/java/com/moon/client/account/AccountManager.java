package com.moon.client.account;

import com.moon.client.command.MoonClass_bn;
import com.moon.client.hud.Notification;
import com.moon.client.hud.SuccessEnum_pc;
import com.moon.client.util.MoonClass_ach;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;
import org.lwjgl.opengl.Display;

public final class AccountManager {
    public static final MoonClass_ay bl = new MoonClass_ay();
    private static final Minecraft bm = Minecraft.getMinecraft();
    private static final String bn = "https://api.mojang.com/users/profiles/minecraft/%s";

    private AccountManager() {
    }

    public static void a(String username, boolean addAccount) {
        MoonClass_aj account = MoonClass_ak.i(username);
        if (addAccount) {
            MoonClass_ah.aJ().aX().b(account);
            MoonClass_ah.aJ().bd(account);
            a("Successfully added account with name " + username, SuccessEnum_pc.SUCCESS);
        } else {
            account.aN();
            MoonClass_ah.aJ().bd((MoonClass_aj)null);
        }
    }

    public static void a(String username, boolean addAccount, Runnable onFailure, Runnable onComplete) {
        MoonClass_ah.aJ().aV().submit(() -> {
            if (!username.isEmpty() && !m(username)) {
                onFailure.run();
            } else {
                bl.a(!username.isEmpty(), username, authResult -> {
                    a(authResult, addAccount, "microsoft");
                    onComplete.run();
                });
            }
        });
    }

    public static void a(boolean addAccount, Runnable onComplete) {
        if (Display.isDirty()) {
            bm.toggleFullscreen();
        }

        Thread chooserThread = new Thread(() -> {
            File[] selectedFiles = MoonClass_ach.c("Select cookie file", addAccount);
            if (selectedFiles != null && selectedFiles.length != 0) {
                for (File cookieFile : addAccount ? selectedFiles : new File[]{selectedFiles[0]}) {
                    try {
                        MoonClass_az cookieAuth = MoonClass_ba.b(cookieFile);
                        if (cookieAuth == null) {
                            onComplete.run();
                            return;
                        }

                        bl.a(authResult -> {
                            a(authResult, addAccount, "account");
                            onComplete.run();
                        });
                        MoonClass_ax.a(cookieAuth);
                    } catch (IOException | InterruptedException exception) {
                        exception.printStackTrace();
                        onComplete.run();
                    }
                }
            } else {
                onComplete.run();
            }
        }, "Moon Cookie File Chooser");
        chooserThread.setDaemon(true);
        chooserThread.start();
    }

    private static void a(MoonClass_bn credentials, boolean addAccount, String accountType) {
        if (credentials == null) {
            a(addAccount ? "Failed to add account (invalid credentials)" : "Failed to log into account (invalid credentials)", SuccessEnum_pc.ERROR);
        } else {
            Session session = bm.getSession();
            if (addAccount) {
                MoonClass_aj account = MoonClass_ak.a(session.getUsername(), credentials.accessToken(), credentials.refreshToken());
                MoonClass_ah.aJ().bd(account);
                MoonClass_ah.aJ().aX().b(account);
            } else {
                MoonClass_ah.aJ().bd((MoonClass_aj)null);
            }

            a(
                addAccount ? "Successfully added " + accountType + " with name " + session.getUsername() : "Successfully logged into account with name " + session.getUsername(),
                SuccessEnum_pc.SUCCESS
            );
        }
    }

    private static boolean m(String username) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(String.format("https://api.mojang.com/users/profiles/minecraft/%s", username)))
                .headers("Content-Type", "application/json", "Accept", "application/json")
                .timeout(Duration.ofSeconds(15L))
                .build();
            HttpResponse response = MoonClass_ax.bJ.send(request, BodyHandlers.ofString());
            int statusCode = response.statusCode();
            return statusCode != 400 && statusCode != 200;
        } catch (Exception exception) {
            return false;
        }
    }

    private static void a(String message, SuccessEnum_pc type) {
        MoonClass_ah.aJ().bc().a(Notification.builder().title("Account Manager").message(message).type(type).duration(3000L).build());
    }

    static {
        bl.bm();
    }
}
