package com.moon.client.script;

import net.minecraft.network.play.client.C0BPacketEntityAction;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_xo extends MoonClass_wv<C0BPacketEntityAction> {
    public MoonClass_wv_xo(Class<C0BPacketEntityAction> packetClass) {
        super(packetClass);
    }

    public LuaTable j(C0BPacketEntityAction packet) {
        LuaTable table = new LuaTable();
        table.set("entity_id", LuaValue.valueOf(packet.entityID()));
        table.set("action", LuaValue.valueOf(packet.getAction().ordinal()));
        table.set("aux", LuaValue.valueOf(packet.getAuxData()));
        return table;
    }

    public void a(LuaTable table, C0BPacketEntityAction packet) {
        packet.entityID(table.get("entity_id").toint());
        packet.action(C0BPacketEntityAction.Action.values()[table.get("action").toint()]);
        packet.auxData(table.get("aux").toint());
    }
}
