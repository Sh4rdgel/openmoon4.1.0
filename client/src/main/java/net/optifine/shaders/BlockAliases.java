package net.optifine.shaders;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.src.Config;
import net.optifine.config.ConnectedParser;
import net.optifine.config.MatchBlock;
import net.optifine.shaders.config.MacroProcessor;
import net.optifine.util.PropertiesOrdered;
import net.optifine.util.StrUtils;

public class BlockAliases {
    private static BlockAlias[][] blockAliases = null;
    private static PropertiesOrdered blockLayerPropertes = null;
    private static boolean updateOnResourcesReloaded;

    public static int getBlockAliasId(int var0, int var1) {
        if (blockAliases == null) {
            return var0;
        }

        if (var0 >= 0 && var0 < blockAliases.length) {
            BlockAlias[] var2 = blockAliases[var0];
            if (var2 != null) {
                for (BlockAlias var6 : var2) {
                    if (var6.matches(var0, var1)) {
                        return var6.getBlockAliasId();
                    }
                }
            }

            return var0;
        } else {
            return var0;
        }
    }

    public static void resourcesReloaded() {
        if (updateOnResourcesReloaded) {
            updateOnResourcesReloaded = false;
            update(Shaders.getShaderPack());
        }
    }

    public static void update(IShaderPack var0) {
        reset();
        if (var0 != null) {
            ArrayList var1 = new ArrayList();
            String var2 = "/shaders/block.properties";
            InputStream var3 = var0.getResourceAsStream(var2);
            if (var3 != null) {
                loadBlockAliases(var3, var2, var1);
            }

            if (var1.size() > 0) {
                blockAliases = toArrays(var1);
            }
        }
    }

    private static void loadBlockAliases(InputStream var0, String var1, List<List<BlockAlias>> var2) {
        if (var0 != null) {
            try {
                var0 = MacroProcessor.process(var0, var1);
                PropertiesOrdered var3 = new PropertiesOrdered();
                var3.load(var0);
                var0.close();
                Config.warn("[Shaders] Parsing block mappings: " + var1);
                ConnectedParser var4 = new ConnectedParser("Shaders");

                for (String var6 : (Iterable<String>)(Object)var3.keySet()) {
                    String var7 = var3.getProperty(var6);
                    if (var6.startsWith("layer.")) {
                        if (blockLayerPropertes == null) {
                            blockLayerPropertes = new PropertiesOrdered();
                        }

                        blockLayerPropertes.put(var6, var7);
                    } else {
                        String var8 = "block.";
                        if (!var6.startsWith(var8)) {
                            Config.error("[Shaders] Invalid block ID: " + var6);
                        } else {
                            String var9 = StrUtils.trimTrailing(var6, var8);
                            int var10 = Config.parseInt(var9, -1);
                            if (var10 < 0) {
                                Config.error("[Shaders] Invalid block ID: " + var6);
                            } else {
                                MatchBlock[] var11 = var4.parseMatchBlocks(var7);
                                if (var11 != null && var11.length >= 1) {
                                    BlockAlias var12 = new BlockAlias(var10, var11);
                                    addToList(var2, var12);
                                } else {
                                    Config.error("[Shaders] Invalid block ID mapping: " + var6 + "=" + var7);
                                }
                            }
                        }
                    }
                }
            } catch (IOException var13) {
                Config.error("[Shaders] Error reading: " + var1);
            }
        }
    }

    private static void addToList(List<List<BlockAlias>> var0, BlockAlias var1) {
        int[] var2 = var1.getMatchBlockIds();

        for (int var6 : var2) {
            while (var6 >= var0.size()) {
                var0.add(null);
            }

            List var7 = (List)var0.get(var6);
            if (var7 == null) {
                var7 = new ArrayList();
                var0.set(var6, var7);
            }

            BlockAlias var8 = new BlockAlias(var1.getBlockAliasId(), var1.getMatchBlocks(var6));
            var7.add(var8);
        }
    }

    private static BlockAlias[][] toArrays(List<List<BlockAlias>> var0) {
        BlockAlias[][] var1 = new BlockAlias[var0.size()][];

        for (int var2 = 0; var2 < var1.length; var2++) {
            List var3 = (List)var0.get(var2);
            if (var3 != null) {
                var1[var2] = (BlockAlias[])var3.toArray(new BlockAlias[0]);
            }
        }

        return var1;
    }

    public static PropertiesOrdered getBlockLayerPropertes() {
        return blockLayerPropertes;
    }

    public static void reset() {
        blockAliases = null;
        blockLayerPropertes = null;
    }
}
