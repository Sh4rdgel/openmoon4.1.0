package com.moon.client.script;

import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.util.BlockPos;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wv_xm extends MoonClass_wv<C08PacketPlayerBlockPlacement> {
    private final Minecraft mc = Minecraft.getMinecraft();

    public MoonClass_wv_xm(Class<C08PacketPlayerBlockPlacement> packetClass) {
        super(packetClass);
    }

    public LuaTable j(C08PacketPlayerBlockPlacement packet) {
        LuaTable table = new LuaTable();
        BlockPos pos = packet.getPosition();
        table.set("x", LuaValue.valueOf(pos.getX()));
        table.set("y", LuaValue.valueOf(pos.getY()));
        table.set("z", LuaValue.valueOf(pos.getZ()));
        table.set("direction", LuaValue.valueOf(packet.getPlacedBlockDirection()));
        ItemStack placedStack = packet.originalStack();
        boolean foundSlot = false;
        if (OC != null && OC.thePlayer != null) {
            ItemStack[] mainInventory = Minecraft.getMinecraft().thePlayer.inventory.mainInventory;

            for (int i = 0; i < mainInventory.length; i++) {
                ItemStack slotStack = mainInventory[i];
                if (placedStack == slotStack) {
                    table.set("slot", LuaValue.valueOf(i));
                    foundSlot = true;
                    break;
                }
            }
        }

        if (!foundSlot || placedStack == null) {
            table.set("slot", LuaTable.valueOf(-1));
        }

        table.set("facing_x", LuaValue.valueOf(packet.getPlacedBlockOffsetX()));
        table.set("facing_y", LuaValue.valueOf(packet.getPlacedBlockOffsetY()));
        table.set("facing_z", LuaValue.valueOf(packet.getPlacedBlockOffsetZ()));
        return table;
    }

    public void a(LuaTable table, C08PacketPlayerBlockPlacement packet) {
        int x = table.get("x").toint();
        int y = table.get("y").toint();
        int z = table.get("z").toint();
        packet.position(new BlockPos(x, y, z));
        packet.placedBlockDirection(table.get("direction").toint());
        if (table.get("slot").toint() != -1 && OC != null && OC.thePlayer != null) {
            packet.stack(this.mc.thePlayer.inventory.getStackInSlot(table.get("slot").toint()));
        }

        packet.facingX(table.get("facing_x").tofloat());
        packet.facingY(table.get("facing_y").tofloat());
        packet.facingZ(table.get("facing_z").tofloat());
    }
}
