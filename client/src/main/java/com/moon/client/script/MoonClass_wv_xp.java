package com.moon.client.script;

import net.minecraft.network.play.client.C0CPacketInput;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_xp extends MoonClass_wv<C0CPacketInput> {
    public MoonClass_wv_xp(Class<C0CPacketInput> packetClass) {
        super(packetClass);
    }

    public LuaTable j(C0CPacketInput packet) {
        LuaTable table = new LuaTable();
        table.set("strafe", LuaValue.valueOf(packet.strafeSpeed()));
        table.set("forward", LuaValue.valueOf(packet.forwardSpeed()));
        table.set("jumping", LuaValue.valueOf(packet.jumping()));
        table.set("sneaking", LuaValue.valueOf(packet.sneaking()));
        return table;
    }

    public void a(LuaTable table, C0CPacketInput packet) {
        packet.strafeSpeed(table.get("strafe").tofloat());
        packet.forwardSpeed(table.get("forward").tofloat());
        packet.jumping(table.get("jumping").toboolean());
        packet.sneaking(table.get("sneaking").toboolean());
    }
}
