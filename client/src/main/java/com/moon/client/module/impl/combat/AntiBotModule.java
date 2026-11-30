package com.moon.client.module.impl.combat;

import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.event.impl.NetworkPlayerInfoEvent;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.module.MoonClass_gz;
import com.moon.client.setting.MoonClass_yk_ys;
import com.moon.client.setting.MoonClass_yk_yz;
import com.moon.client.setting.MoonClass_ym;
import com.moon.client.util.MoonClass_acy;
import com.moon.events.subscription.Subscribe;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import lombok.Generated;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.play.server.S0BPacketAnimation;
import net.minecraft.network.play.server.S0CPacketSpawnPlayer;
import net.minecraft.network.play.server.S14PacketEntity;
import net.minecraft.network.play.server.S29PacketSoundEffect;

public class AntiBotModule extends Module {
    public final MoonClass_yk_yz<AntiBotModule.PingType> es = MoonClass_yk_yz.c("verifications", AntiBotModule.PingType.class)
        .a("Verifications", AntiBotModule.PingType.SOUND, AntiBotModule.PingType.TICKS_EXISTED)
        .zi();
    public final MoonClass_yk_ys<AntiBotModule.NormalType> et = MoonClass_yk_ys.b("ping-mode", AntiBotModule.NormalType.class)
        .a("Ping mode", AntiBotModule.NormalType.NORMAL)
        .h(() -> this.es.b(AntiBotModule.PingType.PING))
        .yO();
    private static final long eu = TimeUnit.SECONDS.toMillis(5L);
    private final Map<Integer, MoonClass_gz> ev = new HashMap<>();
    private final Map<UUID, Integer> ew = new HashMap<>();
    private final MoonClass_acy ex = new MoonClass_acy();

    public AntiBotModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    public boolean r(int entityId) {
        MoonClass_gz botData = this.a(null, entityId, false);
        if (botData == null) {
            return false;
        }

        long aliveTime = System.currentTimeMillis() - botData.getGd();
        if (this.es.b(AntiBotModule.PingType.PING)) {
            boolean hasPing = botData.getDh() != 0L;
            if (!hasPing && this.et.value() == AntiBotModule.NormalType.NORMAL) {
                return true;
            }

            if (hasPing && this.et.value() == AntiBotModule.NormalType.INVERTED) {
                return true;
            }
        }

        if (this.es.b(AntiBotModule.PingType.ARMOR) && eb.theWorld.getEntityByID(entityId) instanceof EntityLivingBase living) {
            return living.getTotalArmorValue() == 0;
        } else if (this.es.b(AntiBotModule.PingType.SOUND) && !botData.isGg()) {
            return true;
        } else if (this.es.b(AntiBotModule.PingType.SWING) && botData.getGf() == 0) {
            return true;
        } else {
            return this.es.b(AntiBotModule.PingType.TICKS_EXISTED) && aliveTime < eu ? true : this.es.b(AntiBotModule.PingType.MOVEMENT) && !botData.isGh();
        }
    }

    private void a(UUID uuid, int entityId, double spawnDistance) {
        long timestamp = System.currentTimeMillis();
        MoonClass_gz botData = new MoonClass_gz(timestamp, entityId, spawnDistance);
        this.ev.put(entityId, botData);
        if (uuid != null) {
            this.ew.put(uuid, entityId);
        }
    }

    private MoonClass_gz a(@Nullable UUID uuid, int entityId, boolean createIfMissing) {
        if (createIfMissing && !this.ev.containsKey(entityId)) {
            this.a(uuid, entityId, 100.0);
        }

        return this.ev.get(entityId);
    }

    private MoonClass_gz a(@Nullable UUID uuid, int entityId) {
        return this.a(uuid, entityId, true);
    }

    @Nullable
    private MoonClass_gz b(UUID uuid) {
        if (!this.ew.containsKey(uuid)) {
            return null;
        }

        int entityId = this.ew.get(uuid);
        return this.a(null, entityId);
    }

    @Override
    public void disable() {
        this.ev.clear();
        this.ew.clear();
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        if (event.dn() == MinecraftRunTickEvent4.PreType.PRE && eb.thePlayer != null && eb.theWorld != null) {
            if (this.ex.v(250L)) {
                ;
            }
        }
    }

    @Subscribe
    public void a(NetworkPlayerInfoEvent event) {
        MoonClass_gz botData = this.b(event.getGameProfile().getId());
        if (botData != null) {
            botData.d(event.getDh());
        }
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        if (!event.dC()) {
            if (event.dD() instanceof S0CPacketSpawnPlayer spawnPacket) {
                double spawnDistance = eb.thePlayer.getDistance(spawnPacket.getX(), spawnPacket.getY(), spawnPacket.getZ());
                this.a(spawnPacket.getPlayer(), spawnPacket.getEntityID(), spawnDistance);
            } else if (event.dD() instanceof S0BPacketAnimation animationPacket) {
                MoonClass_gz swingData = this.a(null, animationPacket.getEntityID());
                swingData.ft();
            } else if (event.dD() instanceof S29PacketSoundEffect soundPacket) {
                eb.addScheduledTask(() -> {
                    String soundName = soundPacket.getSoundName();
                    if (soundName.startsWith("step.")) {
                        for (EntityPlayer player : eb.theWorld.playerEntities) {
                            MoonClass_gz playerData = this.a(player.getUniqueID(), player.getMaxFallHeight());
                            if (player.getMaxFallHeight() != eb.thePlayer.getMaxFallHeight() && !playerData.isGg()) {
                                double soundDistance = player.getDistance(soundPacket.getX(), soundPacket.getY(), soundPacket.getZ());
                                if (soundDistance <= 1.0) {
                                    playerData.fu();
                                }
                            }
                        }
                    }
                });
            } else if (event.dD() instanceof S14PacketEntity.S15PacketEntityRelMove movePacket) {
                MoonClass_gz moveData = this.a(null, movePacket.getEntityId());
                moveData.fv();
            }
        }
    }

    public enum NormalType implements MoonClass_ym {
        NORMAL("Normal"),
        INVERTED("Inverted");

        private final String name;

        @Override
        public String displayName() {
            return this.name;
        }

        @Generated
        NormalType(String displayName) {
            this.name = displayName;
        }
    }

    public enum PingType implements MoonClass_ym {
        PING("Ping check"),
        SOUND("Sound check"),
        SWING("Require Swing"),
        MOVEMENT("Check Movements"),
        TICKS_EXISTED("Ticks existed"),
        ARMOR("Armor");

        private final String name;

        @Override
        public String displayName() {
            return this.name;
        }

        @Generated
        PingType(String displayName) {
            this.name = displayName;
        }
    }
}
