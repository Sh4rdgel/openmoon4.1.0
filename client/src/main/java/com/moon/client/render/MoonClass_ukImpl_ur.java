package com.moon.client.render;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RequiredArgsConstructor
public class MoonClass_ukImpl_ur implements MoonClass_uk {
    private static final char IW = '§';
    @Getter
    private final Map<String, Float> IX = new ConcurrentHashMap<>();
    @Getter
    private final Map<String, Float> IY = new ConcurrentHashMap<>();
    @Getter
    private final MoonClass_vb IZ;

    @Override
    public float aN(String text) {
        this.IX.computeIfAbsent(text, key -> {
            char[] chars = text.toCharArray();
            float width = 0.0F;
            char prevChar = 0;

            for (int i = 0; i < chars.length; i++) {
                boolean hasPrevChar = prevChar != 0;
                char ch = chars[i];
                if (ch != '\n' && ch != '\r' && ch != '\t') {
                    if (ch == 167) {
                        if (i >= chars.length - 2) {
                            break;
                        }

                        i++;
                    } else {
                        MoonClass_us glyph = this.IZ.b(ch);
                        if (glyph != null) {
                            float kerning = hasPrevChar ? this.IZ.a(prevChar, ch) : 0.0F;
                            width += glyph.advance() + kerning;
                            prevChar = ch;
                        }
                    }
                }
            }

            return width;
        });
        return this.IX.get(text);
    }

    @Override
    public float aO(String text) {
        this.IY.computeIfAbsent(text, key -> {
            char[] chars = text.toCharArray();
            float maxHeight = 0.0F;

            for (int i = 0; i < chars.length; i++) {
                char ch = chars[i];
                if (ch != '\n' && ch != '\r' && ch != '\t') {
                    if (ch == 167) {
                        if (i >= chars.length - 2) {
                            break;
                        }

                        i++;
                    } else {
                        MoonClass_us glyph = this.IZ.b(ch);
                        if (glyph != null && glyph.Jh() > maxHeight) {
                            maxHeight = glyph.Jh();
                        }
                    }
                }
            }

            return maxHeight;
        });
        return this.IY.get(text) + this.IZ.getJy().getJu().metrics().descender();
    }

    @Override
    public float wp() {
        return this.IZ.getJy().getJu().metrics().lineHeight();
    }
}
