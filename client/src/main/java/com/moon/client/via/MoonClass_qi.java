package com.moon.client.via;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.render.MoonClass_sf;
import com.moon.client.render.MoonClass_sg;
import com.moon.client.render.MoonClass_sj;
import com.moon.client.render.MoonClass_uc;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.MoonClass_vf;
import com.moon.client.render.MoonClass_vi;
import com.moon.client.render.MoonClass_vl;
import com.moon.client.render.MoonClass_vm;
import com.moon.client.util.MoonClass_acv;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.OpenGlHelper;
import org.lwjgl.util.vector.Matrix4f;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class MoonClass_qi {
    private static final TaggedLogger Du = Logger.tag("engine/task/state");
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_sf Dv = new MoonClass_sf(2048);
    @Accessors(fluent = true)
    @Getter
    private final Matrix4f Dw = MoonClass_qe.g(1.0F, 1.0F, 1.0F);
    @Accessors(fluent = true)
    @Getter
    private final List<MoonClass_sj> Dx = new ArrayList<>();
    @Accessors(fluent = true)
    @Getter
    private final List<MoonClass_vf> Dy = new ArrayList<>();
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_uc Dz;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_un DA;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_vm DB;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_vl DC;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_sg DD;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private Map<MoonClass_sg, MoonClass_vl> DE;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private Matrix4f DF;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private Matrix4f DG;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private int DH;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private int DI;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float width;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float height;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean compiled;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean DJ;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean DK;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private int DL = 7;

    public MoonClass_qi() {
        this.width = (float)MoonClass_acv.getAaf().getScaledWidth_double();
        this.height = (float)MoonClass_acv.getAaf().getScaledHeight_double();
    }

    public void a(MoonClass_sj shape) {
        this.Dx.add(shape);
    }

    public void ai(float value) {
        this.Dv.al(value);
        this.DI++;
    }

    public void a(MoonClass_vf modifier) {
        this.Dy.add(modifier);
    }

    public void a(MoonClass_vi shader) {
        for (MoonClass_vf modifier : this.Dy) {
            modifier.shader(shader);
            modifier.j(this.width, this.height);
        }
    }

    public void tn() {
        for (MoonClass_vf modifier : this.Dy) {
            modifier.xz();
        }
    }

    public void b(MoonClass_sg dispatcher) {
    }

    public void to() {
        this.Dz.c(this.Dw);
    }

    public void tp() {
        this.DA.wC();
    }

    public void tq() {
        this.Dz.d(this.Dw);
    }

    public void tr() {
        int bufferCapacity = 0;

        for (MoonClass_sj sizeShape : this.Dx) {
            bufferCapacity += sizeShape.vi();
        }

        this.Dv.Z(bufferCapacity);

        for (MoonClass_sj shape : this.Dx) {
            this.DI = this.DI + shape.a(this.Dv, this.width, this.height);
        }

        this.DJ = true;
    }

    public void invalidate() {
        this.Dv.oq = 0;
        this.DI = 0;
        this.DJ = false;
        this.compiled = false;
    }

    public void ts() {
        if (!this.tt()) {
            Du.error("Illegal task compilation call, no buffers are being overridden");
        } else if (this.compiled) {
            Du.error("Illegal task compilation call, task is already compiled");
        } else {
            this.DB.aw(OpenGlHelper.GL_OPERAND2_ALPHA);
            this.DB.a(OpenGlHelper.GL_OPERAND2_ALPHA, this.Dv.oq(), 35048);
            this.DB.a(OpenGlHelper.GL_OPERAND2_ALPHA, 0L, this.Dv);
            this.compiled = true;
        }
    }

    public boolean c(MoonClass_sg dispatcher) {
        if (this.DD != null && this.DD != dispatcher) {
            if (this.DE == null) {
                this.DE = new IdentityHashMap<>(2);
            }

            MoonClass_vl vao = this.DE.get(dispatcher);
            boolean created = vao == null;
            if (created) {
                vao = MoonClass_vl.xP();
                this.DE.put(dispatcher, vao);
            }

            vao.uB();
            return created;
        } else {
            this.DC.uB();
            if (this.DD == null) {
                this.DD = dispatcher;
                return true;
            } else {
                return false;
            }
        }
    }

    public void rV() {
        if (this.tt()) {
            this.DB.rV();
            this.DC.rV();
            if (this.DE != null) {
                for (MoonClass_vl vao : this.DE.values()) {
                    vao.rV();
                }

                this.DE = null;
            }
        }

        this.Dv.uG();
    }

    public boolean tt() {
        return this.DC != null && this.DB != null;
    }

    public boolean tu() {
        return this.DF != null && this.DG != null;
    }

    public boolean tv() {
        return this.Dz != null;
    }

    public boolean tw() {
        return this.DA != null;
    }

    public boolean tx() {
        return !this.Dy.isEmpty();
    }
}
