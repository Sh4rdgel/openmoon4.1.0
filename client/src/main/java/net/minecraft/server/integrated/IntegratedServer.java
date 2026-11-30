package net.minecraft.server.integrated;

import com.google.common.collect.Lists;
import com.google.common.util.concurrent.Futures;
import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.GuiConnectingConnectEvent;
import java.io.File;
import java.io.IOException;
import net.minecraft.client.ClientBrandRetriever;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ThreadLanServerPing;
import net.minecraft.command.ServerCommandManager;
import net.minecraft.crash.CrashReport;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.PacketThreadUtil;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.profiler.PlayerUsageSnooper;
import net.minecraft.server.MinecraftServer;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.CryptManager;
import net.minecraft.util.HttpUtil$1;
import net.minecraft.util.Util;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import net.minecraft.world.WorldManager;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldServerMulti;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldType;
import net.minecraft.world.demo.DemoWorldServer;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.WorldInfo;
import net.optifine.ClearWater;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class IntegratedServer extends MinecraftServer {
    private static final Logger logger = LogManager.getLogger();
    private final Minecraft mc;
    private final WorldSettings theWorldSettings;
    private boolean isGamePaused;
    private boolean isPublic;
    private ThreadLanServerPing lanServerPing;
    private long ticksSaveLast = 0L;
    public World difficultyUpdateWorld = null;
    public BlockPos difficultyUpdatePos = null;
    public DifficultyInstance difficultyLast = null;

    public IntegratedServer(Minecraft mcIn) {
        super(mcIn.getProxy(), new File(mcIn.mcDataDir, USER_CACHE_FILE.getName()));
        this.mc = mcIn;
        this.theWorldSettings = null;
    }

    public IntegratedServer(Minecraft mcIn, String folderName, String worldName, WorldSettings settings) {
        super(new File(mcIn.mcDataDir, "saves"), mcIn.getProxy(), new File(mcIn.mcDataDir, USER_CACHE_FILE.getName()));
        this.setServerOwner(mcIn.getSession().getUsername());
        this.setFolderName(folderName);
        this.setWorldName(worldName);
        this.setDemo(mcIn.isDemo());
        this.canCreateBonusChest(settings.isBonusChestEnabled());
        this.setBuildLimit(256);
        this.setConfigManager(new IntegratedPlayerList(this));
        this.mc = mcIn;
        this.theWorldSettings = this.allowSpawnMonsters() ? DemoWorldServer.demoWorldSettings : settings;
        ISaveHandler saveHandler = this.getActiveAnvilConverter().getSaveLoader(folderName, false);
        WorldInfo worldInfo = saveHandler.loadWorldInfo();
        if (worldInfo != null) {
            NBTTagCompound playerNbt = worldInfo.getPlayerNBTTagCompound();
            if (playerNbt != null && playerNbt.hasKey("Dimension")) {
                PacketThreadUtil.lastDimensionId = playerNbt.getInteger("Dimension");
                this.mc.loadingScreen.setLoadingProgress(-1);
            }
        }
    }

    @Override
    public ServerCommandManager createNewCommandManager() {
        return new IntegratedServerCommandManager();
    }

    @Override
    public void loadAllWorlds(String saveName, String worldNameIn, long seed, WorldType type, String worldNameIn2) {
        this.convertMapIfNeeded(saveName);
        this.worldServers = new WorldServer[3];
        this.timeOfLastDimensionTick = new long[this.worldServers.length][100];
        ISaveHandler isavehandler = this.getActiveAnvilConverter().getSaveLoader(saveName, true);
        this.setResourcePackFromWorld(this.getFolderName(), isavehandler);
        WorldInfo worldinfo = isavehandler.loadWorldInfo();
        if (worldinfo == null) {
            worldinfo = new WorldInfo(this.theWorldSettings, worldNameIn);
        } else {
            worldinfo.setWorldName(worldNameIn);
        }

        for (int i = 0; i < this.worldServers.length; i++) {
            byte dimensionId = 0;
            if (i == 1) {
                dimensionId = -1;
            }

            if (i == 2) {
                dimensionId = 1;
            }

            if (i == 0) {
                if (this.allowSpawnMonsters()) {
                    this.worldServers[i] = (WorldServer)new DemoWorldServer(this, isavehandler, worldinfo, dimensionId, this.theProfiler).init();
                } else {
                    this.worldServers[i] = (WorldServer)new WorldServer(this, isavehandler, worldinfo, dimensionId, this.theProfiler).init();
                }

                this.worldServers[i].initialize(this.theWorldSettings);
            } else {
                this.worldServers[i] = (WorldServer)new WorldServerMulti(this, isavehandler, dimensionId, this.worldServers[0], this.theProfiler).init();
            }

            this.worldServers[i].addWorldAccess(new WorldManager(this, this.worldServers[i]));
        }

        this.getConfigurationManager().setPlayerManager(this.worldServers);
        if (this.worldServers[0].getWorldInfo().getDifficulty() == null) {
            this.setDifficultyForAllWorlds(this.mc.gameSettings.difficulty);
        }

        this.initialWorldChunkLoad();
    }

    @Override
    public boolean startServer() throws IOException {
        MoonClass_ah.aJ().aj().publish(new GuiConnectingConnectEvent("Singleplayer", true));
        logger.info("Starting integrated minecraft server version 1.9");
        this.setOnlineMode(true);
        this.setCanSpawnAnimals(true);
        this.setCanSpawnNPCs(true);
        this.setAllowPvp(true);
        this.setAllowFlight(true);
        logger.info("Generating keypair");
        this.setKeyPair(CryptManager.generateKeyPair());
        this.loadAllWorlds(
            this.getFolderName(),
            this.getWorldName(),
            this.theWorldSettings.getSeed(),
            this.theWorldSettings.getTerrainType(),
            this.theWorldSettings.getWorldName()
        );
        this.setMOTD(this.getServerOwner() + " - " + this.worldServers[0].getWorldInfo().getWorldName());
        return true;
    }

    @Override
    public void tick() {
        this.onTick();
        boolean flag = this.isGamePaused;
        this.isGamePaused = Minecraft.getMinecraft().getNetHandler() != null && Minecraft.getMinecraft().isConnectedToRealms();
        if (!flag && this.isGamePaused) {
            logger.info("Saving and pausing game...");
            this.getConfigurationManager().saveAllPlayerData();
            this.saveAllWorlds(false);
        }

        if (this.isGamePaused) {
            synchronized (this.futureTaskQueue) {
                while (!this.futureTaskQueue.isEmpty()) {
                    Util.runTask(this.futureTaskQueue.poll(), logger);
                }
            }
        } else {
            super.tick();
            if (this.mc.gameSettings.renderDistanceChunks != this.getConfigurationManager().getViewDistance()) {
                logger.info(
                    "Changing view distance to {}, from {}", this.mc.gameSettings.renderDistanceChunks, this.getConfigurationManager().getViewDistance()
                );
                this.getConfigurationManager().setViewDistance(this.mc.gameSettings.renderDistanceChunks);
            }

            if (this.mc.theWorld != null) {
                WorldInfo worldinfo1 = this.worldServers[0].getWorldInfo();
                WorldInfo worldinfo = this.mc.theWorld.getWorldInfo();
                if (!worldinfo1.isDifficultyLocked() && worldinfo.getDifficulty() != worldinfo1.getDifficulty()) {
                    logger.info("Changing difficulty to {}, from {}", worldinfo.getDifficulty(), worldinfo1.getDifficulty());
                    this.setDifficultyForAllWorlds(worldinfo.getDifficulty());
                } else if (worldinfo.isDifficultyLocked() && !worldinfo1.isDifficultyLocked()) {
                    logger.info("Locking difficulty to {}", new Object[]{worldinfo.getDifficulty()});

                    for (WorldServer worldserver : this.worldServers) {
                        if (worldserver != null) {
                            worldserver.getWorldInfo().setDifficultyLocked(true);
                        }
                    }
                }
            }
        }
    }

    @Override
    public boolean canStructuresSpawn() {
        return false;
    }

    @Override
    public WorldSettings.GameType getGameType() {
        return this.theWorldSettings.getGameType();
    }

    @Override
    public EnumDifficulty getDifficulty() {
        return this.mc.theWorld == null ? this.mc.gameSettings.difficulty : this.mc.theWorld.getWorldInfo().getDifficulty();
    }

    @Override
    public boolean isHardcore() {
        return this.theWorldSettings.getHardcoreEnabled();
    }

    @Override
    public boolean shouldBroadcastRconToOps() {
        return true;
    }

    @Override
    public boolean shouldBroadcastConsoleToOps() {
        return true;
    }

    @Override
    public void saveAllWorlds(boolean dontLog) {
        if (dontLog) {
            int ticks = this.getTickCounter();
            int autoSaveTicks = this.mc.gameSettings.ofAutoSaveTicks;
            if (ticks < this.ticksSaveLast + autoSaveTicks) {
                return;
            }

            this.ticksSaveLast = ticks;
        }

        super.saveAllWorlds(dontLog);
    }

    @Override
    public File getDataDirectory() {
        return this.mc.mcDataDir;
    }

    @Override
    public boolean isDedicatedServer() {
        return false;
    }

    @Override
    public boolean shouldUseNativeTransport() {
        return false;
    }

    @Override
    public void finalTick(CrashReport report) {
        this.mc.crashed(report);
    }

    @Override
    public CrashReport addServerInfoToCrashReport(CrashReport report) {
        report = super.addServerInfoToCrashReport(report);
        report.getCategory().addCrashSectionCallable("Type", () -> "Integrated Server (map_client.txt)");
        report.getCategory()
            .addCrashSectionCallable(
                "Is Modded",
                () -> {
                    String clientBrand = ClientBrandRetriever.getClientModName();
                    if (!clientBrand.equals("vanilla")) {
                        return "Definitely; Client brand changed to '" + clientBrand + "'";
                    }

                    clientBrand = this.getServerModName();
                    return !clientBrand.equals("vanilla")
                        ? "Definitely; Server brand changed to '" + clientBrand + "'"
                        : (
                            Minecraft.class.getSigners() == null
                                ? "Very likely; Jar signature invalidated"
                                : "Probably not. Jar signature remains and both client + server brands are untouched."
                        );
                }
            );
        return report;
    }

    @Override
    public void setDifficultyForAllWorlds(EnumDifficulty difficulty) {
        super.setDifficultyForAllWorlds(difficulty);
        if (this.mc.theWorld != null) {
            this.mc.theWorld.getWorldInfo().setDifficulty(difficulty);
        }
    }

    @Override
    public void addServerStatsToSnooper(PlayerUsageSnooper playerSnooper) {
        super.addServerStatsToSnooper(playerSnooper);
        playerSnooper.addClientStat("snooper_partner", this.mc.getPlayerUsageSnooper().getUniqueID());
    }

    @Override
    public boolean isSnooperEnabled() {
        return Minecraft.getMinecraft().isSnooperEnabled();
    }

    @Override
    public String shareToLAN(WorldSettings.GameType type, boolean allowCheats) {
        try {
            int i = -1;

            try {
                i = HttpUtil$1.aBh();
            } catch (IOException portException) {
            }

            if (i <= 0) {
                i = 25564;
            }

            this.getNetworkSystem().addLanEndpoint(null, i);
            logger.info("Started on " + i);
            this.isPublic = true;
            this.lanServerPing = new ThreadLanServerPing(this.getMOTD(), i + "");
            this.lanServerPing.start();
            this.getConfigurationManager().setGameType(type);
            this.getConfigurationManager().setCommandsAllowedForAll(allowCheats);
            return i + "";
        } catch (IOException ioexception) {
            return null;
        }
    }

    @Override
    public void stopServer() {
        super.stopServer();
        if (this.lanServerPing != null) {
            this.lanServerPing.interrupt();
            this.lanServerPing = null;
        }
    }

    @Override
    public void systemExitNow() {
        if (this.getAllowNether()) {
            Futures.getUnchecked(this.addScheduledTask(() -> {
                for (EntityPlayerMP player : Lists.newArrayList(this.getConfigurationManager().getPlayerList())) {
                    this.getConfigurationManager().playerLoggedOut(player);
                }
            }));
        }

        super.systemExitNow();
        if (this.lanServerPing != null) {
            this.lanServerPing.interrupt();
            this.lanServerPing = null;
        }
    }

    public void setStaticInstance() {
        this.refreshStatusNextTick();
    }

    public boolean canStructuresSpawn_2() {
        return this.isPublic;
    }

    @Override
    public void setGameType(WorldSettings.GameType gameMode) {
        this.getConfigurationManager().setGameType(gameMode);
    }

    @Override
    public boolean isCommandBlockEnabled() {
        return true;
    }

    @Override
    public int getOpPermissionLevel() {
        return 4;
    }

    private void onTick() {
        for (WorldServer worldServer : this.worldServers) {
            this.onTick(worldServer);
        }
    }

    public DifficultyInstance getDifficultyAsync(World world, BlockPos pos) {
        this.difficultyUpdateWorld = world;
        this.difficultyUpdatePos = pos;
        return this.difficultyLast;
    }

    private void onTick(WorldServer id) {
        if (!Config.isCustomEntityModels()) {
            this.fixWorldTime(id);
        }

        if (!Config.isWaterParticles()) {
            this.fixWorldWeather(id);
        }

        if (Config.waterOpacityChanged) {
            Config.waterOpacityChanged = false;
            ClearWater.updateWaterOpacity(Config.getGameSettings(), id);
        }

        if (this.difficultyUpdateWorld == id && this.difficultyUpdatePos != null) {
            this.difficultyLast = id.getDifficultyForLocation(this.difficultyUpdatePos);
            this.difficultyUpdateWorld = null;
            this.difficultyUpdatePos = null;
        }
    }

    private void fixWorldWeather(WorldServer worldServer) {
        WorldInfo worldInfo = worldServer.getWorldInfo();
        if (worldInfo.isRaining() || worldInfo.isThundering()) {
            worldInfo.setRainTime(0);
            worldInfo.setRaining(false);
            worldServer.setRainStrength(0.0F);
            worldInfo.setThunderTime(0);
            worldInfo.setThundering(false);
            worldServer.setThunderStrength(0.0F);
            this.getConfigurationManager().sendPacketToAllPlayers(new S2BPacketChangeGameState(2, 0.0F));
            this.getConfigurationManager().sendPacketToAllPlayers(new S2BPacketChangeGameState(7, 0.0F));
            this.getConfigurationManager().sendPacketToAllPlayers(new S2BPacketChangeGameState(8, 0.0F));
        }
    }

    private void fixWorldTime(WorldServer worldServer) {
        WorldInfo worldInfo = worldServer.getWorldInfo();
        if (worldInfo.getGameType().getID() == 1) {
            long worldTime = worldServer.getWorldTime();
            long timeOfDay = worldTime % 24000L;
            if (Config.isBetterGrassFancy()) {
                if (timeOfDay <= 1000L) {
                    worldServer.setWorldTime(worldTime - timeOfDay + 1001L);
                }

                if (timeOfDay >= 11000L) {
                    worldServer.setWorldTime(worldTime - timeOfDay + 24001L);
                }
            }

            if (Config.isTimeDayOnly()) {
                if (timeOfDay <= 14000L) {
                    worldServer.setWorldTime(worldTime - timeOfDay + 14001L);
                }

                if (timeOfDay >= 22000L) {
                    worldServer.setWorldTime(worldTime - timeOfDay + 24000L + 14001L);
                }
            }
        }
    }
}
