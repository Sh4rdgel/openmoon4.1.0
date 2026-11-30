package com.moon.client.render;
import lombok.Getter;
import lombok.experimental.Accessors;

public class MoonClass_sg_tv extends MoonClass_sg {
    @Accessors(fluent = true)
    @Getter
    private final TaskDispatcherConfiguration uJ = TaskDispatcherConfiguration.builder()
        .allowed(SteppedShapeTemplate.class)
        .attributes("stepped_shape")
        .vertex("stepped_shape")
        .fragment("stepped_shape")
        .build();

    @Override
    public boolean uN() {
        return true;
    }

    @Override
    protected void uK() {
    }

    @Override
    protected void uL() {
    }
}
