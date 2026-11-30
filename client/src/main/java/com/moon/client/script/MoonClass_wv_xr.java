package com.moon.client.script;

import net.minecraft.network.play.client.C0EPacketClickWindow;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_xr extends MoonClass_wv<C0EPacketClickWindow> {
    public MoonClass_wv_xr(Class<C0EPacketClickWindow> packetClass) {
        super(packetClass);
    }

    public LuaTable j(C0EPacketClickWindow packet) {
        LuaTable table = new LuaTable();
        table.set("window_id", LuaValue.valueOf(packet.getWindowId()));
        table.set("slot", LuaValue.valueOf(packet.getSlotId()));
        table.set("button", LuaValue.valueOf(packet.getUsedButton()));
        table.set("action", LuaValue.valueOf(packet.getActionNumber()));
        table.set("mode", LuaValue.valueOf(packet.getMode()));
        return table;
    }

    public void a(LuaTable table, C0EPacketClickWindow packet) {
        int slot = table.get("slot").toint();
        packet.windowId(table.get("window_id").toint());
        packet.usedButton(table.get("button").toint());
        packet.actionNumber(table.get("action").toshort());
        if (OC != null && OC.thePlayer != null && slot != packet.slotId()) {
            packet.clickedItem(OC.thePlayer.inventory.getStackInSlot(slot));
        }

        packet.slotId(slot);
        packet.mode(table.get("mode").toint());
    }
}
