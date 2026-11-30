package com.moon.client.render;
import lombok.Getter;
import lombok.experimental.Accessors;

public class MoonClass_tg extends MoonClass_sg_tl {
    @Getter
    protected final Uniform He = Uniform.builder().name("kawase.stencil").shader(() -> this.shader).build();
    @Getter
    protected final Uniform Hf = Uniform.builder().name("kawase.doStencil").shader(() -> this.shader).build();
    @Accessors(fluent = true)
    @Getter
    private final TaskDispatcherConfiguration uJ = TaskDispatcherConfiguration.builder().attributes("kawase").vertex("glow_up").fragment("glow_up").build();

    @Override
    protected void uK() {
        this.He.tU();
        this.Hf.tU();
        super.uK();
    }

    @Override
    protected void uL() {
    }
}
