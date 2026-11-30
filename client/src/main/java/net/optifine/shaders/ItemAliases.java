package net.optifine.shaders;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.src.Config;
import net.optifine.config.ConnectedParser;
import net.optifine.shaders.config.MacroProcessor;
import net.optifine.util.PropertiesOrdered;
import net.optifine.util.StrUtils;

public class ItemAliases {
    private static int[] itemAliases = null;
    private static boolean updateOnResourcesReloaded;
    private static final int NO_ALIAS = Integer.MIN_VALUE;

    public static int getItemAliasId(int var0) {
        if (itemAliases == null) {
            return var0;
        } else if (var0 >= 0 && var0 < itemAliases.length) {
            int var1 = itemAliases[var0];
            return var1 == Integer.MIN_VALUE ? var0 : var1;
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
            String var2 = "/shaders/item.properties";
            InputStream var3 = var0.getResourceAsStream(var2);
            if (var3 != null) {
                loadItemAliases(var3, var2, var1);
            }

            if (var1.size() > 0) {
                itemAliases = toArray(var1);
            }
        }
    }

    private static void loadItemAliases(InputStream var0, String var1, List<Integer> var2) {
        if (var0 != null) {
            try {
                var0 = MacroProcessor.process(var0, var1);
                PropertiesOrdered var3 = new PropertiesOrdered();
                var3.load(var0);
                var0.close();
                Config.warn("[Shaders] Parsing item mappings: " + var1);
                ConnectedParser var4 = new ConnectedParser("Shaders");

                for (String var6 : (Iterable<String>)(Object)var3.keySet()) {
                    String var7 = var3.getProperty(var6);
                    String var8 = "item.";
                    if (!var6.startsWith(var8)) {
                        Config.error("[Shaders] Invalid item ID: " + var6);
                    } else {
                        String var9 = StrUtils.trimTrailing(var6, var8);
                        int var10 = Config.parseInt(var9, -1);
                        if (var10 < 0) {
                            Config.error("[Shaders] Invalid item alias ID: " + var10);
                        } else {
                            int[] var11 = var4.parseItems(var7);
                            if (var11 != null && var11.length >= 1) {
                                for (int var15 : var11) {
                                    addToList(var2, var15, var10);
                                }
                            } else {
                                Config.error("[Shaders] Invalid item ID mapping: " + var6 + "=" + var7);
                            }
                        }
                    }
                }
            } catch (IOException var16) {
                Config.error("[Shaders] Error reading: " + var1);
            }
        }
    }

    private static void addToList(List<Integer> var0, int var1, int var2) {
        while (var0.size() <= var1) {
            var0.add(Integer.MIN_VALUE);
        }

        var0.set(var1, var2);
    }

    private static int[] toArray(List<Integer> clazz) {
        int[] var1 = new int[clazz.size()];

        for (int var2 = 0; var2 < var1.length; var2++) {
            var1[var2] = (Integer)clazz.get(var2);
        }

        return var1;
    }

    public static void reset() {
        itemAliases = null;
    }
}
