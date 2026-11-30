package net.minecraft.client.renderer.texture;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.Map.Entry;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.StitcherException;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import net.minecraft.client.resources.data.TextureMetadataSection;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.src.Config;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import net.optifine.BetterGrass;
import net.optifine.ConnectedTextures;
import net.optifine.CustomItems;
import net.optifine.EmissiveTextures;
import net.optifine.SmartAnimations;
import net.optifine.shaders.ShadersTex;
import net.optifine.util.CounterInt;
import net.optifine.util.TextureUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TextureMap extends AbstractTexture implements ITickableTextureObject {
    private static final boolean ENABLE_SKIP = Boolean.parseBoolean(System.getProperty("fml.skipFirstTextureLoad", "true"));
    private static final Logger logger = LogManager.getLogger();
    public static final ResourceLocation LOCATION_MISSING_TEXTURE = new ResourceLocation("missingno");
    public static final ResourceLocation locationBlocksTexture = new ResourceLocation("textures/atlas/blocks.png");
    private final List<TextureAtlasSprite> listAnimatedSprites;
    private final Map<String, TextureAtlasSprite> mapRegisteredSprites;
    private final Map<String, TextureAtlasSprite> mapUploadedSprites;
    private final String basePath;
    private final IIconCreator iconCreator;
    private int mipmapLevels;
    private final TextureAtlasSprite missingImage;
    private boolean skipFirst = false;
    private TextureAtlasSprite[] iconGrid = null;
    private int iconGridSize = -1;
    private int iconGridCountX = -1;
    private int iconGridCountY = -1;
    private double iconGridSizeU = -1.0;
    private double iconGridSizeV = -1.0;
    private final CounterInt counterIndexInMap = new CounterInt(0);
    public int atlasWidth = 0;
    public int atlasHeight = 0;
    private int countAnimationsActive;
    private int frameCountAnimations;

    public TextureMap(String p_i46099_1_) {
        this(p_i46099_1_, null);
    }

    public TextureMap(String basePathIn, boolean skipFirstIn) {
        this(basePathIn, null, skipFirstIn);
    }

    public TextureMap(String p_i46100_1_, IIconCreator iconCreatorIn) {
        this(p_i46100_1_, iconCreatorIn, false);
    }

    public TextureMap(String basePathIn, IIconCreator iconCreatorIn, boolean skipFirstIn) {
        this.listAnimatedSprites = Lists.newArrayList();
        this.mapRegisteredSprites = Maps.newHashMap();
        this.mapUploadedSprites = Maps.newHashMap();
        this.missingImage = new TextureAtlasSprite("missingno");
        this.basePath = basePathIn;
        this.iconCreator = iconCreatorIn;
        this.skipFirst = skipFirstIn && ENABLE_SKIP;
    }

    private void initMissingImage() {
        int minSize = this.getMinSpriteSize();
        int[] aint = this.getMissingImageData(minSize);
        this.missingImage.setIconHeight(minSize);
        this.missingImage.setAnimationIndex(minSize);
        int[][] aint1 = new int[this.mipmapLevels + 1][];
        aint1[0] = aint;
        this.missingImage.setFramesTextureData(Lists.newArrayList(new int[][][]{aint1}));
        this.missingImage.setIndexInMap(this.counterIndexInMap.getValue());
    }

    @Override
    public void loadTexture(IResourceManager resourceManager) throws IOException {
        if (this.iconCreator != null) {
            this.loadSprites(resourceManager, this.iconCreator);
        }
    }

    public void loadSprites(IResourceManager resourceManager, IIconCreator p_174943_2_) {
        this.mapRegisteredSprites.clear();
        this.counterIndexInMap.reset();
        p_174943_2_.registerSprites(this);
        if (this.mipmapLevels >= 4) {
            this.mipmapLevels = this.detectMaxMipmapLevel(this.mapRegisteredSprites, resourceManager);
            Config.log("Mipmap levels: " + this.mipmapLevels);
        }

        this.initMissingImage();
        this.deleteGlTexture();
        this.loadTextureAtlas(resourceManager);
    }

    public void loadTextureAtlas(IResourceManager resourceManager) {
        Config.warn("Multitexture: " + Config.isAntialiasingConfigured());
        if (Config.isAntialiasingConfigured()) {
            for (TextureAtlasSprite textureatlassprite1 : this.mapUploadedSprites.values()) {
                textureatlassprite1.deleteSpriteTexture();
            }
        }

        ConnectedTextures.updateIcons(this);
        CustomItems.updateIcons(this);
        BetterGrass.updateIcons(this);
        int i = TextureUtils.getGLMaximumTextureSize();
        Stitcher stitcher = new Stitcher(i, i, true, 0, this.mipmapLevels);
        this.mapUploadedSprites.clear();
        this.listAnimatedSprites.clear();
        int j = Integer.MAX_VALUE;
        int k = this.getMinSpriteSize();
        this.iconGridSize = k;
        int i2 = 1 << this.mipmapLevels;
        int customLoadedCount = 0;
        int customSkippedCount = 0;

        for (Entry entry : this.mapRegisteredSprites.entrySet()) {
            if (!this.skipFirst) {
                TextureAtlasSprite textureatlassprite = (TextureAtlasSprite)entry.getValue();
                ResourceLocation resourcelocation = new ResourceLocation(textureatlassprite.getIconName());
                ResourceLocation resourcelocation1 = this.completeResourceLocation(resourcelocation, 0);
                textureatlassprite.updateIndexInMap(this.counterIndexInMap);
                if (textureatlassprite.hasCustomLoader(resourceManager, resourcelocation)) {
                    if (!textureatlassprite.load(resourceManager, resourcelocation)) {
                        j = Math.min(j, Math.min(textureatlassprite.getIconWidth(), textureatlassprite.getIconHeight()));
                        stitcher.addSprite(textureatlassprite);
                        Config.dbg("Custom loader (skipped): " + textureatlassprite);
                        customSkippedCount++;
                    }

                    Config.dbg("Custom loader: " + textureatlassprite);
                    customLoadedCount++;
                } else {
                    try {
                        IResource iresource = resourceManager.getResource(resourcelocation1);
                        BufferedImage[] abufferedimage = new BufferedImage[1 + this.mipmapLevels];
                        abufferedimage[0] = TextureUtil.readBufferedImage(iresource.getInputStream());
                        int l = abufferedimage[0].getWidth();
                        int i1 = abufferedimage[0].getHeight();
                        if (l < 1 || i1 < 1) {
                            Config.error("Invalid sprite size: " + textureatlassprite);
                            continue;
                        }

                        if (l < k || this.mipmapLevels > 0) {
                            int scaledWidth = this.mipmapLevels > 0 ? TextureUtils.scaleToGrid(l, k) : TextureUtils.scaleToMin(l, k);
                            if (scaledWidth != l) {
                                if (!TextureUtils.isPowerOfTwo(l)) {
                                    Config.log("Scaled non power of 2: " + textureatlassprite.getIconName() + ", " + l + " -> " + scaledWidth);
                                } else {
                                    Config.log("Scaled too small texture: " + textureatlassprite.getIconName() + ", " + l + " -> " + scaledWidth);
                                }

                                int scaledHeight = i1 * scaledWidth / l;
                                abufferedimage[0] = TextureUtils.scaleImage(abufferedimage[0], scaledWidth);
                            }
                        }

                        TextureMetadataSection texturemetadatasection = iresource.getMetadata("texture");
                        if (texturemetadatasection != null) {
                            List list = texturemetadatasection.getListMipmaps();
                            if (!list.isEmpty()) {
                                int baseWidth = abufferedimage[0].getWidth();
                                int baseHeight = abufferedimage[0].getHeight();
                                if (MathHelper.roundUpToPowerOfTwo(baseWidth) != baseWidth || MathHelper.roundUpToPowerOfTwo(baseHeight) != baseHeight) {
                                    throw new RuntimeException("Unable to load extra miplevels, source-texture is not power of two");
                                }
                            }

                            for (int mipLevel : (Iterable<Integer>)(Object)list) {
                                if (mipLevel > 0 && mipLevel < abufferedimage.length - 1 && abufferedimage[mipLevel] == null) {
                                    ResourceLocation resourcelocation2 = this.completeResourceLocation(resourcelocation, mipLevel);

                                    try {
                                        abufferedimage[mipLevel] = TextureUtil.readBufferedImage(resourceManager.getResource(resourcelocation2).getInputStream());
                                    } catch (IOException ioexception) {
                                        logger.error("Unable to load miplevel {} from: {}", mipLevel, resourcelocation2, ioexception);
                                    }
                                }
                            }
                        }

                        AnimationMetadataSection animationmetadatasection = iresource.getMetadata("animation");
                        textureatlassprite.loadSprite(abufferedimage, animationmetadatasection);
                    } catch (RuntimeException runtimeexception) {
                        logger.error("Unable to parse metadata from " + resourcelocation1, runtimeexception);
                        continue;
                    } catch (IOException ioexception1) {
                        logger.error("Using missing texture, unable to load " + resourcelocation1 + ", " + ioexception1.getClass().getName());
                        continue;
                    }

                    j = Math.min(j, Math.min(textureatlassprite.getIconWidth(), textureatlassprite.getIconHeight()));
                    int l1 = Math.min(Integer.lowestOneBit(textureatlassprite.getIconWidth()), Integer.lowestOneBit(textureatlassprite.getIconHeight()));
                    if (l1 < i2) {
                        logger.warn(
                            "Texture {} with size {}x{} limits mip level from {} to {}",
                            resourcelocation1,
                            textureatlassprite.getIconWidth(),
                            textureatlassprite.getIconHeight(),
                            MathHelper.calculateLogBaseTwo(i2),
                            MathHelper.calculateLogBaseTwo(l1)
                        );
                        i2 = l1;
                    }

                    stitcher.addSprite(textureatlassprite);
                }
                continue;
            }
            break;
        }

        if (customLoadedCount > 0) {
            Config.warn("Custom loader sprites: " + customLoadedCount);
        }

        if (customSkippedCount > 0) {
            Config.warn("Custom loader sprites (skipped): " + customSkippedCount);
        }

        int j1 = Math.min(j, i2);
        int k1 = MathHelper.calculateLogBaseTwo(j1);
        if (k1 < 0) {
            k1 = 0;
        }

        if (k1 < this.mipmapLevels) {
            logger.warn("{}: dropping miplevel from {} to {}, because of minimum power of two: {}", this.basePath, this.mipmapLevels, k1, j1);
            this.mipmapLevels = k1;
        }

        for (TextureAtlasSprite textureatlassprite3 : this.mapRegisteredSprites.values()) {
            if (this.skipFirst) {
                break;
            }

            try {
                textureatlassprite3.generateMipmaps(this.mipmapLevels);
            } catch (Throwable throwable1) {
                CrashReport crashreport = CrashReport.makeCrashReport(throwable1, "Applying mipmap");
                CrashReportCategory crashreportcategory = crashreport.makeCategory("Sprite being mipmapped");
                crashreportcategory.addCrashSectionCallable("Sprite name", () -> textureatlassprite3.getIconName());
                crashreportcategory.addCrashSectionCallable("Sprite size", () -> textureatlassprite3.getIconWidth() + " x " + textureatlassprite3.getIconHeight());
                crashreportcategory.addCrashSectionCallable("Sprite frames", () -> textureatlassprite3.getFrameCount() + " frames");
                crashreportcategory.addCrashSection("Mipmap levels", this.mipmapLevels);
                throw new ReportedException(crashreport);
            }
        }

        this.missingImage.generateMipmaps(this.mipmapLevels);
        stitcher.addSprite(this.missingImage);
        this.skipFirst = false;

        try {
            stitcher.doStitch();
        } catch (StitcherException stitcherexception) {
            throw stitcherexception;
        }

        logger.info("Created: {}x{} {}-atlas", stitcher.getCurrentWidth(), stitcher.getCurrentHeight(), this.basePath);
        if (Config.isShowGlErrors()) {
            ShadersTex.allocateTextureMap(this.getGlTextureId(), this.mipmapLevels, stitcher.getCurrentWidth(), stitcher.getCurrentHeight(), stitcher, this);
        } else {
            TextureUtil.allocateTextureImpl(this.getGlTextureId(), this.mipmapLevels, stitcher.getCurrentWidth(), stitcher.getCurrentHeight());
        }

        HashMap missingSprites = Maps.newHashMap(this.mapRegisteredSprites);

        for (TextureAtlasSprite textureatlassprite2 : stitcher.getStichSlots()) {
            String s = textureatlassprite2.getIconName();
            missingSprites.remove(s);
            this.mapUploadedSprites.put(s, textureatlassprite2);

            try {
                if (Config.isShowGlErrors()) {
                    ShadersTex.uploadTexSubForLoadAtlas(
                        this,
                        textureatlassprite2.getIconName(),
                        textureatlassprite2.getFrameTextureData(0),
                        textureatlassprite2.getIconWidth(),
                        textureatlassprite2.getIconHeight(),
                        textureatlassprite2.getOriginX(),
                        textureatlassprite2.getOriginY(),
                        false,
                        false
                    );
                } else {
                    TextureUtil.uploadTextureMipmap(
                        textureatlassprite2.getFrameTextureData(0), textureatlassprite2.getIconWidth(), textureatlassprite2.getIconHeight(), textureatlassprite2.getOriginX(), textureatlassprite2.getOriginY(), false, false
                    );
                }
            } catch (Throwable throwable) {
                CrashReport crashreport1 = CrashReport.makeCrashReport(throwable, "Stitching texture atlas");
                CrashReportCategory crashreportcategory1 = crashreport1.makeCategory("Texture being stitched together");
                crashreportcategory1.addCrashSection("Atlas path", this.basePath);
                crashreportcategory1.addCrashSection("Sprite", textureatlassprite2);
                throw new ReportedException(crashreport1);
            }

            if (textureatlassprite2.hasAnimationMetadata()) {
                textureatlassprite2.setIconWidth(this.listAnimatedSprites.size());
                this.listAnimatedSprites.add(textureatlassprite2);
            }
        }

        for (TextureAtlasSprite missingSprite : (Iterable<TextureAtlasSprite>)(Object)missingSprites.values()) {
            missingSprite.copyFrom(this.missingImage);
        }

        Config.log("Animated sprites: " + this.listAnimatedSprites.size());
        if (Config.isAntialiasingConfigured()) {
            int sheetWidth = stitcher.getCurrentWidth();
            int sheetHeight = stitcher.getCurrentHeight();

            for (TextureAtlasSprite stitchedSprite : stitcher.getStichSlots()) {
                stitchedSprite.sheetWidth = sheetWidth;
                stitchedSprite.sheetHeight = sheetHeight;
                stitchedSprite.mipmapLevels = this.mipmapLevels;
                TextureAtlasSprite spriteSingle = stitchedSprite.spriteSingle;
                if (spriteSingle != null) {
                    if (spriteSingle.getIconWidth() <= 0) {
                        spriteSingle.setIconHeight(stitchedSprite.getIconWidth());
                        spriteSingle.setAnimationIndex(stitchedSprite.getIconHeight());
                        spriteSingle.initSprite(stitchedSprite.getIconWidth(), stitchedSprite.getIconHeight(), 0, 0, false);
                        spriteSingle.resetSprite();
                        List framesData = stitchedSprite.getFramesTextureData();
                        spriteSingle.setFramesTextureData(framesData);
                        spriteSingle.setAnimationMetadata(stitchedSprite.getAnimationMetadata());
                    }

                    spriteSingle.sheetWidth = sheetWidth;
                    spriteSingle.sheetHeight = sheetHeight;
                    spriteSingle.mipmapLevels = this.mipmapLevels;
                    spriteSingle.setIconWidth(stitchedSprite.getAnimationIndex());
                    stitchedSprite.bindSpriteTexture();
                    boolean blur = false;
                    boolean clamp = true;

                    try {
                        TextureUtil.uploadTextureMipmap(
                            spriteSingle.getFrameTextureData(0), spriteSingle.getIconWidth(), spriteSingle.getIconHeight(), spriteSingle.getOriginX(), spriteSingle.getOriginY(), blur, clamp
                        );
                    } catch (Exception exception) {
                        Config.warn("Error uploading sprite single: " + spriteSingle + ", parent: " + stitchedSprite);
                        exception.printStackTrace();
                    }
                }
            }

            Config.getMinecraft().getTextureManager().bindTexture(locationBlocksTexture);
        }

        this.updateIconGrid(stitcher.getCurrentWidth(), stitcher.getCurrentHeight());
        if (Config.equals(System.getProperty("saveTextureMap"), "true")) {
            Config.warn("Exporting texture map: " + this.basePath);
            TextureUtils.saveGlTexture(
                "debug/" + this.basePath.replaceAll("/", "_"), this.getGlTextureId(), this.mipmapLevels, stitcher.getCurrentWidth(), stitcher.getCurrentHeight()
            );
        }
    }

    public ResourceLocation completeResourceLocation(ResourceLocation location) {
        return this.completeResourceLocation(location, 0);
    }

    public ResourceLocation completeResourceLocation(ResourceLocation location, int p_147634_2_) {
        return this.isAbsoluteLocation(location)
            ? new ResourceLocation(location.getResourceDomain(), location.getResourcePath() + ".png")
            : (
                p_147634_2_ == 0
                    ? new ResourceLocation(location.getResourceDomain(), String.format("%s/%s%s", this.basePath, location.getResourcePath(), ".png"))
                    : new ResourceLocation(location.getResourceDomain(), String.format("%s/mipmaps/%s.%d%s", this.basePath, location.getResourcePath(), p_147634_2_, ".png"))
            );
    }

    public TextureAtlasSprite getAtlasSprite(String iconName) {
        TextureAtlasSprite textureatlassprite = this.mapUploadedSprites.get(iconName);
        if (textureatlassprite == null) {
            textureatlassprite = this.missingImage;
        }

        return textureatlassprite;
    }

    public void updateAnimations() {
        boolean hasNormal = false;
        boolean hasSpecular = false;
        TextureUtil.bindTexture(this.getGlTextureId());
        int activeCount = 0;

        for (TextureAtlasSprite textureatlassprite : this.listAnimatedSprites) {
            if (this.isTerrainAnimationActive(textureatlassprite)) {
                textureatlassprite.updateAnimation();
                if (textureatlassprite.isAnimationActive()) {
                    activeCount++;
                }

                if (textureatlassprite.spriteNormal != null) {
                    hasNormal = true;
                }

                if (textureatlassprite.spriteSpecular != null) {
                    hasSpecular = true;
                }
            }
        }

        if (Config.isAntialiasingConfigured()) {
            for (TextureAtlasSprite singleParent : this.listAnimatedSprites) {
                if (this.isTerrainAnimationActive(singleParent)) {
                    TextureAtlasSprite spriteSingle = singleParent.spriteSingle;
                    if (spriteSingle != null) {
                        if (singleParent == TextureUtils.iconClock || singleParent == TextureUtils.iconCompass) {
                            spriteSingle.frameCounter = singleParent.frameCounter;
                        }

                        singleParent.bindSpriteTexture();
                        spriteSingle.updateAnimation();
                        if (spriteSingle.isAnimationActive()) {
                            activeCount++;
                        }
                    }
                }
            }

            TextureUtil.bindTexture(this.getGlTextureId());
        }

        if (Config.isShowGlErrors()) {
            if (hasNormal) {
                TextureUtil.bindTexture(this.getMultiTexID().norm);

                for (TextureAtlasSprite normSprite : this.listAnimatedSprites) {
                    if (normSprite.spriteNormal != null && this.isTerrainAnimationActive(normSprite)) {
                        if (normSprite == TextureUtils.iconClock || normSprite == TextureUtils.iconCompass) {
                            normSprite.spriteNormal.frameCounter = normSprite.frameCounter;
                        }

                        normSprite.spriteNormal.updateAnimation();
                        if (normSprite.spriteNormal.isAnimationActive()) {
                            activeCount++;
                        }
                    }
                }
            }

            if (hasSpecular) {
                TextureUtil.bindTexture(this.getMultiTexID().spec);

                for (TextureAtlasSprite specSprite : this.listAnimatedSprites) {
                    if (specSprite.spriteSpecular != null && this.isTerrainAnimationActive(specSprite)) {
                        if (specSprite == TextureUtils.iconClock || specSprite == TextureUtils.iconCompass) {
                            specSprite.spriteNormal.frameCounter = specSprite.frameCounter;
                        }

                        specSprite.spriteSpecular.updateAnimation();
                        if (specSprite.spriteSpecular.isAnimationActive()) {
                            activeCount++;
                        }
                    }
                }
            }

            if (hasNormal || hasSpecular) {
                TextureUtil.bindTexture(this.getGlTextureId());
            }
        }

        int frameCount = Config.getMinecraft().entityRenderer.frameCount;
        if (frameCount != this.frameCountAnimations) {
            this.countAnimationsActive = activeCount;
            this.frameCountAnimations = frameCount;
        }

        if (SmartAnimations.isActive()) {
            SmartAnimations.resetSpritesRendered();
        }
    }

    public TextureAtlasSprite registerSprite(ResourceLocation location) {
        if (location == null) {
            throw new IllegalArgumentException("Location cannot be null!");
        }

        TextureAtlasSprite textureatlassprite = this.mapRegisteredSprites.get(location.toString());
        if (textureatlassprite == null) {
            textureatlassprite = TextureAtlasSprite.makeAtlasSprite(location);
            this.mapRegisteredSprites.put(location.toString(), textureatlassprite);
            textureatlassprite.updateIndexInMap(this.counterIndexInMap);
            if (Config.isCustomColors()) {
                this.checkEmissive(location, textureatlassprite);
            }
        }

        return textureatlassprite;
    }

    @Override
    public void tick() {
        this.updateAnimations();
    }

    public void setMipmapLevels(int mipmapLevelsIn) {
        this.mipmapLevels = mipmapLevelsIn;
    }

    public TextureAtlasSprite getMissingSprite() {
        return this.missingImage;
    }

    public TextureAtlasSprite getTextureExtry(String name) {
        return this.mapRegisteredSprites.get(name);
    }

    public boolean setTextureEntry(String name, TextureAtlasSprite entry) {
        if (!this.mapRegisteredSprites.containsKey(name)) {
            this.mapRegisteredSprites.put(name, entry);
            entry.updateIndexInMap(this.counterIndexInMap);
            return true;
        } else {
            return false;
        }
    }

    public boolean setTextureEntry(TextureAtlasSprite entry) {
        return this.setTextureEntry(entry.getIconName(), entry);
    }

    public String getBasePath() {
        return this.basePath;
    }

    public int getMipmapLevels() {
        return this.mipmapLevels;
    }

    private boolean isAbsoluteLocation(ResourceLocation loc) {
        String path = loc.getResourcePath();
        return this.isAbsoluteLocationPath(path);
    }

    private boolean isAbsoluteLocationPath(String resPath) {
        String lowerPath = resPath.toLowerCase();
        return lowerPath.startsWith("mcpatcher/") || lowerPath.startsWith("optifine/");
    }

    public TextureAtlasSprite getSpriteSafe(String spriteName) {
        ResourceLocation loc = new ResourceLocation(spriteName);
        return this.mapRegisteredSprites.get(loc.toString());
    }

    public TextureAtlasSprite getRegisteredSprite(ResourceLocation loc) {
        return this.mapRegisteredSprites.get(loc.toString());
    }

    private boolean isTerrainAnimationActive(TextureAtlasSprite sprite) {
        return sprite == TextureUtils.iconWaterStill || sprite == TextureUtils.iconWaterFlow
            ? Config.isTreesSmart()
            : (
                sprite == TextureUtils.iconLavaStill || sprite == TextureUtils.iconLavaFlow
                    ? Config.isGeneratedWater()
                    : (
                        sprite == TextureUtils.iconFireLayer0 || sprite == TextureUtils.iconFireLayer1
                            ? Config.isShaders()
                            : (
                                sprite == TextureUtils.iconPortal
                                    ? Config.isOcclusionAvailable()
                                    : sprite == TextureUtils.iconClock || sprite == TextureUtils.iconCompass || Config.isSunMoonEnabled()
                            )
                    )
            );
    }

    public int getCountRegisteredSprites() {
        return this.counterIndexInMap.nextValue();
    }

    private int detectMaxMipmapLevel(Map spritesMap, IResourceManager resourceManager) {
        int minSize = this.detectMinimumSpriteSize(spritesMap, resourceManager, 20);
        if (minSize < 16) {
            minSize = 16;
        }

        minSize = MathHelper.roundUpToPowerOfTwo(minSize);
        if (minSize > 16) {
            Config.log("Sprite size: " + minSize);
        }

        int mipLevel = MathHelper.calculateLogBaseTwo(minSize);
        if (mipLevel < 4) {
            mipLevel = 4;
        }

        return mipLevel;
    }

    private int detectMinimumSpriteSize(Map<Object, Object> spritesMap, IResourceManager resourceManager, int percent) {
        HashMap sizeCounts = new HashMap();

        for (Entry entry : spritesMap.entrySet()) {
            TextureAtlasSprite sprite = (TextureAtlasSprite)entry.getValue();
            ResourceLocation loc = new ResourceLocation(sprite.getIconName());
            ResourceLocation fullLoc = this.completeResourceLocation(loc);
            if (!sprite.hasCustomLoader(resourceManager, loc)) {
                try {
                    IResource res = resourceManager.getResource(fullLoc);
                    if (res != null) {
                        InputStream in = res.getInputStream();
                        if (in != null) {
                            Dimension dim = TextureUtils.getImageSize(in, "png");
                            in.close();
                            if (dim != null) {
                                int width = dim.width;
                                int pow2Width = MathHelper.roundUpToPowerOfTwo(width);
                                if (!sizeCounts.containsKey(pow2Width)) {
                                    sizeCounts.put(pow2Width, 1);
                                } else {
                                    int prevCount = (Integer)sizeCounts.get(pow2Width);
                                    sizeCounts.put(pow2Width, prevCount + 1);
                                }
                            }
                        }
                    }
                } catch (Exception ignored) {
                }
            }
        }

        int totalSprites = 0;
        Set sizes = sizeCounts.keySet();
        TreeSet sortedSizes = new TreeSet(sizes);

        for (int sizeKey : (Iterable<Integer>)(Object)sortedSizes) {
            int sizeCount = (Integer)sizeCounts.get(sizeKey);
            totalSprites += sizeCount;
        }

        int minSize = 16;
        int accumCount = 0;
        int threshold = totalSprites * percent / 100;

        for (Object keyObj : sortedSizes) {
            int sizeVal = (Integer)keyObj;
            int countVal = (Integer)sizeCounts.get(sizeVal);
            accumCount += countVal;
            if (sizeVal > minSize) {
                minSize = sizeVal;
            }

            if (accumCount > threshold) {
                return minSize;
            }
        }

        return minSize;
    }

    private int getMinSpriteSize() {
        int minSize = 1 << this.mipmapLevels;
        if (minSize < 8) {
            minSize = 8;
        }

        return minSize;
    }

    private int[] getMissingImageData(int size) {
        BufferedImage baseImage = new BufferedImage(16, 16, 2);
        baseImage.setRGB(0, 0, 16, 16, TextureUtil.missingTextureData, 0, 16);
        BufferedImage scaledImage = TextureUtils.scaleImage(baseImage, size);
        int[] data = new int[size * size];
        scaledImage.getRGB(0, 0, size, size, data, 0, size);
        return data;
    }

    public boolean isTextureBound() {
        int activeUnit = GlStateManager.getActiveTextureUnit();
        int texId = this.getGlTextureId();
        return activeUnit == texId;
    }

    private void updateIconGrid(int width, int height) {
        this.iconGridCountX = -1;
        this.iconGridCountY = -1;
        this.iconGrid = null;
        if (this.iconGridSize > 0) {
            this.iconGridCountX = width / this.iconGridSize;
            this.iconGridCountY = height / this.iconGridSize;
            this.iconGrid = new TextureAtlasSprite[this.iconGridCountX * this.iconGridCountY];
            this.iconGridSizeU = 1.0 / this.iconGridCountX;
            this.iconGridSizeV = 1.0 / this.iconGridCountY;

            for (TextureAtlasSprite sprite : this.mapUploadedSprites.values()) {
                double halfTexelU = 0.5 / width;
                double halfTexelV = 0.5 / height;
                double minU = Math.min(sprite.getMinU(), sprite.getMaxU()) + halfTexelU;
                double minV = Math.min(sprite.getMinV(), sprite.getMaxV()) + halfTexelV;
                double maxU = Math.max(sprite.getMinU(), sprite.getMaxU()) - halfTexelU;
                double maxV = Math.max(sprite.getMinV(), sprite.getMaxV()) - halfTexelV;
                int minGridU = (int)(minU / this.iconGridSizeU);
                int minGridV = (int)(minV / this.iconGridSizeV);
                int maxGridU = (int)(maxU / this.iconGridSizeU);
                int maxGridV = (int)(maxV / this.iconGridSizeV);

                for (int gridU = minGridU; gridU <= maxGridU; gridU++) {
                    if (gridU >= 0 && gridU < this.iconGridCountX) {
                        for (int gridV = minGridV; gridV <= maxGridV; gridV++) {
                            if (gridV >= 0 && gridV < this.iconGridCountX) {
                                int gridIndex = gridV * this.iconGridCountX + gridU;
                                this.iconGrid[gridIndex] = sprite;
                            } else {
                                Config.error("Invalid grid V: " + gridV + ", icon: " + sprite.getIconName());
                            }
                        }
                    } else {
                        Config.error("Invalid grid U: " + gridU + ", icon: " + sprite.getIconName());
                    }
                }
            }
        }
    }

    public TextureAtlasSprite getIconByUV(double u, double v) {
        if (this.iconGrid == null) {
            return null;
        }

        int gridX = (int)(u / this.iconGridSizeU);
        int gridY = (int)(v / this.iconGridSizeV);
        int index = gridY * this.iconGridCountX + gridX;
        return index >= 0 && index <= this.iconGrid.length ? this.iconGrid[index] : null;
    }

    private void checkEmissive(ResourceLocation loc, TextureAtlasSprite sprite) {
        String suffix = EmissiveTextures.getSuffixEmissive();
        if (suffix != null && !loc.getResourcePath().endsWith(suffix)) {
            ResourceLocation emissiveLoc = new ResourceLocation(loc.getResourceDomain(), loc.getResourcePath() + suffix);
            ResourceLocation fullLoc = this.completeResourceLocation(emissiveLoc);
            if (Config.isFromDefaultResourcePack(fullLoc)) {
                TextureAtlasSprite emissiveSprite = this.registerSprite(emissiveLoc);
                emissiveSprite.isEmissive = true;
                sprite.spriteEmissive = emissiveSprite;
            }
        }
    }

    public int getCountAnimations() {
        return this.listAnimatedSprites.size();
    }

    public int getCountAnimationsActive() {
        return this.countAnimationsActive;
    }
}
