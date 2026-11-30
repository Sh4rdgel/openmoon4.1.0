package com.moon.client.render;

import java.util.ArrayList;
import java.util.List;
import org.lwjgl.util.harfbuzz.HarfBuzz;
import org.lwjgl.util.harfbuzz.hb_draw_cubic_to_func_t;
import org.lwjgl.util.harfbuzz.hb_draw_line_to_func_t;
import org.lwjgl.util.harfbuzz.hb_draw_move_to_func_t;
import org.lwjgl.util.harfbuzz.hb_draw_quadratic_to_func_t;

public class SlugGlyphOutlineExtractor implements AutoCloseable {
    private final long LM = HarfBuzz.hb_draw_funcs_create();
    private final hb_draw_move_to_func_t LN = hb_draw_move_to_func_t.create((dfuncs, drawData, st, toX, toY, userData) -> this.j(toX, toY));
    private final hb_draw_line_to_func_t LO = hb_draw_line_to_func_t.create((dfuncs, drawData, st, toX, toY, userData) -> this.k(toX, toY));
    private final hb_draw_quadratic_to_func_t LP = hb_draw_quadratic_to_func_t.create(
        (dfuncs, drawData, st, controlX, controlY, toX, toY, userData) -> this.f(controlX, controlY, toX, toY)
    );
    private final hb_draw_cubic_to_func_t LQ = hb_draw_cubic_to_func_t.create(
        (dfuncs, drawData, st, c1X, c1Y, c2X, c2Y, toX, toY, userData) -> this.b(c1X, c1Y, c2X, c2Y, toX, toY)
    );
    private List<SlugQuadraticCurve> LR;
    private float LS;
    private float LT;
    private float width;
    private float height;
    private float LU;
    private float LV;

    public SlugGlyphOutlineExtractor() {
        HarfBuzz.hb_draw_funcs_set_move_to_func(this.LM, this.LN, 0L, null);
        HarfBuzz.hb_draw_funcs_set_line_to_func(this.LM, this.LO, 0L, null);
        HarfBuzz.hb_draw_funcs_set_quadratic_to_func(this.LM, this.LP, 0L, null);
        HarfBuzz.hb_draw_funcs_set_cubic_to_func(this.LM, this.LQ, 0L, null);
        HarfBuzz.hb_draw_funcs_make_immutable(this.LM);
    }

    public synchronized List<SlugQuadraticCurve> b(SlugFontFace face, SlugGlyph glyph) {
        if (!(glyph.width() <= 0.0F) && !(glyph.height() <= 0.0F)) {
            List<SlugQuadraticCurve> curves = new ArrayList<>();
            this.LR = curves;
            this.LS = glyph.xj();
            this.LT = glyph.xm();
            this.width = glyph.width();
            this.height = glyph.height();
            HarfBuzz.hb_font_draw_glyph(face.wH(), glyph.xi(), this.LM, 0L);
            this.LR = null;
            return curves;
        } else {
            return List.of();
        }
    }

    @Override
    public void close() {
        HarfBuzz.hb_draw_funcs_destroy(this.LM);
        this.LN.free();
        this.LO.free();
        this.LP.free();
        this.LQ.free();
    }

    private void j(float x, float y) {
        this.LU = x;
        this.LV = y;
    }

    private void k(float x, float y) {
        this.c(this.LU, this.LV, (this.LU + x) * 0.5F, (this.LV + y) * 0.5F, x, y);
        this.j(x, y);
    }

    private void f(float cx, float cy, float x, float y) {
        this.c(this.LU, this.LV, cx, cy, x, y);
        this.j(x, y);
    }

    private void b(float c1x, float c1y, float c2x, float c2y, float x, float y) {
        float m01x = (this.LU + c1x) * 0.5F;
        float m01y = (this.LV + c1y) * 0.5F;
        float m12x = (c1x + c2x) * 0.5F;
        float m12y = (c1y + c2y) * 0.5F;
        float m23x = (c2x + x) * 0.5F;
        float m23y = (c2y + y) * 0.5F;
        float m012x = (m01x + m12x) * 0.5F;
        float m012y = (m01y + m12y) * 0.5F;
        float m123x = (m12x + m23x) * 0.5F;
        float m123y = (m12y + m23y) * 0.5F;
        float midX = (m012x + m123x) * 0.5F;
        float midY = (m012y + m123y) * 0.5F;
        this.c(this.LU, this.LV, (3.0F * m01x - this.LU) * 0.5F, (3.0F * m01y - this.LV) * 0.5F, midX, midY);
        this.c(midX, midY, (3.0F * m23x - x) * 0.5F, (3.0F * m23y - y) * 0.5F, x, y);
        this.j(x, y);
    }

    private void c(float x0, float y0, float x1, float y1, float x2, float y2) {
        float ny0 = (this.LT - y0) / this.height;
        float ny1 = (this.LT - y1) / this.height;
        float ny2 = (this.LT - y2) / this.height;
        this.LR.add(
            new SlugQuadraticCurve(
                (x0 - this.LS) / this.width,
                ny0,
                (x1 - this.LS) / this.width,
                ny1,
                (x2 - this.LS) / this.width,
                ny2,
                Math.min(ny0, Math.min(ny1, ny2)),
                Math.max(ny0, Math.max(ny1, ny2))
            )
        );
    }
}
