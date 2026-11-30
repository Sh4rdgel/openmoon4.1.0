package com.moon.client.script;

import com.moon.scripting.api.types.Enchantment;
import com.moon.scripting.api.types.Item;
import java.util.ArrayList;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wn_wp extends MoonClass_wn<Item> {
    public LuaValue translate(Item item) {
        if (item == null) {
            return LuaValue.NIL;
        }

        LuaTable table = new LuaTable();
        table.set("name", item.name);
        table.set("display_name", item.display_name);
        table.set("max_stack_size", item.max_stack_size);
        table.set("stack_size", item.stack_size);
        table.set("max_damage", item.max_damage);
        table.set("damage", item.damage);
        ArrayList enchantments = new ArrayList();
        if (item.enchantments != null) {
            for (Enchantment enchantment : item.enchantments) {
                LuaValue luaEnchantment = MoonClass_wm.translate(enchantment);
                enchantments.add(luaEnchantment);
            }
        }

        table.set("enchantments", LuaTable.listOf((LuaValue[])enchantments.toArray(new LuaValue[0])));
        return table;
    }
}
