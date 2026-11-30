package com.moon.client.render;
import lombok.Getter;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.core.MoonClass_a;
import com.moon.client.core.MoonClass_ac;
import com.moon.client.core.MoonClass_ae;
import com.moon.client.core.MoonClass_b;
import com.moon.client.core.MoonClass_jImpl_o;
import com.moon.client.core.MoonClass_m;
import com.moon.client.core.MoonClass_mImpl_n_s_y;
import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.events.subscription.Subscribe;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.network.play.server.S3FPacketCustomPayload;

public class MoonClass_bImpl_vn implements MoonClass_b {
    private static final Minecraft KD = Minecraft.getMinecraft();
    private static final String KE = "rewound:";
    private static final String KF = "rewound:hello";
    private static final String KG = "rewound";
    private final MoonClass_a KH = MoonClass_a.a();
    private NetHandlerPlayClient KI;
    private NetHandlerPlayClient KJ;
    @Getter
    private volatile MoonClass_mImpl_n_s_y KK;

    public void init() {
        this.KH.a(this);
        this.KH.b(MoonClass_jImpl_o.class, packet -> this.KK = null);
        this.KH.b(MoonClass_mImpl_n_s_y.class, packet2 -> this.KK = packet2);
        this.KH.a(MoonClass_mImpl_n_s_y.class);
    }

    @Override
    public void f() {
    }

    @Override
    public boolean a(MoonClass_m packet) {
        NetHandlerPlayClient netHandler = KD.getNetHandler();
        if (netHandler == null) {
            return false;
        }

        PacketBuffer buffer = new PacketBuffer(Unpooled.buffer());
        packet.a(new MoonClass_ae(buffer));
        netHandler.l(new C17PacketCustomPayload(packet.h(), buffer));
        return true;
    }

    @Override
    public boolean g() {
        NetHandlerPlayClient netHandler = KD.getNetHandler();
        return netHandler != null && (netHandler == this.KI || this.xQ());
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        if (!event.dC() && event.dD() instanceof S3FPacketCustomPayload payloadPacket) {
            String channel = payloadPacket.getChannelName();
            if (channel != null && channel.startsWith("rewound:")) {
                ByteBuf buffer = Unpooled.copiedBuffer(payloadPacket.getBufferData());
                KD.addScheduledTask(() -> this.a(channel, buffer));
            }
        }
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        if (event.dn() == MinecraftRunTickEvent4.PreType.PRE) {
            NetHandlerPlayClient netHandler = KD.getNetHandler();
            if (netHandler != this.KJ) {
                this.KJ = netHandler;
                this.KK = null;
                if (netHandler != null && this.g()) {
                    String channels = String.join("\u0000", this.KH.e().l());
                    netHandler.l(new C17PacketCustomPayload("REGISTER", new PacketBuffer(Unpooled.wrappedBuffer(channels.getBytes(StandardCharsets.UTF_8)))));
                    if (netHandler != this.KI) {
                        String channel = this.KH.e().b(MoonClass_mImpl_n_s_y.class);
                        this.KH.a(new MoonClass_ac(this.KH.e(), Set.of(channel)));
                    }
                }
            }
        }
    }

    private void a(String channel, ByteBuf buffer) {
        try {
            if ("rewound:hello".equals(channel)) {
                this.KI = KD.getNetHandler();
            }

            this.KH.a(channel, new MoonClass_ae(buffer));
        } catch (RuntimeException exception) {
            MoonClass_ah.aJ().ai().error(exception, "Failed to handle Rewound packet on {}", channel);
        } finally {
            buffer.release();
        }
    }

    private boolean xQ() {
        ServerData serverData = KD.getCurrentServerData();
        return serverData != null && serverData.serverIP != null && serverData.serverIP.toLowerCase(Locale.ROOT).contains("rewound");
    }
}
