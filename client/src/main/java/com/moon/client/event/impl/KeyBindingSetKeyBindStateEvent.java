package com.moon.client.event.impl;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.event.CancellableEvent;

@AllArgsConstructor
public class KeyBindingSetKeyBindStateEvent extends CancellableEvent {
    @Accessors(fluent = true)
    @Getter
    @Setter
    private int key;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean cT;
}
