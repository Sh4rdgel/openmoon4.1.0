package com.moon.client.event.impl;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.event.Event;

@AllArgsConstructor
public class BlockGetPlayerRelativeBlockHardnessEvent extends Event {
    @Accessors(fluent = true)
    @Setter
    @Getter
    int currentItem;
}
