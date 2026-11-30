package com.moon.client.event.impl;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.event.Event;

public class NetHandlerPlayClientHandlePlayerPosLookEvent extends Event {
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean dE;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean dF;
}
