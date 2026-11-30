package com.moon.client.render;
import lombok.RequiredArgsConstructor;

import java.util.List;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

@RequiredArgsConstructor
public class MoonClass_qp<T> {
    private static final TaggedLogger ATTRIBUTE_LOGGER = Logger.tag("attributes/converter");
    private final ContentRecord_qq<T> file;

    public T up() {
        try {
            MoonClass_qz parser = new MoonClass_qz<>(this.file);
            List definitions = parser.ur();
            MoonClass_qs compiler = new MoonClass_qs<>(definitions, this.file.result());
            return (T)compiler.uq();
        } catch (Exception exception) {
            ATTRIBUTE_LOGGER.error("Failed to convert attributes file {}", new Object[]{exception});
            return null;
        }
    }
}
