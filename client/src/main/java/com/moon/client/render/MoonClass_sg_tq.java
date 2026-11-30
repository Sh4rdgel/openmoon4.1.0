package com.moon.client.render;
import lombok.Getter;
import lombok.experimental.Accessors;

public class MoonClass_sg_tq extends MoonClass_sg {
    @Accessors(fluent = true)
    @Getter
    private final TaskDispatcherConfiguration uJ = TaskDispatcherConfiguration.builder()
        .allowed(MoonClass_sjImpl_sn.class)
        .attributes("gradient")
        .vertex("gradient")
        .fragment("gradient")
        .build();

    @Override
    protected void uK() {
    }

    @Override
    protected void uL() {
    }
}
