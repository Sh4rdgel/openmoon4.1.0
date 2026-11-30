package net.optifine;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.optifine.config.ConnectedParser;
import net.optifine.config.EntityClassLocator;
import net.optifine.config.IObjectLocator;
import net.optifine.config.ItemLocator;
import net.optifine.util.PropertiesOrdered;

public class DynamicLights {
    private static final DynamicLightsMap mapDynamicLights = new DynamicLightsMap();
    private static final Map<Class, Integer> mapEntityLightLevels = new HashMap<>();
    private static final Map<Item, Integer> mapItemLightLevels = new HashMap<>();
    private static long timeUpdateMs = 0L;
    private static final double MAX_DIST = 7.5;
    private static final double MAX_DIST_SQ = 56.25;
    private static final int LIGHT_LEVEL_MAX = 15;
    private static final int LIGHT_LEVEL_FIRE = 15;
    private static final int LIGHT_LEVEL_BLAZE = 10;
    private static final int LIGHT_LEVEL_MAGMA_CUBE = 8;
    private static final int LIGHT_LEVEL_MAGMA_CUBE_CORE = 13;
    private static final int LIGHT_LEVEL_GLOWSTONE_DUST = 8;
    private static final int LIGHT_LEVEL_PRISMARINE_CRYSTALS = 8;
    private static boolean initialized;

    public static void entityAdded(Entity var0, RenderGlobal var1) {
    }

    public static void entityRemoved(Entity var0, RenderGlobal var1) {
        synchronized (mapDynamicLights) {
            DynamicLight var3 = mapDynamicLights.remove(var0.getMaxFallHeight());
            if (var3 != null) {
                var3.updateLitChunks(var1);
            }
        }
    }

    public static void update(RenderGlobal var0) {
        long var1 = System.currentTimeMillis();
        if (var1 >= timeUpdateMs + 50L) {
            timeUpdateMs = var1;
            if (!initialized) {
                initialize();
            }

            synchronized (mapDynamicLights) {
                updateMapDynamicLights(var0);
                if (mapDynamicLights.size() > 0) {
                    for (DynamicLight var6 : mapDynamicLights.valueList()) {
                        var6.update(var0);
                    }
                }
            }
        }
    }

    private static void initialize() {
        initialized = true;
        mapEntityLightLevels.clear();
        mapItemLightLevels.clear();
        if (mapEntityLightLevels.size() > 0) {
            Config.warn("DynamicLights entities: " + mapEntityLightLevels.size());
        }

        if (mapItemLightLevels.size() > 0) {
            Config.warn("DynamicLights items: " + mapItemLightLevels.size());
        }
    }

    private static void loadModConfiguration(InputStream var0, String var1, String var2) {
        if (var0 != null) {
            try {
                PropertiesOrdered var3 = new PropertiesOrdered();
                var3.load(var0);
                var0.close();
                Config.warn("DynamicLights: Parsing " + var1);
                ConnectedParser var4 = new ConnectedParser("DynamicLights");
                loadModLightLevels(var3.getProperty("entities"), mapEntityLightLevels, new EntityClassLocator(), var4, var1, var2);
                loadModLightLevels(var3.getProperty("items"), mapItemLightLevels, new ItemLocator(), var4, var1, var2);
            } catch (IOException var5) {
                Config.error("DynamicLights: Error reading " + var1);
            }
        }
    }

    private static void loadModLightLevels(String var0, Map var1, IObjectLocator var2, ConnectedParser var3, String var4, String var5) {
        if (var0 != null) {
            String[] var6 = Config.tokenize(var0, " ");

            for (String var10 : var6) {
                String[] var11 = Config.tokenize(var10, ":");
                if (var11.length != 2) {
                    var3.warn("Invalid entry: " + var10 + ", in:" + var4);
                } else {
                    String var12 = var11[0];
                    String var13 = var11[1];
                    String var14 = var5 + ":" + var12;
                    ResourceLocation var15 = new ResourceLocation(var14);
                    Object var16 = var2.getObject(var15);
                    if (var16 == null) {
                        var3.warn("Object not found: " + var14);
                    } else {
                        int var17 = var3.parseInt(var13, -1);
                        if (var17 >= 0 && var17 <= 15) {
                            var1.put(var16, var17);
                        } else {
                            var3.warn("Invalid light level: " + var10);
                        }
                    }
                }
            }
        }
    }

    private static void updateMapDynamicLights(RenderGlobal var0) {
        WorldClient var1 = var0.getWorld();
        if (var1 != null) {
            for (Entity var3 : var1.getLoadedEntityList()) {
                int var4 = getLightLevel(var3);
                if (var4 > 0) {
                    int var5 = var3.getMaxFallHeight();
                    DynamicLight var6 = mapDynamicLights.get(var5);
                    if (var6 == null) {
                        var6 = new DynamicLight(var3);
                        mapDynamicLights.put(var5, var6);
                    }
                } else {
                    int var7 = var3.getMaxFallHeight();
                    DynamicLight var9 = mapDynamicLights.remove(var7);
                    if (var9 != null) {
                        var9.updateLitChunks(var0);
                    }
                }
            }
        }
    }

    public static int getCombinedLight(BlockPos var0, int pos) {
        double var2 = getLightLevel(var0);
        return getCombinedLight(var2, pos);
    }

    public static int getCombinedLight(Entity var0, int pos) {
        double var2 = getLightLevel(var0);
        return getCombinedLight(var2, pos);
    }

    public static int getCombinedLight(double var0, int lightValue) {
        if (var0 > 0.0) {
            int var3 = (int)(var0 * 16.0);
            int var4 = lightValue & 0xFF;
            if (var3 > var4) {
                lightValue &= -256;
                lightValue |= var3;
            }
        }

        return lightValue;
    }

    public static double getLightLevel(BlockPos var0) {
        double var1 = 0.0;
        synchronized (mapDynamicLights) {
            List var4 = mapDynamicLights.valueList();
            int var5 = var4.size();

            for (DynamicLight var7 : (Iterable<DynamicLight>)(Object)var4) {
                int var8 = var7.getLastLightLevel();
                if (var8 > 0) {
                    double var9 = var7.getLastPosX();
                    double var11 = var7.getLastPosY();
                    double var13 = var7.getLastPosZ();
                    double var15 = var0.getX() - var9;
                    double var17 = var0.getY() - var11;
                    double var19 = var0.getZ() - var13;
                    double var21 = var15 * var15 + var17 * var17 + var19 * var19;
                    if (var7.isUnderwater() && !Config.isFireworkParticles()) {
                        var8 = Config.limit(var8 - 2, 0, 15);
                        var21 *= 2.0;
                    }

                    if (var21 <= 56.25) {
                        double var23 = Math.sqrt(var21);
                        double var25 = 1.0 - var23 / 7.5;
                        double var27 = var25 * var8;
                        if (var27 > var1) {
                            var1 = var27;
                        }
                    }
                }
            }
        }

        return Config.limit(var1, 0.0, 15.0);
    }

    public static int getLightLevel(ItemStack var0) {
        if (var0 == null) {
            return 0;
        }

        Item var1 = var0.getItem();
        if (var1 instanceof ItemBlock var2) {
            Block var3 = var2.getBlock();
            if (var3 != null) {
                return var3.getLightOpacity();
            }
        }

        if (var1 == Items.lava_bucket) {
            return Blocks.lava.getLightOpacity();
        }

        if (var1 == Items.blaze_rod || var1 == Items.blaze_powder) {
            return 10;
        }

        if (var1 == Items.glowstone_dust) {
            return 8;
        }

        if (var1 == Items.prismarine_crystals) {
            return 8;
        }

        if (var1 == Items.magma_cream) {
            return 8;
        }

        if (var1 == Items.nether_star) {
            return Blocks.beacon.getLightOpacity() / 2;
        }

        if (!mapItemLightLevels.isEmpty()) {
            Integer var4 = mapItemLightLevels.get(var1);
            if (var4 != null) {
                return var4;
            }
        }

        return 0;
    }

    public static int getLightLevel(Entity var0) {
        if (var0 == Config.getMinecraft().getRenderViewEntity() && !Config.isMoonTexture()) {
            return 0;
        } else if (var0 instanceof EntityPlayer var1 && var1.isSpectator()) {
            return 0;
        } else {
            if (var0.isBurning()) {
                return 15;
            }

            if (!mapEntityLightLevels.isEmpty()) {
                Integer var9 = mapEntityLightLevels.get(var0.getClass());
                if (var9 != null) {
                    return var9;
                }
            }

            if (var0 instanceof EntityFireball) {
                return 15;
            } else if (var0 instanceof EntityTNTPrimed) {
                return 15;
            } else if (var0 instanceof EntityBlaze var10) {
                return var10.func_70845_n() ? 15 : 10;
            } else if (var0 instanceof EntityMagmaCube var2) {
                return var2.squishFactor > 0.6 ? 13 : 8;
            } else if (var0 instanceof EntityCreeper var3 && var3.getCreeperFlashIntensity(0.0F) > 0.001) {
                return 15;
            } else if (var0 instanceof EntityLivingBase var11) {
                ItemStack var12 = var11.getHeldItem();
                int var6 = getLightLevel(var12);
                ItemStack var7 = var11.getEquipmentInSlot(4);
                int var8 = getLightLevel(var7);
                return Math.max(var6, var8);
            } else if (var0 instanceof EntityItem var4) {
                ItemStack var5 = getItemStack(var4);
                return getLightLevel(var5);
            } else {
                return 0;
            }
        }
    }

    public static void removeLights(RenderGlobal var0) {
        synchronized (mapDynamicLights) {
            for (DynamicLight var4 : mapDynamicLights.valueList()) {
                var4.updateLitChunks(var0);
            }

            mapDynamicLights.clear();
        }
    }

    public static void clear() {
        synchronized (mapDynamicLights) {
            mapDynamicLights.clear();
        }
    }

    public static int getCount() {
        synchronized (mapDynamicLights) {
            return mapDynamicLights.size();
        }
    }

    public static ItemStack getItemStack(EntityItem var0) {
        return var0.getDataWatcher().getWatchableObjectItemStack(10);
    }
}
