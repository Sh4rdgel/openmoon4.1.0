package com.moon.client.event.impl;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.event.CancellableEvent;
import net.minecraft.entity.Entity;

@AllArgsConstructor
public class EntityMoveEntityEvent3 extends CancellableEvent {
    @Accessors(fluent = true)
    @Getter
    private final Entity entity;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float height;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean dm;
}
