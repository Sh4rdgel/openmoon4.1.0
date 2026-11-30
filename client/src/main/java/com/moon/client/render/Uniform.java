package com.moon.client.render;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.nio.FloatBuffer;
import java.util.function.Supplier;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

@Builder
public class Uniform {
    private static final TaggedLogger Kp = Logger.tag("engine/shaders");
    @Accessors(fluent = true)
    @Getter
    private final String name;
    @Accessors(fluent = true)
    @Getter
    private final Supplier<MoonClass_vi> shader;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private int location;

    public void tU() {
        if (this.shader.get() == null) {
            Kp.error("Failed to link uniform location, Shader is null! (Did the shader compile successfully?)");
        } else {
            this.location = GL20.glGetUniformLocation(this.shader.get().getKo(), this.name);
            int errorCode = GL11.glGetError();
            if (errorCode != 0) {
                switch (errorCode) {
                    case 1281:
                        Kp.error("Failed to link uniform location as the associated shader program is not known by OpenGL");
                        break;
                    case 1282:
                        Kp.error(
                            "Failed to link uniform location as the associated shader program does not contain this uniform or the program did not compile successfully!"
                        );
                }
            } else {
                Kp.info("Successfully linked uniform location with name: {}", new Object[]{this.name});
            }
        }
    }

    public void a(boolean transpose, FloatBuffer matrix) {
        GL30.glUniformMatrix4fv(this.location, transpose, matrix);
    }

    public void a(float[] values) {
        GL30.glUniform1fv(this.location, values);
    }

    public void e(float x, float y, float z, float w) {
        GL30.glUniform4f(this.location, x, y, z, w);
    }

    public void k(float x, float y) {
        GL30.glUniform2f(this.location, x, y);
    }

    public void bk(float value) {
        GL30.glUniform1f(this.location, value);
    }

    public void at(int value) {
        GL30.glUniform1i(this.location, value);
    }

    public void ai(boolean value) {
        GL30.glUniform1i(this.location, value ? 1 : 0);
    }
}
