package com.moon.client.event.impl;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import com.moon.client.event.CancellableEvent;
import net.minecraft.tileentity.TileEntity;

@RequiredArgsConstructor
public class TileEntityRendererDispatcherRenderTileEntiEvent extends CancellableEvent {
    @Getter
    private final TileEntity tileEntity;
}
