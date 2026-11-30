package com.moon.client.script;

import net.minecraft.network.play.client.C11PacketEnchantItem;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_xt extends MoonClass_wv<C11PacketEnchantItem> {
    public MoonClass_wv_xt(Class<C11PacketEnchantItem> packetClass) {
        super(packetClass);
    }

    public LuaTable j(C11PacketEnchantItem packet) {
        LuaTable table = new LuaTable();
        table.set("window_id", LuaValue.valueOf(packet.windowId()));
        table.set("button", LuaValue.valueOf(packet.button()));
        return table;
    }

    public void a(LuaTable table, C11PacketEnchantItem packet) {
        packet.windowId(table.get("window_id").toint());
        packet.button(table.get("button").toint());
    }
}
