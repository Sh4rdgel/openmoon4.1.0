package com.moon.client.event.impl;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.event.Event;

@AllArgsConstructor
public class RenderPlayerSetModelVisibilitiesEvent extends Event {
    @Accessors(fluent = true)
    @Setter
    @Getter
    private int de;
}
