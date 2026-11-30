package com.moon.client.render;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

@RequiredArgsConstructor(access = AccessLevel.PACKAGE)
public class AttributeSet {
    private static final TaggedLogger ATTRIBUTE_LOGGER = Logger.tag("attributes/link");
    private static final String ATTRIBUTE_DATA_LOCATION = "/engine/attributes/";
    @Accessors(fluent = true)
    @Getter
    private final String data;
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_vi shader;
    @Accessors(fluent = true)
    @Getter
    private final List<Attribute> attributes = new ArrayList<>();
    @Accessors(fluent = true)
    @Getter
    private final String path;

    public void uh() {
        String resourcePath = "/engine/attributes/" + this.data + ".attr";
        InputStream stream = this.getClass().getResourceAsStream(resourcePath);
        if (stream == null) {
            ATTRIBUTE_LOGGER.error("Unable to find attribute file {} in the engine package", new Object[]{resourcePath});
        } else {
            AttributeData attributeData = MoonClass_qr.a(stream, AttributeData.class);
            if (attributeData == null) {
                ATTRIBUTE_LOGGER.error("Unable to parse attribute file {}", new Object[]{resourcePath});
            } else {
                for (AttributeDataPart part : attributeData.data()) {
                    this.attributes.add(Attribute.builder().path(part.name()).size(part.size()).type(part.dataType()).build());
                }

                int stride = this.uk();
                int pointer = 0;

                for (Attribute attribute : this.attributes) {
                    attribute.group(this);
                    attribute.path(attribute.path());
                    attribute.shader(this.shader);
                    attribute.stride(stride);
                    attribute.pointer(pointer);
                    attribute.tU();
                    pointer += attribute.size() * attribute.type().bytes();
                }
            }
        }
    }

    public void R(boolean flag) {
        for (Attribute attribute : this.attributes) {
            attribute.Q(flag);
        }
    }

    public void ui() {
        for (Attribute attribute : this.attributes) {
            attribute.dW();
        }
    }

    public void uj() {
        for (Attribute attribute : this.attributes) {
            attribute.disable();
        }
    }

    private int uk() {
        int stride = 0;

        for (Attribute attribute : this.attributes) {
            stride += attribute.size() * attribute.type().bytes();
        }

        return stride;
    }

    @Generated
    public static AttributeSet.AttributeSetBuilder builder() {
        return new AttributeSet.AttributeSetBuilder();
    }

    @NoArgsConstructor(access = AccessLevel.PACKAGE)
    @ToString(doNotUseGetters = true)
    @Generated
    public static class AttributeSetBuilder {
        @Accessors(fluent = true)
        @Setter
        @Generated
        private String data;
        @Accessors(fluent = true)
        @Setter
        @Generated
        private MoonClass_vi shader;
        @Accessors(fluent = true)
        @Setter
        @Generated
        private String path;

        @Generated
        public AttributeSet build() {
            return new AttributeSet(this.data, this.shader, this.path);
        }

    }
}
