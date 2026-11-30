package com.moon.client.account;

import com.moon.client.command.MoonClass_bh;
import com.moon.client.command.MoonClass_bj;
import com.moon.client.command.MoonClass_bk;
import com.moon.client.command.MoonClass_bl;
import com.moon.client.command.MoonClass_bm;
import com.moon.client.command.MoonClass_bn;
import com.moon.client.util.Shell32UrlOpener;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.function.Consumer;
import lombok.SneakyThrows;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;

public class MoonClass_ay {
    public static final String bQ = "https://login.live.com/oauth20_authorize.srf?client_id=54fd49e4-2103-4044-9603-2b028c814ec3&response_type=code&scope=XboxLive.signin%20XboxLive.offline_access&redirect_uri=http://localhost:42000&prompt=select_account";
    private static final String bR = "error=access_denied&error_description=The user has denied access to the scope requested by the client application.";
    private HttpServer gateway;
    private boolean setUsername;
    private String username;
    private Consumer<MoonClass_bn> consumer;

    @SneakyThrows
    public void bm() {
        this.gateway = HttpServer.create(new InetSocketAddress("localhost", 42000), 0);
        this.bn();
        this.gateway.start();
    }

    private void bn() {
        this.gateway.createContext("/", exchange -> {
            MoonClass_ah.aJ().ai().info("Trying to log in to account received through gateway");
            byte[] responseBytes = "Successfully authenticated! You can now close this window".getBytes();

            try {
                MoonClass_bn accountTokens = this.s(exchange.getRequestURI().getQuery());
                if (this.setUsername) {
                    System.out.println("Setting username to " + this.username);
                    this.b(accountTokens, this.username);
                    this.setUsername = false;
                    this.username = "";
                }

                MoonClass_bm profile = this.b(accountTokens);
                Session session = new Session(profile.getUsername(), profile.getUuid().toString(), profile.getTokens().accessToken(), "mojang");
                Minecraft.getMinecraft().session(session);
                MoonClass_ah.aJ().ai().info("Successfully logged in to account " + session.getUsername());
                this.consumer.accept(accountTokens);
            } catch (Exception exception) {
                exception.printStackTrace();
                responseBytes = "An error occurred while trying to authenticate you, please try again later or check your credentials".getBytes();
                MoonClass_ah.aJ().ai().error("Failed to log in to account with token " + exchange.getRequestURI().getQuery(), new Object[]{exception});
                this.consumer.accept(null);
            }

            exchange.sendResponseHeaders(200, responseBytes.length);
            exchange.getResponseBody().write(responseBytes);
        });
    }

    private MoonClass_bn s(String query) {
        try {
            if (query != null && query.startsWith("code=")) {
                MoonClass_bj oauthTokens = MoonClass_ax.p(query.replace("code=", ""));
                MoonClass_bk xblToken = MoonClass_ax.a(oauthTokens, false);
                MoonClass_bl xstsToken = MoonClass_ax.a(xblToken);
                MoonClass_bh mcToken = MoonClass_ax.b(xstsToken.displayClaims().xui()[0].uhs(), xstsToken.token());
                return new MoonClass_bn(oauthTokens.accessToken(), mcToken.accessToken(), oauthTokens.refreshToken());
            } else {
                throw new IllegalStateException("query=" + query);
            }
        } catch (Exception exception) {
            exception.printStackTrace();
            throw new RuntimeException(exception);
        }
    }

    private MoonClass_bm b(MoonClass_bn accountTokens) {
        try {
            return MoonClass_ax.a(accountTokens);
        } catch (IOException | InterruptedException exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private void b(MoonClass_bn accountTokens, String targetUsername) {
        try {
            MoonClass_ax.a(accountTokens, targetUsername);
        } catch (IOException | InterruptedException exception) {
            exception.printStackTrace();
        }
    }

    public void a(boolean shouldSetUsername, String targetUsername, Consumer<MoonClass_bn> callback) {
        if (!Shell32UrlOpener.cd(
            "https://login.live.com/oauth20_authorize.srf?client_id=54fd49e4-2103-4044-9603-2b028c814ec3&response_type=code&scope=XboxLive.signin%20XboxLive.offline_access&redirect_uri=http://localhost:42000&prompt=select_account"
        )) {
            MoonClass_ah.aJ()
                .ai()
                .error(
                    "Failed to open a browser, open this url manually: https://login.live.com/oauth20_authorize.srf?client_id=54fd49e4-2103-4044-9603-2b028c814ec3&response_type=code&scope=XboxLive.signin%20XboxLive.offline_access&redirect_uri=http://localhost:42000&prompt=select_account"
                );
        }

        this.setUsername = shouldSetUsername;
        this.username = targetUsername;
        this.consumer = callback;
    }

    public void a(Consumer<MoonClass_bn> callback) {
        this.setUsername = false;
        this.username = "";
        this.consumer = callback;
    }
}
