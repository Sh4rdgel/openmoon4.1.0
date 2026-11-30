package com.moon.client.script;

import net.minecraft.network.play.server.S12PacketEntityVelocity;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_xa extends MoonClass_wv<S12PacketEntityVelocity> {
    public MoonClass_wv_xa(Class<S12PacketEntityVelocity> packetClass) {
        super(packetClass);
    }

    public LuaTable j(S12PacketEntityVelocity packet) {
        LuaTable table = new LuaTable();
        table.set("entity_id", LuaValue.valueOf(packet.getEntityID()));
        table.set("x", LuaValue.valueOf(packet.getMotionX()));
        table.set("y", LuaValue.valueOf(packet.getMotionY()));
        table.set("z", LuaValue.valueOf(packet.getMotionZ()));
        return table;
    }

    public void a(LuaTable table, S12PacketEntityVelocity packet) {
        int motionX = table.get("x").toint();
        int motionY = table.get("y").toint();
        int motionZ = table.get("z").toint();
        packet.gU(motionX);
        packet.gV(motionY);
        packet.gW(motionZ);
    }
}
