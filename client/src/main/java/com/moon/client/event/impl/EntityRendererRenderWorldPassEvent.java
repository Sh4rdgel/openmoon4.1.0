package com.moon.client.event.impl;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import com.moon.client.event.Event;

@RequiredArgsConstructor
public class EntityRendererRenderWorldPassEvent extends Event {
    @Getter
    private final EntityRendererRenderWorldPassEvent.PreType dX;

    public enum PreType {
        PRE,
        POST;
    }
}
