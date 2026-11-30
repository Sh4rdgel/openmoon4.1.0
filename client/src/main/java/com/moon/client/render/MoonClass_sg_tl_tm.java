package com.moon.client.render;
import lombok.Getter;
import lombok.experimental.Accessors;

public class MoonClass_sg_tl_tm extends MoonClass_sg_tl {
    @Getter
    protected final Uniform Hu = Uniform.builder().name("kawase.esp").shader(() -> this.shader).build();
    @Getter
    protected final Uniform Hv = Uniform.builder().name("kawase.depth").shader(() -> this.shader).build();
    @Getter
    protected final Uniform Hw = Uniform.builder().name("kawase.stencil").shader(() -> this.shader).build();
    @Getter
    protected final Uniform Hx = Uniform.builder().name("kawase.doStencil").shader(() -> this.shader).build();
    @Getter
    protected final Uniform Hy = Uniform.builder().name("kawase.time").shader(() -> this.shader).build();
    @Accessors(fluent = true)
    @Getter
    private final TaskDispatcherConfiguration uJ = TaskDispatcherConfiguration.builder().attributes("kawase").vertex("kawase_up").fragment("kawase_up").build();

    @Override
    protected void uK() {
        this.Hu.tU();
        this.Hy.tU();
        this.Hv.tU();
        this.Hw.tU();
        this.Hx.tU();
        super.uK();
    }

    @Override
    protected void uL() {
    }
}
