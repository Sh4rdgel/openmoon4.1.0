package com.moon.client.script;

import net.minecraft.network.play.client.C03PacketPlayer;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_xk extends MoonClass_wv<C03PacketPlayer.C06PacketPlayerPosLook> {
    public MoonClass_wv_xk(Class<C03PacketPlayer.C06PacketPlayerPosLook> packetClass) {
        super(packetClass);
    }

    public LuaTable j(C03PacketPlayer.C06PacketPlayerPosLook packet) {
        LuaTable table = new LuaTable();
        table.set("on_ground", LuaValue.valueOf(packet.isOnGround()));
        table.set("x", LuaValue.valueOf(packet.getPositionX()));
        table.set("y", LuaValue.valueOf(packet.getPositionY()));
        table.set("z", LuaValue.valueOf(packet.getPositionZ()));
        table.set("yaw", LuaValue.valueOf(packet.getYaw()));
        table.set("pitch", LuaValue.valueOf(packet.getPitch()));
        return table;
    }

    public void a(LuaTable table, C03PacketPlayer.C06PacketPlayerPosLook packet) {
        boolean onGround = table.get("on_ground").toboolean();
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
        packet.onGround(onGround);
    }
}
