package com.moon.client.script;

import net.minecraft.network.play.server.S27PacketExplosion;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_xb extends MoonClass_wv<S27PacketExplosion> {
    public MoonClass_wv_xb(Class<S27PacketExplosion> packetClass) {
        super(packetClass);
    }

    public LuaTable j(S27PacketExplosion packet) {
        LuaTable table = new LuaTable();
        table.set("x", LuaValue.valueOf(packet.getX()));
        table.set("y", LuaValue.valueOf(packet.getY()));
        table.set("z", LuaValue.valueOf(packet.getZ()));
        table.set("strength", LuaValue.valueOf(packet.getStrength()));
        table.set("relative_x", LuaValue.valueOf(packet.func_149149_c()));
        table.set("relative_y", LuaValue.valueOf(packet.func_149144_d()));
        table.set("relative_z", LuaValue.valueOf(packet.func_149147_e()));
        return table;
    }

    public void a(LuaTable table, S27PacketExplosion packet) {
        double x = table.get("x").todouble();
        double y = table.get("y").todouble();
        double z = table.get("z").todouble();
        float strength = table.get("strength").tofloat();
        float relativeX = table.get("relative_x").tofloat();
        float relativeY = table.get("relative_y").tofloat();
        float relativeZ = table.get("relative_z").tofloat();
        packet.ad(x);
        packet.ae(y);
        packet.af(z);
        packet.eH(strength);
        packet.eI(relativeX);
        packet.eJ(relativeY);
        packet.eK(relativeZ);
    }
}
