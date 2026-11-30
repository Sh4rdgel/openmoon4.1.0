package com.moon.client.event.impl;
import lombok.AllArgsConstructor;
import lombok.Getter;

import com.mojang.authlib.GameProfile;
import com.moon.client.event.Event;

@AllArgsConstructor
public class NetworkPlayerInfoEvent extends Event {
    @Getter
    private GameProfile gameProfile;
    @Getter
    private long dh;
}
