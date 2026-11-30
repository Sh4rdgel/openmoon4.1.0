package com.moon.client.event.impl;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import com.moon.client.event.CancellableEvent;

@RequiredArgsConstructor
public class gtEvent2 extends CancellableEvent {
    @Getter
    private final gtEvent2.SneakingType dl;

    public enum SneakingType {
        SNEAKING,
        SPRINTING,
        ITEM,
        BLOCKS;
    }
}
