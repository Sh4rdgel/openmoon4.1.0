package com.moon.client.render;

import java.io.InputStream;
import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.commons.io.IOUtils;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class SlugFontManager {
    private static final TaggedLogger LA = Logger.tag("engine/font/slug");
    private static final int LB = -1;
    private final Map<RobotoMediumEnum_uq, SlugFontFace> LC = new EnumMap<>(RobotoMediumEnum_uq.class);
    private final Map<RobotoMediumEnum_uq, SlugFontFace> LD = new EnumMap<>(RobotoMediumEnum_uq.class);
    private final List<RobotoMediumEnum_uq> LE;
    private final Map<RobotoMediumEnum_uq, Map<Integer, Integer>> LF = new EnumMap<>(RobotoMediumEnum_uq.class);
    private final Map<RobotoMediumEnum_uq, Map<Integer, Integer>> LG = new EnumMap<>(RobotoMediumEnum_uq.class);
    private final SlugGlyphOutlineExtractor LH = new SlugGlyphOutlineExtractor();
    private final SlugFloatBuffer LI = new SlugFloatBuffer();
    private final SlugFloatBuffer LJ = new SlugFloatBuffer();
    private final SlugDataTexture LK = new SlugDataTexture(this.LI, true);
    private final SlugDataTexture LL = new SlugDataTexture(this.LJ, false);

    public SlugFontManager() {
        long startTime = System.currentTimeMillis();
        Map<RobotoMediumEnum_uq, SlugFontFace> regularFaces = new ConcurrentHashMap<>();
        Map<RobotoMediumEnum_uq, SlugFontFace> boldFaces = new ConcurrentHashMap<>();
        Map<String, SlugFontFace> sharedBoldFaces = new ConcurrentHashMap<>();
        Arrays.stream(RobotoMediumEnum_uq.values()).parallel().forEach(fontDef -> {
            SlugFontFace regularFace = b(fontDef.path(), false);
            if (regularFace != null) {
                regularFaces.put(fontDef, regularFace);
                SlugFontFace boldFace = null;
                if (fontDef.boldPath() != null) {
                    boldFace = sharedBoldFaces.computeIfAbsent(fontDef.boldPath(), path -> b(path, true));
                } else if (fontDef.boldVariations() != null) {
                    boldFace = regularFace.a(fontDef.path() + " " + fontDef.boldVariations(), fontDef.boldVariations(), true);
                }

                if (boldFace != null) {
                    boldFaces.put(fontDef, boldFace);
                }
            }
        });
        this.LC.putAll(regularFaces);
        this.LD.putAll(boldFaces);
        this.LE = this.LC.keySet().stream().sorted(Comparator.comparing(RobotoMediumEnum_uq::symbol).thenComparing(Enum::ordinal)).toList();

        for (RobotoMediumEnum_uq fontDef : RobotoMediumEnum_uq.values()) {
            this.LF.put(fontDef, new ConcurrentHashMap<>());
            this.LG.put(fontDef, new ConcurrentHashMap<>());
        }

        LA.info("Loaded {} slug fonts and {} bold faces in {}ms", this.LC.size(), this.LD.size(), System.currentTimeMillis() - startTime);
    }

    public SlugFontFace c(RobotoMediumEnum_uq fontDef) {
        SlugFontFace face = this.LC.get(fontDef);
        return face != null ? face : this.LC.get(this.LE.getFirst());
    }

    public SlugFontFace a(RobotoMediumEnum_uq fontDef, boolean bold) {
        SlugFontFace face = bold ? this.LD.get(fontDef) : null;
        return face != null ? face : this.c(fontDef);
    }

    public SlugFontFace a(RobotoMediumEnum_uq fontDef, int codePoint, boolean bold) {
        SlugFontFace primary = this.a(fontDef, bold);
        if (primary.as(codePoint)) {
            return primary;
        }

        Map<RobotoMediumEnum_uq, Map<Integer, Integer>> fallbackMap = bold ? this.LG : this.LF;
        int fallbackIndex = fallbackMap.get(fontDef).computeIfAbsent(codePoint, cp -> {
            for (int i = 0; i < this.LE.size(); i++) {
                if (this.a(this.LE.get(i), bold).as(cp)) {
                    return i;
                }
            }

            return -1;
        });
        return fallbackIndex == -1 ? null : this.a(this.LE.get(fallbackIndex), bold);
    }

    public synchronized void a(SlugFontFace face, SlugGlyph glyph) {
        if (!glyph.xt()) {
            List<SlugQuadraticCurve> curves = this.LH.b(face, glyph);
            float windingSign = SlugGlyph.e(curves);
            int header = curves.isEmpty() ? -1 : SlugBandBuilder.a(this.LJ, this.LI, curves, windingSign);
            glyph.a(curves, windingSign, header);
        }
    }

    public synchronized void oM() {
        this.LK.wG();
        this.LL.wG();
    }

    public int xg() {
        return this.LK.sO();
    }

    public int xh() {
        return this.LL.sO();
    }

    private static SlugFontFace b(String fontPath, boolean bold) {
        String resourcePath = "/engine/font/ttf/" + fontPath + ".ttf";

        try (InputStream stream = SlugFontManager.class.getResourceAsStream(resourcePath)) {
            if (stream == null) {
                LA.error("Could not find font file {}", new Object[]{resourcePath});
                return null;
            } else {
                return new SlugFontFace(fontPath, IOUtils.toByteArray(stream), bold);
            }
        } catch (Exception ex) {
            LA.error(ex, "Failed to load font {}", resourcePath);
            return null;
        }
    }
}
