package com.moon.client.discord;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import com.moon.client.util.DiscordRpcConfig;
import com.moon.client.util.MoonClass_ado;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import lombok.Generated;
import net.arikia.dev.drpc.DiscordEventHandlers;
import net.arikia.dev.drpc.DiscordRPC;
import net.arikia.dev.drpc.DiscordEventHandlers.Builder;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class MoonClass_adm {
    private static final TaggedLogger abd = Logger.tag("rpc");
    private final ScheduledExecutorService abe = Executors.newScheduledThreadPool(4);
    private final DiscordRpcConfig abf;
    private boolean initialized;
    private boolean visible;
    private long start;

    public void FE() {
        if (!this.visible) {
            abd.info("Connecting to discord...");
            DiscordEventHandlers handlers = new Builder()
                .setReadyEventHandler(user -> {
                    abd.info("Discord RPC connected for " + user.username + "#" + user.discriminator + " (" + user.userId + ")");
                    if (this.abf.isAutoRefresh()) {
                        this.abe.scheduleAtFixedRate(this::jy, this.abf.getRefreshInterval(), this.abf.getRefreshInterval(), TimeUnit.MILLISECONDS);
                    }
                })
                .setDisconnectedEventHandler((errorCode, user2) -> abd.info("Discord RPC disconnected " + errorCode + " (" + user2 + ")"))
                .setErroredEventHandler((errorCode2, user3) -> abd.error("Discord RPC error " + errorCode2 + " (" + user3 + ")"))
                .build();
            if (!this.initialized) {
                DiscordRPC.discordInitialize(String.valueOf(this.abf.getApplicationId()), handlers, true);
                this.abe.scheduleAtFixedRate(() -> {
                    abd.debug("Polling...");

                    try {
                        DiscordRPC.discordRunCallbacks();
                    } catch (Exception user4) {
                        abd.error(user4);
                    }
                }, 50L, 50L, TimeUnit.MILLISECONDS);
                this.initialized = true;
            }

            this.visible = true;
            this.start = System.currentTimeMillis();
        }
    }

    public void jy() {
        if (this.visible) {
            try {
                abd.debug("Updating rich presence...");
                MoonClass_ado bigImage = this.abf.getBigImage();
                MoonClass_ado smallImage = this.abf.getSmallImage();
                net.arikia.dev.drpc.DiscordRichPresence.Builder presenceBuilder = new net.arikia.dev.drpc.DiscordRichPresence.Builder(this.abf.getState().content())
                    .setDetails(this.abf.getDescription().content())
                    .setStartTimestamps(this.start);
                if (bigImage != null) {
                    presenceBuilder = presenceBuilder.setBigImage(bigImage.getAbn(), bigImage.getAbo().get());
                }

                if (smallImage != null) {
                    presenceBuilder = presenceBuilder.setSmallImage(smallImage.getAbn(), smallImage.getAbo().get());
                }

                DiscordRPC.discordUpdatePresence(presenceBuilder.build());
            } catch (Exception exception) {
                abd.error(exception);
            }
        }
    }

    public void Bl() {
        if (this.visible) {
            abd.info("Stopping discord rpc...");
            DiscordRPC.discordClearPresence();
            this.visible = false;
        }
    }

    @Generated
    public static MoonClass_adm a(DiscordRpcConfig config) {
        return new MoonClass_adm(config);
    }
}
