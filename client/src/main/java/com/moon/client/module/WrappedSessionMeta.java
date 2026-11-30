package com.moon.client.module;
import lombok.Builder;
import lombok.Getter;
import lombok.experimental.Accessors;

import java.util.function.Supplier;

@Builder
public class WrappedSessionMeta {
    @Accessors(fluent = true)
    @Getter
    private final Supplier<String> message;
    @Accessors(fluent = true)
    @Getter
    private final String icon;
    @Accessors(fluent = true)
    @Getter
    private final float offset;
}
