package com.moon.client.render;
import lombok.Getter;
import lombok.experimental.Accessors;

public class MoonClass_tk extends MoonClass_sg_tl {
    @Getter
    protected final Uniform Hn = Uniform.builder().name("kawaseStencil.stencil").shader(() -> this.shader).build();
    @Getter
    protected final Uniform Ho = Uniform.builder().name("kawaseStencil.texture").shader(() -> this.shader).build();
    @Accessors(fluent = true)
    @Getter
    private final TaskDispatcherConfiguration uJ = TaskDispatcherConfiguration.builder().attributes("kawase").vertex("kawase_stencil").fragment("kawase_stencil").build();

    @Override
    protected void uK() {
        this.Hn.tU();
        this.Ho.tU();
    }

    @Override
    protected void uL() {
    }
}
