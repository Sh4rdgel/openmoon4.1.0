package com.moon.client.script;

import net.minecraft.network.play.client.C09PacketHeldItemChange;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_xn extends MoonClass_wv<C09PacketHeldItemChange> {
    public MoonClass_wv_xn(Class<C09PacketHeldItemChange> packetClass) {
        super(packetClass);
    }

    public LuaTable j(C09PacketHeldItemChange packet) {
        LuaTable table = new LuaTable();
        table.set("slot", LuaValue.valueOf(packet.getSlotId()));
        return table;
    }

    public void a(LuaTable table, C09PacketHeldItemChange packet) {
        packet.slotId(table.get("slot").toint());
    }
}
