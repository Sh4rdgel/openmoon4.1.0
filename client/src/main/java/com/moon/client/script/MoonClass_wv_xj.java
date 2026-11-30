package com.moon.client.script;

import net.minecraft.network.play.client.C03PacketPlayer;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_xj extends MoonClass_wv<C03PacketPlayer.C05PacketPlayerLook> {
    public MoonClass_wv_xj(Class<C03PacketPlayer.C05PacketPlayerLook> packetClass) {
        super(packetClass);
    }

    public LuaTable j(C03PacketPlayer.C05PacketPlayerLook packet) {
        LuaTable table = new LuaTable();
        table.set("on_ground", LuaValue.valueOf(packet.isOnGround()));
        table.set("yaw", LuaValue.valueOf(packet.getYaw()));
        table.set("pitch", LuaValue.valueOf(packet.getPitch()));
        return table;
    }

    public void a(LuaTable table, C03PacketPlayer.C05PacketPlayerLook packet) {
        boolean onGround = table.get("on_ground").toboolean();
        float yaw = table.get("yaw").tofloat();
        float pitch = table.get("pitch").tofloat();
        packet.yaw(yaw);
        packet.pitch(pitch);
        packet.onGround(onGround);
    }
}
