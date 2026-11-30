package net.minecraft.util;

import java.util.regex.Pattern;

public class StringUtils {
    private static final Pattern aJZ = Pattern.compile("(?i)\\u00A7[0-9A-FK-OR]");
    private static final Pattern aKa = Pattern.compile("(?i)\\u00A7[0-9A-Za-z]");

    public static String ticksToElapsedTime(int ticks) {
        int i = ticks / 20;
        int j = i / 60;
        i %= 60;
        return i < 10 ? j + ":0" + i : j + ":" + i;
    }

    public static String stripControlCodes(String text) {
        return aJZ.matcher(text).replaceAll("");
    }

    public static String gn(String text) {
        return aKa.matcher(text).replaceAll("");
    }

    public static boolean isNullOrEmpty(String string) {
        return org.apache.commons.lang3.StringUtils.isEmpty(string);
    }
}
