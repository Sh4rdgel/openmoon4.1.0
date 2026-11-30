package com.moon.client.render;

import com.moon.client.via.MoonClass_qg;
import java.awt.Color;

public abstract class MoonClass_un {
    private static final float IT = 0.5F;
    public static final float JZ = 0.32F;

    public abstract void a(MoonClass_qg batch, String text, float size, float x, float y, int color, boolean applyColorCodes, boolean shadow, float weightOffset);

    public void b(MoonClass_qg batch, String text, float size, float x, float y, int color) {
        this.a(batch, text, size, x, y, color, true, true, 0.0F);
    }

    public void a(MoonClass_qg batch, String text, float size, float x, float y, int color, boolean applyColorCodes) {
        this.a(batch, text, size, x, y, color, applyColorCodes, false, 0.0F);
    }

    public void c(MoonClass_qg batch, String text, float size, float x, float y, int color) {
        this.a(batch, text, size, x, y, color, true, false, 0.0F);
    }

    public void a(MoonClass_qg batch, String text, float size, float x, float y, int color) {
        this.a(batch, text, size, x - 0.5F, y - 0.5F, Color.BLACK.getRGB(), false);
        this.a(batch, text, size, x + 0.5F, y + 0.5F, Color.BLACK.getRGB(), false);
        this.a(batch, text, size, x + 0.5F, y - 0.5F, Color.BLACK.getRGB(), false);
        this.a(batch, text, size, x - 0.5F, y + 0.5F, Color.BLACK.getRGB(), false);
        this.a(batch, text, size, x, y - 0.5F, Color.BLACK.getRGB(), false);
        this.a(batch, text, size, x, y + 0.5F, Color.BLACK.getRGB(), false);
        this.a(batch, text, size, x - 0.5F, y, Color.BLACK.getRGB(), false);
        this.a(batch, text, size, x + 0.5F, y, Color.BLACK.getRGB(), false);
        this.a(batch, text, size, x, y, color, true);
    }

    public abstract void wC();

    public abstract float a(String text, float size);

    public abstract float b(String text, float size);

    public abstract float M(float size);

    public abstract float aN(float size);

    public abstract GlyphMetrics aq(int codePoint);

    public String a(String text, int maxWidth, float size, boolean reverse) {
        StringBuilder builder = new StringBuilder();
        float width = 0.0F;
        int startIndex = reverse ? text.length() - 1 : 0;
        int step = reverse ? -1 : 1;
        boolean expectFormatCode = false;
        boolean bold = false;

        for (int i = startIndex; i >= 0 && i < text.length() && width < maxWidth; i += step) {
            char ch = text.charAt(i);
            float charWidth = this.a(ch + "", size);
            if (expectFormatCode) {
                expectFormatCode = false;
                if (ch == 'l' || ch == 'L') {
                    bold = true;
                } else if (ch == 'r' || ch == 'R') {
                    bold = false;
                }
            } else if (charWidth < 0.0F) {
                expectFormatCode = true;
            } else {
                width += charWidth;
                if (bold) {
                    width++;
                }
            }

            if (width > maxWidth) {
                break;
            }

            if (reverse) {
                builder.insert(0, ch);
            } else {
                builder.append(ch);
            }
        }

        return builder.toString();
    }
}
