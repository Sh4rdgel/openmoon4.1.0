package com.moon.client.misc;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.optifine.CustomItemProperties;

public final class MoonClass_cno {
    public static final int aTn = 4;
    private static final long aTo = 500000000L;
    private final CustomItemProperties[] aTp = new CustomItemProperties[4];
    private int aTq;
    private Object aTr;
    private Item item;
    private int aTs;
    private int stackSize;
    private NBTTagCompound aTt;
    private long aTu;

    public boolean a(Object key, ItemStack itemStack, long timeNs) {
        return this.aTr == key
            && this.item == itemStack.getItem()
            && this.aTs == itemStack.getItemDamage()
            && this.stackSize == itemStack.stackSize
            && this.aTt == itemStack.getTagCompound()
            && timeNs - this.aTu < 0L;
    }

    public void b(Object key, ItemStack itemStack, long timeNs) {
        this.aTr = key;
        this.item = itemStack.getItem();
        this.aTs = itemStack.getItemDamage();
        this.stackSize = itemStack.stackSize;
        this.aTt = itemStack.getTagCompound();
        this.aTu = timeNs + 500000000L;
        this.aTq = 0;

        for (int i = 0; i < 4; i++) {
            this.aTp[i] = null;
        }
    }

    public boolean jq(int index) {
        return (this.aTq & 1 << index) != 0;
    }

    public CustomItemProperties jr(int index) {
        return this.aTp[index];
    }

    public void a(int index, CustomItemProperties properties) {
        this.aTp[index] = properties;
        this.aTq |= 1 << index;
    }
}
