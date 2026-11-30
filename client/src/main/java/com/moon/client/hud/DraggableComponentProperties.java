package com.moon.client.hud;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

@Builder
public class DraggableComponentProperties {
    @Accessors(fluent = true)
    @Getter
    private final boolean disableBackground;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean disableTitle;
    @Accessors(fluent = true)
    @Getter
    private final String title;
}
