package com.moon.client.event.impl;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import com.moon.client.event.Event;

@RequiredArgsConstructor
public class MinecraftRunGameLoopEvent2 extends Event {
    @Getter
    private final MinecraftRunGameLoopEvent2.PreType dW;

    public enum PreType {
        PRE,
        POST;
    }
}
