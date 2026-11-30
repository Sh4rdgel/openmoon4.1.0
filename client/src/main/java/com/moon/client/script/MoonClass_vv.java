package com.moon.client.script;

import com.moon.client.script.api.FontFunctionsImpl;
import com.moon.scripting.api.enums.CustomFontType;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.OneArgFunction;
import org.luaj.vm2.lib.ThreeArgFunction;
import org.luaj.vm2.lib.ZeroArgFunction;
import org.luaj.vm2.lib.jse.CoerceLuaToJava;

public class MoonClass_vv extends MoonClass_wb {
    private final FontFunctionsImpl Lj = new FontFunctionsImpl();

    public MoonClass_vv() {
        super("font");
    }

    @Override
    public void compose(LuaTable table) {
        table.set("minecraft_width", new LuaMinecraftWidthFunc());

        table.set("minecraft_height", new LuaMinecraftHeightFunc());

        table.set("width", new LuaWidthFunc());

        table.set("height", new LuaHeightFunc());
    }

    private final class LuaMinecraftWidthFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue textArg) {
            if (!textArg.isstring()) {
                return LuaValue.error("Expected type string at 0, got " + textArg.typename());
            }

            String text = textArg.tojstring();
            return LuaValue.valueOf(MoonClass_vv.this.Lj.minecraft_width(text));
        }
    }

    private final class LuaMinecraftHeightFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vv.this.Lj.minecraft_height());
        }
    }

    private final class LuaWidthFunc extends ThreeArgFunction {
        @Override
        public LuaValue call(LuaValue fontArg, LuaValue sizeArg, LuaValue textArg) {
            if (fontArg.isnil()) {
                return LuaValue.error("Expected type customfonttype at 0, got " + fontArg.typename());
            }

            if (CoerceLuaToJava.coerce(fontArg, Object.class) instanceof CustomFontType fontType) {
                if (!sizeArg.isnumber()) {
                    return LuaValue.error("Expected type number at 1, got " + sizeArg.typename());
                } else {
                    return !textArg.isstring()
                        ? LuaValue.error("Expected type string at 2, got " + textArg.typename())
                        : LuaValue.valueOf(MoonClass_vv.this.Lj.width(fontType, sizeArg.tofloat(), textArg.tojstring()));
                }
            } else {
                return LuaValue.error("Expected type customfonttype at 0, got " + fontArg.typename());
            }
        }
    }

    private final class LuaHeightFunc extends ThreeArgFunction {
        @Override
        public LuaValue call(LuaValue fontArg, LuaValue sizeArg, LuaValue textArg) {
            if (fontArg.isnil()) {
                return LuaValue.error("Expected type customfonttype at 0, got " + fontArg.typename());
            }

            if (CoerceLuaToJava.coerce(fontArg, Object.class) instanceof CustomFontType fontType) {
                if (!sizeArg.isnumber()) {
                    return LuaValue.error("Expected type number at 1, got " + fontArg.typename());
                } else {
                    return !textArg.isstring()
                        ? LuaValue.error("Expected type string at 2, got " + fontArg.typename())
                        : LuaValue.valueOf(MoonClass_vv.this.Lj.height(fontType, sizeArg.tofloat(), textArg.tojstring()));
                }
            } else {
                return LuaValue.error("Expected type customfonttype at 0, got " + fontArg.typename());
            }
        }
    }
}
