package net.optifine;

import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;

public class Lang {
    private static final Splitter splitter = Splitter.on('=').limit(2);
    private static final Pattern pattern = Pattern.compile("%(\\d+\\$)?[\\d.]*[df]");

    public static void resourcesReloaded() {
        Map var0 = I18n.getLocaleProperties();
        ArrayList var1 = new ArrayList();
        String var2 = "optifine/lang/";
        String var3 = "en_US";
        String var4 = ".lang";
        var1.add(var2 + var3 + var4);
        if (!Config.getGameSettings().language.equals(var3)) {
            var1.add(var2 + Config.getGameSettings().language + var4);
        }

        String[] var5 = (String[])var1.toArray(new String[0]);
        loadResources(Config.getDefaultResourcePack(), var5, var0);
        IResourcePack[] var6 = Config.getResourcePacks();

        for (IResourcePack var10 : var6) {
            loadResources(var10, var5, var0);
        }
    }

    private static void loadResources(IResourcePack var0, String[] var1, Map var2) {
        try {
            for (String var6 : var1) {
                ResourceLocation var7 = new ResourceLocation(var6);
                if (var0.resourceExists(var7)) {
                    InputStream var8 = var0.getInputStream(var7);
                    if (var8 != null) {
                        loadLocaleData(var8, var2);
                    }
                }
            }
        } catch (IOException var9) {
            var9.printStackTrace();
        }
    }

    public static void loadLocaleData(InputStream var0, Map var1) throws IOException {
        Iterator var2 = IOUtils.readLines(var0, StandardCharsets.UTF_8).iterator();
        var0.close();

        while (var2.hasNext()) {
            String var3 = (String)var2.next();
            if (!var3.isEmpty() && var3.charAt(0) != '#') {
                String[] var4 = Iterables.toArray(splitter.split(var3), String.class);
                if (var4.length == 2) {
                    String var5 = var4[0];
                    String var6 = pattern.matcher(var4[1]).replaceAll("%$1s");
                    var1.put(var5, var6);
                }
            }
        }
    }

    public static String get(String url) {
        return I18n.format(url);
    }

    public static String get(String url, String var1) {
        String var2 = I18n.format(url);
        return var2 != null && !var2.equals(url) ? var2 : var1;
    }

    public static String getOn() {
        return I18n.format("options.on");
    }

    public static String getOff() {
        return I18n.format("options.off");
    }

    public static String getFast() {
        return I18n.format("options.graphics.fast");
    }

    public static String getFancy() {
        return I18n.format("options.graphics.fancy");
    }

    public static String getDefault() {
        return I18n.format("generator.default");
    }
}
