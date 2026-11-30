package com.moon.client.ui;

import com.moon.client.render.GlyphMetrics;
import com.moon.client.render.MoonClass_un;

public final class MoonClass_aah {
    private MoonClass_aah() {
    }

    public static float a(MoonClass_un font, float size, float centerY) {
        GlyphMetrics metrics = a(font, 'H');
        if (metrics == null) {
            return centerY - font.M(size) / 2.0F;
        }

        float sum = metrics.top() + metrics.bottom();
        return a(font, sum, 0.0F, size, centerY);
    }

    public static float a(MoonClass_un font, float size) {
        GlyphMetrics metrics = a(font, 'H');
        return metrics != null ? (metrics.height() + 0.64F) * size : font.M(size);
    }

    public static float a(MoonClass_un font, String text, float size, float centerY) {
        float maxTop = -Float.MAX_VALUE;
        float minBottom = Float.MAX_VALUE;
        int index = 0;

        while (index < text.length()) {
            GlyphMetrics metrics = a(font, text.codePointAt(index));
            if (metrics != null) {
                maxTop = Math.max(maxTop, metrics.top());
                minBottom = Math.min(minBottom, metrics.bottom());
            }

            index += Character.charCount(text.codePointAt(index));
        }

        return maxTop == -Float.MAX_VALUE ? centerY - font.b(text, size) / 2.0F : a(font, maxTop, minBottom, size, centerY);
    }

    private static float a(MoonClass_un font, float top, float bottom, float size, float centerY) {
        return centerY - font.aN(size) + (top + bottom) / 2.0F * size;
    }

    private static GlyphMetrics a(MoonClass_un font, int codePoint) {
        GlyphMetrics metrics = font.aq(codePoint);
        return metrics != null && metrics.visible() ? metrics : null;
    }
}
