package net.optifine.util;

import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.src.Config;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;

public class IntegratedServerUtils {
    public static WorldServer getWorldServer() {
        Minecraft var0 = Config.getMinecraft();
        WorldClient var1 = var0.theWorld;
        if (var1 == null) {
            return null;
        }

        if (!var0.isFullScreen()) {
            return null;
        }

        IntegratedServer var2 = var0.getIntegratedServer();
        if (var2 == null) {
            return null;
        }

        WorldProvider var3 = var1.provider;
        if (var3 == null) {
            return null;
        }

        int var4 = var3.getDimensionId();

        try {
            return var2.worldServerForDimension(var4);
        } catch (NullPointerException var6) {
            return null;
        }
    }

    public static Entity getEntity(UUID commandSender) {
        WorldServer var1 = getWorldServer();
        return var1 == null ? null : var1.getEntityFromUuid(commandSender);
    }

    public static TileEntity getTileEntity(BlockPos var0) {
        WorldServer var1 = getWorldServer();
        if (var1 == null) {
            return null;
        }

        Chunk var2 = var1.getChunkProvider().provideChunk(var0.getX() >> 4, var0.getZ() >> 4);
        return var2 == null ? null : var2.getTileEntity(var0, Chunk.EnumCreateEntityType.CHECK);
    }
}
