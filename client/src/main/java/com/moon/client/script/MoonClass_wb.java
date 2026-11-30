package com.moon.client.script;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import org.luaj.vm2.LuaTable;

@RequiredArgsConstructor
public abstract class MoonClass_wb {
    @Getter
    private final String NB;

    public abstract void compose(LuaTable table);
}
