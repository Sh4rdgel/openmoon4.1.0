package com.moon.client.event.impl;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.event.Event;

@AllArgsConstructor
public class EntityRendererRenderWorldEvent extends Event {
    @Accessors(fluent = true)
    @Getter
    @Setter
    private double x;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private double y;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private double z;
}
