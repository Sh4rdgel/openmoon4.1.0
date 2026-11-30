package com.moon.client.event.impl;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import com.moon.client.event.CancellableEvent;

@RequiredArgsConstructor
public class GuiIngameRenderGameOverlayEvent4 extends CancellableEvent {
    @Getter
    private final GuiIngameRenderGameOverlayEvent4.PreType dH;

    public enum PreType {
        PRE,
        POST;
    }
}
