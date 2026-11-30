package com.moon.client.module;

import com.moon.client.setting.InventoryLayoutSetting;
import com.moon.client.setting.MoonClass_zc;
import com.moon.client.target.SwordEnum_ze;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;

public class MoonClass_ly {
    private final Minecraft oU = Minecraft.getMinecraft();
    private int oV = 0;
    private int oW = 0;

    @Deprecated
    public void jA() {
    }

    @Deprecated
    public void jB() {
    }

    @Deprecated
    public boolean jC() {
        return this.oW > 0;
    }

    public void w(int slot) {
        if (slot >= 0 && slot <= 8) {
            this.oU.thePlayer.inventory.currentItem = slot;
        }
    }

    @Deprecated
    public void x(int slot) {
    }

    @Deprecated
    public void jD() {
    }

    public boolean jE() {
        for (int slot = 0; slot <= 8; slot++) {
            ItemStack stack = this.oU.thePlayer.inventory.getStackInSlot(slot);
            if (this.a(stack)) {
                return true;
            }
        }

        return false;
    }

    public MoonClass_lz jF() {
        MoonClass_lz result = new MoonClass_lz();
        InventoryLayoutSetting layout = MoonClass_zc.zp().getLayout();

        for (int preferredSlot = 0; preferredSlot < 9; preferredSlot++) {
            if (layout.aB(preferredSlot) == SwordEnum_ze.BLOCKS) {
                ItemStack preferredStack = this.oU.thePlayer.inventory.getStackInSlot(preferredSlot);
                if (this.a(preferredStack)) {
                    result.b(preferredStack);
                    result.y(preferredSlot);
                    return result;
                }
            }
        }

        for (int slot = 0; slot <= 8; slot++) {
            ItemStack stack = this.oU.thePlayer.inventory.getStackInSlot(slot);
            if (this.a(stack)) {
                result.b(stack);
                result.y(slot);
                break;
            }
        }

        return result;
    }

    public boolean a(ItemStack stack) {
        if (stack != null && stack.getItem() instanceof ItemBlock) {
            Block block = ((ItemBlock)stack.getItem()).getBlock();
            return MoonClass_lw.b(block);
        } else {
            return false;
        }
    }
}
