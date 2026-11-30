package com.moon.client.module;

import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import net.minecraft.client.Minecraft;

public abstract class MoonClass_mf {
    protected static final Minecraft pe = Minecraft.getMinecraft();

    public abstract void a(EntityPlayerSPUpdateRiderPositionEvent event);

    public abstract void a(EntityMoveEntityEvent event);

    public abstract void jJ();

    protected boolean jK() {
        return pe.gameSettings.keyBindJump.isKeyDown() && pe.thePlayer.itemSearch.a(pe.thePlayer.inventory.getCurrentItem());
    }
}
