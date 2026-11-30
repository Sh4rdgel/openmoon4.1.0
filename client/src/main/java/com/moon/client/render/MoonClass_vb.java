package com.moon.client.render;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;
import net.minecraft.util.MathHelper;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

@RequiredArgsConstructor
public class MoonClass_vb {
    private static final TaggedLogger Jv = Logger.tag("engine/font/msdf/provider");
    private static final Random Jw = new Random();
    @Getter
    private final Map<Integer, MoonClass_us> Jx = new HashMap<>();
    @Getter
    private final MoonClass_va Jy;
    @Getter
    private final String Jz;
    @Getter
    private int[][] JA;

    public void xq() {
        MoonClass_uw fontData = this.Jy.getJu();
        float maxAdvance = 0.0F;

        for (MoonClass_ux glyphData : fontData.glyphs()) {
            MoonClass_us glyph = new MoonClass_us(glyphData, fontData.atlas(), fontData.metrics());
            float advance = glyph.advance();
            if (advance > maxAdvance) {
                maxAdvance = advance;
            }

            this.Jx.put(glyphData.unicode(), glyph);
        }

        this.bh(maxAdvance * 100.0F);
        Jv.info("Successfully created character provider cache for " + this.Jz);
    }

    private void bh(float scaledMaxAdvance) {
        int bucketCount = MathHelper.ceiling_float_int(scaledMaxAdvance);
        this.JA = new int[bucketCount][];

        for (int bucketIndex = 0; bucketIndex < bucketCount; bucketIndex++) {
            ArrayList matchingChars = new ArrayList();

            for (Entry entry : this.Jx.entrySet()) {
                MoonClass_us glyph = (MoonClass_us)entry.getValue();
                boolean isBlank = glyph.Jb().plane() == null;
                if (Math.abs(glyph.advance() * 100.0F - bucketIndex) <= 0.5F && !isBlank) {
                    int unicode = (Integer)entry.getKey();
                    if (unicode != 167) {
                        matchingChars.add(unicode);
                    }
                }
            }

            int[] charsArray = new int[matchingChars.size()];

            for (int i = 0; i < matchingChars.size(); i++) {
                charsArray[i] = (Integer)matchingChars.get(i);
            }

            this.JA[bucketIndex] = charsArray;
        }
    }

    public MoonClass_us a(MoonClass_us glyph) {
        int[] candidates = this.JA[(int)(glyph.advance() * 100.0F)];
        return candidates.length == 0 ? glyph : this.b((char)candidates[Jw.nextInt(candidates.length)]);
    }

    public float a(char firstChar, char secondChar) {
        MoonClass_uw fontData = this.Jy.getJu();
        MoonClass_us secondGlyph = this.Jx.get(Integer.valueOf(secondChar));
        if (secondGlyph.Ja().containsKey(firstChar)) {
            return secondGlyph.a(firstChar);
        }

        MoonClass_uy kerningEntry = fontData.kerning().stream().filter(entry -> entry.glyphOne() == firstChar && entry.glyphTwo() == secondChar).findFirst().orElse(new MoonClass_uy());
        float advance = kerningEntry.advance();
        secondGlyph.a(firstChar, advance);
        return advance;
    }

    public MoonClass_us b(char ch) {
        return this.Jx.get(Integer.valueOf(ch));
    }
}
