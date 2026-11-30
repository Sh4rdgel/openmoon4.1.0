package com.moon.client.script;

import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_xl extends MoonClass_wv<C07PacketPlayerDigging> {
    public MoonClass_wv_xl(Class<C07PacketPlayerDigging> packetClass) {
        super(packetClass);
    }

    public LuaTable j(C07PacketPlayerDigging packet) {
        LuaTable table = new LuaTable();
        BlockPos pos = packet.getPosition();
        table.set("status", LuaValue.valueOf(packet.getStatus().ordinal()));
        table.set("x", LuaValue.valueOf(pos.getX()));
        table.set("y", LuaValue.valueOf(pos.getY()));
        table.set("z", LuaValue.valueOf(pos.getZ()));
        table.set("facing", LuaValue.valueOf(packet.getFacing().ordinal()));
        return table;
    }

    public void a(LuaTable table, C07PacketPlayerDigging packet) {
        int x = table.get("x").toint();
        int y = table.get("y").toint();
        int z = table.get("z").toint();
        packet.status(C07PacketPlayerDigging.Action.values()[table.get("status").toint()]);
        packet.position(new BlockPos(x, y, z));
        packet.facing(EnumFacing.values()[table.get("facing").toint()]);
    }
}
