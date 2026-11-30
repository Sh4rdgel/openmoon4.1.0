package com.moon.client.event.impl;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import com.moon.client.event.Event;
import com.moon.client.module.CombatEnum_gk;

@RequiredArgsConstructor
public class mxEvent2 extends Event {
    @Getter
    private final CombatEnum_gk db;
    @Getter
    private final boolean dc;
}
