package com.moon.client.script;

import net.minecraft.network.play.client.C19PacketResourcePackStatus;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_xx extends MoonClass_wv<C19PacketResourcePackStatus> {
    public MoonClass_wv_xx(Class<C19PacketResourcePackStatus> packetClass) {
        super(packetClass);
    }

    public LuaTable j(C19PacketResourcePackStatus packet) {
        LuaTable table = new LuaTable();
        table.set("hash", LuaValue.valueOf(packet.hash()));
        table.set("status", LuaValue.valueOf(packet.status().ordinal()));
        return table;
    }

    public void a(LuaTable table, C19PacketResourcePackStatus packet) {
        packet.hash(table.get("hash").tojstring());
        packet.status(C19PacketResourcePackStatus.Action.values()[table.get("status").toint()]);
    }
}
