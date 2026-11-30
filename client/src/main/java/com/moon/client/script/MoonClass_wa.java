package com.moon.client.script;

import com.moon.client.script.api.StatesRenderFunctionsImpl;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;
import org.luaj.vm2.lib.TwoArgFunction;
import org.luaj.vm2.lib.VarArgFunction;
import org.luaj.vm2.lib.ZeroArgFunction;

public class MoonClass_wa extends MoonClass_wb {
    private final StatesRenderFunctionsImpl Nu = new StatesRenderFunctionsImpl();

    public MoonClass_wa() {
        super("render.state");
    }

    @Override
    public void compose(LuaTable table) {
        table.set("enable_depth", new LuaEnableDepthFunc());

        table.set("disable_depth", new LuaDisableDepthFunc());

        table.set("enable_blend", new LuaEnableBlendFunc());

        table.set("disable_blend", new LuaDisableBlendFunc());

        table.set("blend_func", new LuaBlendFuncFunc());

        table.set("blend_func_separate", new LuaBlendFuncSeparateFunc());
    }

    private final class LuaEnableDepthFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            MoonClass_wa.this.Nu.enable_depth();
            return NIL;
        }
    }

    private final class LuaDisableDepthFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            MoonClass_wa.this.Nu.disable_depth();
            return NIL;
        }
    }

    private final class LuaEnableBlendFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            MoonClass_wa.this.Nu.enable_blend();
            return NIL;
        }
    }

    private final class LuaDisableBlendFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            MoonClass_wa.this.Nu.disable_blend();
            return NIL;
        }
    }

    private final class LuaBlendFuncFunc extends TwoArgFunction {
        @Override
        public LuaValue call(LuaValue arg1, LuaValue arg2) {
            if (!arg1.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg1.typename());
            }

            if (!arg2.isnumber()) {
                return LuaValue.error("Expected type number at 1, got " + arg2.typename());
            }

            MoonClass_wa.this.Nu.blend_func(arg1.toint(), arg2.toint());
            return NIL;
        }
    }

    private final class LuaBlendFuncSeparateFunc extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue srcFactor = args.arg(1);
            LuaValue dstFactor = args.arg(2);
            LuaValue srcAlphaFactor = args.arg(3);
            LuaValue dstAlphaFactor = args.arg(4);
            if (!srcFactor.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + srcFactor.typename());
            }

            if (!dstFactor.isnumber()) {
                return LuaValue.error("Expected type number at 1, got " + dstFactor.typename());
            }

            if (!srcAlphaFactor.isnumber()) {
                return LuaValue.error("Expected type number at 2, got " + srcAlphaFactor.typename());
            }

            if (!dstAlphaFactor.isnumber()) {
                return LuaValue.error("Expected type number at 3, got " + dstAlphaFactor.typename());
            }

            MoonClass_wa.this.Nu.blend_func_separate(srcFactor.toint(), dstFactor.toint(), srcAlphaFactor.toint(), dstAlphaFactor.toint());
            return NIL;
        }
    }
}
