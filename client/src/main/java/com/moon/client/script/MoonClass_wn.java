package com.moon.client.script;

import org.luaj.vm2.LuaValue;

public abstract class MoonClass_wn<T> {
    public abstract LuaValue translate(T value);
}
