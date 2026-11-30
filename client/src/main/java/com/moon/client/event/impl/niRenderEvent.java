package com.moon.client.event.impl;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import com.moon.client.event.Event;

@RequiredArgsConstructor
public class niRenderEvent extends Event {
    @Getter
    private final boolean cQ;
}
