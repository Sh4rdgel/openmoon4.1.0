package com.moon.client.script;

import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_wz extends MoonClass_wv<S08PacketPlayerPosLook> {
    public MoonClass_wv_wz(Class<S08PacketPlayerPosLook> packetClass) {
        super(packetClass);
    }

    public LuaTable j(S08PacketPlayerPosLook packet) {
        LuaTable table = new LuaTable();
        table.set("x", LuaValue.valueOf(packet.getX()));
        table.set("y", LuaValue.valueOf(packet.getY()));
        table.set("z", LuaValue.valueOf(packet.getZ()));
        table.set("yaw", LuaValue.valueOf(packet.getYaw()));
        table.set("pitch", LuaValue.valueOf(packet.getPitch()));
        return table;
    }

    public void a(LuaTable table, S08PacketPlayerPosLook packet) {
        double x = table.get("x").todouble();
        double y = table.get("y").todouble();
        double z = table.get("z").todouble();
        float yaw = table.get("yaw").tofloat();
        float pitch = table.get("pitch").tofloat();
        packet.x(x);
        packet.y(y);
        packet.z(z);
        packet.yaw(yaw);
        packet.pitch(pitch);
    }
}
