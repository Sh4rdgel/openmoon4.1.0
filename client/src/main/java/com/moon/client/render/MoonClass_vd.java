package com.moon.client.render;

import com.moon.client.profiler.MoonClass_pq;
import com.moon.client.profiler.MoonClass_pr;
import com.moon.client.via.MoonClass_qg;
import com.moon.client.via.MoonClass_qj;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;

public final class MoonClass_vd {
    private static final Map<RectangleEnum_sk, MoonClass_qg> JK = new EnumMap<>(RectangleEnum_sk.class);
    private static final MoonClass_pq JL = MoonClass_pr.aw("Kawase passes");
    private static final MoonClass_pq JM = MoonClass_pr.a("Kawase pixels written", MoonClass_pq.CountType.PIXELS);
    private final RectangleEnum_sk JN;
    private MoonClass_qg qk;
    private int JO;
    private Framebuffer JP;
    private MoonFramebuffer JQ;
    private float pq;
    private float alpha = 1.0F;
    private int JR = -1;
    private boolean JS;

    private MoonClass_vd(RectangleEnum_sk shapeType) {
        this.JN = shapeType;
    }

    public static MoonClass_vd d(RectangleEnum_sk shapeType) {
        return new MoonClass_vd(shapeType);
    }

    public MoonClass_vd i(MoonClass_qg renderer) {
        this.qk = renderer;
        return this;
    }

    public MoonClass_vd as(int textureId) {
        this.JO = textureId;
        return this;
    }

    public MoonClass_vd b(Framebuffer framebuffer) {
        this.JP = framebuffer;
        this.JQ = null;
        return this;
    }

    public MoonClass_vd d(MoonFramebuffer framebuffer) {
        this.JQ = framebuffer;
        this.JP = null;
        return this;
    }

    public MoonClass_vd bi(float offset) {
        this.pq = offset;
        return this;
    }

    public MoonClass_vd bj(float alpha) {
        this.alpha = alpha;
        return this;
    }

    public MoonClass_vd b(int maskTextureId, boolean invertMask) {
        this.JR = maskTextureId;
        this.JS = invertMask;
        return this;
    }

    public void render() {
        MoonClass_qg renderer = this.qk != null ? this.qk : e(this.JN);
        renderer.Dq().Dv().oq(0);
        if (renderer.Dr() instanceof MoonClass_sg_tl kawaseShader) {
            kawaseShader.getShader().xH();
            this.xw();
            MoonClass_sd.clear();
            kawaseShader.getHq().at(MoonClass_qj.qV());
            m(MoonClass_qj.qV(), this.JO);
            kawaseShader.getHs().k(1.0F / this.xx(), 1.0F / this.xy());
            kawaseShader.getHr().k(this.pq, this.pq);
            kawaseShader.getHt().bk(this.alpha);
            if (this.JR >= 0) {
                this.a(kawaseShader);
            }
        }

        renderer.render();
        JL.ss();
        JM.h((long)this.xx() * this.xy());
        if (this.JR >= 0) {
            m(MoonClass_qj.qW(), 0);
        }

        m(MoonClass_qj.qV(), 0);
        GlStateManager.setActiveTexture(33984);
    }

    static MoonClass_qg e(RectangleEnum_sk shapeType) {
        return JK.computeIfAbsent(shapeType, key -> MoonClass_qg.tf().b(key).tl().tm());
    }

    private void a(MoonClass_sg_tl shaderData) {
        Uniform textureUniform;
        Uniform flagUniform;
        if (shaderData instanceof MoonClass_tg upPass) {
            textureUniform = upPass.getHe();
            flagUniform = upPass.getHf();
        } else {
            if (!(shaderData instanceof MoonClass_sg_tl_tm downPass)) {
                return;
            }

            textureUniform = downPass.getHw();
            flagUniform = downPass.getHx();
        }

        textureUniform.at(MoonClass_qj.qW());
        m(MoonClass_qj.qW(), this.JR);
        flagUniform.ai(this.JS);
    }

    private void xw() {
        if (this.JP != null) {
            this.JP.bindFramebuffer(true);
        } else if (this.JQ != null) {
            this.JQ.S(true);
        }
    }

    private int xx() {
        return this.JP != null ? this.JP.framebufferWidth : this.JQ.framebufferWidth;
    }

    private int xy() {
        return this.JP != null ? this.JP.framebufferHeight : this.JQ.framebufferHeight;
    }

    private static void m(int textureUnit, int textureId) {
        GlStateManager.setActiveTexture(33984 + textureUnit);
        GlStateManager.bindTexture(textureId);
    }
}
