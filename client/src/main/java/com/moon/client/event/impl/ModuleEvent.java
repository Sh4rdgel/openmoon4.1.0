package com.moon.client.event.impl;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import com.moon.client.event.Event;
import com.moon.client.module.Module;

@RequiredArgsConstructor
public class ModuleEvent extends Event {
    @Getter
    private final boolean cT;
    @Getter
    private final boolean cU;
    @Getter
    private final Module cV;
}
