package net.optifine.util;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;

public class FontUtils {
    public static Properties readFontProperties(ResourceLocation var0) {
        String var1 = var0.getResourcePath();
        PropertiesOrdered var2 = new PropertiesOrdered();
        String var3 = ".png";
        if (var1.endsWith(var3)) {
            String var4 = var1.substring(0, var1.length() - var3.length()) + ".properties";

            try {
                ResourceLocation var5 = new ResourceLocation(var0.getResourceDomain(), var4);
                InputStream var6 = Config.getResourceStream(Config.getResourceManager(), var5);
                if (var6 == null) {
                    return var2;
                }

                Config.log("Loading " + var4);
                var2.load(var6);
                var6.close();
            } catch (FileNotFoundException var7) {
            } catch (IOException var8) {
                var8.printStackTrace();
            }
        }

        return var2;
    }

    public static void readCustomCharWidths(Properties var0, float[] var1) {
        for (String var3 : (Iterable<String>)(Object)var0.keySet()) {
            String var4 = "width.";
            if (var3.startsWith(var4)) {
                String var5 = var3.substring(var4.length());
                int var6 = Config.parseInt(var5, -1);
                if (var6 >= 0 && var6 < var1.length) {
                    String var7 = var0.getProperty(var3);
                    float var8 = Config.parseFloat(var7, -1.0F);
                    if (var8 >= 0.0F) {
                        var1[var6] = var8;
                    }
                }
            }
        }
    }

    public static float readFloat(Properties var0, String var1, float var2) {
        String var3 = var0.getProperty(var1);
        if (var3 == null) {
            return var2;
        } else {
            float var4 = Config.parseFloat(var3, Float.MIN_VALUE);
            if (var4 == Float.MIN_VALUE) {
                Config.error("Invalid value for " + var1 + ": " + var3);
                return var2;
            } else {
                return var4;
            }
        }
    }

    public static boolean readBoolean(Properties var0, String var1, boolean var2) {
        String var3 = var0.getProperty(var1);
        if (var3 == null) {
            return var2;
        } else {
            String var4 = var3.toLowerCase().trim();
            if (var4.equals("true") || var4.equals("on")) {
                return true;
            } else if (!var4.equals("false") && !var4.equals("off")) {
                Config.error("Invalid value for " + var1 + ": " + var3);
                return var2;
            } else {
                return false;
            }
        }
    }

    public static ResourceLocation getHdFontLocation(ResourceLocation var0) {
        if (!Config.isSwampColors()) {
            return var0;
        }

        if (var0 == null) {
            return var0;
        }

        if (!Config.isMinecraftThread()) {
            return var0;
        }

        String var1 = var0.getResourcePath();
        String var2 = "textures/";
        String var3 = "mcpatcher/";
        if (!var1.startsWith(var2)) {
            return var0;
        }

        var1 = var1.substring(var2.length());
        var1 = var3 + var1;
        ResourceLocation var4 = new ResourceLocation(var0.getResourceDomain(), var1);
        return Config.hasResource(Config.getResourceManager(), var4) ? var4 : var0;
    }
}
