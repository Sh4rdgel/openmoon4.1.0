package com.moon.client.script;

import net.minecraft.network.play.client.C14PacketTabComplete;
import net.minecraft.util.BlockPos;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_xv extends MoonClass_wv<C14PacketTabComplete> {
    public MoonClass_wv_xv(Class<C14PacketTabComplete> packetClass) {
        super(packetClass);
    }

    public LuaTable j(C14PacketTabComplete packet) {
        LuaTable table = new LuaTable();
        table.set("message", LuaValue.valueOf(packet.getMessage()));
        BlockPos targetBlock = packet.getTargetBlock();
        if (targetBlock != null) {
            table.set("x", LuaValue.valueOf(targetBlock.getX()));
            table.set("y", LuaValue.valueOf(targetBlock.getY()));
            table.set("z", LuaValue.valueOf(targetBlock.getZ()));
        }

        return table;
    }

    public void a(LuaTable table, C14PacketTabComplete packet) {
        packet.message(table.get("message").tojstring());
        if (!table.get("x").isnil()) {
            int x = table.get("x").toint();
            int y = table.get("y").toint();
            int z = table.get("z").toint();
            packet.targetBlock(new BlockPos(x, y, z));
        }
    }
}
