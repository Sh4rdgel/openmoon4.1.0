package com.moon.client.render;
import lombok.Getter;
import lombok.experimental.Accessors;

import org.lwjgl.opengl.GL20;

public class MoonClass_sg_ty extends MoonClass_sg {
    @Accessors(fluent = true)
    @Getter
    private final TaskDispatcherConfiguration uJ = TaskDispatcherConfiguration.builder().allowed(MoonClass_sjImpl_sw.class).attributes("texture").vertex("texture").fragment("texture").build();

    @Override
    protected void uK() {
        int texLocation = GL20.glGetUniformLocation(this.shader.getKo(), "tex");
        GL20.glUniform1i(texLocation, 0);
    }

    @Override
    protected void uL() {
    }
}
