package com.moon.client.event.impl;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import com.moon.client.event.CancellableEvent;
import net.minecraft.entity.Entity;

@RequiredArgsConstructor
public class RenderRenderShadowEvent extends CancellableEvent {
    @Getter
    private final Entity dV;
}
