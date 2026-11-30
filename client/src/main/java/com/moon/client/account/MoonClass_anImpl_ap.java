package com.moon.client.account;

import com.moon.client.command.MoonClass_bh;
import com.moon.client.command.MoonClass_bj;
import com.moon.client.command.MoonClass_bk;
import com.moon.client.command.MoonClass_bl;
import com.moon.client.command.MoonClass_bm;
import com.moon.client.command.MoonClass_bn;
import com.moon.client.hud.Notification;
import com.moon.client.hud.SuccessEnum_pc;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;

public class MoonClass_anImpl_ap implements MoonClass_an {
    private final ExecutorService service = Executors.newSingleThreadExecutor();

    @Override
    public void c(MoonClass_aj account) {
        if (account.data() instanceof MoonClass_aq_at microsoftData) {
            this.service
                .submit(
                    () -> {
                        boolean loggedInWithAccessToken = this.a(account, microsoftData.accessToken());
                        boolean loggedInWithRefreshToken = false;
                        if (!loggedInWithAccessToken) {
                            loggedInWithRefreshToken = this.a(account, microsoftData);
                        }

                        if (!loggedInWithRefreshToken && !loggedInWithAccessToken) {
                            AccountManager.bl
                                .a(
                                    false,
                                    "",
                                    tokens -> {
                                        if (tokens != null) {
                                            String accessToken = tokens.accessToken();
                                            String refreshToken = tokens.refreshToken();
                                            microsoftData.refreshToken(refreshToken);
                                            microsoftData.accessToken(accessToken);
                                            Session currentSession = Minecraft.getMinecraft().session();
                                            microsoftData.name(currentSession.getUsername());
                                            MoonClass_ah.aJ().bd(account);
                                            MoonClass_ah.aJ()
                                                .bc()
                                                .a(
                                                    Notification.builder()
                                                        .title("Account Manager")
                                                        .message("Successfully logged into account with name " + account.data().name())
                                                        .type(SuccessEnum_pc.SUCCESS)
                                                        .duration(3000L)
                                                        .build()
                                                );
                                        } else {
                                            MoonClass_ah.aJ()
                                                .bc()
                                                .a(
                                                    Notification.builder()
                                                        .title("Account Manager")
                                                        .message("Failed logging into account with name " + account.data().name())
                                                        .type(SuccessEnum_pc.SUCCESS)
                                                        .duration(3000L)
                                                        .build()
                                                );
                                        }
                                    }
                                );
                        }
                    }
                );
        }
    }

    private boolean a(MoonClass_aj account, String accessToken) {
        try {
            MoonClass_bm profile = MoonClass_ax.a(new MoonClass_bn("", accessToken, ""));
            Session newSession = new Session(profile.getUsername(), profile.getUuid().toString(), profile.getTokens().accessToken(), "mojang");
            Minecraft.getMinecraft().session(newSession);
            MoonClass_ah.aJ().ai().info("Successfully logged in to account " + newSession.getUsername() + " from access token");
            MoonClass_ah.aJ().bd(account);
            MoonClass_ah.aJ()
                .bc()
                .a(
                    Notification.builder()
                        .title("Account Manager")
                        .message("Successfully logged into account with name " + newSession.getUsername())
                        .type(SuccessEnum_pc.SUCCESS)
                        .duration(3000L)
                        .build()
                );
            return true;
        } catch (Exception exception) {
            exception.printStackTrace();
            return false;
        }
    }

    private boolean a(MoonClass_aj account, MoonClass_aq_at microsoftData) {
        try {
            MoonClass_bj oauthToken = MoonClass_ax.q(microsoftData.refreshToken());
            MoonClass_bk xboxLiveToken = MoonClass_ax.a(oauthToken, false);
            MoonClass_bl xstsToken = MoonClass_ax.a(xboxLiveToken);
            MoonClass_bh minecraftAuth = MoonClass_ax.b(xstsToken.displayClaims().xui()[0].uhs(), xstsToken.token());
            MoonClass_bm profile = MoonClass_ax.a(new MoonClass_bn(oauthToken.accessToken(), minecraftAuth.accessToken(), oauthToken.refreshToken()));
            Session newSession = new Session(profile.getUsername(), profile.getUuid().toString(), profile.getTokens().accessToken(), "mojang");
            MoonClass_ah.aJ().bd(account);
            Minecraft.getMinecraft().session(newSession);
            MoonClass_ah.aJ().ai().info("Successfully logged in to account " + newSession.getUsername() + " from refresh token");
            microsoftData.refreshToken(oauthToken.refreshToken());
            microsoftData.accessToken(minecraftAuth.accessToken());
            MoonClass_ah.aJ()
                .bc()
                .a(
                    Notification.builder()
                        .title("Account Manager")
                        .message("Successfully logged into account with name " + microsoftData.name())
                        .type(SuccessEnum_pc.SUCCESS)
                        .duration(3000L)
                        .build()
                );
            return true;
        } catch (Exception exception) {
            exception.printStackTrace();
            return false;
        }
    }
}
