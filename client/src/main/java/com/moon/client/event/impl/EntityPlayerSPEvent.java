package com.moon.client.event.impl;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.event.CancellableEvent;

@AllArgsConstructor
public class EntityPlayerSPEvent extends CancellableEvent {
    @Accessors(fluent = true)
    @Getter
    @Setter
    private String message;
}
