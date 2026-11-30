package com.moon.client.render;
import lombok.Getter;
import lombok.experimental.Accessors;

import com.moon.client.via.MoonClass_qi;

public class MoonClass_sg_tn extends MoonClass_sg {
    @Getter
    protected final Uniform HA = Uniform.builder().name("tex").shader(() -> this.shader).build();
    @Getter
    protected final Uniform HB = Uniform.builder().name("stencilTex").shader(() -> this.shader).build();
    @Getter
    protected final Uniform HC = Uniform.builder().name("depthTex").shader(() -> this.shader).build();
    @Getter
    protected final Uniform HD = Uniform.builder().name("distanceScale.enabled").shader(() -> this.shader).build();
    @Getter
    protected final Uniform HE = Uniform.builder().name("distanceScale.reference").shader(() -> this.shader).build();
    @Getter
    protected final Uniform HF = Uniform.builder().name("distanceScale.minRadius").shader(() -> this.shader).build();
    @Getter
    protected final Uniform HG = Uniform.builder().name("distanceScale.projection").shader(() -> this.shader).build();
    @Getter
    protected final Uniform HH = Uniform.builder().name("bezierSamples").shader(() -> this.shader).build();
    @Getter
    protected final Uniform HI = Uniform.builder().name("outline.texelSize").shader(() -> this.shader).build();
    @Getter
    protected final Uniform HJ = Uniform.builder().name("outline.direction").shader(() -> this.shader).build();
    @Getter
    protected final Uniform HK = Uniform.builder().name("outline.radius").shader(() -> this.shader).build();
    @Getter
    protected final Uniform HL = Uniform.builder().name("brightness").shader(() -> this.shader).build();
    @Getter
    protected final Uniform HM = Uniform.builder().name("contrast").shader(() -> this.shader).build();
    @Getter
    protected final Uniform HN = Uniform.builder().name("saturation").shader(() -> this.shader).build();
    @Accessors(fluent = true)
    @Getter
    private final TaskDispatcherConfiguration uJ = TaskDispatcherConfiguration.builder()
        .allowed(MoonClass_sjImpl_st.class)
        .attributes("entity_outline")
        .vertex("entity_outline")
        .fragment("entity_outline")
        .build();

    @Override
    protected void uK() {
        this.HA.tU();
        this.HB.tU();
        this.HC.tU();
        this.HD.tU();
        this.HE.tU();
        this.HF.tU();
        this.HG.tU();
        this.HH.tU();
        this.HI.tU();
        this.HJ.tU();
        this.HK.tU();
        this.HL.tU();
        this.HM.tU();
        this.HN.tU();
    }

    @Override
    protected void uL() {
    }

    @Override
    public void b(MoonClass_qi renderTask) {
        this.a(renderTask);
        super.b(renderTask);
    }
}
