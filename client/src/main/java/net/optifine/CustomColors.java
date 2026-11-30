package net.optifine;

import java.awt.image.BufferedImage;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;
import java.util.Random;
import java.util.Set;
import javax.imageio.ImageIO;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRedstoneWire;
import net.minecraft.block.BlockStem;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.ColorizerFoliage;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.optifine.config.ConnectedParser;
import net.optifine.config.MatchBlock;
import net.optifine.render.RenderEnv;
import net.optifine.util.EntityUtils;
import net.optifine.util.PropertiesOrdered;
import net.optifine.util.ResUtils;
import net.optifine.util.StrUtils;
import net.optifine.util.TextureUtils;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;

public class CustomColors {
    private static String paletteFormatDefault = "vanilla";
    private static CustomColormap waterColors = null;
    private static CustomColormap foliagePineColors = null;
    private static CustomColormap foliageBirchColors = null;
    private static CustomColormap swampFoliageColors = null;
    private static CustomColormap swampGrassColors = null;
    private static CustomColormap[] colorsBlockColormaps = null;
    private static CustomColormap[][] blockColormaps = null;
    private static CustomColormap skyColors = null;
    private static final CustomColorFader skyColorFader = new CustomColorFader();
    private static CustomColormap fogColors = null;
    private static final CustomColorFader fogColorFader = new CustomColorFader();
    private static CustomColormap underwaterColors = null;
    private static final CustomColorFader underwaterColorFader = new CustomColorFader();
    private static CustomColormap underlavaColors = null;
    private static final CustomColorFader underlavaColorFader = new CustomColorFader();
    private static LightMapPack[] lightMapPacks = null;
    private static int lightmapMinDimensionId = 0;
    private static CustomColormap redstoneColors = null;
    private static CustomColormap xpOrbColors = null;
    private static int xpOrbTime = -1;
    private static CustomColormap durabilityColors = null;
    private static CustomColormap stemColors = null;
    private static CustomColormap stemMelonColors = null;
    private static CustomColormap stemPumpkinColors = null;
    private static CustomColormap myceliumParticleColors = null;
    private static boolean useDefaultGrassFoliageColors = true;
    private static int particleWaterColor = -1;
    private static int particlePortalColor = -1;
    private static int lilyPadColor = -1;
    private static int expBarTextColor = -1;
    private static int bossTextColor = -1;
    private static int signTextColor = -1;
    private static Vec3 fogColorNether = null;
    private static Vec3 fogColorEnd = null;
    private static Vec3 skyColorEnd = null;
    private static int[] spawnEggPrimaryColors = null;
    private static int[] spawnEggSecondaryColors = null;
    private static float[][] wolfCollarColors = null;
    private static float[][] sheepColors = null;
    private static int[] textColors = null;
    private static int[] mapColorsOriginal = null;
    private static int[] potionColors = null;
    private static final IBlockState BLOCK_STATE_DIRT = Blocks.dirt.getDefaultState();
    private static final IBlockState BLOCK_STATE_WATER = Blocks.water.getDefaultState();
    public static Random random = new Random();
    private static final CustomColors.IColorizer COLORIZER_GRASS = new CustomColors.IColorizer() {
        @Override
        public int getColor(IBlockState stack, IBlockAccess var2, BlockPos var3) {
            BiomeGenBase var4 = CustomColors.getColorBiome(var2, var3);
            return CustomColors.swampGrassColors != null && var4 == BiomeGenBase.swampland
                ? CustomColors.swampGrassColors.getColor(var4, var3)
                : var4.getGrassColorAtPos(var3);
        }

        @Override
        public boolean isColorConstant() {
            return false;
        }
    };
    private static final CustomColors.IColorizer COLORIZER_FOLIAGE = new CustomColors.IColorizer() {
        @Override
        public int getColor(IBlockState stack, IBlockAccess var2, BlockPos var3) {
            BiomeGenBase var4 = CustomColors.getColorBiome(var2, var3);
            return CustomColors.swampFoliageColors != null && var4 == BiomeGenBase.swampland
                ? CustomColors.swampFoliageColors.getColor(var4, var3)
                : var4.getFoliageColorAtPos(var3);
        }

        @Override
        public boolean isColorConstant() {
            return false;
        }
    };
    private static final CustomColors.IColorizer COLORIZER_FOLIAGE_PINE = new CustomColors.IColorizer() {
        @Override
        public int getColor(IBlockState stack, IBlockAccess var2, BlockPos var3) {
            return CustomColors.foliagePineColors != null ? CustomColors.foliagePineColors.getColor(var2, var3) : ColorizerFoliage.getFoliageColorPine();
        }

        @Override
        public boolean isColorConstant() {
            return CustomColors.foliagePineColors == null;
        }
    };
    private static final CustomColors.IColorizer COLORIZER_FOLIAGE_BIRCH = new CustomColors.IColorizer() {
        @Override
        public int getColor(IBlockState stack, IBlockAccess var2, BlockPos var3) {
            return CustomColors.foliageBirchColors != null ? CustomColors.foliageBirchColors.getColor(var2, var3) : ColorizerFoliage.getFoliageColorBirch();
        }

        @Override
        public boolean isColorConstant() {
            return CustomColors.foliageBirchColors == null;
        }
    };
    private static final CustomColors.IColorizer COLORIZER_WATER = new CustomColors.IColorizer() {
        @Override
        public int getColor(IBlockState stack, IBlockAccess var2, BlockPos var3) {
            BiomeGenBase var4 = CustomColors.getColorBiome(var2, var3);
            return CustomColors.waterColors != null ? CustomColors.waterColors.getColor(var4, var3) : var4.waterColorMultiplier;
        }

        @Override
        public boolean isColorConstant() {
            return false;
        }
    };

    public static void update() {
        paletteFormatDefault = "vanilla";
        waterColors = null;
        foliageBirchColors = null;
        foliagePineColors = null;
        swampGrassColors = null;
        swampFoliageColors = null;
        skyColors = null;
        fogColors = null;
        underwaterColors = null;
        underlavaColors = null;
        redstoneColors = null;
        xpOrbColors = null;
        xpOrbTime = -1;
        durabilityColors = null;
        stemColors = null;
        myceliumParticleColors = null;
        lightMapPacks = null;
        particleWaterColor = -1;
        particlePortalColor = -1;
        lilyPadColor = -1;
        expBarTextColor = -1;
        bossTextColor = -1;
        signTextColor = -1;
        fogColorNether = null;
        fogColorEnd = null;
        skyColorEnd = null;
        colorsBlockColormaps = null;
        blockColormaps = null;
        useDefaultGrassFoliageColors = true;
        spawnEggPrimaryColors = null;
        spawnEggSecondaryColors = null;
        wolfCollarColors = null;
        sheepColors = null;
        textColors = null;
        setMapColors(mapColorsOriginal);
        potionColors = null;
        paletteFormatDefault = getValidProperty("mcpatcher/color.properties", "palette.format", CustomColormap.FORMAT_STRINGS, "vanilla");
        String var0 = "mcpatcher/colormap/";
        String[] var1 = new String[]{"water.png", "watercolorX.png"};
        waterColors = getCustomColors(var0, var1, 256, 256);
        updateUseDefaultGrassFoliageColors();
        if (Config.isAnimatedTerrain()) {
            String[] var2 = new String[]{"pine.png", "pinecolor.png"};
            foliagePineColors = getCustomColors(var0, var2, 256, 256);
            String[] var3 = new String[]{"birch.png", "birchcolor.png"};
            foliageBirchColors = getCustomColors(var0, var3, 256, 256);
            String[] var4 = new String[]{"swampgrass.png", "swampgrasscolor.png"};
            swampGrassColors = getCustomColors(var0, var4, 256, 256);
            String[] var5 = new String[]{"swampfoliage.png", "swampfoliagecolor.png"};
            swampFoliageColors = getCustomColors(var0, var5, 256, 256);
            String[] var6 = new String[]{"sky0.png", "skycolor0.png"};
            skyColors = getCustomColors(var0, var6, 256, 256);
            String[] var7 = new String[]{"fog0.png", "fogcolor0.png"};
            fogColors = getCustomColors(var0, var7, 256, 256);
            String[] var8 = new String[]{"underwater.png", "underwatercolor.png"};
            underwaterColors = getCustomColors(var0, var8, 256, 256);
            String[] var9 = new String[]{"underlava.png", "underlavacolor.png"};
            underlavaColors = getCustomColors(var0, var9, 256, 256);
            String[] var10 = new String[]{"redstone.png", "redstonecolor.png"};
            redstoneColors = getCustomColors(var0, var10, 16, 1);
            xpOrbColors = getCustomColors(var0 + "xporb.png", -1, -1);
            durabilityColors = getCustomColors(var0 + "durability.png", -1, -1);
            String[] var11 = new String[]{"stem.png", "stemcolor.png"};
            stemColors = getCustomColors(var0, var11, 8, 1);
            stemPumpkinColors = getCustomColors(var0 + "pumpkinstem.png", 8, 1);
            stemMelonColors = getCustomColors(var0 + "melonstem.png", 8, 1);
            String[] var12 = new String[]{"myceliumparticle.png", "myceliumparticlecolor.png"};
            myceliumParticleColors = getCustomColors(var0, var12, -1, -1);
            Pair var13 = parseLightMapPacks();
            lightMapPacks = (LightMapPack[])var13.getLeft();
            lightmapMinDimensionId = (Integer)var13.getRight();
            readColorProperties("mcpatcher/color.properties");
            blockColormaps = readBlockColormaps(new String[]{var0 + "custom/", var0 + "blocks/"}, colorsBlockColormaps, 256, 256);
            updateUseDefaultGrassFoliageColors();
        }
    }

    private static String getValidProperty(String var0, String var1, String[] var2, String var3) {
        try {
            ResourceLocation var4 = new ResourceLocation(var0);
            InputStream var5 = Config.getResourceStream(var4);
            if (var5 == null) {
                return var3;
            } else {
                PropertiesOrdered var6 = new PropertiesOrdered();
                var6.load(var5);
                var5.close();
                String var7 = var6.getProperty(var1);
                if (var7 == null) {
                    return var3;
                } else {
                    List var8 = Arrays.asList(var2);
                    if (!var8.contains(var7)) {
                        warn("Invalid value: " + var1 + "=" + var7);
                        warn("Expected values: " + Config.arrayToString(var2));
                        return var3;
                    } else {
                        dbg(var1 + "=" + var7);
                        return var7;
                    }
                }
            }
        } catch (FileNotFoundException var9) {
            return var3;
        } catch (IOException var10) {
            var10.printStackTrace();
            return var3;
        }
    }

    private static Pair<LightMapPack[], Integer> parseLightMapPacks() {
        String var0 = "mcpatcher/lightmap/world";
        String var1 = ".png";
        String[] var2 = ResUtils.collectFiles(var0, var1);
        HashMap var3 = new HashMap();

        for (String var7 : var2) {
            String var8 = StrUtils.removePrefixSuffix(var7, var0, var1);
            int var9 = Config.parseInt(var8, Integer.MIN_VALUE);
            if (var9 == Integer.MIN_VALUE) {
                warn("Invalid dimension ID: " + var8 + ", path: " + var7);
            } else {
                var3.put(var9, var7);
            }
        }

        Set var21 = var3.keySet();
        Integer[] var22 = (Integer[])var21.toArray(new Integer[0]);
        Arrays.sort(var22);
        if (var22.length == 0) {
            return new ImmutablePair<>(null, 0);
        }

        int var23 = var22[0];
        int var24 = var22[var22.length - 1];
        int var25 = var24 - var23 + 1;
        CustomColormap[] var26 = new CustomColormap[var25];

        for (Integer var13 : var22) {
            String var14 = (String)var3.get(var13);
            CustomColormap var15 = getCustomColors(var14, -1, -1);
            if (var15 != null) {
                if (var15.getWidth() < 16) {
                    warn("Invalid lightmap width: " + var15.getWidth() + ", path: " + var14);
                } else {
                    int var16 = var13 - var23;
                    var26[var16] = var15;
                }
            }
        }

        LightMapPack[] var27 = new LightMapPack[var26.length];

        for (int var28 = 0; var28 < var26.length; var28++) {
            CustomColormap var29 = var26[var28];
            if (var29 != null) {
                String var30 = var29.name;
                String var31 = var29.basePath;
                CustomColormap var32 = getCustomColors(var31 + "/" + var30 + "_rain.png", -1, -1);
                CustomColormap var33 = getCustomColors(var31 + "/" + var30 + "_thunder.png", -1, -1);
                LightMap var17 = new LightMap(var29);
                LightMap var18 = var32 != null ? new LightMap(var32) : null;
                LightMap var19 = var33 != null ? new LightMap(var33) : null;
                LightMapPack var20 = new LightMapPack(var17, var18, var19);
                var27[var28] = var20;
            }
        }

        return new ImmutablePair<>(var27, var23);
    }

    private static int getTextureHeight(String var0, int var1) {
        try {
            InputStream var2 = Config.getResourceStream(new ResourceLocation(var0));
            if (var2 == null) {
                return var1;
            }

            BufferedImage var3 = ImageIO.read(var2);
            var2.close();
            return var3 == null ? var1 : var3.getHeight();
        } catch (IOException var4) {
            return var1;
        }
    }

    private static void readColorProperties(String var0) {
        try {
            ResourceLocation var1 = new ResourceLocation(var0);
            InputStream var2 = Config.getResourceStream(var1);
            if (var2 == null) {
                return;
            }

            dbg("Loading " + var0);
            PropertiesOrdered var3 = new PropertiesOrdered();
            var3.load(var2);
            var2.close();
            particleWaterColor = readColor(var3, new String[]{"particle.water", "drop.water"});
            particlePortalColor = readColor(var3, "particle.portal");
            lilyPadColor = readColor(var3, "lilypad");
            expBarTextColor = readColor(var3, "text.xpbar");
            bossTextColor = readColor(var3, "text.boss");
            signTextColor = readColor(var3, "text.sign");
            fogColorNether = readColorVec3(var3, "fog.nether");
            fogColorEnd = readColorVec3(var3, "fog.end");
            skyColorEnd = readColorVec3(var3, "sky.end");
            colorsBlockColormaps = readCustomColormaps(var3, var0);
            spawnEggPrimaryColors = readSpawnEggColors(var3, var0, "egg.shell.", "Spawn egg shell");
            spawnEggSecondaryColors = readSpawnEggColors(var3, var0, "egg.spots.", "Spawn egg spot");
            wolfCollarColors = readDyeColors(var3, var0, "collar.", "Wolf collar");
            sheepColors = readDyeColors(var3, var0, "sheep.", "Sheep");
            textColors = readTextColors(var3, var0, "text.code.", "Text");
            int[] var4 = readMapColors(var3, var0, "map.", "Map");
            if (var4 != null) {
                if (mapColorsOriginal == null) {
                    mapColorsOriginal = getMapColors();
                }

                setMapColors(var4);
            }

            potionColors = readPotionColors(var3, var0, "potion.", "Potion");
            xpOrbTime = Config.parseInt(var3.getProperty("xporb.time"), -1);
        } catch (FileNotFoundException var5) {
        } catch (IOException var6) {
            var6.printStackTrace();
        }
    }

    private static CustomColormap[] readCustomColormaps(Properties var0, String var1) {
        ArrayList<CustomColormap> var2 = new ArrayList<>();
        String var3 = "palette.block.";
        HashMap<String, String> var4 = new HashMap<>();

        for (String var6 : (Iterable<String>)(Object)var0.keySet()) {
            String var7 = var0.getProperty(var6);
            if (var6.startsWith(var3)) {
                var4.put(var6, var7);
            }
        }

        String[] var20 = var4.keySet().toArray(new String[0]);

        for (String var9 : var20) {
            String var10 = var0.getProperty(var9);
            dbg("Block palette: " + var9 + " = " + var10);
            String var11 = var9.substring(var3.length());
            String var12 = TextureUtils.getBasePath(var1);
            var11 = TextureUtils.fixResourcePath(var11, var12);
            CustomColormap var13 = getCustomColors(var11, 256, 256);
            if (var13 == null) {
                warn("Colormap not found: " + var11);
            } else {
                ConnectedParser var14 = new ConnectedParser("CustomColors");
                MatchBlock[] var15 = var14.parseMatchBlocks(var10);
                if (var15 != null && var15.length > 0) {
                    for (MatchBlock var19 : var15) {
                        var13.addMatchBlock(var19);
                    }

                    var2.add(var13);
                } else {
                    warn("Invalid match blocks: " + var10);
                }
            }
        }

        return var2.size() == 0 ? null : var2.toArray(new CustomColormap[0]);
    }

    private static CustomColormap[][] readBlockColormaps(String[] var0, CustomColormap[] var1, int var2, int var3) {
        String[] var4 = ResUtils.collectFiles(var0, new String[]{".properties"});
        Arrays.sort(var4);
        ArrayList var5 = new ArrayList();

        for (String var9 : var4) {
            dbg("Block colormap: " + var9);

            try {
                ResourceLocation var10 = new ResourceLocation("minecraft", var9);
                InputStream var11 = Config.getResourceStream(var10);
                if (var11 == null) {
                    warn("File not found: " + var9);
                } else {
                    PropertiesOrdered var12 = new PropertiesOrdered();
                    var12.load(var11);
                    var11.close();
                    CustomColormap var13 = new CustomColormap(var12, var9, var2, var3, paletteFormatDefault);
                    if (var13.isValid(var9) && var13.isValidMatchBlocks(var9)) {
                        addToBlockList(var13, var5);
                    }
                }
            } catch (FileNotFoundException var14) {
                warn("File not found: " + var9);
            } catch (Exception var15) {
                var15.printStackTrace();
            }
        }

        if (var1 != null) {
            for (CustomColormap var19 : var1) {
                addToBlockList(var19, var5);
            }
        }

        return var5.size() == 0 ? null : blockListToArray(var5);
    }

    private static void addToBlockList(CustomColormap var0, List var1) {
        int[] var2 = var0.getMatchBlockIds();
        if (var2 != null && var2.length > 0) {
            for (int var6 : var2) {
                if (var6 < 0) {
                    warn("Invalid block ID: " + var6);
                } else {
                    addToList(var0, var1, var6);
                }
            }
        } else {
            warn("No match blocks: " + Config.arrayToString(var2));
        }
    }

    private static void addToList(CustomColormap var0, List var1, int var2) {
        while (var2 >= var1.size()) {
            var1.add(null);
        }

        List var3 = (List)var1.get(var2);
        if (var3 == null) {
            var3 = new ArrayList();
            var1.set(var2, var3);
        }

        var3.add(var0);
    }

    private static CustomColormap[][] blockListToArray(List var0) {
        CustomColormap[][] var1 = new CustomColormap[var0.size()][];

        for (int var2 = 0; var2 < var0.size(); var2++) {
            List var3 = (List)var0.get(var2);
            if (var3 != null) {
                CustomColormap[] var4 = (CustomColormap[])var3.toArray(new CustomColormap[0]);
                var1[var2] = var4;
            }
        }

        return var1;
    }

    private static int readColor(Properties var0, String[] var1) {
        for (String var5 : var1) {
            int var6 = readColor(var0, var5);
            if (var6 >= 0) {
                return var6;
            }
        }

        return -1;
    }

    private static int readColor(Properties var0, String var1) {
        String var2 = var0.getProperty(var1);
        if (var2 == null) {
            return -1;
        }

        var2 = var2.trim();
        int var3 = parseColor(var2);
        if (var3 < 0) {
            warn("Invalid color: " + var1 + " = " + var2);
        } else {
            dbg(var1 + " = " + var2);
        }

        return var3;
    }

    private static int parseColor(String var0) {
        if (var0 == null) {
            return -1;
        }

        var0 = var0.trim();

        try {
            return Integer.parseInt(var0, 16) & 16777215;
        } catch (NumberFormatException var2) {
            return -1;
        }
    }

    private static Vec3 readColorVec3(Properties var0, String var1) {
        int var2 = readColor(var0, var1);
        if (var2 < 0) {
            return null;
        }

        int var3 = var2 >> 16 & 0xFF;
        int var4 = var2 >> 8 & 0xFF;
        int var5 = var2 & 0xFF;
        float var6 = var3 / 255.0F;
        float var7 = var4 / 255.0F;
        float var8 = var5 / 255.0F;
        return new Vec3(var6, var7, var8);
    }

    private static CustomColormap getCustomColors(String var0, String[] var1, int var2, int var3) {
        for (String var7 : var1) {
            String var8 = var7;
            var8 = var0 + var8;
            CustomColormap var9 = getCustomColors(var8, var2, var3);
            if (var9 != null) {
                return var9;
            }
        }

        return null;
    }

    public static CustomColormap getCustomColors(String var0, int var1, int var2) {
        try {
            ResourceLocation var3 = new ResourceLocation(var0);
            if (!Config.isFromDefaultResourcePack(var3)) {
                return null;
            }

            dbg("Colormap " + var0);
            PropertiesOrdered var4 = new PropertiesOrdered();
            String var5 = StrUtils.replaceSuffix(var0, ".png", ".properties");
            ResourceLocation var6 = new ResourceLocation(var5);
            if (Config.isFromDefaultResourcePack(var6)) {
                InputStream var7 = Config.getResourceStream(var6);
                var4.load(var7);
                var7.close();
                dbg("Colormap properties: " + var5);
            } else {
                var4.put("format", paletteFormatDefault);
                var4.put("source", var0);
                var5 = var0;
            }

            CustomColormap var9 = new CustomColormap(var4, var5, var1, var2, paletteFormatDefault);
            return !var9.isValid(var5) ? null : var9;
        } catch (Exception var8) {
            var8.printStackTrace();
            return null;
        }
    }

    public static void updateUseDefaultGrassFoliageColors() {
        useDefaultGrassFoliageColors = foliageBirchColors == null
            && foliagePineColors == null
            && swampGrassColors == null
            && swampFoliageColors == null
            && Config.isClearWater()
            && Config.isBetterSnow();
    }

    public static int getColorMultiplier(BakedQuad var0, IBlockState entitylivingbaseIn, IBlockAccess lightBrightness, BlockPos partialTickTime, RenderEnv var4) {
        Block var5 = entitylivingbaseIn.getBlock();
        IBlockState var6 = var4.getBlockState();
        if (blockColormaps != null) {
            if (!var0.hasTintIndex()) {
                if (var5 == Blocks.grass) {
                    var6 = BLOCK_STATE_DIRT;
                }

                if (var5 == Blocks.redstone_wire) {
                    return -1;
                }
            }

            if (var5 == Blocks.double_plant && var4.getMetadata() >= 8) {
                partialTickTime = partialTickTime.down();
                var6 = lightBrightness.getBlockState(partialTickTime);
            }

            CustomColormap var7 = getBlockColormap(var6);
            if (var7 != null) {
                if (Config.isBetterSnow() && !var7.isColorConstant()) {
                    return getSmoothColorMultiplier(entitylivingbaseIn, lightBrightness, partialTickTime, var7, var4.getColorizerBlockPosM());
                }

                return var7.getColor(lightBrightness, partialTickTime);
            }
        }

        if (!var0.hasTintIndex()) {
            return -1;
        }

        if (var5 == Blocks.waterlily) {
            return getLilypadColorMultiplier(lightBrightness, partialTickTime);
        }

        if (var5 == Blocks.redstone_wire) {
            return getRedstoneColor(var4.getBlockState());
        }

        if (var5 instanceof BlockStem) {
            return getStemColorMultiplier(var5, lightBrightness, partialTickTime, var4);
        }

        if (useDefaultGrassFoliageColors) {
            return -1;
        }

        int var9 = var4.getMetadata();
        CustomColors.IColorizer var8;
        if (var5 == Blocks.grass || var5 == Blocks.tallgrass || var5 == Blocks.double_plant) {
            var8 = COLORIZER_GRASS;
        } else if (var5 == Blocks.double_plant) {
            var8 = COLORIZER_GRASS;
            if (var9 >= 8) {
                partialTickTime = partialTickTime.down();
            }
        } else if (var5 == Blocks.leaves) {
            switch (var9 & 3) {
                case 1:
                    var8 = COLORIZER_FOLIAGE_PINE;
                    break;
                case 2:
                    var8 = COLORIZER_FOLIAGE_BIRCH;
                    break;
                default:
                    var8 = COLORIZER_FOLIAGE;
            }
        } else if (var5 == Blocks.leaves2) {
            var8 = COLORIZER_FOLIAGE;
        } else {
            if (var5 != Blocks.vine) {
                return -1;
            }

            var8 = COLORIZER_FOLIAGE;
        }

        return Config.isBetterSnow() && !var8.isColorConstant()
            ? getSmoothColorMultiplier(entitylivingbaseIn, lightBrightness, partialTickTime, var8, var4.getColorizerBlockPosM())
            : var8.getColor(var6, lightBrightness, partialTickTime);
    }

    protected static BiomeGenBase getColorBiome(IBlockAccess var0, BlockPos var1) {
        BiomeGenBase var2 = var0.getBiomeGenForCoords(var1);
        if (var2 == BiomeGenBase.swampland && !Config.isClearWater()) {
            var2 = BiomeGenBase.plains;
        }

        return var2;
    }

    private static CustomColormap getBlockColormap(IBlockState var0) {
        if (blockColormaps == null) {
            return null;
        } else if (!(var0 instanceof BlockStateBase var1)) {
            return null;
        } else {
            int var2 = var1.getBlockId();
            if (var2 >= 0 && var2 < blockColormaps.length) {
                CustomColormap[] var3 = blockColormaps[var2];
                if (var3 != null) {
                    for (CustomColormap var7 : var3) {
                        if (var7.matchesBlock(var1)) {
                            return var7;
                        }
                    }
                }
            }

            return null;
        }
    }

    private static int getSmoothColorMultiplier(IBlockState var0, IBlockAccess var1, BlockPos var2, CustomColors.IColorizer var3, BlockPosM var4) {
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = var2.getX();
        int var9 = var2.getY();
        int var10 = var2.getZ();

        for (int var11 = var8 - 1; var11 <= var8 + 1; var11++) {
            for (int var12 = var10 - 1; var12 <= var10 + 1; var12++) {
                var4.setXyz(var11, var9, var12);
                int var13 = var3.getColor(var0, var1, var4);
                var5 += var13 >> 16 & 0xFF;
                var6 += var13 >> 8 & 0xFF;
                var7 += var13 & 0xFF;
            }
        }

        int var14 = var5 / 9;
        int var15 = var6 / 9;
        int var16 = var7 / 9;
        return var14 << 16 | var15 << 8 | var16;
    }

    public static int getFluidColor(IBlockAccess var0, IBlockState var1, BlockPos var2, RenderEnv var3) {
        Block var4 = var1.getBlock();
        CustomColors.IColorizer var5 = getBlockColormap(var1);
        if (var5 == null && var1.getBlock().getMaterial() == Material.water) {
            var5 = COLORIZER_WATER;
        }

        return var5 == null
            ? var4.colorMultiplier(var0, var2, 0)
            : (
                Config.isBetterSnow() && !var5.isColorConstant()
                    ? getSmoothColorMultiplier(var1, var0, var2, var5, var3.getColorizerBlockPosM())
                    : var5.getColor(var1, var0, var2)
            );
    }

    public static void updatePortalFX(EntityFX var0) {
        if (particlePortalColor >= 0) {
            int var1 = particlePortalColor;
            int var2 = var1 >> 16 & 0xFF;
            int var3 = var1 >> 8 & 0xFF;
            int var4 = var1 & 0xFF;
            float var5 = var2 / 255.0F;
            float var6 = var3 / 255.0F;
            float var7 = var4 / 255.0F;
            var0.setRBGColorF(var5, var6, var7);
        }
    }

    public static void updateMyceliumFX(EntityFX var0) {
        if (myceliumParticleColors != null) {
            int var1 = myceliumParticleColors.getColorRandom();
            int var2 = var1 >> 16 & 0xFF;
            int var3 = var1 >> 8 & 0xFF;
            int var4 = var1 & 0xFF;
            float var5 = var2 / 255.0F;
            float var6 = var3 / 255.0F;
            float var7 = var4 / 255.0F;
            var0.setRBGColorF(var5, var6, var7);
        }
    }

    private static int getRedstoneColor(IBlockState var0) {
        if (redstoneColors == null) {
            return -1;
        }

        int var1 = getRedstoneLevel(var0, 15);
        return redstoneColors.getColor(var1);
    }

    public static void updateReddustFX(EntityFX var0, IBlockAccess var1, double var2, double var4, double var6) {
        if (redstoneColors != null) {
            IBlockState var8 = var1.getBlockState(new BlockPos(var2, var4, var6));
            int var9 = getRedstoneLevel(var8, 15);
            int var10 = redstoneColors.getColor(var9);
            int var11 = var10 >> 16 & 0xFF;
            int var12 = var10 >> 8 & 0xFF;
            int var13 = var10 & 0xFF;
            float var14 = var11 / 255.0F;
            float var15 = var12 / 255.0F;
            float var16 = var13 / 255.0F;
            var0.setRBGColorF(var14, var15, var16);
        }
    }

    private static int getRedstoneLevel(IBlockState var0, int var1) {
        Block var2 = var0.getBlock();
        if (!(var2 instanceof BlockRedstoneWire)) {
            return var1;
        } else {
            return var0.getValue(BlockRedstoneWire.POWER) instanceof Integer var4 ? var4 : var1;
        }
    }

    public static float getXpOrbTimer(float var0) {
        if (xpOrbTime <= 0) {
            return var0;
        }

        float var1 = 628.0F / xpOrbTime;
        return var0 * var1;
    }

    public static int getXpOrbColor(float var0) {
        if (xpOrbColors == null) {
            return -1;
        }

        int var1 = (int)Math.round((MathHelper.sin(var0) + 1.0F) * (xpOrbColors.getLength() - 1) / 2.0);
        return xpOrbColors.getColor(var1);
    }

    public static int getDurabilityColor(int var0) {
        if (durabilityColors == null) {
            return -1;
        }

        int var1 = var0 * durabilityColors.getLength() / 255;
        return durabilityColors.getColor(var1);
    }

    public static void updateWaterFX(EntityFX var0, IBlockAccess var1, double var2, double var4, double var6, RenderEnv var8) {
        if (waterColors != null || blockColormaps != null || particleWaterColor >= 0) {
            BlockPos var9 = new BlockPos(var2, var4, var6);
            var8.reset(BLOCK_STATE_WATER, var9);
            int var10 = getFluidColor(var1, BLOCK_STATE_WATER, var9, var8);
            int var11 = var10 >> 16 & 0xFF;
            int var12 = var10 >> 8 & 0xFF;
            int var13 = var10 & 0xFF;
            float var14 = var11 / 255.0F;
            float var15 = var12 / 255.0F;
            float var16 = var13 / 255.0F;
            if (particleWaterColor >= 0) {
                int var17 = particleWaterColor >> 16 & 0xFF;
                int var18 = particleWaterColor >> 8 & 0xFF;
                int var19 = particleWaterColor & 0xFF;
                var14 *= var17 / 255.0F;
                var15 *= var18 / 255.0F;
                var16 *= var19 / 255.0F;
            }

            var0.setRBGColorF(var14, var15, var16);
        }
    }

    private static int getLilypadColorMultiplier(IBlockAccess var0, BlockPos var1) {
        return lilyPadColor < 0 ? Blocks.waterlily.colorMultiplier(var0, var1) : lilyPadColor;
    }

    private static Vec3 getFogColorNether(Vec3 var0) {
        return fogColorNether == null ? var0 : fogColorNether;
    }

    private static Vec3 getFogColorEnd(Vec3 var0) {
        return fogColorEnd == null ? var0 : fogColorEnd;
    }

    private static Vec3 getSkyColorEnd(Vec3 var0) {
        return skyColorEnd == null ? var0 : skyColorEnd;
    }

    public static Vec3 getSkyColor(Vec3 var0, IBlockAccess entityIn, double partialTicks, double var4, double var6) {
        if (skyColors == null) {
            return var0;
        }

        int var8 = skyColors.getColorSmooth(entityIn, partialTicks, var4, var6, 3);
        int var9 = var8 >> 16 & 0xFF;
        int var10 = var8 >> 8 & 0xFF;
        int var11 = var8 & 0xFF;
        float var12 = var9 / 255.0F;
        float var13 = var10 / 255.0F;
        float var14 = var11 / 255.0F;
        float var15 = (float)var0.xCoord / 0.5F;
        float var16 = (float)var0.yCoord / 0.66275F;
        float var17 = (float)var0.zCoord;
        var12 *= var15;
        var13 *= var16;
        var14 *= var17;
        return skyColorFader.getColor(var12, var13, var14);
    }

    private static Vec3 getFogColor(Vec3 var0, IBlockAccess partialTicks, double var2, double var4, double var6) {
        if (fogColors == null) {
            return var0;
        }

        int var8 = fogColors.getColorSmooth(partialTicks, var2, var4, var6, 3);
        int var9 = var8 >> 16 & 0xFF;
        int var10 = var8 >> 8 & 0xFF;
        int var11 = var8 & 0xFF;
        float var12 = var9 / 255.0F;
        float var13 = var10 / 255.0F;
        float var14 = var11 / 255.0F;
        float var15 = (float)var0.xCoord / 0.753F;
        float var16 = (float)var0.yCoord / 0.8471F;
        float var17 = (float)var0.zCoord;
        var12 *= var15;
        var13 *= var16;
        var14 *= var17;
        return fogColorFader.getColor(var12, var13, var14);
    }

    public static Vec3 getUnderwaterColor(IBlockAccess var0, double var1, double var3, double var5) {
        return getUnderFluidColor(var0, var1, var3, var5, underwaterColors, underwaterColorFader);
    }

    public static Vec3 getUnderlavaColor(IBlockAccess var0, double var1, double var3, double var5) {
        return getUnderFluidColor(var0, var1, var3, var5, underlavaColors, underlavaColorFader);
    }

    public static Vec3 getUnderFluidColor(IBlockAccess var0, double var1, double var3, double var5, CustomColormap var7, CustomColorFader var8) {
        if (var7 == null) {
            return null;
        }

        int var9 = var7.getColorSmooth(var0, var1, var3, var5, 3);
        int var10 = var9 >> 16 & 0xFF;
        int var11 = var9 >> 8 & 0xFF;
        int var12 = var9 & 0xFF;
        float var13 = var10 / 255.0F;
        float var14 = var11 / 255.0F;
        float var15 = var12 / 255.0F;
        return var8.getColor(var13, var14, var15);
    }

    private static int getStemColorMultiplier(Block var0, IBlockAccess var1, BlockPos var2, RenderEnv var3) {
        CustomColormap var4 = stemColors;
        if (var0 == Blocks.pumpkin_stem && stemPumpkinColors != null) {
            var4 = stemPumpkinColors;
        }

        if (var0 == Blocks.melon_stem && stemMelonColors != null) {
            var4 = stemMelonColors;
        }

        if (var4 == null) {
            return -1;
        }

        int var5 = var3.getMetadata();
        return var4.getColor(var5);
    }

    public static boolean updateLightmap(World var0, float partialTicks, int[] var2, boolean var3, float var4) {
        if (var0 == null) {
            return false;
        } else if (lightMapPacks == null) {
            return false;
        } else {
            int var5 = var0.provider.getDimensionId();
            int var6 = var5 - lightmapMinDimensionId;
            if (var6 >= 0 && var6 < lightMapPacks.length) {
                LightMapPack var7 = lightMapPacks[var6];
                return var7 != null && var7.updateLightmap(var0, partialTicks, var2, var3, var4);
            } else {
                return false;
            }
        }
    }

    public static Vec3 getWorldSkyColor(Vec3 var0, World var1, Entity var2, float var3) {
        int var4 = var1.provider.getDimensionId();
        switch (var4) {
            case -1:
                var0 = getFogColorNether(var0);
                break;
            case 0:
                Minecraft var5 = Minecraft.getMinecraft();
                var0 = getFogColor(var0, var5.theWorld, var2.posX, var2.posY + 1.0, var2.posZ);
                break;
            case 1:
                var0 = getFogColorEnd(var0);
        }

        return var0;
    }

    public static Vec3 getWorldFogColor(Vec3 var0, World var1, Entity var2, float var3) {
        int var4 = var1.provider.getDimensionId();
        switch (var4) {
            case 0:
                Minecraft var5 = Minecraft.getMinecraft();
                var0 = getSkyColor(var0, var5.theWorld, var2.posX, var2.posY + 1.0, var2.posZ);
                break;
            case 1:
                var0 = getSkyColorEnd(var0);
        }

        return var0;
    }

    private static int[] readSpawnEggColors(Properties var0, String var1, String var2, String var3) {
        ArrayList var4 = new ArrayList();
        Set var5 = var0.keySet();
        int var6 = 0;

        for (String var8 : (Iterable<String>)(Object)var5) {
            String var9 = var0.getProperty(var8);
            if (var8.startsWith(var2)) {
                String var10 = StrUtils.trimTrailing(var8, var2);
                int var11 = EntityUtils.getEntityIdByName(var10);
                if (var11 < 0) {
                    warn("Invalid spawn egg name: " + var8);
                } else {
                    int var12 = parseColor(var9);
                    if (var12 < 0) {
                        warn("Invalid spawn egg color: " + var8 + " = " + var9);
                    } else {
                        while (var4.size() <= var11) {
                            var4.add(-1);
                        }

                        var4.set(var11, var12);
                        var6++;
                    }
                }
            }
        }

        if (var6 <= 0) {
            return null;
        }

        dbg(var3 + " colors: " + var6);
        int[] var13 = new int[var4.size()];

        for (int var14 = 0; var14 < var13.length; var14++) {
            var13[var14] = (Integer)var4.get(var14);
        }

        return var13;
    }

    private static int getSpawnEggColor(ItemMonsterPlacer var0, ItemStack var1, int var2, int var3) {
        int var4 = var1.getMetadata();
        int[] var5 = var2 == 0 ? spawnEggPrimaryColors : spawnEggSecondaryColors;
        if (var5 == null) {
            return var3;
        } else if (var4 >= 0 && var4 < var5.length) {
            int var6 = var5[var4];
            return var6 < 0 ? var3 : var6;
        } else {
            return var3;
        }
    }

    public static int getColorFromItemStack(ItemStack var0, int stack, int renderPass) {
        if (var0 == null) {
            return renderPass;
        }

        Item var3 = var0.getItem();
        return var3 == null ? renderPass : (var3 instanceof ItemMonsterPlacer ? getSpawnEggColor((ItemMonsterPlacer)var3, var0, stack, renderPass) : renderPass);
    }

    private static float[][] readDyeColors(Properties var0, String var1, String var2, String var3) {
        EnumDyeColor[] var4 = EnumDyeColor.values();
        HashMap var5 = new HashMap();

        for (EnumDyeColor var9 : var4) {
            var5.put(var9.getName(), var9);
        }

        float[][] var15 = new float[var4.length][];
        int var16 = 0;

        for (String var18 : (Iterable<String>)(Object)var0.keySet()) {
            String var10 = var0.getProperty(var18);
            if (var18.startsWith(var2)) {
                String var11 = StrUtils.trimTrailing(var18, var2);
                if (var11.equals("lightBlue")) {
                    var11 = "light_blue";
                }

                EnumDyeColor var12 = (EnumDyeColor)var5.get(var11);
                int var13 = parseColor(var10);
                if (var12 != null && var13 >= 0) {
                    float[] var14 = new float[]{(var13 >> 16 & 0xFF) / 255.0F, (var13 >> 8 & 0xFF) / 255.0F, (var13 & 0xFF) / 255.0F};
                    var15[var12.ordinal()] = var14;
                    var16++;
                } else {
                    warn("Invalid color: " + var18 + " = " + var10);
                }
            }
        }

        if (var16 <= 0) {
            return null;
        }

        dbg(var3 + " colors: " + var16);
        return var15;
    }

    private static float[] getDyeColors(EnumDyeColor var0, float[][] var1, float[] var2) {
        if (var1 == null) {
            return var2;
        }

        if (var0 == null) {
            return var2;
        }

        float[] var3 = var1[var0.ordinal()];
        return var3 == null ? var2 : var3;
    }

    public static float[] getWolfCollarColors(EnumDyeColor var0, float[] var1) {
        return getDyeColors(var0, wolfCollarColors, var1);
    }

    public static float[] getSheepColors(EnumDyeColor var0, float[] var1) {
        return getDyeColors(var0, sheepColors, var1);
    }

    private static int[] readTextColors(Properties var0, String var1, String var2, String var3) {
        int[] var4 = new int[32];
        Arrays.fill(var4, -1);
        int var5 = 0;

        for (String var7 : (Iterable<String>)(Object)var0.keySet()) {
            String var8 = var0.getProperty(var7);
            if (var7.startsWith(var2)) {
                String var9 = StrUtils.trimTrailing(var7, var2);
                int var10 = Config.parseInt(var9, -1);
                int var11 = parseColor(var8);
                if (var10 >= 0 && var10 < var4.length && var11 >= 0) {
                    var4[var10] = var11;
                    var5++;
                } else {
                    warn("Invalid color: " + var7 + " = " + var8);
                }
            }
        }

        if (var5 <= 0) {
            return null;
        }

        dbg(var3 + " colors: " + var5);
        return var4;
    }

    public static int getTextColor(int var0, int var1) {
        if (textColors == null) {
            return var1;
        } else if (var0 >= 0 && var0 < textColors.length) {
            int var2 = textColors[var0];
            return var2 < 0 ? var1 : var2;
        } else {
            return var1;
        }
    }

    private static int[] readMapColors(Properties var0, String var1, String var2, String var3) {
        int[] var4 = new int[MapColor.mapColorArray.length];
        Arrays.fill(var4, -1);
        int var5 = 0;

        for (String var7 : (Iterable<String>)(Object)var0.keySet()) {
            String var8 = var0.getProperty(var7);
            if (var7.startsWith(var2)) {
                String var9 = StrUtils.trimTrailing(var7, var2);
                int var10 = getMapColorIndex(var9);
                int var11 = parseColor(var8);
                if (var10 >= 0 && var10 < var4.length && var11 >= 0) {
                    var4[var10] = var11;
                    var5++;
                } else {
                    warn("Invalid color: " + var7 + " = " + var8);
                }
            }
        }

        if (var5 <= 0) {
            return null;
        }

        dbg(var3 + " colors: " + var5);
        return var4;
    }

    private static int[] readPotionColors(Properties var0, String var1, String var2, String var3) {
        int[] var4 = new int[Potion.potionTypes.length];
        Arrays.fill(var4, -1);
        int var5 = 0;

        for (String var7 : (Iterable<String>)(Object)var0.keySet()) {
            String var8 = var0.getProperty(var7);
            if (var7.startsWith(var2)) {
                int var9 = getPotionId(var7);
                int var10 = parseColor(var8);
                if (var9 >= 0 && var9 < var4.length && var10 >= 0) {
                    var4[var9] = var10;
                    var5++;
                } else {
                    warn("Invalid color: " + var7 + " = " + var8);
                }
            }
        }

        if (var5 <= 0) {
            return null;
        }

        dbg(var3 + " colors: " + var5);
        return var4;
    }

    private static int getPotionId(String var0) {
        if (var0.equals("potion.water")) {
            return 0;
        }

        Potion[] var1 = Potion.potionTypes;

        for (Potion var5 : var1) {
            if (var5 != null && var5.getName().equals(var0)) {
                return var5.getId();
            }
        }

        return -1;
    }

    public static int getPotionColor(int var0, int var1) {
        if (potionColors == null) {
            return var1;
        } else if (var0 >= 0 && var0 < potionColors.length) {
            int var2 = potionColors[var0];
            return var2 < 0 ? var1 : var2;
        } else {
            return var1;
        }
    }

    private static int getMapColorIndex(String var0) {
        return var0 == null
            ? -1
            : (
                var0.equals("air")
                    ? MapColor.airColor.colorIndex
                    : (
                        var0.equals("grass")
                            ? MapColor.grassColor.colorIndex
                            : (
                                var0.equals("sand")
                                    ? MapColor.sandColor.colorIndex
                                    : (
                                        var0.equals("cloth")
                                            ? MapColor.clothColor.colorIndex
                                            : (
                                                var0.equals("tnt")
                                                    ? MapColor.tntColor.colorIndex
                                                    : (
                                                        var0.equals("ice")
                                                            ? MapColor.iceColor.colorIndex
                                                            : (
                                                                var0.equals("iron")
                                                                    ? MapColor.ironColor.colorIndex
                                                                    : (
                                                                        var0.equals("foliage")
                                                                            ? MapColor.foliageColor.colorIndex
                                                                            : (
                                                                                var0.equals("clay")
                                                                                    ? MapColor.clayColor.colorIndex
                                                                                    : (
                                                                                        var0.equals("dirt")
                                                                                            ? MapColor.dirtColor.colorIndex
                                                                                            : (
                                                                                                var0.equals("stone")
                                                                                                    ? MapColor.stoneColor.colorIndex
                                                                                                    : (
                                                                                                        var0.equals("water")
                                                                                                            ? MapColor.waterColor.colorIndex
                                                                                                            : (
                                                                                                                var0.equals("wood")
                                                                                                                    ? MapColor.woodColor.colorIndex
                                                                                                                    : (
                                                                                                                        var0.equals("quartz")
                                                                                                                            ? MapColor.quartzColor.colorIndex
                                                                                                                            : (
                                                                                                                                var0.equals("gold")
                                                                                                                                    ? MapColor.goldColor.colorIndex
                                                                                                                                    : (
                                                                                                                                        var0.equals("diamond")
                                                                                                                                            ? MapColor.diamondColor
                                                                                                                                                .colorIndex
                                                                                                                                            : (
                                                                                                                                                var0.equals(
                                                                                                                                                        "lapis"
                                                                                                                                                    )
                                                                                                                                                    ? MapColor.lapisColor
                                                                                                                                                        .colorIndex
                                                                                                                                                    : (
                                                                                                                                                        var0.equals(
                                                                                                                                                                "emerald"
                                                                                                                                                            )
                                                                                                                                                            ? MapColor.emeraldColor
                                                                                                                                                                .colorIndex
                                                                                                                                                            : (
                                                                                                                                                                var0.equals(
                                                                                                                                                                        "podzol"
                                                                                                                                                                    )
                                                                                                                                                                    ? MapColor.obsidianColor
                                                                                                                                                                        .colorIndex
                                                                                                                                                                    : (
                                                                                                                                                                        var0.equals(
                                                                                                                                                                                "netherrack"
                                                                                                                                                                            )
                                                                                                                                                                            ? MapColor.netherrackColor
                                                                                                                                                                                .colorIndex
                                                                                                                                                                            : (
                                                                                                                                                                                var0.equals(
                                                                                                                                                                                            "snow"
                                                                                                                                                                                        )
                                                                                                                                                                                        || var0.equals(
                                                                                                                                                                                            "white"
                                                                                                                                                                                        )
                                                                                                                                                                                    ? MapColor.snowColor
                                                                                                                                                                                        .colorIndex
                                                                                                                                                                                    : (
                                                                                                                                                                                        var0.equals(
                                                                                                                                                                                                    "adobe"
                                                                                                                                                                                                )
                                                                                                                                                                                                || var0.equals(
                                                                                                                                                                                                    "orange"
                                                                                                                                                                                                )
                                                                                                                                                                                            ? MapColor.adobeColor
                                                                                                                                                                                                .colorIndex
                                                                                                                                                                                            : (
                                                                                                                                                                                                var0.equals(
                                                                                                                                                                                                        "magenta"
                                                                                                                                                                                                    )
                                                                                                                                                                                                    ? MapColor.magentaColor
                                                                                                                                                                                                        .colorIndex
                                                                                                                                                                                                    : (
                                                                                                                                                                                                        !var0.equals(
                                                                                                                                                                                                                    "light_blue"
                                                                                                                                                                                                                )
                                                                                                                                                                                                                && !var0.equals(
                                                                                                                                                                                                                    "lightBlue"
                                                                                                                                                                                                                )
                                                                                                                                                                                                            ? (
                                                                                                                                                                                                                var0.equals(
                                                                                                                                                                                                                        "yellow"
                                                                                                                                                                                                                    )
                                                                                                                                                                                                                    ? MapColor.yellowColor
                                                                                                                                                                                                                        .colorIndex
                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                        var0.equals(
                                                                                                                                                                                                                                "lime"
                                                                                                                                                                                                                            )
                                                                                                                                                                                                                            ? MapColor.limeColor
                                                                                                                                                                                                                                .colorIndex
                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                var0.equals(
                                                                                                                                                                                                                                        "pink"
                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                    ? MapColor.pinkColor
                                                                                                                                                                                                                                        .colorIndex
                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                        var0.equals(
                                                                                                                                                                                                                                                "gray"
                                                                                                                                                                                                                                            )
                                                                                                                                                                                                                                            ? MapColor.grayColor
                                                                                                                                                                                                                                                .colorIndex
                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                var0.equals(
                                                                                                                                                                                                                                                        "silver"
                                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                                    ? MapColor.silverColor
                                                                                                                                                                                                                                                        .colorIndex
                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                        var0.equals(
                                                                                                                                                                                                                                                                "cyan"
                                                                                                                                                                                                                                                            )
                                                                                                                                                                                                                                                            ? MapColor.cyanColor
                                                                                                                                                                                                                                                                .colorIndex
                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                var0.equals(
                                                                                                                                                                                                                                                                        "purple"
                                                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                                                    ? MapColor.purpleColor
                                                                                                                                                                                                                                                                        .colorIndex
                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                        var0.equals(
                                                                                                                                                                                                                                                                                "blue"
                                                                                                                                                                                                                                                                            )
                                                                                                                                                                                                                                                                            ? MapColor.blueColor
                                                                                                                                                                                                                                                                                .colorIndex
                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                var0.equals(
                                                                                                                                                                                                                                                                                        "brown"
                                                                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                                                                    ? MapColor.brownColor
                                                                                                                                                                                                                                                                                        .colorIndex
                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                        var0.equals(
                                                                                                                                                                                                                                                                                                "green"
                                                                                                                                                                                                                                                                                            )
                                                                                                                                                                                                                                                                                            ? MapColor.greenColor
                                                                                                                                                                                                                                                                                                .colorIndex
                                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                                var0.equals(
                                                                                                                                                                                                                                                                                                        "red"
                                                                                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                                                                                    ? MapColor.redColor
                                                                                                                                                                                                                                                                                                        .colorIndex
                                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                                        var0.equals(
                                                                                                                                                                                                                                                                                                                "black"
                                                                                                                                                                                                                                                                                                            )
                                                                                                                                                                                                                                                                                                            ? MapColor.blackColor
                                                                                                                                                                                                                                                                                                                .colorIndex
                                                                                                                                                                                                                                                                                                            : -1
                                                                                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                                                                            )
                                                                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                                                            )
                                                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                                            )
                                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                            )
                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                            )
                                                                                                                                                                                                                    )
                                                                                                                                                                                                            )
                                                                                                                                                                                                            : MapColor.lightBlueColor
                                                                                                                                                                                                                .colorIndex
                                                                                                                                                                                                    )
                                                                                                                                                                                            )
                                                                                                                                                                                    )
                                                                                                                                                                            )
                                                                                                                                                                    )
                                                                                                                                                            )
                                                                                                                                                    )
                                                                                                                                            )
                                                                                                                                    )
                                                                                                                            )
                                                                                                                    )
                                                                                                            )
                                                                                                    )
                                                                                            )
                                                                                    )
                                                                            )
                                                                    )
                                                            )
                                                    )
                                            )
                                    )
                            )
                    )
            );
    }

    private static int[] getMapColors() {
        MapColor[] var0 = MapColor.mapColorArray;
        int[] var1 = new int[var0.length];
        Arrays.fill(var1, -1);

        for (int var2 = 0; var2 < var0.length && var2 < var1.length; var2++) {
            MapColor var3 = var0[var2];
            if (var3 != null) {
                var1[var2] = var3.colorValue;
            }
        }

        return var1;
    }

    private static void setMapColors(int[] var0) {
        if (var0 != null) {
            MapColor[] var1 = MapColor.mapColorArray;
            boolean var2 = false;

            for (int var3 = 0; var3 < var1.length && var3 < var0.length; var3++) {
                MapColor var4 = var1[var3];
                if (var4 != null) {
                    int var5 = var0[var3];
                    if (var5 >= 0 && var4.colorValue != var5) {
                        var4.colorValue = var5;
                        var2 = true;
                    }
                }
            }

            if (var2) {
                Minecraft.getMinecraft().getTextureManager().reloadBannerTextures();
            }
        }
    }

    private static void dbg(String var0) {
        Config.warn("CustomColors: " + var0);
    }

    private static void warn(String var0) {
        Config.error("CustomColors: " + var0);
    }

    public static int getExpBarTextColor(int var0) {
        return expBarTextColor < 0 ? var0 : expBarTextColor;
    }

    public static int getBossTextColor(int var0) {
        return bossTextColor < 0 ? var0 : bossTextColor;
    }

    public static int getSignTextColor(int var0) {
        return signTextColor < 0 ? var0 : signTextColor;
    }

    public interface IColorizer {
        int getColor(IBlockState stack, IBlockAccess var2, BlockPos var3);

        boolean isColorConstant();
    }
}
