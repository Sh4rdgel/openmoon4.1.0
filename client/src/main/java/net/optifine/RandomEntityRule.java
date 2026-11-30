package net.optifine;

import java.util.Properties;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.BiomeGenBase;
import net.optifine.config.ConnectedParser;
import net.optifine.config.Matches;
import net.optifine.config.NbtTagValue;
import net.optifine.config.RangeInt;
import net.optifine.config.RangeListInt;
import net.optifine.config.VillagerProfession;
import net.optifine.config.Weather;
import net.optifine.util.ArrayUtils;
import net.optifine.util.MathUtils;

public class RandomEntityRule {
    private String pathProps = null;
    private ResourceLocation baseResLoc = null;
    private final int index;
    private int[] textures = null;
    private ResourceLocation[] resourceLocations = null;
    private int[] weights = null;
    private BiomeGenBase[] biomes = null;
    private RangeListInt heights = null;
    private RangeListInt healthRange = null;
    private boolean healthPercent = false;
    private NbtTagValue nbtName = null;
    public int[] sumWeights = null;
    public int sumAllWeights = 1;
    private VillagerProfession[] professions = null;
    private EnumDyeColor[] collarColors = null;
    private Boolean baby = null;
    private RangeListInt moonPhases = null;
    private RangeListInt dayTimes = null;
    private Weather[] weatherList = null;

    public RandomEntityRule(Properties var1, String var2, ResourceLocation var3, int var4, String var5, ConnectedParser var6) {
        this.pathProps = var2;
        this.baseResLoc = var3;
        this.index = var4;
        this.textures = var6.parseIntList(var5);
        this.weights = var6.parseIntList(var1.getProperty("weights." + var4));
        this.biomes = var6.parseBiomes(var1.getProperty("biomes." + var4));
        this.heights = var6.parseRangeListInt(var1.getProperty("heights." + var4));
        if (this.heights == null) {
            this.heights = this.parseMinMaxHeight(var1, var4);
        }

        String var7 = var1.getProperty("health." + var4);
        if (var7 != null) {
            this.healthPercent = var7.contains("%");
            var7 = var7.replace("%", "");
            this.healthRange = var6.parseRangeListInt(var7);
        }

        this.nbtName = var6.parseNbtTagValue("name", var1.getProperty("name." + var4));
        this.professions = var6.parseProfessions(var1.getProperty("professions." + var4));
        this.collarColors = var6.parseDyeColors(var1.getProperty("collarColors." + var4), "collar color", ConnectedParser.DYE_COLORS_INVALID);
        this.baby = var6.parseBooleanObject(var1.getProperty("baby." + var4));
        this.moonPhases = var6.parseRangeListInt(var1.getProperty("moonPhase." + var4));
        this.dayTimes = var6.parseRangeListInt(var1.getProperty("dayTime." + var4));
        this.weatherList = var6.parseWeather(var1.getProperty("weather." + var4), "weather." + var4, null);
    }

    private RangeListInt parseMinMaxHeight(Properties var1, int var2) {
        String var3 = var1.getProperty("minHeight." + var2);
        String var4 = var1.getProperty("maxHeight." + var2);
        if (var3 == null && var4 == null) {
            return null;
        }

        int var5 = 0;
        if (var3 != null) {
            var5 = Config.parseInt(var3, -1);
            if (var5 < 0) {
                Config.error("Invalid minHeight: " + var3);
                return null;
            }
        }

        int var6 = 256;
        if (var4 != null) {
            var6 = Config.parseInt(var4, -1);
            if (var6 < 0) {
                Config.error("Invalid maxHeight: " + var4);
                return null;
            }
        }

        if (var6 < 0) {
            Config.error("Invalid minHeight, maxHeight: " + var3 + ", " + var4);
            return null;
        } else {
            RangeListInt var7 = new RangeListInt();
            var7.addRange(new RangeInt(var5, var6));
            return var7;
        }
    }

    public boolean isValid(String pos) {
        if (this.textures == null || this.textures.length == 0) {
            Config.error("Invalid skins for rule: " + this.index);
            return false;
        }

        if (this.resourceLocations != null) {
            return true;
        }

        this.resourceLocations = new ResourceLocation[this.textures.length];
        boolean var2 = this.pathProps.startsWith("mcpatcher/mob/");
        ResourceLocation var3 = RandomEntities.getLocationRandom(this.baseResLoc, var2);
        if (var3 == null) {
            Config.error("Invalid path: " + this.baseResLoc.getResourcePath());
            return false;
        }

        for (int var4 = 0; var4 < this.resourceLocations.length; var4++) {
            int var5 = this.textures[var4];
            if (var5 <= 1) {
                this.resourceLocations[var4] = this.baseResLoc;
            } else {
                ResourceLocation var6 = RandomEntities.getLocationIndexed(var3, var5);
                if (var6 == null) {
                    Config.error("Invalid path: " + this.baseResLoc.getResourcePath());
                    return false;
                }

                if (!Config.isFromDefaultResourcePack(var6)) {
                    Config.error("Texture not found: " + var6.getResourcePath());
                    return false;
                }

                this.resourceLocations[var4] = var6;
            }
        }

        if (this.weights != null) {
            if (this.weights.length > this.resourceLocations.length) {
                Config.error("More weights defined than skins, trimming weights: " + pos);
                int[] var7 = new int[this.resourceLocations.length];
                System.arraycopy(this.weights, 0, var7, 0, var7.length);
                this.weights = var7;
            }

            if (this.weights.length < this.resourceLocations.length) {
                Config.error("Less weights defined than skins, expanding weights: " + pos);
                int[] var8 = new int[this.resourceLocations.length];
                System.arraycopy(this.weights, 0, var8, 0, this.weights.length);
                int var10 = MathUtils.getAverage(this.weights);

                for (int var12 = this.weights.length; var12 < var8.length; var12++) {
                    var8[var12] = var10;
                }

                this.weights = var8;
            }

            this.sumWeights = new int[this.weights.length];
            int var9 = 0;

            for (int var11 = 0; var11 < this.weights.length; var11++) {
                if (this.weights[var11] < 0) {
                    Config.error("Invalid weight: " + this.weights[var11]);
                    return false;
                }

                var9 += this.weights[var11];
                this.sumWeights[var11] = var9;
            }

            this.sumAllWeights = var9;
            if (this.sumAllWeights <= 0) {
                Config.error("Invalid sum of all weights: " + var9);
                this.sumAllWeights = 1;
            }
        }

        if (this.professions == ConnectedParser.PROFESSIONS_INVALID) {
            Config.error("Invalid professions or careers: " + pos);
            return false;
        } else if (this.collarColors == ConnectedParser.DYE_COLORS_INVALID) {
            Config.error("Invalid collar colors: " + pos);
            return false;
        } else {
            return true;
        }
    }

    public boolean matches(IRandomEntity inv) {
        if (this.biomes != null && !Matches.biome(inv.getSpawnBiome(), this.biomes)) {
            return false;
        }

        if (this.heights != null) {
            BlockPos var2 = inv.getSpawnPosition();
            if (var2 != null && !this.heights.isInRange(var2.getY())) {
                return false;
            }
        }

        if (this.healthRange != null) {
            int var12 = inv.getHealth();
            if (this.healthPercent) {
                int var3 = inv.getMaxHealth();
                if (var3 > 0) {
                    var12 = (int)((double)(var12 * 100) / var3);
                }
            }

            if (!this.healthRange.isInRange(var12)) {
                return false;
            }
        }

        if (this.nbtName != null) {
            String var13 = inv.getName();
            if (!this.nbtName.matchesValue(var13)) {
                return false;
            }
        }

        if (this.professions != null && inv instanceof RandomEntity var14 && var14.getEntity() instanceof EntityVillager var4) {
            int var5 = var4.getProfession();
            int var6 = var4.careerId;
            if (var5 < 0 || var6 < 0) {
                return false;
            }

            boolean var7 = false;

            for (VillagerProfession var11 : this.professions) {
                if (var11.matches(var5, var6)) {
                    var7 = true;
                    break;
                }
            }

            if (!var7) {
                return false;
            }
        }

        if (this.collarColors != null && inv instanceof RandomEntity var15 && var15.getEntity() instanceof EntityWolf var26) {
            if (!var26.isTamed()) {
                return false;
            }

            EnumDyeColor var28 = var26.getCollarColor();
            if (!Config.equalsOne(var28, this.collarColors)) {
                return false;
            }
        }

        if (this.baby != null && inv instanceof RandomEntity var16 && var16.getEntity() instanceof EntityLiving var27 && var27.isChild() != this.baby) {
            return false;
        } else {
            if (this.moonPhases != null) {
                WorldClient var17 = Config.getMinecraft().theWorld;
                if (var17 != null) {
                    int var23 = var17.getMoonPhase();
                    if (!this.moonPhases.isInRange(var23)) {
                        return false;
                    }
                }
            }

            if (this.dayTimes != null) {
                WorldClient var18 = Config.getMinecraft().theWorld;
                if (var18 != null) {
                    int var24 = (int)var18.getWorldInfo().getWorldTime();
                    if (!this.dayTimes.isInRange(var24)) {
                        return false;
                    }
                }
            }

            if (this.weatherList != null) {
                WorldClient var19 = Config.getMinecraft().theWorld;
                if (var19 != null) {
                    Weather var25 = Weather.getWeather(var19, 0.0F);
                    return ArrayUtils.contains(this.weatherList, var25);
                }
            }

            return true;
        }
    }

    public ResourceLocation getTextureLocation(ResourceLocation var1, int var2) {
        if (this.resourceLocations != null && this.resourceLocations.length != 0) {
            int var3 = 0;
            if (this.weights == null) {
                var3 = var2 % this.resourceLocations.length;
            } else {
                int var4 = var2 % this.sumAllWeights;

                for (int var5 = 0; var5 < this.sumWeights.length; var5++) {
                    if (this.sumWeights[var5] > var4) {
                        var3 = var5;
                        break;
                    }
                }
            }

            return this.resourceLocations[var3];
        } else {
            return var1;
        }
    }
}
