package com.moon.client.render;

import com.moon.client.util.MoonClass_acf;
import com.moon.client.via.MoonClass_qg;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector3f;

public class MoonClass_ub_ui extends MoonClass_ub {
    private static final int It = 128;
    private static final int Iu = 128;
    private static final int Iv = 100;
    private static final char Iw = '§';
    private final Map<String, Float> Ix = new HashMap<>();
    private final int[] Iy = new int[32];
    private final float Iz;
    private final float IA;
    private final ResourceLocation IB;
    private final MoonClass_ug[] IC = new MoonClass_ug[256];

    public MoonClass_ub_ui(String fontName, float fontHeight, float scaleFactor) {
        this.IB = new ResourceLocation("bit/" + fontName + ".png");
        this.Iz = fontHeight * scaleFactor;
        this.IA = scaleFactor;
        MoonClass_uh fontData = MoonClass_uj.aM(fontName);

        for (MoonClass_ug glyph : fontData.chars()) {
            this.IC[glyph.id()] = glyph;
        }

        this.wo();
    }

    private void wo() {
        for (int i = 0; i < 32; i++) {
            int offset = (i >> 3 & 1) * 85;
            int red = (i >> 2 & 1) * 170 + offset;
            int green = (i >> 1 & 1) * 170 + offset;
            int blue = (i & 1) * 170 + offset;
            if (i == 6) {
                red += 85;
            }

            if (i >= 16) {
                red /= 4;
                green /= 4;
                blue /= 4;
            }

            this.Iy[i] = (red & 0xFF) << 16 | (green & 0xFF) << 8 | blue & 0xFF;
        }
    }

    @Override
    public void a(MoonClass_qg batch, String text, float x, float y, int color, boolean ignoreColorCodes) {
        float scale = this.IA;
        x *= scale;
        y *= scale;
        float currentX = x;
        float[] rgba = MoonClass_acf.aP(color);
        char[] chars = text.toCharArray();

        for (int i = 0; i < chars.length; i++) {
            char ch = text.charAt(i);
            if (ch < 256) {
                if (ch == ' ') {
                    currentX += 3.0F;
                } else if (ch == 167 && i + 1 < text.length()) {
                    if (!ignoreColorCodes) {
                        int colorIndex = "0123456789abcdefklmnor".indexOf(text.charAt(i + 1));
                        if (colorIndex < 16) {
                            if (colorIndex < 0) {
                                colorIndex = 15;
                            }

                            int paletteColor = this.Iy[colorIndex];
                            color = new Color(paletteColor >> 16 & 0xFF, paletteColor >> 8 & 0xFF, paletteColor & 0xFF, (int)(rgba[3] * 255.0F)).getRGB();
                        } else if (colorIndex == 21) {
                            color = new Color((int)(rgba[0] * 255.0F), (int)(rgba[1] * 255.0F), (int)(rgba[2] * 255.0F), (int)(rgba[3] * 255.0F)).getRGB();
                        }
                    }

                    i++;
                } else {
                    MoonClass_ug glyph = this.IC[ch];
                    if (glyph != null) {
                        float glyphEndX = currentX + glyph.w();
                        float glyphEndY = y + glyph.h();
                        float u1 = glyph.x() / 128.0F;
                        float v1 = glyph.y() / 128.0F;
                        float u2 = (glyph.x() + glyph.w()) / 128.0F;
                        float v2 = (glyph.y() + glyph.h()) / 128.0F;
                        batch.a(MoonClass_sjImpl_sw.a(currentX, y, glyphEndX, glyphEndY, u1, v1, u2, v2, color));
                        currentX += glyph.w() + 1;
                    }
                }
            }
        }
    }

    @Override
    public void c(Matrix4f matrix) {
        GlStateManager.enableLighting();
        GlStateManager.enableBlend();
        Minecraft.getMinecraft().getTextureManager().bindTexture(this.IB);
        float scale = this.IA;
        matrix.h(new Vector3f(1.0F / scale, 1.0F / scale, 1.0F));
    }

    @Override
    public void d(Matrix4f matrix) {
        GlStateManager.bindTexture(0);
        matrix.h(new Vector3f(this.IA, this.IA, 1.0F));
    }

    @Override
    public float aL(String text) {
        if (this.Ix.containsKey(text)) {
            return this.Ix.get(text);
        }

        float width = 0.0F;
        int length = text.toCharArray().length;

        for (int i = 0; i < length; i++) {
            char ch = text.charAt(i);
            if (ch < 256) {
                if (ch == ' ') {
                    width += 3.0F;
                } else if (ch == 167 && i + 1 < text.length()) {
                    i++;
                } else {
                    MoonClass_ug glyph = this.IC[ch];
                    if (glyph != null) {
                        width += glyph.w() + 1;
                    }
                }
            }
        }

        this.Ix.put(text, width - 1.0F);
        return width - 1.0F;
    }

    @Override
    public float height() {
        return this.Iz / this.IA;
    }
}
