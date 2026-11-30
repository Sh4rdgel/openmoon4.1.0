package com.moon.client.script;

import com.moon.client.script.api.ImmediateRenderFunctionsImpl;
import com.moon.scripting.api.enums.CustomFontType;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;
import org.luaj.vm2.lib.VarArgFunction;
import org.luaj.vm2.lib.jse.CoerceLuaToJava;

public class MoonClass_vw extends MoonClass_wb {
    private final ImmediateRenderFunctionsImpl Lo = new ImmediateRenderFunctionsImpl();

    public MoonClass_vw() {
        super("render.immediate");
    }

    @Override
    public void compose(LuaTable table) {
        table.set("rect", new LuaRectFunc());

        table.set("gradient_rect", new LuaGradientRectFunc());

        table.set("rounded_rect", new LuaRoundedRectFunc());

        table.set("outline_rounded_rect", new LuaOutlineRoundedRectFunc());

        table.set("triangle", new LuaTriangleFunc());

        table.set("minecraft_text", new LuaMinecraftTextFunc());

        table.set("text", new LuaTextFunc());
    }

    private final class LuaRectFunc extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue xArg = args.arg(1);
            LuaValue yArg = args.arg(2);
            LuaValue widthArg = args.arg(3);
            LuaValue heightArg = args.arg(4);
            LuaValue colorArg = args.arg(5);
            if (!xArg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + xArg.typename());
            }

            if (!yArg.isnumber()) {
                return LuaValue.error("Expected type number at 1, got " + yArg.typename());
            }

            if (!widthArg.isnumber()) {
                return LuaValue.error("Expected type number at 2, got " + widthArg.typename());
            }

            if (!heightArg.isnumber()) {
                return LuaValue.error("Expected type number at 3, got " + heightArg.typename());
            }

            if (!colorArg.isnumber()) {
                return LuaValue.error("Expected type number at 4, got " + colorArg.typename());
            }

            MoonClass_vw.this.Lo.rect(xArg.tofloat(), yArg.tofloat(), widthArg.tofloat(), heightArg.tofloat(), colorArg.toint());
            return NIL;
        }
    }

    private final class LuaGradientRectFunc extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue xArg = args.arg(1);
            LuaValue yArg = args.arg(2);
            LuaValue widthArg = args.arg(3);
            LuaValue heightArg = args.arg(4);
            LuaValue colorArg = args.arg(5);
            LuaValue secondColorArg = args.arg(6);
            LuaValue flagArg = args.arg(7);
            if (!xArg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + xArg.typename());
            }

            if (!yArg.isnumber()) {
                return LuaValue.error("Expected type number at 1, got " + yArg.typename());
            }

            if (!widthArg.isnumber()) {
                return LuaValue.error("Expected type number at 2, got " + widthArg.typename());
            }

            if (!heightArg.isnumber()) {
                return LuaValue.error("Expected type number at 3, got " + heightArg.typename());
            }

            if (!colorArg.isnumber()) {
                return LuaValue.error("Expected type number at 4, got " + colorArg.typename());
            }

            if (!secondColorArg.isnumber()) {
                return LuaValue.error("Expected type number at 5, got " + secondColorArg.typename());
            }

            if (!flagArg.isboolean()) {
                return LuaValue.error("Expected type boolean at 6, got " + flagArg.typename());
            }

            MoonClass_vw.this.Lo
                .gradient_rect(xArg.tofloat(), yArg.tofloat(), widthArg.tofloat(), heightArg.tofloat(), colorArg.toint(), secondColorArg.toint(), flagArg.toboolean());
            return NIL;
        }
    }

    private final class LuaRoundedRectFunc extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue xArg = args.arg(1);
            LuaValue yArg = args.arg(2);
            LuaValue widthArg = args.arg(3);
            LuaValue heightArg = args.arg(4);
            LuaValue colorArg = args.arg(5);
            LuaValue secondColorArg = args.arg(6);
            if (!xArg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + xArg.typename());
            }

            if (!yArg.isnumber()) {
                return LuaValue.error("Expected type number at 1, got " + yArg.typename());
            }

            if (!widthArg.isnumber()) {
                return LuaValue.error("Expected type number at 2, got " + widthArg.typename());
            }

            if (!heightArg.isnumber()) {
                return LuaValue.error("Expected type number at 3, got " + heightArg.typename());
            }

            if (!colorArg.isnumber()) {
                return LuaValue.error("Expected type number at 4, got " + colorArg.typename());
            }

            if (!secondColorArg.isnumber()) {
                return LuaValue.error("Expected type number at 5, got " + secondColorArg.typename());
            }

            MoonClass_vw.this.Lo.rounded_rect(xArg.tofloat(), yArg.tofloat(), widthArg.tofloat(), heightArg.tofloat(), colorArg.tofloat(), secondColorArg.toint());
            return NIL;
        }
    }

    private final class LuaOutlineRoundedRectFunc extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue xArg = args.arg(1);
            LuaValue yArg = args.arg(2);
            LuaValue widthArg = args.arg(3);
            LuaValue heightArg = args.arg(4);
            LuaValue colorArg = args.arg(5);
            LuaValue secondColorArg = args.arg(6);
            LuaValue flagArg = args.arg(7);
            if (!xArg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + xArg.typename());
            }

            if (!yArg.isnumber()) {
                return LuaValue.error("Expected type number at 1, got " + yArg.typename());
            }

            if (!widthArg.isnumber()) {
                return LuaValue.error("Expected type number at 2, got " + widthArg.typename());
            }

            if (!heightArg.isnumber()) {
                return LuaValue.error("Expected type number at 3, got " + heightArg.typename());
            }

            if (!colorArg.isnumber()) {
                return LuaValue.error("Expected type number at 4, got " + colorArg.typename());
            }

            if (!secondColorArg.isnumber()) {
                return LuaValue.error("Expected type number at 5, got " + secondColorArg.typename());
            }

            if (!flagArg.isnumber()) {
                return LuaValue.error("Expected type number at 6, got " + flagArg.typename());
            }

            MoonClass_vw.this.Lo
                .outline_rounded_rect(xArg.tofloat(), yArg.tofloat(), widthArg.tofloat(), heightArg.tofloat(), colorArg.tofloat(), secondColorArg.tofloat(), flagArg.toint());
            return NIL;
        }
    }

    private final class LuaTriangleFunc extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue xArg = args.arg(1);
            LuaValue yArg = args.arg(2);
            LuaValue widthArg = args.arg(3);
            LuaValue heightArg = args.arg(4);
            LuaValue colorArg = args.arg(5);
            LuaValue secondColorArg = args.arg(6);
            LuaValue flagArg = args.arg(7);
            if (!xArg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + xArg.typename());
            }

            if (!yArg.isnumber()) {
                return LuaValue.error("Expected type number at 1, got " + yArg.typename());
            }

            if (!widthArg.isnumber()) {
                return LuaValue.error("Expected type number at 2, got " + widthArg.typename());
            }

            if (!heightArg.isnumber()) {
                return LuaValue.error("Expected type number at 3, got " + heightArg.typename());
            }

            if (!colorArg.isnumber()) {
                return LuaValue.error("Expected type number at 4, got " + colorArg.typename());
            }

            if (!secondColorArg.isnumber()) {
                return LuaValue.error("Expected type number at 5, got " + secondColorArg.typename());
            }

            if (!flagArg.isnumber()) {
                return LuaValue.error("Expected type number at 6, got " + flagArg.typename());
            }

            MoonClass_vw.this.Lo.triangle(xArg.tofloat(), yArg.tofloat(), widthArg.tofloat(), heightArg.tofloat(), colorArg.tofloat(), secondColorArg.tofloat(), flagArg.toint());
            return NIL;
        }
    }

    private final class LuaMinecraftTextFunc extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue xArg = args.arg(1);
            LuaValue yArg = args.arg(2);
            LuaValue widthArg = args.arg(3);
            LuaValue heightArg = args.arg(4);
            LuaValue colorArg = args.arg(5);
            if (!xArg.isstring()) {
                return LuaValue.error("Expected type string at 0, got " + xArg.typename());
            }

            if (!yArg.isnumber()) {
                return LuaValue.error("Expected type number at 1, got " + yArg.typename());
            }

            if (!widthArg.isnumber()) {
                return LuaValue.error("Expected type number at 2, got " + widthArg.typename());
            }

            if (!heightArg.isnumber()) {
                return LuaValue.error("Expected type number at 3, got " + heightArg.typename());
            }

            if (!colorArg.isboolean()) {
                return LuaValue.error("Expected type boolean at 4, got " + colorArg.typename());
            }

            MoonClass_vw.this.Lo.minecraft_text(xArg.tojstring(), yArg.tofloat(), widthArg.tofloat(), heightArg.toint(), colorArg.toboolean());
            return NIL;
        }
    }

    private final class LuaTextFunc extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue xArg = args.arg(1);
            LuaValue yArg = args.arg(2);
            LuaValue widthArg = args.arg(3);
            LuaValue heightArg = args.arg(4);
            LuaValue colorArg = args.arg(5);
            LuaValue secondColorArg = args.arg(6);
            LuaValue flagArg = args.arg(7);
            if (xArg.isnil()) {
                return LuaValue.error("Expected type customfonttype at 0, got " + xArg.typename());
            }

            if (CoerceLuaToJava.coerce(xArg, Object.class) instanceof CustomFontType fontType) {
                if (!yArg.isstring()) {
                    return LuaValue.error("Expected type string at 1, got " + yArg.typename());
                }

                if (!widthArg.isstring()) {
                    return LuaValue.error("Expected type number at 1, got " + widthArg.typename());
                }

                if (!heightArg.isnumber()) {
                    return LuaValue.error("Expected type number at 3, got " + heightArg.typename());
                }

                if (!colorArg.isnumber()) {
                    return LuaValue.error("Expected type number at 4, got " + colorArg.typename());
                }

                if (!secondColorArg.isnumber()) {
                    return LuaValue.error("Expected type number at 5, got " + secondColorArg.typename());
                }

                if (!flagArg.isboolean()) {
                    return LuaValue.error("Expected type boolean at 6, got " + flagArg.typename());
                }

                MoonClass_vw.this.Lo.text(fontType, yArg.tojstring(), widthArg.tofloat(), heightArg.tofloat(), colorArg.tofloat(), secondColorArg.toint(), flagArg.toboolean());
                return NIL;
            } else {
                return LuaValue.error("Expected type customfonttype at 0, got " + xArg.typename());
            }
        }
    }
}
