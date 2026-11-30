package com.moon.client.script;

import net.minecraft.network.play.server.S00PacketKeepAlive;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_wx extends MoonClass_wv<S00PacketKeepAlive> {
    public MoonClass_wv_wx(Class<S00PacketKeepAlive> packetClass) {
        super(packetClass);
    }

    public LuaTable j(S00PacketKeepAlive packet) {
        LuaTable table = new LuaTable();
        table.set("id", LuaValue.valueOf(packet.id()));
        return table;
    }

    public void a(LuaTable table, S00PacketKeepAlive packet) {
        packet.id(table.get("id").toint());
    }
}
