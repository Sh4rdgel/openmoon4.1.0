package net.optifine;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Properties;
import java.util.Set;
import net.minecraft.network.PacketThreadUtil;
import net.minecraft.src.Config;
import net.optifine.util.ResUtils;
import net.optifine.util.StrUtils;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;

public class CustomLoadingScreens {
    private static CustomLoadingScreen[] screens = null;
    private static int screensMinDimensionId = 0;

    public static CustomLoadingScreen getCustomLoadingScreen() {
        if (screens == null) {
            return null;
        }

        int var0 = PacketThreadUtil.lastDimensionId;
        int var1 = var0 - screensMinDimensionId;
        CustomLoadingScreen var2 = null;
        if (var1 >= 0 && var1 < screens.length) {
            var2 = screens[var1];
        }

        return var2;
    }

    public static void update() {
        screens = null;
        screensMinDimensionId = 0;
        Pair var0 = parseScreens();
        screens = (CustomLoadingScreen[])var0.getLeft();
        screensMinDimensionId = (Integer)var0.getRight();
    }

    private static Pair<CustomLoadingScreen[], Integer> parseScreens() {
        String var0 = "optifine/gui/loading/background";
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

        Set var17 = var3.keySet();
        Integer[] var18 = (Integer[])var17.toArray(new Integer[0]);
        Arrays.sort(var18);
        if (var18.length == 0) {
            return new ImmutablePair<>(null, 0);
        }

        String var19 = "optifine/gui/loading/loading.properties";
        Properties var20 = ResUtils.readProperties(var19, "CustomLoadingScreens");
        int var21 = var18[0];
        int var22 = var18[var18.length - 1];
        int var10 = var22 - var21 + 1;
        CustomLoadingScreen[] var11 = new CustomLoadingScreen[var10];

        for (Integer var15 : var18) {
            String var16 = (String)var3.get(var15);
            var11[var15 - var21] = CustomLoadingScreen.parseScreen(var16, var15, var20);
        }

        return new ImmutablePair<>(var11, var21);
    }

    public static void warn(String var0) {
        Config.error("CustomLoadingScreen: " + var0);
    }

    public static void dbg(String var0) {
        Config.warn("CustomLoadingScreen: " + var0);
    }
}
