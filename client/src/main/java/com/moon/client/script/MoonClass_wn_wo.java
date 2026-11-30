package com.moon.client.script;

import com.moon.scripting.api.types.Enchantment;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wn_wo extends MoonClass_wn<Enchantment> {
    public LuaValue translate(Enchantment enchantment) {
        LuaTable table = new LuaTable();
        table.set("id", enchantment.id);
        table.set("level", enchantment.level);
        return table;
    }
}
