package com.moon.client.event.impl;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import com.moon.client.event.CancellableEvent;
import net.minecraft.entity.EntityLivingBase;

@RequiredArgsConstructor
public class LayerArmorBaseDoRenderLayerEvent extends CancellableEvent {
    @Getter
    private final EntityLivingBase entity;
}
