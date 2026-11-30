package com.moon.client.render;
import lombok.Getter;
import lombok.experimental.Accessors;

import com.moon.client.util.MoonClass_acv;
import org.lwjgl.opengl.GL20;

public class MoonClass_sg_tx extends MoonClass_sg {
    @Accessors(fluent = true)
    @Getter
    private final TaskDispatcherConfiguration uJ = TaskDispatcherConfiguration.builder()
        .allowed(MoonClass_sjImpl_sv.class)
        .attributes("rounded_texture")
        .vertex("rounded_texture")
        .fragment("rounded_texture")
        .build();
    @Getter
    protected final Uniform Ik = Uniform.builder().name("smoothness").shader(() -> this.shader).build();

    @Override
    protected void uK() {
        this.Ik.tU();
        int texLocation = GL20.glGetUniformLocation(this.shader.getKo(), "tex");
        GL20.glUniform1i(texLocation, 0);
    }

    @Override
    protected void uL() {
        this.Ik.bk(0.7F / MoonClass_acv.getAaf().getScaleFactor());
    }
}
