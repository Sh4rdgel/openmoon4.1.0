package net.minecraft.client.entity;

import com.mojang.authlib.GameProfile;
import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.ivEvent2;
import com.moon.client.module.impl.visual.CapesModule;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.ImageBufferDownload;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StringUtils;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraft.world.WorldSettings;
import net.optifine.player.CapeUtils;
import net.optifine.player.PlayerConfigurations;

public abstract class AbstractClientPlayer extends EntityPlayer {
    private static final ResourceLocation TEXTURE_ELYTRA = new ResourceLocation("textures/moon/cape/cape.png");
    private NetworkPlayerInfo playerInfo;
    private NetworkPlayerInfo currentPlayerInfo;
    private NetHandlerPlayClient currentPlayerInfoHandler;
    private long currentPlayerInfoGeneration;
    private ResourceLocation locationOfCape = null;
    private long reloadCapeTimeMs = 0L;
    private boolean elytraOfCape = false;
    private String nameClear = null;
    private CapesModule moduleCapes;

    public AbstractClientPlayer(World worldIn, GameProfile playerProfile) {
        super(worldIn, playerProfile);
        this.nameClear = playerProfile.getName();
        if (this.nameClear != null && !this.nameClear.isEmpty()) {
            this.nameClear = StringUtils.stripControlCodes(this.nameClear);
        }

        CapeUtils.downloadCape(this);
        PlayerConfigurations.getPlayerConfiguration(this);
    }

    public static ThreadDownloadImageData a(ResourceLocation resourceLocationIn, String username) {
        TextureManager texturemanager = Minecraft.getMinecraft().getTextureManager();
        ITextureObject itextureobject = texturemanager.getTexture(resourceLocationIn);
        if (itextureobject == null) {
            itextureobject = new ThreadDownloadImageData(
                (File)null,
                String.format("https://mc-heads.net/skin/%s", StringUtils.stripControlCodes(username)),
                DefaultPlayerSkin.getDefaultSkin(getOfflineUUID(username)),
                new ImageBufferDownload()
            );
            texturemanager.loadTexture(resourceLocationIn, itextureobject);
        }

        return (ThreadDownloadImageData)itextureobject;
    }

    private static String cB(String urlString) {
        StringBuilder stringbuilder = new StringBuilder();

        try {
            HttpURLConnection connection = (HttpURLConnection)new URL(urlString).openConnection();
            connection.setRequestProperty(
                "User-Agent",
                "Mozilla/5.0 (Windows NT 10.0; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/87.0.4280.88 Safari/537.36 OPR/73.0.3856.284 (Edition avira-2)"
            );
            connection.connect();
            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));

            String line;
            while ((line = reader.readLine()) != null) {
                stringbuilder.append(line).append(System.lineSeparator());
            }

            reader.close();
        } catch (Exception exception) {
            exception.printStackTrace();
        }

        return stringbuilder.toString();
    }

    public static ThreadDownloadImageData getDownloadImageSkin(ResourceLocation resourceLocationIn, String username) {
        TextureManager texturemanager = Minecraft.getMinecraft().getTextureManager();
        ITextureObject itextureobject = texturemanager.getTexture(resourceLocationIn);
        if (itextureobject == null) {
            itextureobject = new ThreadDownloadImageData(
                null,
                String.format("http://skins.minecraft.net/MinecraftSkins/%s.png", StringUtils.stripControlCodes(username)),
                DefaultPlayerSkin.getDefaultSkin(getOfflineUUID(username)),
                new ImageBufferDownload()
            );
            texturemanager.loadTexture(resourceLocationIn, itextureobject);
        }

        return (ThreadDownloadImageData)itextureobject;
    }

    public static ResourceLocation getLocationSkin(String username) {
        return new ResourceLocation("skins/" + StringUtils.stripControlCodes(username));
    }

    public NetworkPlayerInfo KR() {
        NetHandlerPlayClient netHandler = Minecraft.getMinecraft().getNetHandler();
        long generation = NetHandlerPlayClient.Qb();
        if (netHandler != this.currentPlayerInfoHandler || generation != this.currentPlayerInfoGeneration) {
            this.currentPlayerInfo = netHandler.getPlayerInfo(this.getGameProfile().getId());
            this.currentPlayerInfoHandler = netHandler;
            this.currentPlayerInfoGeneration = generation;
        }

        return this.currentPlayerInfo;
    }

    @Override
    public boolean isSpectator() {
        NetworkPlayerInfo networkplayerinfo = this.KR();
        return networkplayerinfo != null && networkplayerinfo.getGameType() == WorldSettings.GameType.SPECTATOR;
    }

    public boolean hasPlayerInfo() {
        return this.getPlayerInfo() != null;
    }

    protected NetworkPlayerInfo getPlayerInfo() {
        if (this.playerInfo == null) {
            this.playerInfo = Minecraft.getMinecraft().getNetHandler().getPlayerInfo(this.getUniqueID());
        }

        return this.playerInfo;
    }

    public boolean isSpectator_2() {
        NetworkPlayerInfo networkplayerinfo = this.getPlayerInfo();
        return networkplayerinfo != null && networkplayerinfo.hasLocationSkin();
    }

    public ResourceLocation getLocationSkin() {
        NetworkPlayerInfo networkplayerinfo = this.getPlayerInfo();
        return networkplayerinfo == null ? DefaultPlayerSkin.getDefaultSkin(this.getUniqueID()) : networkplayerinfo.getLocationSkin();
    }

    public ResourceLocation getLocationCape() {
        if (this.moduleCapes == null) {
            this.moduleCapes = MoonClass_ah.aJ().ak().f(CapesModule.class);
        }

        if (this.moduleCapes.cT() && this.moduleCapes.g(this)) {
            return TEXTURE_ELYTRA;
        }

        if (!Config.isRandomEntities()) {
            return null;
        }

        if (this.reloadCapeTimeMs != 0L && System.currentTimeMillis() > this.reloadCapeTimeMs) {
            CapeUtils.reloadCape(this);
            this.reloadCapeTimeMs = 0L;
        }

        if (this.locationOfCape != null) {
            return this.locationOfCape;
        }

        NetworkPlayerInfo networkplayerinfo = this.getPlayerInfo();
        return networkplayerinfo == null ? null : networkplayerinfo.getLocationCape();
    }

    public String getSkinType() {
        NetworkPlayerInfo networkplayerinfo = this.getPlayerInfo();
        return networkplayerinfo == null ? DefaultPlayerSkin.getSkinType(this.getUniqueID()) : networkplayerinfo.getSkinType();
    }

    public float getFovModifier() {
        float f = 1.0F;
        if (this.capabilities.isFlying) {
            f *= 1.1F;
        }

        IAttributeInstance iattributeinstance = this.getEntityAttribute(SharedMonsterAttributes.movementSpeed);
        double d0 = iattributeinstance.computeValue();
        f = (float)(f * ((d0 / this.capabilities.getWalkSpeed() + 1.0) / 2.0));
        if (this.capabilities.getWalkSpeed() == 0.0F || Float.isNaN(f) || Float.isInfinite(f)) {
            f = 1.0F;
        }

        if (this.isUsingItem() && this.getItemInUse().getItem() == Items.bow) {
            int i = this.getItemInUseDuration();
            float f1 = i / 20.0F;
            if (f1 > 1.0F) {
                f1 = 1.0F;
            } else {
                f1 *= f1;
            }

            f *= 1.0F - f1 * 0.15F;
        }

        return f;
    }

    public String getNameClear() {
        return this.nameClear;
    }

    public ResourceLocation getLocationOfCape() {
        return this.locationOfCape;
    }

    public void setLocationOfCape(ResourceLocation capeResourceLocation) {
        this.locationOfCape = capeResourceLocation;
    }

    public boolean hasElytraCape() {
        ResourceLocation resourcelocation = this.getLocationCape();
        return resourcelocation != null && (resourcelocation != this.locationOfCape || this.elytraOfCape);
    }

    public boolean isElytraOfCape() {
        return this.elytraOfCape;
    }

    public void setElytraOfCape(boolean elytraCape) {
        this.elytraOfCape = elytraCape;
    }

    public long getReloadCapeTimeMs() {
        return this.reloadCapeTimeMs;
    }

    public void setReloadCapeTimeMs(long reloadTimeMs) {
        this.reloadCapeTimeMs = reloadTimeMs;
    }

    @Override
    public Vec3 getLook(float partialTicks) {
        if (this instanceof EntityPlayerSP entityplayersp) {
            float pitch = entityplayersp.rotationPitch;
            float yaw = entityplayersp.rotationYaw;
            ivEvent2 event = new ivEvent2(yaw, pitch);
            MoonClass_ah.aJ().aj().publish(event);
            if (partialTicks == 1.0F) {
                return this.getVectorForRotation(event.pitch(), event.yaw());
            }

            float interpPitch = entityplayersp.lastReportedPitch + (event.pitch() - entityplayersp.lastReportedPitch) * partialTicks;
            float interpYaw = entityplayersp.lastReportedYaw + (event.yaw() - entityplayersp.lastReportedYaw) * partialTicks;
            return this.getVectorForRotation(interpPitch, interpYaw);
        } else {
            return this.getVectorForRotation(this.rotationPitch, this.rotationYaw);
        }
    }
}
