package com.moon.client.script;

import java.util.UUID;
import net.minecraft.network.play.client.C18PacketSpectate;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_xw extends MoonClass_wv<C18PacketSpectate> {
    public MoonClass_wv_xw(Class<C18PacketSpectate> packetClass) {
        super(packetClass);
    }

    public LuaTable j(C18PacketSpectate packet) {
        LuaTable table = new LuaTable();
        table.set("uuid", LuaValue.valueOf(packet.id().toString()));
        return table;
    }

    public void a(LuaTable table, C18PacketSpectate packet) {
        String uuidStr = table.get("uuid").tojstring();
        packet.id(UUID.fromString(uuidStr));
    }
}
