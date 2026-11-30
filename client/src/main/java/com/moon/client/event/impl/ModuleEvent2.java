package com.moon.client.event.impl;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import com.moon.client.event.Event;
import com.moon.client.module.Module;

@RequiredArgsConstructor
public class ModuleEvent2 extends Event {
    @Getter
    private final boolean cW;
    @Getter
    private final Module cX;
}
