package com.moon.client.event.impl;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.event.Event;

@AllArgsConstructor
public class GuiChatKeyTypedEvent extends Event {
    @Accessors(fluent = true)
    @Getter
    private final String message;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private String cR;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean cS;
}
