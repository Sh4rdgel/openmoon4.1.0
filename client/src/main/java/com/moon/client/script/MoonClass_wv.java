package com.moon.client.script;
import lombok.RequiredArgsConstructor;

import net.minecraft.client.Minecraft;
import net.minecraft.network.Packet;
import org.luaj.vm2.LuaTable;

@RequiredArgsConstructor
public abstract class MoonClass_wv<T extends Packet> {
    protected static final Minecraft OC = Minecraft.getMinecraft();
    private final Class<T> OD;

    public abstract LuaTable j(T packet);

    public abstract void a(LuaTable table, T packet);
}
