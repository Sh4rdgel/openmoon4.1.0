package com.moon.client.render;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.Generated;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLCapabilities;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class SlugGlyphAtlas {
    public static final int La = 2048;
    private static final TaggedLogger Lb = Logger.tag("engine/font/slug/atlas");
    private static final int Lc = 512;
    private static final float Ld = 2.0F;
    private static final float Le = 4095.0F;
    private static final int Lf = 16;
    private static final int Lg = 4;
    private static final int Lh = 16;
    private static final int Li = 2097152;
    private static final float Lj = 2.0F;
    private static final int Lk = 1;
    private static final long Ll = 15L;
    private static final int[] Lm = new int[]{3042, 3089, 3008, 2884, 2929, 2960};
    private final Map<Long, SlugGlyphAtlas.AtlasEntry> Ln = new HashMap<>();
    private final Map<Float, Integer> Lo = new HashMap<>();
    private final List<SlugGlyphAtlas.ShelfRow> Lp = new ArrayList<>();
    private final List<SlugGlyphAtlas.RasterJob> Lq = new ArrayList<>();
    private final SlugRasterizer Lr = new SlugRasterizer();
    private final int Ls;
    private final int Lt;
    private int Lu;
    private boolean Lv;
    private int generation;

    public SlugGlyphAtlas() {
        GLCapabilities caps = GL.getCapabilities();
        boolean supportsR8 = caps.OpenGL30 || caps.GL_ARB_texture_rg;
        this.Ls = GlStateManager.getBoundTexture();
        GlStateManager.bindTexture(this.Ls);
        GL11.glTexParameteri(3553, 10241, 9729);
        GL11.glTexParameteri(3553, 10240, 9729);
        GL11.glTexParameteri(3553, 10242, 33071);
        GL11.glTexParameteri(3553, 10243, 33071);
        GL11.glTexImage2D(3553, 0, supportsR8 ? 33321 : 32856, 2048, 2048, 0, supportsR8 ? 6403 : 6408, 5121, (ByteBuffer) null);
        GlStateManager.bindTexture(0);
        int prevFbo = GL11.glGetInteger(36006);
        this.Lt = OpenGlHelper.glGenFramebuffers();
        OpenGlHelper.glBindFramebuffer(OpenGlHelper.GL_FRAMEBUFFER, this.Lt);
        MoonClass_rx.uy().g(OpenGlHelper.GL_COLOR_ATTACHMENT0, this.Ls);
        int status = OpenGlHelper.glCheckFramebufferStatus(OpenGlHelper.GL_FRAMEBUFFER);
        if (status != OpenGlHelper.GL_FRAMEBUFFER_COMPLETE) {
            Lb.error("Glyph atlas framebuffer is incomplete ({})", new Object[]{status});
        }

        OpenGlHelper.glBindFramebuffer(OpenGlHelper.GL_FRAMEBUFFER, prevFbo);
        Lb.info("Created {}x{} glyph atlas ({})", 2048, 2048, supportsR8 ? "R8" : "RGBA8");
    }

    public void xe() {
        if (this.Lv) {
            this.Ln.clear();
            this.Lo.clear();
            this.Lp.clear();
            this.Lu = 0;
            this.Lv = false;
            this.generation++;
        }
    }

    public long a(int header, float dilation, float phaseX, float phaseY, float pixelWidth, float pixelHeight) {
        if (header >= 0 && header < 2097152 && !(pixelWidth < 2.0F) && !(pixelHeight < 2.0F) && !(pixelWidth >= 4095.0F) && !(pixelHeight >= 4095.0F)) {
            Integer dilationSlot = this.Lo.get(dilation);
            if (dilationSlot == null) {
                if (this.Lo.size() >= 16) {
                    return -1L;
                }

                dilationSlot = this.Lo.size();
                this.Lo.put(dilation, dilationSlot);
            }

            long qWidth = Math.round(pixelWidth * 16.0F);
            long qHeight = Math.round(pixelHeight * 16.0F);
            return (long) header << 42 | (long) dilationSlot.intValue() << 38 | qWidth << 22 | qHeight << 6 | (long) aQ(phaseX) << 2 | aQ(phaseY);
        } else {
            return -1L;
        }
    }

    public SlugGlyphAtlas.AtlasEntry a(
        long key,
        SlugGlyph glyph,
        float dilationX,
        float dilationY,
        float subpixelY,
        SlugGlyphAtlas.GlyphCache cache
    ) {
        if (!this.Lv && key >= 0L) {
            long baseKey = key & -16L;
            int phaseIndex = (int) (key & 15L);
            if (cache.Lz == baseKey && cache.generation == this.generation && cache.Ly[phaseIndex] != null) {
                return cache.Ly[phaseIndex];
            }

            SlugGlyphAtlas.AtlasEntry entry = this.Ln.get(key);
            if (entry == null) {
                entry = this.a(key, glyph, dilationX, dilationY, subpixelY);
            }

            if (entry == null) {
                return null;
            }

            if (cache.Lz != baseKey || cache.generation != this.generation) {
                Arrays.fill(cache.Ly, null);
                cache.Lz = baseKey;
                cache.generation = this.generation;
            }

            cache.Ly[phaseIndex] = entry;
            return entry;
        } else {
            return null;
        }
    }

    public void flush() {
        if (!this.Lq.isEmpty()) {
            int prevFbo = GL11.glGetInteger(36006);
            int vpX = GlStateManager.RU();
            int vpY = GlStateManager.RV();
            int vpW = GlStateManager.RW();
            int vpH = GlStateManager.RX();
            boolean[] savedStates = new boolean[Lm.length];

            for (int i = 0; i < savedStates.length; i++) {
                savedStates[i] = GL11.glIsEnabled(Lm[i]);
                GL11.glDisable(Lm[i]);
            }

            OpenGlHelper.glBindFramebuffer(OpenGlHelper.GL_FRAMEBUFFER, this.Lt);
            GlStateManager.glColorPointer(0, 0, 2048, 2048);
            this.Lr.a(this.Lq, 2048);
            this.Lq.clear();
            OpenGlHelper.glBindFramebuffer(OpenGlHelper.GL_FRAMEBUFFER, prevFbo);
            GlStateManager.glColorPointer(vpX, vpY, vpW, vpH);

            for (int i = 0; i < savedStates.length; i++) {
                if (savedStates[i]) {
                    GL11.glEnable(Lm[i]);
                }
            }
        }
    }

    public static float aO(float value) {
        return Math.round(value * 4.0F) / 4.0F;
    }

    public static float aP(float value) {
        return Math.round(value * 16.0F) / 16.0F;
    }

    private static int aQ(float value) {
        return Math.round(value * 4.0F) & 3;
    }

    private SlugGlyphAtlas.AtlasEntry a(long key, SlugGlyph glyph, float dilationX, float dilationY, float subpixelY) {
        int qWidth = (int) (key >>> 22) & 65535;
        int qHeight = (int) (key >>> 6) & 65535;
        int qPhaseX = (int) (key >>> 2) & 3;
        float pixelWidth = qWidth / 16.0F;
        float pixelHeight = qHeight / 16.0F;
        float phaseX = qPhaseX / 4.0F;
        float absDilX = Math.abs(dilationX);
        float absDilY = Math.abs(dilationY);
        int x0 = (int) Math.floor(phaseX + (glyph.xn() - absDilX) * pixelWidth - 2.0F);
        int y0 = (int) Math.floor(subpixelY + (glyph.xo() - absDilY) * pixelHeight - 2.0F);
        int x1 = (int) Math.ceil(phaseX + (glyph.xp() + absDilX) * pixelWidth + 2.0F);
        int y1 = (int) Math.ceil(subpixelY + (glyph.xq() + absDilY) * pixelHeight + 2.0F);
        int width = x1 - x0;
        int height = y1 - y0;
        if (width > 0 && height > 0 && width <= 512 && height <= 512) {
            int[] pos = this.m(width + 1, height + 1);
            if (pos == null) {
                this.Lv = true;
                return null;
            } else {
                SlugGlyphAtlas.AtlasEntry entry = new SlugGlyphAtlas.AtlasEntry(
                    (x0 - phaseX) / pixelWidth,
                    (y0 - subpixelY) / pixelHeight,
                    (x1 - phaseX) / pixelWidth,
                    (y1 - subpixelY) / pixelHeight,
                    pos[0] / 2048.0F,
                    pos[1] / 2048.0F,
                    (pos[0] + width) / 2048.0F,
                    (pos[1] + height) / 2048.0F
                );
                this.Ln.put(key, entry);
                this.Lq.add(
                    new SlugGlyphAtlas.RasterJob(
                        entry.minX(),
                        entry.minY(),
                        entry.maxX(),
                        entry.maxY(),
                        pos[0],
                        pos[1],
                        width,
                        height,
                        glyph.header(),
                        dilationX,
                        dilationY
                    )
                );
                return entry;
            }
        } else {
            return null;
        }
    }

    private int[] m(int width, int height) {
        for (SlugGlyphAtlas.ShelfRow row : this.Lp) {
            if (height <= row.Lx && height * 4 >= row.Lx * 3 && row.x + width <= 2048) {
                int[] pos = new int[]{row.x, row.Lw};
                row.x += width;
                return pos;
            }
        }

        if (this.Lu + height <= 2048 && width <= 2048) {
            SlugGlyphAtlas.ShelfRow row = new SlugGlyphAtlas.ShelfRow(this.Lu, height);
            row.x = width;
            this.Lp.add(row);
            this.Lu += height;
            return new int[]{0, row.Lw};
        } else {
            return null;
        }
    }

    @Generated
    public int xf() {
        return this.Ls;
    }

    @Generated
    public int generation() {
        return this.generation;
    }

    public record AtlasEntry(float minX, float minY, float maxX, float maxY, float u0, float v0, float u1, float v1) {
    }

    public static class GlyphCache {
        private final SlugGlyphAtlas.AtlasEntry[] Ly = new SlugGlyphAtlas.AtlasEntry[16];
        private long Lz = -1L;
        private int generation = -1;
    }

    public record RasterJob(float minX, float minY, float maxX, float maxY, int x, int y, int width, int height, int header, float dilationX, float dilationY) {
    }

    private static class ShelfRow {
        private final int Lw;
        private final int Lx;
        private int x;

        private ShelfRow(int y, int height) {
            this.Lw = y;
            this.Lx = height;
        }
    }
}
