package com.moon.client.event.impl;
import lombok.AllArgsConstructor;
import lombok.Getter;

import com.moon.client.event.CancellableEvent;
import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.EntityLivingBase;

@AllArgsConstructor
public class RendererLivingEntityRenderModelEvent extends CancellableEvent {
    @Getter
    private final EntityLivingBase dI;
    @Getter
    private final ModelBase dJ;
    @Getter
    private final float dK;
    @Getter
    private final float dL;
    @Getter
    private final float dM;
    @Getter
    private final float dN;
    @Getter
    private final float dO;
    @Getter
    private final float dP;
    @Getter
    public boolean dm_2;
}
