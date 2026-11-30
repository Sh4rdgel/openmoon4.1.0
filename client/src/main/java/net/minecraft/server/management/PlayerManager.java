package net.minecraft.server.management;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S21PacketChunkData;
import net.minecraft.network.play.server.S22PacketMultiBlockChange;
import net.minecraft.network.play.server.S23PacketBlockChange;
import net.minecraft.src.Config;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.LongHashMap;
import net.minecraft.util.MathHelper;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import net.optifine.ChunkPosComparator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PlayerManager {
    private static final Logger pmLogger = LogManager.getLogger();
    private final WorldServer theWorldServer;
    private final List<EntityPlayerMP> players = Lists.newArrayList();
    private final LongHashMap<PlayerManager.PlayerInstance> playerInstances = new LongHashMap<>();
    private final List<PlayerManager.PlayerInstance> playerInstancesToUpdate = Lists.newArrayList();
    private final List<PlayerManager.PlayerInstance> playerInstanceList = Lists.newArrayList();
    private int playerViewRadius;
    private long previousTotalWorldTime;
    private final int[][] xzDirectionsConst = new int[][]{{1, 0}, {0, 1}, {-1, 0}, {0, -1}};
    private final Map<EntityPlayerMP, Set<ChunkCoordIntPair>> mapPlayerPendingEntries = new HashMap<>();

    public PlayerManager(WorldServer serverWorld) {
        this.theWorldServer = serverWorld;
        this.setPlayerViewRadius(serverWorld.getMinecraftServer().getConfigurationManager().getViewDistance());
    }

    public WorldServer getWorldServer() {
        return this.theWorldServer;
    }

    public void updatePlayerInstances() {
        Set entrySet = this.mapPlayerPendingEntries.entrySet();
        Iterator iterator = entrySet.iterator();

        while (iterator.hasNext()) {
            Entry entry = (Entry)iterator.next();
            Set pendingChunks = (Set)entry.getValue();
            if (!pendingChunks.isEmpty()) {
                EntityPlayerMP entityplayermp = (EntityPlayerMP)entry.getKey();
                if (entityplayermp.worldObj != this.theWorldServer) {
                    iterator.remove();
                } else {
                    int j = this.playerViewRadius / 3 + 1;
                    if (!Config.isCustomFonts()) {
                        j = this.playerViewRadius * 2 + 1;
                    }

                    for (ChunkCoordIntPair chunkCoord : (Iterable<ChunkCoordIntPair>)(Object)this.getNearest(pendingChunks, entityplayermp, j)) {
                        PlayerManager.PlayerInstance playermanager$playerinstance = this.getPlayerInstance(chunkCoord.chunkXPos, chunkCoord.chunkZPos, true);
                        playermanager$playerinstance.addPlayer(entityplayermp);
                        pendingChunks.remove(chunkCoord);
                    }
                }
            }
        }

        long i = this.theWorldServer.getTotalWorldTime();
        if (i - this.previousTotalWorldTime > 8000L) {
            this.previousTotalWorldTime = i;

            for (PlayerManager.PlayerInstance playermanager$playerinstance1 : this.playerInstanceList) {
                playermanager$playerinstance1.onUpdate();
                playermanager$playerinstance1.processChunk();
            }
        } else {
            for (PlayerManager.PlayerInstance playerInstance : this.playerInstancesToUpdate) {
                playerInstance.onUpdate();
            }
        }

        this.playerInstancesToUpdate.clear();
        if (this.players.isEmpty()) {
            WorldProvider worldprovider = this.theWorldServer.provider;
            if (!worldprovider.doesWaterVaporize()) {
                this.theWorldServer.theChunkProviderServer.unloadAllChunks();
            }
        }
    }

    public boolean hasPlayerInstance(int chunkX, int chunkZ) {
        long i = chunkX + 2147483647L | chunkZ + 2147483647L << 32;
        return this.playerInstances.getValueByKey(i) != null;
    }

    private PlayerManager.PlayerInstance getPlayerInstance(int chunkX, int chunkZ, boolean createIfAbsent) {
        long i = chunkX + 2147483647L | chunkZ + 2147483647L << 32;
        PlayerManager.PlayerInstance playermanager$playerinstance = this.playerInstances.getValueByKey(i);
        if (playermanager$playerinstance == null && createIfAbsent) {
            playermanager$playerinstance = new PlayerManager.PlayerInstance(chunkX, chunkZ);
            this.playerInstances.add(i, playermanager$playerinstance);
            this.playerInstanceList.add(playermanager$playerinstance);
        }

        return playermanager$playerinstance;
    }

    public void markBlockForUpdate(BlockPos pos) {
        int i = pos.getX() >> 4;
        int j = pos.getZ() >> 4;
        PlayerManager.PlayerInstance playermanager$playerinstance = this.getPlayerInstance(i, j, false);
        if (playermanager$playerinstance != null) {
            playermanager$playerinstance.flagChunkForUpdate(pos.getX() & 15, pos.getY(), pos.getZ() & 15);
        }
    }

    public void addPlayer(EntityPlayerMP player) {
        int i = (int)player.posX >> 4;
        int j = (int)player.posZ >> 4;
        player.managedPosX = player.posX;
        player.managedPosZ = player.posZ;
        int radius = Math.min(this.playerViewRadius, 8);
        int minX = i - radius;
        int maxX = i + radius;
        int minZ = j - radius;
        int maxZ = j + radius;
        Set pendingChunks = this.getPendingEntriesSafe(player);

        for (int k = i - this.playerViewRadius; k <= i + this.playerViewRadius; k++) {
            for (int l = j - this.playerViewRadius; l <= j + this.playerViewRadius; l++) {
                if (k >= minX && k <= maxX && l >= minZ && l <= maxZ) {
                    this.getPlayerInstance(k, l, true).addPlayer(player);
                } else {
                    pendingChunks.add(new ChunkCoordIntPair(k, l));
                }
            }
        }

        this.players.add(player);
        this.filterChunkLoadQueue(player);
    }

    public void filterChunkLoadQueue(EntityPlayerMP player) {
        ArrayList chunks = Lists.newArrayList(player.loadedChunks);
        int i = 0;
        int j = this.playerViewRadius;
        int k = (int)player.posX >> 4;
        int l = (int)player.posZ >> 4;
        int i1 = 0;
        int j1 = 0;
        ChunkCoordIntPair chunkcoordintpair = this.getPlayerInstance(k, l, true).chunkCoords;
        player.loadedChunks.clear();
        if (chunks.contains(chunkcoordintpair)) {
            player.loadedChunks.add(chunkcoordintpair);
        }

        for (int k1 = 1; k1 <= j * 2; k1++) {
            for (int l1 = 0; l1 < 2; l1++) {
                int[] aint = this.xzDirectionsConst[i++ % 4];

                for (int i2 = 0; i2 < k1; i2++) {
                    i1 += aint[0];
                    j1 += aint[1];
                    chunkcoordintpair = this.getPlayerInstance(k + i1, l + j1, true).chunkCoords;
                    if (chunks.contains(chunkcoordintpair)) {
                        player.loadedChunks.add(chunkcoordintpair);
                    }
                }
            }
        }

        i %= 4;

        for (int j2 = 0; j2 < j * 2; j2++) {
            i1 += this.xzDirectionsConst[i][0];
            j1 += this.xzDirectionsConst[i][1];
            chunkcoordintpair = this.getPlayerInstance(k + i1, l + j1, true).chunkCoords;
            if (chunks.contains(chunkcoordintpair)) {
                player.loadedChunks.add(chunkcoordintpair);
            }
        }
    }

    public void removePlayer(EntityPlayerMP player) {
        this.mapPlayerPendingEntries.remove(player);
        int i = (int)player.managedPosX >> 4;
        int j = (int)player.managedPosZ >> 4;

        for (int k = i - this.playerViewRadius; k <= i + this.playerViewRadius; k++) {
            for (int l = j - this.playerViewRadius; l <= j + this.playerViewRadius; l++) {
                PlayerManager.PlayerInstance playermanager$playerinstance = this.getPlayerInstance(k, l, false);
                if (playermanager$playerinstance != null) {
                    playermanager$playerinstance.removePlayer(player);
                }
            }
        }

        this.players.remove(player);
    }

    private boolean overlaps(int x1, int z1, int x2, int z2, int radius) {
        int i = x1 - x2;
        int j = z1 - z2;
        return i >= -radius && i <= radius && j >= -radius && j <= radius;
    }

    public void updateMountedMovingPlayer(EntityPlayerMP player) {
        int i = (int)player.posX >> 4;
        int j = (int)player.posZ >> 4;
        double d0 = player.managedPosX - player.posX;
        double d1 = player.managedPosZ - player.posZ;
        double d2 = d0 * d0 + d1 * d1;
        if (d2 >= 64.0) {
            int k = (int)player.managedPosX >> 4;
            int l = (int)player.managedPosZ >> 4;
            int i1 = this.playerViewRadius;
            int j1 = i - k;
            int k1 = j - l;
            if (j1 != 0 || k1 != 0) {
                Set pendingChunks = this.getPendingEntriesSafe(player);

                for (int l1 = i - i1; l1 <= i + i1; l1++) {
                    for (int i2 = j - i1; i2 <= j + i1; i2++) {
                        if (!this.overlaps(l1, i2, k, l, i1)) {
                            if (Config.isCustomFonts()) {
                                pendingChunks.add(new ChunkCoordIntPair(l1, i2));
                            } else {
                                this.getPlayerInstance(l1, i2, true).addPlayer(player);
                            }
                        }

                        if (!this.overlaps(l1 - j1, i2 - k1, i, j, i1)) {
                            pendingChunks.remove(new ChunkCoordIntPair(l1 - j1, i2 - k1));
                            PlayerManager.PlayerInstance playermanager$playerinstance = this.getPlayerInstance(l1 - j1, i2 - k1, false);
                            if (playermanager$playerinstance != null) {
                                playermanager$playerinstance.removePlayer(player);
                            }
                        }
                    }
                }

                this.filterChunkLoadQueue(player);
                player.managedPosX = player.posX;
                player.managedPosZ = player.posZ;
            }
        }
    }

    public boolean isPlayerWatchingChunk(EntityPlayerMP player, int chunkX, int chunkZ) {
        PlayerManager.PlayerInstance playermanager$playerinstance = this.getPlayerInstance(chunkX, chunkZ, false);
        return playermanager$playerinstance != null && playermanager$playerinstance.playersWatchingChunk.contains(player) && !player.loadedChunks.contains(playermanager$playerinstance.chunkCoords);
    }

    public void setPlayerViewRadius(int radius) {
        radius = MathHelper.clamp_int(radius, 3, 64);
        if (radius != this.playerViewRadius) {
            int i = radius - this.playerViewRadius;

            for (EntityPlayerMP entityplayermp : Lists.newArrayList(this.players)) {
                int j = (int)entityplayermp.posX >> 4;
                int k = (int)entityplayermp.posZ >> 4;
                Set set = this.getPendingEntriesSafe(entityplayermp);
                if (i > 0) {
                    for (int j1 = j - radius; j1 <= j + radius; j1++) {
                        for (int k1 = k - radius; k1 <= k + radius; k1++) {
                            if (Config.isCustomFonts()) {
                                set.add(new ChunkCoordIntPair(j1, k1));
                            } else {
                                PlayerManager.PlayerInstance playermanager$playerinstance = this.getPlayerInstance(j1, k1, true);
                                if (!playermanager$playerinstance.playersWatchingChunk.contains(entityplayermp)) {
                                    playermanager$playerinstance.addPlayer(entityplayermp);
                                }
                            }
                        }
                    }
                } else {
                    for (int l = j - this.playerViewRadius; l <= j + this.playerViewRadius; l++) {
                        for (int i1 = k - this.playerViewRadius; i1 <= k + this.playerViewRadius; i1++) {
                            if (!this.overlaps(l, i1, j, k, radius)) {
                                set.remove(new ChunkCoordIntPair(l, i1));
                                PlayerManager.PlayerInstance playerinstance = this.getPlayerInstance(l, i1, true);
                                if (playerinstance != null) {
                                    playerinstance.removePlayer(entityplayermp);
                                }
                            }
                        }
                    }
                }
            }

            this.playerViewRadius = radius;
        }
    }

    public static int getFurthestViewableBlock(int distance) {
        return distance * 16 - 16;
    }

    private PriorityQueue<ChunkCoordIntPair> getNearest(Set<ChunkCoordIntPair> pendingChunks, EntityPlayerMP player, int count) {
        float yawDeg = player.rotationYaw + 90.0F;

        while (yawDeg <= -180.0F) {
            yawDeg += 360.0F;
        }

        while (yawDeg > 180.0F) {
            yawDeg -= 360.0F;
        }

        double yawRad = yawDeg * (Math.PI / 180.0);
        double pitchDeg = player.rotationPitch;
        double pitchRad = pitchDeg * (Math.PI / 180.0);
        ChunkPosComparator chunkposcomparator = new ChunkPosComparator(player.chunkCoordX, player.chunkCoordZ, yawRad, pitchRad);
        Comparator comparator = Collections.reverseOrder(chunkposcomparator);
        PriorityQueue priorityqueue = new PriorityQueue(count, comparator);

        for (ChunkCoordIntPair chunkcoordintpair : pendingChunks) {
            if (priorityqueue.size() < count) {
                priorityqueue.add(chunkcoordintpair);
            } else {
                ChunkCoordIntPair chunkcoordintpair1 = (ChunkCoordIntPair)priorityqueue.peek();
                if (chunkposcomparator.compare(chunkcoordintpair, chunkcoordintpair1) < 0) {
                    priorityqueue.remove();
                    priorityqueue.add(chunkcoordintpair);
                }
            }
        }

        return priorityqueue;
    }

    private Set<ChunkCoordIntPair> getPendingEntriesSafe(EntityPlayerMP player) {
        Set set = this.mapPlayerPendingEntries.get(player);
        if (set != null) {
            return set;
        }

        int i = Math.min(this.playerViewRadius, 8);
        int j = this.playerViewRadius * 2 + 1;
        int k = i * 2 + 1;
        int l = j * j - k * k;
        l = Math.max(l, 16);
        HashSet hashset = new HashSet(l);
        this.mapPlayerPendingEntries.put(player, hashset);
        return hashset;
    }

    class PlayerInstance {
        private final List<EntityPlayerMP> playersWatchingChunk = Lists.newArrayList();
        private final ChunkCoordIntPair chunkCoords;
        private final short[] locationOfBlockChange = new short[64];
        private int numBlocksToUpdate;
        private int flagsYAreasToUpdate;
        private long previousWorldTime;

        public PlayerInstance(int chunkX, int chunkZ) {
            this.chunkCoords = new ChunkCoordIntPair(chunkX, chunkZ);
            PlayerManager.this.getWorldServer().theChunkProviderServer.loadChunk(chunkX, chunkZ);
        }

        public void addPlayer(EntityPlayerMP player) {
            if (this.playersWatchingChunk.contains(player)) {
                PlayerManager.pmLogger
                    .debug("Failed to add player. {} already is in chunk {}, {}", player, this.chunkCoords.chunkXPos, this.chunkCoords.chunkZPos);
            } else {
                if (this.playersWatchingChunk.isEmpty()) {
                    this.previousWorldTime = PlayerManager.this.theWorldServer.getTotalWorldTime();
                }

                this.playersWatchingChunk.add(player);
                player.loadedChunks.add(this.chunkCoords);
            }
        }

        public void removePlayer(EntityPlayerMP player) {
            if (this.playersWatchingChunk.contains(player)) {
                Chunk chunk = PlayerManager.this.theWorldServer.getChunkFromChunkCoords(this.chunkCoords.chunkXPos, this.chunkCoords.chunkZPos);
                if (chunk.isPopulated()) {
                    player.playerNetServerHandler.sendPacket(new S21PacketChunkData(chunk, true, 0));
                }

                this.playersWatchingChunk.remove(player);
                player.loadedChunks.remove(this.chunkCoords);
                if (this.playersWatchingChunk.isEmpty()) {
                    long i = this.chunkCoords.chunkXPos + 2147483647L | this.chunkCoords.chunkZPos + 2147483647L << 32;
                    this.increaseInhabitedTime(chunk);
                    PlayerManager.this.playerInstances.remove(i);
                    PlayerManager.this.playerInstanceList.remove(this);
                    if (this.numBlocksToUpdate > 0) {
                        PlayerManager.this.playerInstancesToUpdate.remove(this);
                    }

                    PlayerManager.this.getWorldServer().theChunkProviderServer.dropChunk(this.chunkCoords.chunkXPos, this.chunkCoords.chunkZPos);
                }
            }
        }

        public void processChunk() {
            this.increaseInhabitedTime(PlayerManager.this.theWorldServer.getChunkFromChunkCoords(this.chunkCoords.chunkXPos, this.chunkCoords.chunkZPos));
        }

        private void increaseInhabitedTime(Chunk theChunk) {
            theChunk.setInhabitedTime(theChunk.getInhabitedTime() + PlayerManager.this.theWorldServer.getTotalWorldTime() - this.previousWorldTime);
            this.previousWorldTime = PlayerManager.this.theWorldServer.getTotalWorldTime();
        }

        public void flagChunkForUpdate(int x, int y, int z) {
            if (this.numBlocksToUpdate == 0) {
                PlayerManager.this.playerInstancesToUpdate.add(this);
            }

            this.flagsYAreasToUpdate |= 1 << (y >> 4);
            if (this.numBlocksToUpdate < 64) {
                short short1 = (short)(x << 12 | z << 8 | y);

                for (int i = 0; i < this.numBlocksToUpdate; i++) {
                    if (this.locationOfBlockChange[i] == short1) {
                        return;
                    }
                }

                this.locationOfBlockChange[this.numBlocksToUpdate++] = short1;
            }
        }

        public void sendToAllPlayersWatchingChunk(Packet thePacket) {
            for (EntityPlayerMP entityplayermp : this.playersWatchingChunk) {
                if (!entityplayermp.loadedChunks.contains(this.chunkCoords)) {
                    entityplayermp.playerNetServerHandler.sendPacket(thePacket);
                }
            }
        }

        public void onUpdate() {
            if (this.numBlocksToUpdate != 0) {
                if (this.numBlocksToUpdate == 1) {
                    int i = (this.locationOfBlockChange[0] >> 12 & 15) + this.chunkCoords.chunkXPos * 16;
                    int j = this.locationOfBlockChange[0] & 255;
                    int k = (this.locationOfBlockChange[0] >> 8 & 15) + this.chunkCoords.chunkZPos * 16;
                    BlockPos blockpos = new BlockPos(i, j, k);
                    this.sendToAllPlayersWatchingChunk(new S23PacketBlockChange(PlayerManager.this.theWorldServer, blockpos));
                    if (PlayerManager.this.theWorldServer.getBlockState(blockpos).getBlock().isFlowerPot()) {
                        this.sendTileToAllPlayersWatchingChunk(PlayerManager.this.theWorldServer.getTileEntity(blockpos));
                    }
                } else if (this.numBlocksToUpdate != 64) {
                    this.sendToAllPlayersWatchingChunk(
                        new S22PacketMultiBlockChange(
                            this.numBlocksToUpdate,
                            this.locationOfBlockChange,
                            PlayerManager.this.theWorldServer.getChunkFromChunkCoords(this.chunkCoords.chunkXPos, this.chunkCoords.chunkZPos)
                        )
                    );

                    for (int i2 = 0; i2 < this.numBlocksToUpdate; i2++) {
                        int i1 = (this.locationOfBlockChange[i2] >> 12 & 15) + this.chunkCoords.chunkXPos * 16;
                        int k1 = this.locationOfBlockChange[i2] & 255;
                        int k2 = (this.locationOfBlockChange[i2] >> 8 & 15) + this.chunkCoords.chunkZPos * 16;
                        BlockPos blockpos1 = new BlockPos(i1, k1, k2);
                        if (PlayerManager.this.theWorldServer.getBlockState(blockpos1).getBlock().isFlowerPot()) {
                            this.sendTileToAllPlayersWatchingChunk(PlayerManager.this.theWorldServer.getTileEntity(blockpos1));
                        }
                    }
                } else {
                    int l1 = this.chunkCoords.chunkXPos * 16;
                    int j2 = this.chunkCoords.chunkZPos * 16;
                    this.sendToAllPlayersWatchingChunk(
                        new S21PacketChunkData(
                            PlayerManager.this.theWorldServer.getChunkFromChunkCoords(this.chunkCoords.chunkXPos, this.chunkCoords.chunkZPos),
                            false,
                            this.flagsYAreasToUpdate
                        )
                    );

                    for (int l = 0; l < 16; l++) {
                        if ((this.flagsYAreasToUpdate & 1 << l) != 0) {
                            int l2 = l << 4;

                            for (TileEntity tileentity : PlayerManager.this.theWorldServer.getTileEntitiesIn(l1, l2, j2, l1 + 16, l2 + 16, j2 + 16)) {
                                this.sendTileToAllPlayersWatchingChunk(tileentity);
                            }
                        }
                    }
                }

                this.numBlocksToUpdate = 0;
                this.flagsYAreasToUpdate = 0;
            }
        }

        private void sendTileToAllPlayersWatchingChunk(TileEntity theTileEntity) {
            if (theTileEntity != null) {
                Packet packet = theTileEntity.getDescriptionPacket();
                if (packet != null) {
                    this.sendToAllPlayersWatchingChunk(packet);
                }
            }
        }
    }
}
