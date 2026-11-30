package com.moon.client.render;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

@Builder
public class Attribute {
    private static final TaggedLogger ATTRIBUTE_LINK_LOGGER = Logger.tag("attributes/link");
    private static final TaggedLogger ATTRIBUTE_SPECIFY_LOGGER = Logger.tag("attributes/specify");
    @Accessors(fluent = true)
    @Getter
    private final int size;
    @Accessors(fluent = true)
    @Getter
    private final ByteEnum_qn type;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private String path;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_vi shader;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private int cachedLocation;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private int stride;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private int pointer;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private AttributeSet group;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private int location;

    public void tU() {
        if (this.shader == null) {
            ATTRIBUTE_LINK_LOGGER.error("Failed to link attribute location, Shader is null! (Did the shader compile successfully?)");
        } else {
            this.location = GL20.glGetAttribLocation(this.shader.getKo(), this.path);
            if (this.location < 0) {
                ATTRIBUTE_LINK_LOGGER.info("Attribute {} is inactive in this shader program, skipping it", new Object[]{this.path});
            } else {
                GL20.glEnableVertexAttribArray(this.location);
                int glError = GL11.glGetError();
                if (glError != 0) {
                    ATTRIBUTE_LINK_LOGGER.error(
                        "Failed to link attribute location as the associated shader program does not contain this attribute or the program did not compile successfully!"
                    );
                } else {
                    ATTRIBUTE_LINK_LOGGER.info("Successfully linked attribute location with path: {}", new Object[]{this.path});
                }
            }
        }
    }

    public void dW() {
        if (this.location >= 0) {
            GL20.glEnableVertexAttribArray(this.location);
        }
    }

    public void disable() {
        if (this.location >= 0) {
            GL20.glDisableVertexAttribArray(this.location);
        }
    }

    public void Q(boolean checkErrors) {
        if (this.location >= 0) {
            GL20.glVertexAttribPointer(this.location, this.size, this.type.glType(), false, this.stride, this.pointer);
            if (checkErrors) {
                int glError = GL11.glGetError();
                if (glError != 0) {
                    switch (glError) {
                        case 1280:
                            ATTRIBUTE_SPECIFY_LOGGER.error(
                                "Failed to specify attribute pointer for the attribute with path: {} as type is not an accepted value [type: {}]",
                                this.path,
                                this.type
                            );
                            break;
                        case 1281:
                            ATTRIBUTE_SPECIFY_LOGGER.error(
                                "Failed to specify attribute pointer for the attribute with path: {} as the generated index, size or stride was wrongly defined (index higher than GL_MAX_VERTEX_ATTRIBS, type not an accepted value, stride is negative) [type: {}, stride: {}]",
                                this.path,
                                this.type,
                                this.stride
                            );
                            break;
                        case 1282:
                            ATTRIBUTE_SPECIFY_LOGGER.error(
                                "Failed to specify attribute pointer for the attribute with path: {} as the size or type is invalid [size: {}, type: {}, stride: {}, pointer: {}]",
                                this.path,
                                this.size,
                                this.type,
                                this.stride,
                                this.pointer
                            );
                    }
                }
            }
        }
    }
}
