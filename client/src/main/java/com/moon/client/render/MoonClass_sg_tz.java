package com.moon.client.render;
import lombok.Getter;
import lombok.experimental.Accessors;

public class MoonClass_sg_tz extends MoonClass_sg {
    @Accessors(fluent = true)
    @Getter
    private final TaskDispatcherConfiguration uJ = TaskDispatcherConfiguration.builder()
        .allowed(MoonClass_sjImpl_sx.class)
        .attributes("triangle")
        .vertex("rectangle")
        .fragment("rectangle")
        .mode(4)
        .build();

    @Override
    protected void uK() {
    }

    @Override
    protected void uL() {
    }
}
