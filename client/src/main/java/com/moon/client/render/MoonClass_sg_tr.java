package com.moon.client.render;
import lombok.Getter;
import lombok.experimental.Accessors;

import com.moon.client.util.MoonClass_acv;

public class MoonClass_sg_tr extends MoonClass_sg {
    @Accessors(fluent = true)
    @Getter
    private final TaskDispatcherConfiguration uJ = TaskDispatcherConfiguration.builder()
        .allowed(MoonClass_sjImpl_so.class)
        .attributes("outline_rounded_rectangle")
        .vertex("outline_rounded_rectangle")
        .fragment("outline_rounded_rectangle")
        .build();
    @Getter
    protected final Uniform HZ = Uniform.builder().name("smoothness").shader(() -> this.shader).build();

    @Override
    protected void uK() {
        this.HZ.tU();
    }

    @Override
    protected void uL() {
        this.HZ.bk(0.7F / MoonClass_acv.getAaf().getScaleFactor());
    }
}
