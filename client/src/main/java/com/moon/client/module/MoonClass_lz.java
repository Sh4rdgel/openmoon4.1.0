package com.moon.client.module;

import net.minecraft.item.ItemStack;

public class MoonClass_lz {
    private ItemStack itemStack;
    private int position;

    public ItemStack itemStack() {
        return this.itemStack;
    }

    public void b(ItemStack stack) {
        this.itemStack = stack;
    }

    public int jG() {
        return this.position;
    }

    public void y(int slot) {
        this.position = slot;
    }

    public int jH() {
        return this.itemStack != null ? this.itemStack.stackSize : 0;
    }

    public boolean jI() {
        return this.itemStack != null;
    }
}
