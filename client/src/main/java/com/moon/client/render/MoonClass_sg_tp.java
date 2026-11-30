package com.moon.client.render;
import lombok.Getter;
import lombok.experimental.Accessors;

import com.moon.client.via.MoonClass_qi;

public class MoonClass_sg_tp extends MoonClass_sg {
    @Accessors(fluent = true)
    @Getter
    private final TaskDispatcherConfiguration uJ = TaskDispatcherConfiguration.builder().allowed(MoonClass_sjImpl_st.class).attributes("flood").vertex("flood").fragment("flood").build();
    @Getter
    protected final Uniform HS = Uniform.builder().name("tex").shader(() -> this.shader).build();
    @Getter
    protected final Uniform HT = Uniform.builder().name("magicTex").shader(() -> this.shader).build();
    @Getter
    protected final Uniform HU = Uniform.builder().name("u_jumpDistance").shader(() -> this.shader).build();
    @Getter
    protected final Uniform HV = Uniform.builder().name("fuck").shader(() -> this.shader).build();
    @Getter
    protected final Uniform HW = Uniform.builder().name("texelSize").shader(() -> this.shader).build();

    @Override
    protected void uK() {
        this.HS.tU();
        this.HU.tU();
        this.HV.tU();
        this.HT.tU();
        this.HW.tU();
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
