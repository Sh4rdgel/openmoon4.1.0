package com.moon.client.render;
import lombok.Getter;

import com.moon.client.hud.MoonClass_pi;
import com.moon.client.profiler.MoonClass_pr;
import com.moon.client.via.MoonClass_qd;
import com.moon.client.via.MoonClass_qe;
import com.moon.client.via.MoonClass_qi;
import java.nio.FloatBuffer;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector3f;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public abstract class MoonClass_sg {
    private static final TaggedLogger Eg = Logger.tag("engine/task/dispatcher");
    public static final int Eh = 2048;
    @Getter
    private final FloatBuffer Ei = BufferUtils.createFloatBuffer(16);
    @Getter
    private final FloatBuffer Ej = BufferUtils.createFloatBuffer(16);
    @Getter
    private MoonClass_vl Ek;
    @Getter
    private MoonClass_vm El;
    @Getter
    private AttributeSet Em;
    @Getter
    protected MoonClass_vi shader;
    @Getter
    private final MoonClass_pi En = MoonClass_pr.ax(this.getClass().getSimpleName());
    @Getter
    private final Uniform Eo = Uniform.builder().name("matrix.modelview").shader(() -> this.shader).build();
    @Getter
    private final Uniform Ep = Uniform.builder().name("matrix.projection").shader(() -> this.shader).build();

    public abstract TaskDispatcherConfiguration uJ();

    public void te() {
        TaskDispatcherConfiguration config = this.uJ();
        this.shader = new MoonClass_vi(config.getVertex() + ".vert", config.getFragment() + ".frag", config.isOptionalBuffer());
        this.uO();
        this.shader.xH();
        this.Em = AttributeSet.builder().data(config.getAttributes()).shader(this.shader).build();
        this.uK();
        this.Em.uh();
        this.Em.R(true);
        this.Ep.tU();
        this.Eo.tU();
        MoonClass_rw glSupport = MoonClass_rx.uy();
        if (!glSupport.uv()) {
            this.Em.uj();
        }

        GL15.glBindBuffer(34962, 0);
        glSupport.uu();
        GL20.glUseProgram(0);
        Eg.info("Setup task dispatcher successful for {}", new Object[]{this.getClass()});
    }

    protected abstract void uK();

    protected abstract void uL();

    public MoonClass_sg uM() {
        return null;
    }

    public boolean uN() {
        return this.uM() != null;
    }

    protected void uO() {
        this.Ek = MoonClass_vl.xP();
        this.El = new MoonClass_vm();
        this.Ek.uB();
        this.El.aw(34962);
        this.El.a(34962, 2048L, 35048);
    }

    protected void a(MoonClass_qi renderTask) {
        MoonClass_sf buffer = renderTask.Dv();
        if (buffer.oq() == 0) {
            buffer.h(1.0F, 0.0F).h(1.0F, 1.0F);
            buffer.h(0.0F, 0.0F).h(0.0F, 1.0F);
            buffer.h(0.0F, 1.0F).h(0.0F, 0.0F);
            buffer.h(1.0F, 1.0F).h(1.0F, 0.0F);
        }

        renderTask.DI(4);
    }

    public void b(MoonClass_qi renderTask) {
        long startTime = MoonClass_pr.aK();
        GlStateManager.alphaFunc(516, 0.0F);
        this.shader.xH();
        if (!renderTask.DJ()) {
            renderTask.tr();
        }

        MoonClass_rw glSupport = MoonClass_rx.uy();
        boolean useVao = glSupport.uv();
        if (renderTask.tt()) {
            boolean needsBind = renderTask.c(this) || !useVao;
            if (!renderTask.compiled()) {
                renderTask.ts();
            } else if (needsBind) {
                renderTask.DB().aw(34962);
            }

            if (needsBind) {
                this.Em.ui();
                this.Em.R(false);
            }
        } else {
            this.Ek.uB();
            this.El.aw(34962);
            this.El.a(34962, renderTask.Dv().oq(), 35048);
            this.El.a(34962, 0L, renderTask.Dv());
            if (!useVao) {
                this.Em.ui();
                this.Em.R(false);
            }
        }

        if (renderTask.tv()) {
            renderTask.to();
        }

        if (renderTask.tw()) {
            renderTask.tp();
        }

        float scaleX = MoonClass_qd.getScaleX();
        float scaleY = MoonClass_qd.getScaleY();
        float scaleZ = MoonClass_qd.getScaleZ();
        float translateX = MoonClass_qd.getDe();
        float translateY = MoonClass_qd.getDf();
        float translateZ = MoonClass_qd.getDg();
        float rotateAngle = MoonClass_qd.getDh();
        float rotateX = MoonClass_qd.getDi();
        float rotateY = MoonClass_qd.getDj();
        float rotateZ = MoonClass_qd.getDk();
        if (MoonClass_qd.sM()) {
            renderTask.Dw().h(new Vector3f(scaleX, scaleY, scaleZ));
        }

        if (MoonClass_qd.sN()) {
            renderTask.Dw().translate(new Vector3f(translateX, translateY, translateZ));
        }

        if (MoonClass_qd.sO()) {
            renderTask.Dw().rotate(rotateAngle, new Vector3f(rotateX, rotateY, rotateZ));
        }

        if (renderTask.tx()) {
            renderTask.a(this.shader);
        }

        this.uL();
        this.Ei.clear();
        this.Ej.clear();
        MoonClass_qe.a(renderTask.tu() ? renderTask.DF() : renderTask.Dw(), this.Ei);
        this.Eo.a(false, this.Ei);
        Matrix4f projectionMatrix = MoonClass_qe.a(0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F);
        MoonClass_qe.a(renderTask.tu() ? renderTask.DG() : projectionMatrix, this.Ej);
        this.Ep.a(false, this.Ej);
        GL15.glDrawArrays(renderTask.DL(), 0, renderTask.DI());
        MoonClass_pr.a(this.En, renderTask.DI(), startTime);
        if (!useVao) {
            this.Em.uj();
        }

        if (!renderTask.DK()) {
            renderTask.rV();
        }

        GL15.glBindBuffer(34962, 0);
        glSupport.uu();
        GL20.glUseProgram(0);
        if (renderTask.tv()) {
            renderTask.tq();
        }

        if (renderTask.tw()) {
            GlStateManager.bindTexture(0);
        }

        if (MoonClass_qd.sM()) {
            renderTask.Dw().h(new Vector3f(1.0F / scaleX, 1.0F / scaleY, 1.0F / scaleZ));
        }

        if (MoonClass_qd.sN()) {
            renderTask.Dw().translate(new Vector3f(-translateX, -translateY, -translateZ));
        }

        if (MoonClass_qd.sO()) {
            renderTask.Dw().rotate(-rotateAngle, new Vector3f(rotateX, rotateY, rotateZ));
        }

        if (renderTask.tx()) {
            renderTask.tn();
        }

        GlStateManager.alphaFunc(516, 0.1F);
    }
}
