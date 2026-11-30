package com.moon.client.render;
import lombok.Getter;
import lombok.experimental.Accessors;

public class MoonClass_sg_ts extends MoonClass_sg {
    @Accessors(fluent = true)
    @Getter
    private final TaskDispatcherConfiguration uJ = TaskDispatcherConfiguration.builder()
        .allowed(MoonClass_sjImpl_sp.class)
        .attributes("rectangle")
        .vertex("rectangle")
        .fragment("rectangle")
        .build();

    @Override
    protected void uK() {
    }

    @Override
    protected void uL() {
    }
}
