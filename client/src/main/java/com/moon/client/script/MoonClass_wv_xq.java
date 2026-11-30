package com.moon.client.script;

import net.minecraft.network.play.client.C0DPacketCloseWindow;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_xq extends MoonClass_wv<C0DPacketCloseWindow> {
    public MoonClass_wv_xq(Class<C0DPacketCloseWindow> packetClass) {
        super(packetClass);
    }

    public LuaTable j(C0DPacketCloseWindow packet) {
        LuaTable table = new LuaTable();
        table.set("window_id", LuaValue.valueOf(packet.windowId()));
        return table;
    }

    public void a(LuaTable table, C0DPacketCloseWindow packet) {
        packet.windowId(table.get("window_id").toint());
    }
}
