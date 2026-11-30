package com.moon.client.script;

import net.minecraft.network.play.server.S02PacketChat;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_wy extends MoonClass_wv<S02PacketChat> {
    public MoonClass_wv_wy(Class<S02PacketChat> packetClass) {
        super(packetClass);
    }

    public LuaTable j(S02PacketChat packet) {
        LuaTable table = new LuaTable();
        table.set("message", LuaValue.valueOf(packet.getChatComponent().getFormattedText()));
        return table;
    }

    public void a(LuaTable table, S02PacketChat packet) {
    }
}
