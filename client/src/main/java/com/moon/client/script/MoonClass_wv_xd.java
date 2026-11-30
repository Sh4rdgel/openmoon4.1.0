package com.moon.client.script;

import net.minecraft.network.play.server.S48PacketResourcePackSend;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_xd extends MoonClass_wv<S48PacketResourcePackSend> {
    public MoonClass_wv_xd(Class<S48PacketResourcePackSend> packetClass) {
        super(packetClass);
    }

    public LuaTable j(S48PacketResourcePackSend packet) {
        LuaTable table = new LuaTable();
        table.set("url", LuaValue.valueOf(packet.getURL()));
        table.set("hash", LuaValue.valueOf(packet.getHash()));
        return table;
    }

    public void a(LuaTable table, S48PacketResourcePackSend packet) {
        packet.url(table.get("url").tojstring());
        packet.hash(table.get("hash").tojstring());
    }
}
