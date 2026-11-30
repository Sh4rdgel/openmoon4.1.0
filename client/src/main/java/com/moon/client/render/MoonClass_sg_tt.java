package com.moon.client.render;
import lombok.Getter;
import lombok.experimental.Accessors;

import com.moon.client.util.MoonClass_acv;

public class MoonClass_sg_tt extends MoonClass_sg {
    @Accessors(fluent = true)
    @Getter
    private final TaskDispatcherConfiguration uJ = TaskDispatcherConfiguration.builder()
        .allowed(MoonClass_sjImpl_sq.class)
        .attributes("rounded_rectangle")
        .vertex("rounded_rectangle")
        .fragment("rounded_rectangle")
        .build();
    @Getter
    protected final Uniform Ic = Uniform.builder().name("smoothness").shader(() -> this.shader).build();

    @Override
    public MoonClass_sg uM() {
        return MoonClass_si.c(RectangleEnum_sk.SDF_SHADOW);
    }

    @Override
    protected void uK() {
        this.Ic.tU();
    }

    @Override
    protected void uL() {
        this.Ic.bk(0.7F / MoonClass_acv.getAaf().getScaleFactor());
    }
}
