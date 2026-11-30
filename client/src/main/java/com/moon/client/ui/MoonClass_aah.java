package com.moon.client.ui;

import com.moon.client.render.MoonClass_un;
import com.moon.client.render.MoonClass_un_ut;
import com.moon.client.render.MoonClass_us;
import com.moon.client.render.MoonClass_uv;
import com.moon.client.render.MoonClass_uz;

public final class MoonClass_aah {
    private MoonClass_aah() {
    }

    public static float a(MoonClass_un font, float fontSize, float centerY) {
        if (font instanceof MoonClass_un_ut msdfFont) {
            MoonClass_uv glyphBounds = a(msdfFont, 'H');
            if (glyphBounds == null) {
                return centerY - font.M(fontSize) / 2.0F;
            }

            float verticalSum = glyphBounds.top() + glyphBounds.bottom();
            return a(msdfFont, verticalSum, 0.0F, fontSize, centerY);
        } else {
            return centerY - font.M(fontSize) / 2.0F;
        }
    }

    public static float a(MoonClass_un font, float fontSize) {
        if (font instanceof MoonClass_un_ut msdfFont) {
            MoonClass_uv glyphBounds = a(msdfFont, 'H');
            if (glyphBounds != null) {
                return (glyphBounds.top() - glyphBounds.bottom()) * fontSize;
            }
        }

        return font.M(fontSize);
    }

    public static float a(MoonClass_un font, String text, float fontSize, float centerY) {
        if (font instanceof MoonClass_un_ut msdfFont) {
            float maxTop = -Float.MAX_VALUE;
            float minBottom = Float.MAX_VALUE;

            for (char ch : text.toCharArray()) {
                MoonClass_uv glyphBounds = a(msdfFont, ch);
                if (glyphBounds != null) {
                    maxTop = Math.max(maxTop, glyphBounds.top());
                    minBottom = Math.min(minBottom, glyphBounds.bottom());
                }
            }

            return maxTop == -Float.MAX_VALUE ? centerY - font.b(text, fontSize) / 2.0F : a(msdfFont, maxTop, minBottom, fontSize, centerY);
        } else {
            return centerY - font.b(text, fontSize) / 2.0F;
        }
    }

    private static float a(MoonClass_un_ut msdfFont, float top, float bottom, float fontSize, float centerY) {
        MoonClass_uz metrics = msdfFont.getJk().getJu().metrics();
        return centerY - (metrics.xh() - (top + bottom) / 2.0F) * fontSize;
    }

    private static MoonClass_uv a(MoonClass_un_ut msdfFont, char ch) {
        MoonClass_us glyph = msdfFont.getJk().getJs().b(ch);
        return glyph != null && glyph.Jb() != null ? glyph.Jb().plane() : null;
    }
}
