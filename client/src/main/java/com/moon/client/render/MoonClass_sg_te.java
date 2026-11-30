package com.moon.client.render;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.via.MoonClass_qd;
import com.moon.client.via.MoonClass_qi;
import com.moon.client.via.MoonClass_qj;
import java.util.Map;
import java.util.WeakHashMap;
import lombok.Generated;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector3f;

public class MoonClass_sg_te extends MoonClass_sg {
    private static final float HW = 1.0E-5F;
    private final TaskDispatcherConfiguration uJ = TaskDispatcherConfiguration.builder()
        .allowed(SlugGlyphCommand.class)
        .attributes("slug_text")
        .vertex("slug_text")
        .fragment("slug_text")
        .build();
    private final Uniform HY = this.aM("slugCurves");
    private final Uniform HZ = this.aM("slugBands");
    private final Uniform Ia = this.aM("slugAtlas");
    private final Uniform Ib = this.aM("atlasSize");
    private final Map<MoonClass_qi, MoonClass_sg_te.SlugAtlasKey> Ic = new WeakHashMap<>();
    private SlugGlyphAtlas Id;

    @Override
    protected void uK() {
        this.HY.tU();
        this.HZ.tU();
        this.Ia.tU();
        this.Ib.tU();
        this.HY.at(MoonClass_qj.qV());
        this.HZ.at(MoonClass_qj.qW());
        this.Ia.at(MoonClass_qj.tQ());
        this.Ib.k(2048.0F, 2048.0F);
    }

    @Override
    protected void uL() {
    }

    @Override
    public void b(MoonClass_qi batch) {
        SlugFontManager fontManager = MoonClass_ah.aJ().aP().wD();
        fontManager.oM();
        if (this.Id == null) {
            this.Id = new SlugGlyphAtlas();
        }

        int prevActiveTexture = GlStateManager.generateTexture();
        GL13.glActiveTexture(MoonClass_qj.tR());
        GL11.glBindTexture(3553, fontManager.xg());
        GL13.glActiveTexture(MoonClass_qj.tS());
        GL11.glBindTexture(3553, fontManager.xh());
        GL13.glActiveTexture(MoonClass_qj.tT());
        GL11.glBindTexture(3553, this.Id.xf());
        GL13.glActiveTexture(prevActiveTexture);
        SlugTransform transform = this.c(batch);
        if (batch.DJ() && batch.DK() && !MoonClass_sg_te.SlugAtlasKey.of(transform, this.Id.generation()).equals(this.Ic.get(batch))) {
            batch.invalidate();
        }

        if (!batch.DJ()) {
            this.Id.xe();

            for (MoonClass_sj command : batch.Dx()) {
                if (command instanceof SlugGlyphCommand glyphCommand) {
                    glyphCommand.a(this.Id, transform);
                }
            }

            this.Id.flush();
            if (batch.DK()) {
                this.Ic.put(batch, MoonClass_sg_te.SlugAtlasKey.of(transform, this.Id.generation()));
            }
        }

        super.b(batch);
    }

    private SlugTransform c(MoonClass_qi batch) {
        int viewportWidth = GlStateManager.RW();
        int viewportHeight = GlStateManager.RX();
        float scaleX = viewportWidth / batch.width();
        float scaleY = viewportHeight / batch.height();
        boolean use2dTransform = !batch.tu() && !MoonClass_qd.sO();
        if (!use2dTransform) {
            return new SlugTransform(false, scaleX, scaleY, 0.0F, 0.0F);
        }

        Matrix4f matrix = new Matrix4f(batch.Dw());
        if (MoonClass_qd.sM()) {
            matrix.h(new Vector3f(MoonClass_qd.getScaleX(), MoonClass_qd.getScaleY(), MoonClass_qd.getScaleZ()));
        }

        if (MoonClass_qd.sN()) {
            matrix.translate(new Vector3f(MoonClass_qd.getDe(), MoonClass_qd.getDf(), MoonClass_qd.getDg()));
        }

        boolean axisAligned = Math.abs(matrix.m10) < 1.0E-5F && Math.abs(matrix.m01) < 1.0E-5F && matrix.m00 > 0.0F && matrix.m11 > 0.0F;
        return new SlugTransform(axisAligned, matrix.m00 * scaleX, matrix.m11 * scaleY, matrix.m30 * viewportWidth, matrix.m31 * viewportHeight);
    }

    private Uniform aM(String name) {
        return Uniform.builder().name(name).shader(() -> this.shader).build();
    }

    @Generated
    @Override
    public TaskDispatcherConfiguration uJ() {
        return this.uJ;
    }

    private record SlugAtlasKey(boolean axisAligned, float scaleX, float scaleY, float phaseX, float phaseY, int generation) {
        private static MoonClass_sg_te.SlugAtlasKey of(SlugTransform transform, int generation) {
            return new MoonClass_sg_te.SlugAtlasKey(
                transform.axisAligned(),
                transform.scaleX(),
                transform.scaleY(),
                transform.offsetX() - (float) Math.floor(transform.offsetX()),
                transform.offsetY() - (float) Math.floor(transform.offsetY()),
                generation
            );
        }
    }
}
