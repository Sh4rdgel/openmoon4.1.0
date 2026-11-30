package com.moon.client.module;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.module.impl.player.ScaffoldWalkModule;
import net.minecraft.client.Minecraft;

public abstract class MoonClass_mc {
    protected static final Minecraft pb = Minecraft.getMinecraft();
    @Accessors(fluent = true)
    @Setter
    protected ScaffoldWalkModule fE;

    public abstract void a(EntityPlayerSPUpdateRiderPositionEvent event);

    public abstract void a(EntityMoveEntityEvent event);

    public abstract void a(NetHandlerPlayClientEvent event);

    public abstract void jJ();

    public abstract void disable();

    public abstract void dW();
}
