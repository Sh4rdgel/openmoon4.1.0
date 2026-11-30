package com.moon.client.event.impl;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.event.Event;

@AllArgsConstructor
public class EntityMoveFlyingEvent extends Event {
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float yaw;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float cZ;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float da;
}
