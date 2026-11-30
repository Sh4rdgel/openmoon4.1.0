package com.moon.client.script;

import net.minecraft.network.play.client.C03PacketPlayer;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_xh extends MoonClass_wv<C03PacketPlayer> {
    public MoonClass_wv_xh(Class<C03PacketPlayer> packetClass) {
        super(packetClass);
    }

    public LuaTable j(C03PacketPlayer packet) {
        LuaTable table = new LuaTable();
        table.set("on_ground", LuaValue.valueOf(packet.isOnGround()));
        return table;
    }

    public void a(LuaTable table, C03PacketPlayer packet) {
        boolean onGround = table.get("on_ground").toboolean();
        packet.onGround(onGround);
    }
}
