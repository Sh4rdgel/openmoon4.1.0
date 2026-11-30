package com.moon.client.render;

import com.moon.client.via.MoonClass_qg;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import lombok.Generated;

public class SlugFontRenderer extends MoonClass_un {
    private static final int KO = 4096;
    private static final float KP = 0.2F;
    private static final float KQ = 0.5F;
    private static final int KR = Integer.MIN_VALUE;
    private final RobotoMediumEnum_uq KS;
    private final SlugFontManager KT;
    private final SlugFontFace KU;
    private final Map<String, ShapedTextLayout> KV = Collections.synchronizedMap(new LinkedHashMap<String, ShapedTextLayout>(256, 0.75F, true) {
        @Override
        protected boolean removeEldestEntry(Entry<String, ShapedTextLayout> eldest) {
            return this.size() > 4096;
        }
    });

    public SlugFontRenderer(RobotoMediumEnum_uq fontDef, SlugFontManager fontManager) {
        this.KS = fontDef;
        this.KT = fontManager;
        this.KU = fontManager.c(fontDef);
    }

    @Override
    public void a(MoonClass_qg target, String text, float size, float x, float y, int color, boolean applyColors, boolean shadow, float extraDilation) {
        ShapedTextLayout layout = this.aR(text);
        float baselineY = y + this.KU.wN() * size;
        if (shadow && applyColors) {
            this.a(target, layout, size, x + 0.5F, y + 0.5F, baselineY + 0.5F, color, false, true, extraDilation);
        }

        this.a(target, layout, size, x, y, baselineY, color, applyColors, false, extraDilation);
    }

    @Override
    public void wC() {
    }

    @Override
    public float a(String text, float size) {
        return this.aR(text).width() * size;
    }

    @Override
    public float b(String text, float size) {
        float maxHeight = 0.0F;

        for (StyledTextRun run : this.aR(text).runs()) {
            float padding = 2.0F * run.font().qR() / run.font().wR();

            for (ShapedGlyph glyph : run.shaped().glyphs()) {
                maxHeight = Math.max(maxHeight, glyph.height() - padding);
            }
        }

        return (maxHeight + 0.64F + this.KU.wK()) * size;
    }

    @Override
    public float M(float size) {
        return this.KU.wI() * size;
    }

    @Override
    public float aN(float size) {
        return this.KU.wN() * size;
    }

    @Override
    public GlyphMetrics aq(int codePoint) {
        SlugFontFace face = this.KT.a(this.KS, codePoint, false);
        return face == null ? null : face.aq(codePoint);
    }

    private void a(
        MoonClass_qg target,
        ShapedTextLayout layout,
        float size,
        float x,
        float y,
        float baselineY,
        int baseColor,
        boolean applyColors,
        boolean shadowPass,
        float extraDilation
    ) {
        float lineHeight = this.KU.wI() * size;
        float underlineThickness = this.KU.wL() * size;

        for (StyledTextRun run : layout.runs()) {
            int runColor = shadowPass ? Integer.MIN_VALUE : (applyColors && run.colorCode() >= 0 ? FontRenderContext.k(run.colorCode(), baseColor) : baseColor);
            boolean syntheticBold = run.bold() && !run.font().bold();
            float dilation = this.KS.smoothness() + (syntheticBold ? this.KS.boldModifier() : 0.0F) + extraDilation;
            float runX = x + run.x() * size;

            for (ShapedGlyph shapedGlyph : run.shaped().glyphs()) {
                if (!shapedGlyph.glyph().xt()) {
                    this.KT.a(run.font(), shapedGlyph.glyph());
                }

                if (shapedGlyph.glyph().header() >= 0) {
                    target.a(
                        SlugGlyphCommand.a(
                            runX + shapedGlyph.x() * size,
                            baselineY + shapedGlyph.y() * size,
                            shapedGlyph.width() * size,
                            shapedGlyph.height() * size,
                            baselineY,
                            run.italic() ? 0.2F : 0.0F,
                            shapedGlyph.glyph(),
                            shapedGlyph.atlasCache(),
                            dilation,
                            size,
                            run.font().wY(),
                            runColor
                        )
                    );
                }
            }

            float runEndX = runX + run.shaped().advance() * size;
            if (run.strikethrough()) {
                float strikeY = y + lineHeight / 2.0F;
                target.a(SlugDecorationCommand.a(runX, strikeY, runEndX, strikeY + underlineThickness, runColor));
            } else if (run.underlined()) {
                float underlineY = y + lineHeight + this.KU.wM() * size * 2.0F;
                target.a(SlugDecorationCommand.a(runX, underlineY, runEndX, underlineY + underlineThickness, runColor));
            }
        }
    }

    private ShapedTextLayout aR(String text) {
        ShapedTextLayout cached = this.KV.get(text);
        if (cached != null) {
            return cached;
        }

        ShapedTextLayout layout = this.aS(text);
        if (!layout.obfuscated()) {
            this.KV.put(text, layout);
        }

        return layout;
    }

    private ShapedTextLayout aS(String text) {
        char[] chars = text.toCharArray();
        FontRenderContext context = FontRenderContext.builder().IP(chars).applyColorCodes(true).build();
        FontColorState style = context.IO();
        SlugFontRenderer.RunBuilder builder = new SlugFontRenderer.RunBuilder();

        for (int index = 0; index < chars.length; index++) {
            char ch = chars[index];
            if (ch != '\n' && ch != '\r' && ch != '\t') {
                if (context.am(index)) {
                    index++;
                } else {
                    int codePoint = Character.codePointAt(chars, index);
                    if (Character.isSupplementaryCodePoint(codePoint)) {
                        index++;
                    }

                    SlugFontFace face = this.KT.a(this.KS, codePoint, style.bold());
                    if (face != null) {
                        if (style.obfuscated()) {
                            codePoint = face.at(codePoint);
                        }

                        builder.a(face, codePoint, context.colorCode(), style);
                    }
                }
            }
        }

        return builder.xd();
    }

    @Generated
    public RobotoMediumEnum_uq xb() {
        return this.KS;
    }

    @Generated
    public SlugFontManager wD() {
        return this.KT;
    }

    @Generated
    public SlugFontFace font() {
        return this.KU;
    }

    @Generated
    public Map<String, ShapedTextLayout> xc() {
        return this.KV;
    }

    private static class RunBuilder {
        private final List<StyledTextRun> KX = new ArrayList<>();
        private final StringBuilder KY = new StringBuilder();
        private SlugFontFace KU;
        private int JU;
        private boolean JJ;
        private boolean JK;
        private boolean JN;
        private boolean JM;
        private boolean JL;
        private float KZ;

        private void a(SlugFontFace face, int codePoint, int colorCode, FontColorState style) {
            boolean sameRun = face == this.KU
                && colorCode == this.JU
                && style.bold() == this.JJ
                && style.italic() == this.JK
                && style.underlined() == this.JN
                && style.strikethrough() == this.JM;
            if (!sameRun) {
                this.flush();
                this.KU = face;
                this.JU = colorCode;
                this.JJ = style.bold();
                this.JK = style.italic();
                this.JN = style.underlined();
                this.JM = style.strikethrough();
            }

            this.JL = this.JL | style.obfuscated();
            this.KY.appendCodePoint(codePoint);
        }

        private void flush() {
            if (!this.KY.isEmpty()) {
                StyledTextRun run = new StyledTextRun(this.KU, this.KU.aP(this.KY.toString()), this.KZ, this.JU, this.JJ, this.JK, this.JN, this.JM);
                this.KX.add(run);
                this.KZ = this.KZ + run.shaped().advance();
                this.KY.setLength(0);
            }
        }

        private ShapedTextLayout xd() {
            this.flush();
            return new ShapedTextLayout(this.KZ, List.copyOf(this.KX), this.JL);
        }
    }
}
