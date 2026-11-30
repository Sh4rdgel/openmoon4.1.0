package com.moon.client.event.impl;
import lombok.RequiredArgsConstructor;

import com.moon.client.event.Event;
import com.moon.client.module.Module;

@RequiredArgsConstructor
public class ModuleEvent3 extends Event {
    private final String suffix;
    private final Module cY;
}
