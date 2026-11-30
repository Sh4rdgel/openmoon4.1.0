package com.moon.client.target;
import lombok.Getter;

import com.moon.client.setting.InventoryLayoutSetting;

public class MoonClass_zh extends MoonClass_yl_zi {
    @Getter
    private final InventoryLayoutSetting layout = InventoryLayoutSetting.builder()
        .id("layout")
        .displayName("Layout")
        .a(0, SwordEnum_ze.SWORD)
        .a(1, SwordEnum_ze.PICKAXE)
        .a(2, SwordEnum_ze.AXE)
        .a(3, SwordEnum_ze.SHOVEL)
        .a(7, SwordEnum_ze.BOW)
        .a(8, SwordEnum_ze.BLOCKS)
        .build();

    public MoonClass_zh() {
        super("inventory", "Inventory", "Where items get sorted to and picked from", "\ue1a1");
    }
}
