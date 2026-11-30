package com.moon.client.script;

import net.minecraft.network.play.client.C03PacketPlayer;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_xi extends MoonClass_wv<C03PacketPlayer.C04PacketPlayerPosition> {
    public MoonClass_wv_xi(Class<C03PacketPlayer.C04PacketPlayerPosition> packetClass) {
        super(packetClass);
    }

    public LuaTable j(C03PacketPlayer.C04PacketPlayerPosition packet) {
        LuaTable table = new LuaTable();
        table.set("on_ground", LuaValue.valueOf(packet.isOnGround()));
        table.set("x", LuaValue.valueOf(packet.getPositionX()));
        table.set("y", LuaValue.valueOf(packet.getPositionY()));
        table.set("z", LuaValue.valueOf(packet.getPositionZ()));
        return table;
    }

    public void a(LuaTable table, C03PacketPlayer.C04PacketPlayerPosition packet) {
        boolean onGround = table.get("on_ground").toboolean();
        double x = table.get("x").todouble();
        double y = table.get("y").todouble();
        double z = table.get("z").todouble();
        packet.x(x);
        packet.y(y);
        packet.z(z);
        packet.onGround(onGround);
    }
}
