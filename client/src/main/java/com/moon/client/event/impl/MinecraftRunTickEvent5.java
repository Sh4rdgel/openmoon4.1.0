package com.moon.client.event.impl;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import com.moon.client.event.Event;

@RequiredArgsConstructor
public class MinecraftRunTickEvent5 extends Event {
    @Getter
    private final int dy;
    @Getter
    private final boolean dz;
}
