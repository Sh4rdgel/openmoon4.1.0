package com.moon.client.render;
import lombok.Getter;
import lombok.experimental.Accessors;

import org.lwjgl.opengl.GL20;

public class MoonClass_sg_te extends MoonClass_sg {
    @Accessors(fluent = true)
    @Getter
    private final TaskDispatcherConfiguration uJ = TaskDispatcherConfiguration.builder().allowed(MoonClass_sjImpl_sm.class).attributes("msdf").vertex("msdf").fragment("msdf").build();

    @Override
    protected void uK() {
        int texLocation = GL20.glGetUniformLocation(this.shader.getKo(), "tex");
        int fontWeightLocation = GL20.glGetUniformLocation(this.shader.getKo(), "fontWeight");
        int textureSizeLocation = GL20.glGetUniformLocation(this.shader.getKo(), "textureSize");
        int smoothnessLocation = GL20.glGetUniformLocation(this.shader.getKo(), "smoothness");
        GL20.glUniform1i(texLocation, 0);
        GL20.glUniform1f(smoothnessLocation, 0.5F);
        GL20.glUniform1f(fontWeightLocation, 1.0F);
        GL20.glUniform2f(textureSizeLocation, 2964.0F, 2964.0F);
    }

    @Override
    protected void uL() {
    }
}
