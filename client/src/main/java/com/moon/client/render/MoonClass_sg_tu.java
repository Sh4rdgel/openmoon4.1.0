package com.moon.client.render;
import lombok.Getter;
import lombok.experimental.Accessors;

public class MoonClass_sg_tu extends MoonClass_sg {
    @Accessors(fluent = true)
    @Getter
    private final TaskDispatcherConfiguration uJ = TaskDispatcherConfiguration.builder()
        .allowed(MoonClass_sjImpl_sq.class)
        .attributes("rounded_rectangle")
        .vertex("sdf_shadow")
        .fragment("sdf_shadow")
        .build();
    private final Uniform Ie = Uniform.builder().name("shadowSigma").shader(() -> this.shader).build();
    private final Uniform If = Uniform.builder().name("shadowExtent").shader(() -> this.shader).build();
    private final Uniform Ig = Uniform.builder().name("shadowStrength").shader(() -> this.shader).build();

    @Override
    protected void uK() {
        this.Ie.tU();
        this.If.tU();
        this.Ig.tU();
    }

    @Override
    protected void uL() {
        this.Ie.bk(MoonClass_vk.xM());
        this.If.bk(MoonClass_vk.xN());
        this.Ig.bk(MoonClass_vk.strength());
    }
}
