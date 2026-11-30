package com.moon.client.ui;
import lombok.Builder;
import lombok.Getter;
import lombok.experimental.Accessors;

import java.util.List;
import java.util.function.Supplier;

@Builder
public class ModernOverlayConfiguration {
    @Accessors(fluent = true)
    @Getter
    private final String title;
    @Accessors(fluent = true)
    @Getter
    private final String description;
    @Accessors(fluent = true)
    @Getter
    private final Supplier<Float> x;
    @Accessors(fluent = true)
    @Getter
    private final Supplier<Float> y;
    @Accessors(fluent = true)
    @Getter
    private final GuiScreen_aac clickGuiScreen;
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_abp content;
    @Accessors(fluent = true)
    @Getter
    private final List<MoonClass_abq> buttons;
}
