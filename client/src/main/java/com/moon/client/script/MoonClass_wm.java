package com.moon.client.script;

import com.moon.client.script.api.RenderBatchImpl;
import com.moon.scripting.api.types.Block;
import com.moon.scripting.api.types.Enchantment;
import com.moon.scripting.api.types.Item;
import com.moon.scripting.api.types.Potion;
import com.moon.scripting.api.types.RayCastResult;
import java.util.HashMap;
import java.util.Map;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class MoonClass_wm {
    private static final Map<Class<?>, MoonClass_wn<?>> Ow = new HashMap<>();

    public static LuaValue translate(Object value) {
        if (value == null) {
            return LuaTable.NIL;
        }

        MoonClass_wn translator = Ow.get(value.getClass());
        return translator == null ? LuaTable.NIL : translator.translate(c(value));
    }

    private static <T> T c(Object value) {
        try {
            return (T)value;
        } catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    static {
        Ow.put(Block.class, new MoonClass_wn_wt());
        Ow.put(Potion.class, new MoonClass_wn_wq());
        Ow.put(RayCastResult.class, new MoonClass_wn_wr());
        Ow.put(Item.class, new MoonClass_wn_wp());
        Ow.put(Enchantment.class, new MoonClass_wn_wo());
        Ow.put(RenderBatchImpl.class, new MoonClass_wn_ws());
    }
}
