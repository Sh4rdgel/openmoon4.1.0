package com.moon.client.script;

import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.util.Vec3;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_xg extends MoonClass_wv<C02PacketUseEntity> {
    public MoonClass_wv_xg(Class<C02PacketUseEntity> packetClass) {
        super(packetClass);
    }

    public LuaTable j(C02PacketUseEntity packet) {
        LuaTable table = new LuaTable();
        Vec3 hitVec = packet.getHitVec();
        table.set("entity_id", LuaValue.valueOf(packet.entityId()));
        table.set("action", LuaValue.valueOf(packet.getAction().ordinal()));
        table.set("x", LuaValue.valueOf(hitVec.xCoord));
        table.set("y", LuaValue.valueOf(hitVec.yCoord));
        table.set("z", LuaValue.valueOf(hitVec.zCoord));
        return table;
    }

    public void a(LuaTable table, C02PacketUseEntity packet) {
        double x = table.get("x").todouble();
        double y = table.get("y").todouble();
        double z = table.get("z").todouble();
        packet.entityId(table.get("entity_id").toint());
        packet.action(C02PacketUseEntity.Action.values()[table.get("action").toint()]);
        packet.hitVec(new Vec3(x, y, z));
    }
}
