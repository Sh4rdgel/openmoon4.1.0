package net.optifine.util;

import java.util.ArrayList;
import java.util.StringTokenizer;

public class StrUtils {
    public static boolean equalsMask(String var0, String var1, char var2, char var3) {
        if (var1 == null || var0 == null) {
            return var1 == var0;
        }

        if (var1.indexOf(var2) < 0) {
            return var1.indexOf(var3) < 0 ? var1.equals(var0) : endsWithMaskSingle(var0, var1, var3);
        }

        int var4 = var1.indexOf(var2);
        int var5 = var1.lastIndexOf(var2);
        int var6 = var1.length() - var5 - 1;
        if (var0.length() >= var4 && a(var0, 0, var1, 0, var4, var3)) {
            if (var0.length() >= var6 && a(var0, var0.length() - var6, var1, var5 + 1, var1.length(), var3)) {
                int var7 = 0;
                int var8 = 0;

                while (var8 <= var1.length()) {
                    int var9 = var1.indexOf(var2, var8);
                    if (var9 < 0) {
                        var9 = var1.length();
                    }

                    if (var9 > var8) {
                        int var10 = b(var0, var7, var1, var8, var9, var3);
                        if (var10 < 0) {
                            return false;
                        }

                        var7 = var10 + (var9 - var8);
                    }

                    var8 = var9 + 1;
                }

                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    private static boolean a(String var0, int var1, String var2, int var3, int var4, char var5) {
        for (int var6 = var3; var6 < var4; var6++) {
            char var7 = var2.charAt(var6);
            if (var7 != var5 && var0.charAt(var1 + var6 - var3) != var7) {
                return false;
            }
        }

        return true;
    }

    private static int b(String var0, int var1, String var2, int var3, int var4, char var5) {
        int var6 = var4 - var3;

        for (int var7 = var1; var7 + var6 <= var0.length(); var7++) {
            if (a(var0, var7, var2, var3, var4, var5)) {
                return var7;
            }
        }

        return -1;
    }

    private static boolean endsWithMaskSingle(String var0, String var1, char var2) {
        if (var0 != null && var1 != null) {
            if (var0.length() != var1.length()) {
                return false;
            }

            for (int var3 = 0; var3 < var1.length(); var3++) {
                char var4 = var1.charAt(var3);
                if (var4 != var2 && var0.charAt(var3) != var4) {
                    return false;
                }
            }

            return true;
        } else {
            return var0 == var1;
        }
    }

    public static boolean equalsMask(String var0, String[] var1, char var2) {
        for (String var6 : var1) {
            if (equalsMask(var0, var6, var2)) {
                return true;
            }
        }

        return false;
    }

    public static boolean equalsMask(String var0, String var1, char var2) {
        if (var1 != null && var0 != null) {
            if (var1.indexOf(var2) < 0) {
                return var1.equals(var0);
            }

            ArrayList var3 = new ArrayList();
            String var4 = var2 + "";
            if (var1.startsWith(var4)) {
                var3.add("");
            }

            StringTokenizer var5 = new StringTokenizer(var1, var4);

            while (var5.hasMoreElements()) {
                var3.add(var5.nextToken());
            }

            if (var1.endsWith(var4)) {
                var3.add("");
            }

            String var6 = (String)var3.get(0);
            if (!var0.startsWith(var6)) {
                return false;
            }

            String var7 = (String)var3.get(var3.size() - 1);
            if (!var0.endsWith(var7)) {
                return false;
            }

            int var8 = 0;

            for (int var9 = 0; var9 < var3.size(); var9++) {
                String var10 = (String)var3.get(var9);
                if (var10.length() > 0) {
                    int var11 = var0.indexOf(var10, var8);
                    if (var11 < 0) {
                        return false;
                    }

                    var8 = var11 + var10.length();
                }
            }

            return true;
        } else {
            return var1 == var0;
        }
    }

    public static String[] split(String var0, String var1) {
        if (var0 != null && var0.length() > 0) {
            if (var1 == null) {
                return new String[]{var0};
            }

            ArrayList var2 = new ArrayList();
            int var3 = 0;

            for (int var4 = 0; var4 < var0.length(); var4++) {
                char var5 = var0.charAt(var4);
                if (equals(var5, var1)) {
                    var2.add(var0.substring(var3, var4));
                    var3 = var4 + 1;
                }
            }

            var2.add(var0.substring(var3));
            return (String[])var2.toArray(new String[0]);
        } else {
            return new String[0];
        }
    }

    private static boolean equals(char var0, String var1) {
        for (int var2 = 0; var2 < var1.length(); var2++) {
            if (var1.charAt(var2) == var0) {
                return true;
            }
        }

        return false;
    }

    public static boolean equalsTrim(String var0, String var1) {
        if (var0 != null) {
            var0 = var0.trim();
        }

        if (var1 != null) {
            var1 = var1.trim();
        }

        return equals(var0, var1);
    }

    public static boolean isEmpty(String var0) {
        return var0 == null || var0.trim().length() == 0;
    }

    public static String stringInc(String var0) {
        int var1 = parseInt(var0, -1);
        if (var1 == -1) {
            return "";
        }

        String var2 = ++var1 + "";
        return var2.length() > var0.length() ? "" : fillLeft(var1 + "", var0.length(), '0');
    }

    public static int parseInt(String input, int min) {
        if (input == null) {
            return min;
        }

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException var3) {
            return min;
        }
    }

    public static boolean isFilled(String var0) {
        return !isEmpty(var0);
    }

    public static String addSuffixCheck(String var0, String var1) {
        StringBuilder var2 = new StringBuilder(var0);

        for (int var3 = 0; var3 < var1.length(); var3++) {
            if (var2.toString().indexOf(var1.charAt(var3)) < 0) {
                var2.append(var1.charAt(var3));
            }
        }

        return var2.toString();
    }

    public static String fillLeft(String var0, int var1, char var2) {
        if (var0 == null) {
            var0 = "";
        }

        if (var0.length() >= var1) {
            return var0;
        }

        StringBuilder var3 = new StringBuilder();
        int var4 = var1 - var0.length();

        while (var3.length() < var4) {
            var3.append(var2);
        }

        return var3 + var0;
    }

    public static String fillRight(String var0, int var1, char var2) {
        if (var0 == null) {
            var0 = "";
        }

        if (var0.length() >= var1) {
            return var0;
        }

        StringBuilder var3 = new StringBuilder(var0);

        while (var3.length() < var1) {
            var3.append(var2);
        }

        return var3.toString();
    }

    public static boolean equals(Object var0, Object var1) {
        return var0 == var1 || var0 != null && var0.equals(var1) || var1 != null && var1.equals(var0);
    }

    public static boolean startsWith(String var0, String[] var1) {
        if (var0 == null) {
            return false;
        }

        if (var1 == null) {
            return false;
        }

        for (String var5 : var1) {
            if (var0.startsWith(var5)) {
                return true;
            }
        }

        return false;
    }

    public static boolean endsWith(String var0, String[] var1) {
        if (var0 == null) {
            return false;
        }

        if (var1 == null) {
            return false;
        }

        for (String var5 : var1) {
            if (var0.endsWith(var5)) {
                return true;
            }
        }

        return false;
    }

    public static String trimTrailing(String var0, String var1) {
        if (var0 != null && var1 != null && var0.startsWith(var1)) {
            var0 = var0.substring(var1.length());
        }

        return var0;
    }

    public static String trimLeading(String var0, String var1) {
        if (var0 != null && var1 != null && var0.endsWith(var1)) {
            var0 = var0.substring(0, var0.length() - var1.length());
        }

        return var0;
    }

    public static String replaceSuffix(String var0, String var1, String var2) {
        if (var0 == null || var1 == null) {
            return var0;
        }

        if (!var0.endsWith(var1)) {
            return var0;
        }

        if (var2 == null) {
            var2 = "";
        }

        var0 = var0.substring(0, var0.length() - var1.length());
        return var0 + var2;
    }

    public static String getSegment(String var0, String var1, String var2) {
        if (var0 == null || var1 == null) {
            return var0;
        }

        if (!var0.startsWith(var1)) {
            return var0;
        }

        if (var2 == null) {
            var2 = "";
        }

        var0 = var0.substring(var1.length());
        return var2 + var0;
    }

    public static int findPrefix(String[] var0, String var1) {
        if (var0 != null && var1 != null) {
            for (int var2 = 0; var2 < var0.length; var2++) {
                String var3 = var0[var2];
                if (var3.startsWith(var1)) {
                    return var2;
                }
            }
        }

        return -1;
    }

    public static int findSuffix(String[] var0, String var1) {
        if (var0 != null && var1 != null) {
            for (int var2 = 0; var2 < var0.length; var2++) {
                String var3 = var0[var2];
                if (var3.endsWith(var1)) {
                    return var2;
                }
            }
        }

        return -1;
    }

    public static String[] remove(String[] var0, int var1, int var2) {
        if (var0 == null) {
            return var0;
        }

        if (var2 > 0 && var1 < var0.length) {
            if (var1 >= var2) {
                return var0;
            }

            ArrayList var3 = new ArrayList(var0.length);

            for (int var4 = 0; var4 < var0.length; var4++) {
                String var5 = var0[var4];
                if (var4 < var1 || var4 >= var2) {
                    var3.add(var5);
                }
            }

            return (String[])var3.toArray(new String[0]);
        } else {
            return var0;
        }
    }

    public static String removeSuffix(String var0, String[] var1) {
        if (var0 != null && var1 != null) {
            int var2 = var0.length();

            for (String var6 : var1) {
                var0 = trimLeading(var0, var6);
                if (var0.length() != var2) {
                    break;
                }
            }
        }

        return var0;
    }

    public static String removePrefix(String var0, String[] var1) {
        if (var0 != null && var1 != null) {
            int var2 = var0.length();

            for (String var6 : var1) {
                var0 = trimTrailing(var0, var6);
                if (var0.length() != var2) {
                    break;
                }
            }
        }

        return var0;
    }

    public static String removePrefixSuffix(String var0, String[] var1, String[] var2) {
        var0 = removePrefix(var0, var1);
        return removeSuffix(var0, var2);
    }

    public static String removePrefixSuffix(String var0, String var1, String var2) {
        return removePrefixSuffix(var0, new String[]{var1}, new String[]{var2});
    }

    public static String replacePrefix(String var0, String var1, String var2) {
        if (var0 != null && var1 != null && var2 != null) {
            int var3 = var0.indexOf(var1);
            if (var3 < 0) {
                return null;
            }

            int var4 = var0.indexOf(var2, var3);
            return var4 < 0 ? null : var0.substring(var3, var4 + var2.length());
        } else {
            return null;
        }
    }

    public static String removePrefix(String var0, String var1) {
        return var0 != null && var1 != null ? (var0.endsWith(var1) ? var0 : var0 + var1) : var0;
    }

    public static String addPrefixCheck(String var0, String var1) {
        return var0 != null && var1 != null ? (var0.endsWith(var1) ? var0 : var1 + var0) : var0;
    }

    public static String trim(String var0, String var1) {
        if (var0 != null && var1 != null) {
            var0 = removeSuffix(var0, var1);
            var0 = addIfNotContains(var0, var1);
        }

        return var0;
    }

    public static String removeSuffix(String var0, String var1) {
        if (var0 != null && var1 != null) {
            int var2 = var0.length();

            for (int var3 = 0; var3 < var2; var3++) {
                char var4 = var0.charAt(var3);
                if (var1.indexOf(var4) < 0) {
                    return var0.substring(var3);
                }
            }

            return "";
        } else {
            return var0;
        }
    }

    public static String addIfNotContains(String var0, String var1) {
        if (var0 != null && var1 != null) {
            int var2 = var0.length();

            int var3;
            for (var3 = var2; var3 > 0; var3--) {
                char var4 = var0.charAt(var3 - 1);
                if (var1.indexOf(var4) < 0) {
                    break;
                }
            }

            return var3 == var2 ? var0 : var0.substring(0, var3);
        } else {
            return var0;
        }
    }
}
