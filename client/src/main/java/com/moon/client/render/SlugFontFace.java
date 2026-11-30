package com.moon.client.render;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import lombok.Generated;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.util.harfbuzz.HarfBuzz;
import org.lwjgl.util.harfbuzz.hb_glyph_extents_t;
import org.lwjgl.util.harfbuzz.hb_glyph_info_t;
import org.lwjgl.util.harfbuzz.hb_glyph_position_t;
import org.lwjgl.util.harfbuzz.hb_variation_t;
import org.lwjgl.util.harfbuzz.hb_variation_t.Buffer;

public class SlugFontFace implements AutoCloseable {
    private static final int Ko = 2048;
    private static final int Kp = 65536;
    private static final byte Kq = 0;
    private static final byte Kr = 1;
    private static final byte Ks = 2;
    private final String Kt;
    private final boolean Ku;
    private final boolean Kv;
    private final ByteBuffer Kw;
    private final long Kx;
    private final long Ky;
    private final long Kz;
    private final int KA;
    private final int KB;
    private final int KC;
    private final int KD;
    private final int KE;
    private final int KF;
    private final int glyphCount;
    private final float KG;
    private final float KH;
    private final SlugGlyph[] KI;
    private final byte[] KJ = new byte[65536];
    private final Map<String, ShapedRun> KK = Collections.synchronizedMap(new LinkedHashMap<String, ShapedRun>(256, 0.75F, true) {
        @Override
        protected boolean removeEldestEntry(Entry<String, ShapedRun> eldest) {
            return this.size() > 2048;
        }
    });
    private volatile Map<Integer, int[]> KL;

    public SlugFontFace(String name, byte[] fontData, boolean bold) {
        this.Kt = name;
        this.Ku = bold;
        this.Kv = true;
        this.Kw = MemoryUtil.memAlloc(fontData.length);
        this.Kw.put(fontData).flip();
        this.Kx = HarfBuzz.hb_blob_create(this.Kw, 1, 0L, null);
        this.Ky = HarfBuzz.hb_face_create(this.Kx, 0);
        this.glyphCount = HarfBuzz.hb_face_get_glyph_count(this.Ky);
        if (this.glyphCount == 0) {
            HarfBuzz.hb_face_destroy(this.Ky);
            HarfBuzz.hb_blob_destroy(this.Kx);
            MemoryUtil.memFree(this.Kw);
            throw new SlugFontException(name);
        }

        this.Kz = HarfBuzz.hb_font_create(this.Ky);
        this.KA = HarfBuzz.hb_face_get_upem(this.Ky);
        HarfBuzz.hb_font_set_scale(this.Kz, this.KA, this.KA);
        int hheaOffset = a(fontData, "hhea");
        this.KB = hheaOffset < 0 ? Math.round(this.KA * 0.8F) : (short) a(fontData, hheaOffset + 4);
        this.KC = hheaOffset < 0 ? Math.round(this.KA * -0.2F) : (short) a(fontData, hheaOffset + 6);
        this.KD = hheaOffset < 0 ? 0 : (short) a(fontData, hheaOffset + 8);
        int postOffset = a(fontData, "post");
        short underlineThickness = postOffset < 0 ? 0 : (short) a(fontData, postOffset + 10);
        this.KF = postOffset < 0 ? Math.round(this.KA * -0.1F) : (short) a(fontData, postOffset + 8);
        this.KE = underlineThickness > 0 ? underlineThickness : Math.round(this.KA * 0.05F);
        this.KH = Math.max(this.KA * 0.06F, 32.0F);
        this.KI = new SlugGlyph[this.glyphCount];
        this.wQ();
        int os2Offset = a(fontData, "OS/2");
        boolean hasXHeight = os2Offset >= 0 && a(fontData, os2Offset) >= 2 && os2Offset + 90 <= fontData.length;
        short xHeight = hasXHeight ? (short) a(fontData, os2Offset + 86) : 0;
        this.KG = xHeight > 0 ? (float) xHeight / this.KA : this.wP();
    }

    private SlugFontFace(SlugFontFace parent, String name, String variations, boolean bold) {
        this.Kt = name;
        this.Ku = bold;
        this.Kv = false;
        this.Kw = parent.Kw;
        this.Kx = parent.Kx;
        this.Ky = parent.Ky;
        this.glyphCount = parent.glyphCount;
        this.Kz = HarfBuzz.hb_font_create(this.Ky);
        this.KA = parent.KA;
        HarfBuzz.hb_font_set_scale(this.Kz, this.KA, this.KA);

        try (MemoryStack stack = MemoryStack.stackPush()) {
            String[] parts = variations.split(",");
            Buffer variationBuf = hb_variation_t.malloc(parts.length, stack);

            for (int i = 0; i < parts.length; i++) {
                HarfBuzz.hb_variation_from_string(parts[i].trim(), variationBuf.get(i));
            }

            HarfBuzz.hb_font_set_variations(this.Kz, variationBuf);
        }

        this.KB = parent.KB;
        this.KC = parent.KC;
        this.KD = parent.KD;
        this.KE = parent.KE;
        this.KF = parent.KF;
        this.KH = parent.KH;
        this.KI = new SlugGlyph[this.glyphCount];
        this.wQ();
        this.KG = parent.KG;
    }

    public SlugFontFace a(String name, String variations, boolean bold) {
        return new SlugFontFace(this, name, variations, bold);
    }

    @Override
    public void close() {
        this.KK.clear();
        HarfBuzz.hb_font_destroy(this.Kz);
        if (this.Kv) {
            HarfBuzz.hb_face_destroy(this.Ky);
            HarfBuzz.hb_blob_destroy(this.Kx);
            MemoryUtil.memFree(this.Kw);
        }
    }

    long wH() {
        return this.Kz;
    }

    public boolean as(int codePoint) {
        if (!Character.isValidCodePoint(codePoint)) {
            return false;
        }

        if (codePoint >= 65536) {
            return this.au(codePoint) > 0;
        }

        byte cached = this.KJ[codePoint];
        if (cached != 0) {
            return cached == 1;
        }

        boolean supported = this.au(codePoint) > 0;
        this.KJ[codePoint] = (byte) (supported ? 1 : 2);
        return supported;
    }

    public float wI() {
        return (float) (this.KB - this.KC + this.KD) / this.KA;
    }

    public float wJ() {
        return (float) this.KB / this.KA;
    }

    public float wK() {
        return (float) this.KC / this.KA;
    }

    public float wL() {
        return (float) this.KE / this.KA;
    }

    public float wM() {
        return (this.KF - this.KE / 2.0F) / this.KA;
    }

    public float wN() {
        return this.wI() + this.wK() + this.wM() / 2.0F;
    }

    public GlyphMetrics aq(int codePoint) {
        if (!this.as(codePoint)) {
            return null;
        }

        int glyphId = this.au(codePoint);
        float advance = HarfBuzz.hb_font_get_glyph_h_advance(this.Kz, glyphId);
        SlugGlyph glyph = this.KI[glyphId];
        float invUpem = 1.0F / this.KA;
        return glyph.isEmpty()
            ? new GlyphMetrics(advance * invUpem, 0.0F, 0.0F, 0.0F, 0.0F, false)
            : new GlyphMetrics(
                advance * invUpem,
                (glyph.xj() + this.KH) * invUpem,
                (glyph.xk() + this.KH) * invUpem,
                (glyph.xl() - this.KH) * invUpem,
                (glyph.xm() - this.KH) * invUpem,
                true
            );
    }

    public int at(int codePoint) {
        GlyphMetrics metrics = this.aq(codePoint);
        if (metrics != null && metrics.visible()) {
            int[] candidates = this.wO().get(Math.round(metrics.advance() * 100.0F));
            return candidates != null && candidates.length != 0 ? candidates[ThreadLocalRandom.current().nextInt(candidates.length)] : codePoint;
        } else {
            return codePoint;
        }
    }

    public ShapedRun aP(String text) {
        if (text.isEmpty()) {
            return ShapedRun.EMPTY;
        }

        ShapedRun cached = this.KK.get(text);
        if (cached != null) {
            return cached;
        }

        ShapedRun shaped = this.aQ(text);
        this.KK.put(text, shaped);
        return shaped;
    }

    private ShapedRun aQ(String text) {
        long buffer = HarfBuzz.hb_buffer_create();

        try {
            HarfBuzz.hb_buffer_add_utf8(buffer, text, 0, -1);
            HarfBuzz.hb_buffer_guess_segment_properties(buffer);
            HarfBuzz.hb_shape(this.Kz, buffer, null);
            int length = HarfBuzz.hb_buffer_get_length(buffer);
            org.lwjgl.util.harfbuzz.hb_glyph_info_t.Buffer infos = HarfBuzz.hb_buffer_get_glyph_infos(buffer);
            org.lwjgl.util.harfbuzz.hb_glyph_position_t.Buffer positions = HarfBuzz.hb_buffer_get_glyph_positions(buffer);
            if (infos != null && positions != null) {
                float invUpem = 1.0F / this.KA;
                List<ShapedGlyph> glyphs = new ArrayList<>(length);
                float cursorX = 0.0F;

                for (int i = 0; i < length; i++) {
                    hb_glyph_info_t info = infos.get(i);
                    hb_glyph_position_t pos = positions.get(i);
                    int glyphId = info.codepoint();
                    float advance = pos.x_advance() * invUpem;
                    SlugGlyph glyph = glyphId >= 0 && glyphId < this.KI.length ? this.KI[glyphId] : null;
                    if (glyph != null && !glyph.isEmpty()) {
                        glyphs.add(
                            new ShapedGlyph(
                                glyph,
                                cursorX + pos.x_offset() * invUpem + glyph.xj() * invUpem,
                                -pos.y_offset() * invUpem - glyph.xm() * invUpem,
                                glyph.width() * invUpem,
                                glyph.height() * invUpem,
                                advance,
                                new SlugGlyphAtlas.GlyphCache()
                            )
                        );
                    }

                    cursorX += advance;
                }

                return new ShapedRun(cursorX, List.copyOf(glyphs));
            } else {
                return ShapedRun.EMPTY;
            }
        } finally {
            HarfBuzz.hb_buffer_destroy(buffer);
        }
    }

    private Map<Integer, int[]> wO() {
        Map<Integer, int[]> table = this.KL;
        if (table != null) {
            return table;
        }

        Map<Integer, List<Integer>> byAdvance = new HashMap<>();

        for (int cp = 33; cp < 65536; cp++) {
            if (cp != 167 && !Character.isSurrogate((char) cp)) {
                GlyphMetrics metrics = this.aq(cp);
                if (metrics != null && metrics.visible()) {
                    byAdvance.computeIfAbsent(Math.round(metrics.advance() * 100.0F), key -> new ArrayList<>()).add(cp);
                }
            }
        }

        Map<Integer, int[]> result = new HashMap<>();
        byAdvance.forEach((adv, list) -> result.put(adv, list.stream().mapToInt(Integer::intValue).toArray()));
        this.KL = result;
        return result;
    }

    private int au(int codePoint) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            IntBuffer glyphOut = stack.mallocInt(1);
            return HarfBuzz.hb_font_get_nominal_glyph(this.Kz, codePoint, glyphOut) ? glyphOut.get(0) : 0;
        }
    }

    private float wP() {
        int glyphId = this.au(120);
        SlugGlyph glyph = this.KI[glyphId];
        return glyphId != 0 && !glyph.isEmpty() ? (glyph.xm() - this.KH) / this.KA : 0.5F;
    }

    private void wQ() {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            hb_glyph_extents_t extents = hb_glyph_extents_t.malloc(stack);

            for (int glyphId = 0; glyphId < this.glyphCount; glyphId++) {
                boolean hasExtents = HarfBuzz.hb_font_get_glyph_extents(this.Kz, glyphId, extents);
                if (hasExtents && extents.width() != 0 && extents.height() != 0) {
                    float minX = Math.min(extents.x_bearing(), extents.x_bearing() + extents.width());
                    float maxX = Math.max(extents.x_bearing(), extents.x_bearing() + extents.width());
                    float maxY = Math.max(extents.y_bearing(), extents.y_bearing() + extents.height());
                    float minY = Math.min(extents.y_bearing(), extents.y_bearing() + extents.height());
                    this.KI[glyphId] = new SlugGlyph(glyphId, minX - this.KH, minY - this.KH, maxX + this.KH, maxY + this.KH);
                } else {
                    this.KI[glyphId] = new SlugGlyph(glyphId, 0.0F, 0.0F, 0.0F, 0.0F);
                }
            }
        }
    }

    private static int a(byte[] data, String tag) {
        if (data.length < 12) {
            return -1;
        }

        int numTables = a(data, 4);

        for (int i = 0; i < numTables; i++) {
            int recordOffset = 12 + i * 16;
            if (recordOffset + 16 > data.length) {
                break;
            }

            boolean matches = true;

            for (int j = 0; j < 4; j++) {
                matches &= data[recordOffset + j] == tag.charAt(j);
            }

            if (matches) {
                int tableOffset = b(data, recordOffset + 8);
                return tableOffset >= 0 && tableOffset + 12 <= data.length ? tableOffset : -1;
            }
        }

        return -1;
    }

    private static int a(byte[] data, int offset) {
        return (data[offset] & 0xFF) << 8 | data[offset + 1] & 0xFF;
    }

    private static int b(byte[] data, int offset) {
        return a(data, offset) << 16 | a(data, offset + 2);
    }

    @Generated
    public String name() {
        return this.Kt;
    }

    @Generated
    public boolean bold() {
        return this.Ku;
    }

    @Generated
    public int wR() {
        return this.KA;
    }

    @Generated
    public int wS() {
        return this.KB;
    }

    @Generated
    public int wT() {
        return this.KC;
    }

    @Generated
    public int wU() {
        return this.KD;
    }

    @Generated
    public int wV() {
        return this.KE;
    }

    @Generated
    public int wW() {
        return this.KF;
    }

    @Generated
    public int wX() {
        return this.glyphCount;
    }

    @Generated
    public float wY() {
        return this.KG;
    }

    @Generated
    public float qR() {
        return this.KH;
    }

    @Generated
    public SlugGlyph[] wZ() {
        return this.KI;
    }
}
