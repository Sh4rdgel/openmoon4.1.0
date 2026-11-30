package com.moon.client.event.impl;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.event.CancellableEvent;

@AllArgsConstructor
public class EntityPlayerSPUpdateRiderPositionEvent extends CancellableEvent {
    @Accessors(fluent = true)
    @Getter
    private final EntityPlayerSPUpdateRiderPositionEvent.PreType ds;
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
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float yaw;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float pitch;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean dt;

    public enum PreType {
        PRE,
        POST,
        BEFORE;
    }
}
