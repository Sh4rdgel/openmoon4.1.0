package com.moon.client.event.impl;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.event.CancellableEvent;
import net.minecraft.network.Packet;

@AllArgsConstructor
public class NetHandlerPlayClientEvent extends CancellableEvent {
    @Accessors(fluent = true)
    @Getter
    private final boolean dC;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private Packet dD;
}
