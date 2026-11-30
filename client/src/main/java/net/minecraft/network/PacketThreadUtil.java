package net.minecraft.network;

import net.minecraft.network.play.server.S01PacketJoinGame;
import net.minecraft.network.play.server.S07PacketRespawn;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.src.Config;
import net.minecraft.util.IThreadListener;

public class PacketThreadUtil {
    public static int lastDimensionId = Integer.MIN_VALUE;

    public static <T extends INetHandler> void checkThreadAndEnqueue(Packet<T> p_180031_0_, T p_180031_1_, IThreadListener p_180031_2_) throws ThreadQuickExitException {
        if (!p_180031_2_.isCallingFromMinecraftThread()) {
            p_180031_2_.addScheduledTask(() -> {
                clientPreProcessPacket(p_180031_0_);
                p_180031_0_.processPacket(p_180031_1_);
            });
            throw ThreadQuickExitException.INSTANCE;
        }

        clientPreProcessPacket(p_180031_0_);
    }

    protected static void clientPreProcessPacket(Packet packetIn) {
        if (packetIn instanceof S08PacketPlayerPosLook) {
            Config.getRenderGlobal().onPlayerPositionSet();
        }

        if (packetIn instanceof S07PacketRespawn respawnPacket) {
            lastDimensionId = respawnPacket.getDimensionID();
        } else if (packetIn instanceof S01PacketJoinGame joinGamePacket) {
            lastDimensionId = joinGamePacket.getDimension();
        } else {
            lastDimensionId = Integer.MIN_VALUE;
        }
    }
}
