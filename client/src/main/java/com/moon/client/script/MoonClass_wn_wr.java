package com.moon.client.script;

import com.moon.scripting.api.types.RayCastResult;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.jse.CoerceJavaToLua;

public class MoonClass_wn_wr extends MoonClass_wn<RayCastResult> {
    public LuaValue translate(RayCastResult result) {
        if (result == null) {
            return LuaValue.NIL;
        }

        LuaTable table = new LuaTable();
        table.set("hit_type", CoerceJavaToLua.coerce(result.hit_type));
        table.set("side_hit", CoerceJavaToLua.coerce(result.side_hit));
        table.set("pos", CoerceJavaToLua.coerce(result.pos));
        table.set("hit_vec", CoerceJavaToLua.coerce(result.hit_vec));
        table.set("hit_entity_id", result.hit_entity_id);
        return table;
    }
}
