package com.moon.client.script;

import net.minecraft.network.play.client.C01PacketChatMessage;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_xf extends MoonClass_wv<C01PacketChatMessage> {
    public MoonClass_wv_xf(Class<C01PacketChatMessage> packetClass) {
        super(packetClass);
    }

    public LuaTable j(C01PacketChatMessage packet) {
        LuaTable table = new LuaTable();
        table.set("message", LuaValue.valueOf(packet.getMessage()));
        return table;
    }

    public void a(LuaTable table, C01PacketChatMessage packet) {
        String message = table.get("message").tojstring();
        if (message.length() > 100) {
            message = message.substring(0, 100);
        }

        packet.message(message);
    }
}
