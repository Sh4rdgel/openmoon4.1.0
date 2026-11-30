package com.moon.client.event.impl;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import com.moon.client.event.Event;

@RequiredArgsConstructor
public class MinecraftRunTickEvent6 extends Event {
    @Getter
    private final int dA;
    @Getter
    private final boolean dB;
}
