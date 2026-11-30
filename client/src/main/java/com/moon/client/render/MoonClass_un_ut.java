package com.moon.client.render;
import lombok.Getter;

import com.moon.client.via.MoonClass_qg;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class MoonClass_un_ut extends MoonClass_un {
    @Getter
    private final MoonClass_uk Jj;
    @Getter
    private final MoonClass_va Jk = new MoonClass_va();
    @Getter
    private final float Jl;
    @Getter
    private final float Jm;
    @Getter
    private final float Jn;
    @Getter
    public boolean Jo;

    public MoonClass_un_ut(String fontPath, float smoothness, float boldModifier, float baseWeight) {
        this.Jl = smoothness;
        this.Jm = boldModifier;
        this.Jn = baseWeight;
        this.Jk.aR(fontPath);
        this.Jj = new MoonClass_ukImpl_ur(this.Jk.getJs());
    }

    public void a(MoonClass_qg batch, String text, float size, float x, float y, int color, boolean applyColorCodes, boolean shadow, float weightOffset, float smoothnessOffset) {
        char[] chars = text.toCharArray();
        MoonClass_vb provider = this.Jk.getJs();
        FontRenderContext context = FontRenderContext.builder().IP(chars).initialColor(color).applyColorCodes(applyColorCodes).build();
        MoonClass_uw fontData = this.Jk.getJu();
        float lineHeight = fontData.metrics().lineHeight() * size;
        float xOffset = 0.0F;
        char prevChar = 0;

        for (int i = 0; i < chars.length; i++) {
            char ch = chars[i];
            boolean hasPrevChar = prevChar != 0;
            if (ch != '\n' && ch != '\r' && ch != '\t') {
                if (context.am(i)) {
                    i++;
                } else {
                    FontColorState colorState = context.IO();
                    MoonClass_us glyph = provider.b(ch);
                    if (glyph != null) {
                        glyph.size(size);
                        float kerning = hasPrevChar ? provider.a(prevChar, ch) : 0.0F;
                        if (colorState.obfuscated() && glyph.Jb().plane() != null) {
                            MoonClass_us baseGlyph = glyph;
                            glyph = provider.a(baseGlyph);

                            while (glyph == null) {
                                glyph = provider.a(baseGlyph);
                            }

                            kerning = hasPrevChar ? provider.a(prevChar, (char)glyph.Jb().unicode()) : 0.0F;
                            glyph.size(size);
                        }

                        if (shadow && context.IS()) {
                            context.IS(false);
                            batch.a(glyph.a(x + xOffset + kerning * size + 0.5F, y + 0.5F, this.Jl + smoothnessOffset, this.Jm, weightOffset, this.Jn, true, context));
                            context.IS(true);
                        }

                        batch.a(glyph.a(x + xOffset + kerning * size, y, this.Jl + smoothnessOffset, this.Jm, weightOffset, this.Jn, false, context));
                        boolean isBlankGlyph = glyph.Jb().plane() == null;
                        float advanceWidth = i == chars.length - 1 ? glyph.advance() * size : (glyph.advance() + kerning) * size;
                        if (!isBlankGlyph) {
                            float underlineThickness = fontData.metrics().underlineThickness() * size;
                            float lineStartX = x + xOffset;
                            if (colorState.strikethrough()) {
                                float strikeY = y + lineHeight / 2.0F;
                                if (shadow && context.IS()) {
                                    context.IS(false);
                                    batch.a(MoonClass_sjImpl_sl.a(lineStartX + 0.5F, strikeY + 0.5F, lineStartX + advanceWidth, strikeY + underlineThickness, Integer.MIN_VALUE));
                                    context.IS(true);
                                }

                                batch.a(MoonClass_sjImpl_sl.a(lineStartX, strikeY, lineStartX + advanceWidth, strikeY + underlineThickness, context.IR()));
                            } else if (colorState.underlined()) {
                                float underlineYOffset = fontData.metrics().underlineY() * size;
                                float underlineY = y + lineHeight + underlineYOffset * 2.0F;
                                if (shadow && context.IS()) {
                                    context.IS(false);
                                    batch.a(MoonClass_sjImpl_sl.a(lineStartX + 0.5F, underlineY + 0.5F, lineStartX + advanceWidth, underlineY + underlineThickness, Integer.MIN_VALUE));
                                    context.IS(true);
                                }

                                batch.a(MoonClass_sjImpl_sl.a(lineStartX, underlineY, lineStartX + advanceWidth, underlineY + underlineThickness, context.IR()));
                            }
                        }

                        xOffset += advanceWidth;
                        prevChar = ch;
                    }
                }
            }
        }
    }

    @Override
    public void a(MoonClass_qg batch, String text, float size, float x, float y, int color, boolean applyColorCodes, boolean shadow, float weightOffset) {
        this.a(batch, text, size, x, y, color, applyColorCodes, shadow, weightOffset, 0.0F);
    }

    @Override
    public void wC() {
        ResourceLocation texture = this.Jk.getJt();
        Minecraft.getMinecraft().getTextureManager().bindTexture(texture);
        if (this.Jo) {
            GL11.glTexParameterf(3553, 10240, 9729.0F);
            GL11.glTexParameterf(3553, 10241, 9729.0F);
            this.Jo = false;
        }
    }

    @Override
    public float a(String text, float size) {
        return this.Jj.aN(text) * size;
    }

    @Override
    public float b(String text, float size) {
        return this.getJj().aO(text) * size;
    }

    @Override
    public float M(float size) {
        return this.Jj.wp() * size;
    }
}
