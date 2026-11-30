package com.moon.client.script;

import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_xs extends MoonClass_wv<C0FPacketConfirmTransaction> {
    public MoonClass_wv_xs(Class<C0FPacketConfirmTransaction> packetClass) {
        super(packetClass);
    }

    public LuaTable j(C0FPacketConfirmTransaction packet) {
        LuaTable table = new LuaTable();
        table.set("window_id", LuaValue.valueOf(packet.getWindowId()));
        table.set("uid", LuaValue.valueOf(packet.getUid()));
        table.set("accepted", LuaValue.valueOf(packet.accepted()));
        return table;
    }

    public void a(LuaTable table, C0FPacketConfirmTransaction packet) {
        int windowId = table.get("window_id").toint();
        short uid = table.get("uid").toshort();
        boolean accepted = table.get("accepted").toboolean();
        packet.windowId(windowId);
        packet.uid(uid);
        packet.accepted(accepted);
    }
}
