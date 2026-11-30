package com.moon.client.util;

public class MoonClass_acf {
    public static int a(int[] colors, double progress) {
        int length = colors.length;
        if (progress > 1.0) {
            progress = 1.0 - progress % 1.0;
        }

        if (progress == 1.0) {
            return colors[0];
        }

        if (progress == 0.0) {
            return colors[length - 1];
        }

        double scaledIndex = Math.max(0.0, (1.0 - progress) * (length - 1));
        int index = (int)scaledIndex;
        int startColor = colors[index];
        int endColor = colors[index + 1];
        return a(startColor, endColor, scaledIndex - index);
    }

    public static int a(int startColor, int endColor, double progress) {
        if (progress > 1.0) {
            progress = 1.0 - progress % 1.0;
        }

        return b(startColor, endColor, progress);
    }

    public static int b(int startColor, int endColor, double progress) {
        double inverseProgress = 1.0 - progress;
        int red = (int)((startColor >> 16 & 0xFF) * inverseProgress + (endColor >> 16 & 0xFF) * progress);
        int green = (int)((startColor >> 8 & 0xFF) * inverseProgress + (endColor >> 8 & 0xFF) * progress);
        int blue = (int)((startColor & 0xFF) * inverseProgress + (endColor & 0xFF) * progress);
        int alpha = (int)((startColor >> 24 & 0xFF) * inverseProgress + (endColor >> 24 & 0xFF) * progress);
        return (alpha & 0xFF) << 24 | (red & 0xFF) << 16 | (green & 0xFF) << 8 | blue & 0xFF;
    }

    public static float[] aP(int color) {
        return new float[]{(color >> 16 & 0xFF) / 255.0F, (color >> 8 & 0xFF) / 255.0F, (color & 0xFF) / 255.0F, (color >> 24 & 0xFF) / 255.0F};
    }
}
