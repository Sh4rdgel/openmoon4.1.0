package com.moon.client.script;

import net.minecraft.network.play.client.C00PacketKeepAlive;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_xe extends MoonClass_wv<C00PacketKeepAlive> {
    public MoonClass_wv_xe(Class<C00PacketKeepAlive> packetClass) {
        super(packetClass);
    }

    public LuaTable j(C00PacketKeepAlive packet) {
        LuaTable table = new LuaTable();
        table.set("key", LuaValue.valueOf(packet.getKey()));
        return table;
    }

    public void a(LuaTable table, C00PacketKeepAlive packet) {
        int key = table.get("key").toint();
        packet.key(key);
    }
}
