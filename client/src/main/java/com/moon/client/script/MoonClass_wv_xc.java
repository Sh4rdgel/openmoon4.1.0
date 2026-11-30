package com.moon.client.script;

import net.minecraft.network.play.server.S32PacketConfirmTransaction;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_xc extends MoonClass_wv<S32PacketConfirmTransaction> {
    public MoonClass_wv_xc(Class<S32PacketConfirmTransaction> packetClass) {
        super(packetClass);
    }

    public LuaTable j(S32PacketConfirmTransaction packet) {
        LuaTable table = new LuaTable();
        table.set("window_id", LuaValue.valueOf(packet.getWindowId()));
        table.set("action_number", LuaValue.valueOf(packet.getActionNumber()));
        table.set("accepted", LuaValue.valueOf(packet.field_148893_c()));
        return table;
    }

    public void a(LuaTable table, S32PacketConfirmTransaction packet) {
        packet.windowId(table.get("window_id").toint());
        packet.actionNumber(table.get("action_number").toshort());
        packet.field_148893_c(table.get("accepted").toboolean());
    }
}
