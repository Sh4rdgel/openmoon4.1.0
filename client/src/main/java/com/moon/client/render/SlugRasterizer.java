package com.moon.client.render;

import com.moon.client.via.MoonClass_qj;
import java.util.List;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;

public class SlugRasterizer {
    private static final int HN = 9;
    private final MoonClass_vi HO = new MoonClass_vi("slug_raster.vert", "slug_raster.frag", false);
    private final MoonClass_vl HP = MoonClass_vl.xP();
    private final MoonClass_vm HQ = new MoonClass_vm();
    private final MoonClass_sf HR = new MoonClass_sf(9216);
    private final AttributeSet HS;
    private final Uniform HT = this.aM("atlasSize");
    private final Uniform HU = this.aM("slugCurves");
    private final Uniform HV = this.aM("slugBands");

    public SlugRasterizer() {
        this.HO.xH();
        this.HP.uB();
        this.HQ.aw(34962);
        this.HQ.a(34962, this.HR.capacity(), 35048);
        this.HS = AttributeSet.builder().data("slug_raster").shader(this.HO).build();
        this.HS.uh();
        this.HS.R(true);
        this.HT.tU();
        this.HU.tU();
        this.HV.tU();
        this.HU.at(MoonClass_qj.qV());
        this.HV.at(MoonClass_qj.qW());
        MoonClass_rw backend = MoonClass_rx.uy();
        if (!backend.uv()) {
            this.HS.uj();
        }

        GL15.glBindBuffer(34962, 0);
        backend.uu();
        GL20.glUseProgram(0);
    }

    public void a(List<SlugGlyphAtlas.RasterJob> jobs, int atlasSize) {
        this.HR.oq(0);
        this.HR.Z(jobs.size() * 9 * 4 * 4);

        for (SlugGlyphAtlas.RasterJob job : jobs) {
            float x0 = job.x();
            float y0 = job.y();
            float x1 = job.x() + job.width();
            float y1 = job.y() + job.height();
            float pixelWidth = (job.maxX() - job.minX()) / job.width();
            float pixelHeight = (job.maxY() - job.minY()) / job.height();
            this.a(x1, y0, job.maxX(), job.minY(), pixelWidth, pixelHeight, job);
            this.a(x0, y0, job.minX(), job.minY(), pixelWidth, pixelHeight, job);
            this.a(x0, y1, job.minX(), job.maxY(), pixelWidth, pixelHeight, job);
            this.a(x1, y1, job.maxX(), job.maxY(), pixelWidth, pixelHeight, job);
        }

        MoonClass_rw backend = MoonClass_rx.uy();
        this.HO.xH();
        this.HT.k(atlasSize, atlasSize);
        this.HP.uB();
        this.HQ.aw(34962);
        this.HQ.a(34962, this.HR.oq(), 35048);
        this.HQ.a(34962, 0L, this.HR);
        if (!backend.uv()) {
            this.HS.ui();
            this.HS.R(false);
        }

        GL15.glDrawArrays(7, 0, jobs.size() * 4);
        if (!backend.uv()) {
            this.HS.uj();
        }

        GL15.glBindBuffer(34962, 0);
        backend.uu();
        GL20.glUseProgram(0);
    }

    private void a(float x, float y, float glyphU, float glyphV, float pixelWidth, float pixelHeight, SlugGlyphAtlas.RasterJob job) {
        this.HR.h(x, y).i(glyphU, glyphV).i(pixelWidth, pixelHeight).al(job.header()).al(job.dilationX()).al(job.dilationY());
    }

    private Uniform aM(String name) {
        return Uniform.builder().name(name).shader(() -> this.HO).build();
    }
}
