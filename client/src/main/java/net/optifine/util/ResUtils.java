package net.optifine.util;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Properties;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.minecraft.client.resources.AbstractResourcePack;
import net.minecraft.client.resources.DefaultResourcePack;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;

public class ResUtils {
    public static String[] collectFiles(String var0, String var1) {
        return collectFiles(new String[]{var0}, new String[]{var1});
    }

    public static String[] collectFiles(String[] var0, String[] var1) {
        LinkedHashSet var2 = new LinkedHashSet();
        IResourcePack[] var3 = Config.getResourcePacks();

        for (IResourcePack var7 : var3) {
            String[] var8 = collectFiles(var7, var0, var1, null);
            var2.addAll(Arrays.asList(var8));
        }

        return (String[])var2.toArray(new String[0]);
    }

    public static String[] collectFiles(IResourcePack var0, String var1, String var2, String[] var3) {
        return collectFiles(var0, new String[]{var1}, new String[]{var2}, var3);
    }

    public static String[] collectFiles(IResourcePack var0, String[] var1, String[] var2) {
        return collectFiles(var0, var1, var2, null);
    }

    public static String[] collectFiles(IResourcePack var0, String[] var1, String[] var2, String[] var3) {
        if (var0 instanceof DefaultResourcePack) {
            return collectFilesFixed(var0, var3);
        }

        if (var0 instanceof AbstractResourcePack var4) {
            File var5 = var4.resourcePackFile;
            if (var5 == null) {
                return new String[0];
            }

            if (var5.isDirectory()) {
                return collectFilesFolder(var5, "", var1, var2);
            }

            if (var5.isFile()) {
                return collectFilesZIP(var5, var1, var2);
            }

            Config.error("Unknown resource pack file: " + var5);
            return new String[0];
        } else {
            Config.error("Unknown resource pack type: " + var0);
            return new String[0];
        }
    }

    private static String[] collectFilesFixed(IResourcePack var0, String[] var1) {
        if (var1 == null) {
            return new String[0];
        }

        ArrayList var2 = new ArrayList();

        for (String var6 : var1) {
            ResourceLocation var7 = new ResourceLocation(var6);
            if (var0.resourceExists(var7)) {
                var2.add(var6);
            }
        }

        return (String[])var2.toArray(new String[0]);
    }

    private static String[] collectFilesFolder(File var0, String var1, String[] var2, String[] var3) {
        ArrayList var4 = new ArrayList();
        String var5 = "assets/minecraft/";
        File[] var6 = var0.listFiles();
        if (var6 == null) {
            return new String[0];
        }

        for (File var10 : var6) {
            if (var10.isFile()) {
                String var11 = var1 + var10.getName();
                if (var11.startsWith(var5)) {
                    var11 = var11.substring(var5.length());
                    if (StrUtils.startsWith(var11, var2) && StrUtils.endsWith(var11, var3)) {
                        var4.add(var11);
                    }
                }
            } else if (var10.isDirectory()) {
                String var14 = var1 + var10.getName() + "/";
                String[] var12 = collectFilesFolder(var10, var14, var2, var3);
                var4.addAll(Arrays.asList(var12));
            }
        }

        return (String[])var4.toArray(new String[0]);
    }

    private static String[] collectFilesZIP(File var0, String[] var1, String[] var2) {
        ArrayList var3 = new ArrayList();
        String var4 = "assets/minecraft/";

        try {
            ZipFile var5 = new ZipFile(var0);
            Enumeration var6 = var5.entries();

            while (var6.hasMoreElements()) {
                ZipEntry var7 = (ZipEntry)var6.nextElement();
                String var8 = var7.getName();
                if (var8.startsWith(var4)) {
                    var8 = var8.substring(var4.length());
                    if (StrUtils.startsWith(var8, var1) && StrUtils.endsWith(var8, var2)) {
                        var3.add(var8);
                    }
                }
            }

            var5.close();
            return (String[])var3.toArray(new String[0]);
        } catch (IOException var9) {
            var9.printStackTrace();
            return new String[0];
        }
    }

    private static boolean isLowercase(String var0) {
        return var0.equals(var0.toLowerCase(Locale.ROOT));
    }

    public static Properties readProperties(String var0, String var1) {
        ResourceLocation var2 = new ResourceLocation(var0);

        try {
            InputStream var3 = Config.getResourceStream(var2);
            if (var3 == null) {
                return null;
            }

            PropertiesOrdered var4 = new PropertiesOrdered();
            var4.load(var3);
            var3.close();
            Config.warn(var1 + ": Loading " + var0);
            return var4;
        } catch (FileNotFoundException var5) {
            return null;
        } catch (IOException var6) {
            Config.error(var1 + ": Error reading " + var0);
            return null;
        }
    }

    public static Properties readProperties(InputStream var0, String var1) {
        if (var0 == null) {
            return null;
        }

        try {
            PropertiesOrdered var2 = new PropertiesOrdered();
            var2.load(var0);
            var0.close();
            return var2;
        } catch (IOException var3) {
            return null;
        }
    }
}
