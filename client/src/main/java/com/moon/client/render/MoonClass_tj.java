package com.moon.client.render;
import lombok.Getter;
import lombok.experimental.Accessors;

public class MoonClass_tj extends MoonClass_sg_tl {
    @Getter
    protected final Uniform Hj = Uniform.builder().name("kawaseFog.depth").shader(() -> this.shader).build();
    @Getter
    protected final Uniform Hk = Uniform.builder().name("kawaseFog.blur").shader(() -> this.shader).build();
    @Getter
    protected final Uniform Hl = Uniform.builder().name("kawaseFog.distance").shader(() -> this.shader).build();
    @Accessors(fluent = true)
    @Getter
    private final TaskDispatcherConfiguration uJ = TaskDispatcherConfiguration.builder().attributes("kawase").vertex("kawase_fog").fragment("kawase_fog").build();

    @Override
    protected void uK() {
        this.Hj.tU();
        this.Hk.tU();
        this.Hl.tU();
    }

    @Override
    protected void uL() {
    }
}
