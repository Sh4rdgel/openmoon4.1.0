package com.moon.client.script;

import net.minecraft.network.play.client.C13PacketPlayerAbilities;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_xu extends MoonClass_wv<C13PacketPlayerAbilities> {
    public MoonClass_wv_xu(Class<C13PacketPlayerAbilities> packetClass) {
        super(packetClass);
    }

    public LuaTable j(C13PacketPlayerAbilities packet) {
        LuaTable table = new LuaTable();
        table.set("invulnerable", LuaValue.valueOf(packet.invulnerable()));
        table.set("flying", LuaValue.valueOf(packet.flying()));
        table.set("allow_flying", LuaValue.valueOf(packet.allowFlying()));
        table.set("creative", LuaValue.valueOf(packet.creativeMode()));
        table.set("fly_speed", LuaValue.valueOf(packet.flySpeed()));
        table.set("walk_speed", LuaValue.valueOf(packet.walkSpeed()));
        return table;
    }

    public void a(LuaTable table, C13PacketPlayerAbilities packet) {
        packet.invulnerable(table.get("invulnerable").toboolean());
        packet.flying(table.get("flying").toboolean());
        packet.allowFlying(table.get("allow_flying").toboolean());
        packet.creativeMode(table.get("creative").toboolean());
        packet.flySpeed(table.get("fly_speed").tofloat());
        packet.walkSpeed(table.get("walk_speed").tofloat());
    }
}
