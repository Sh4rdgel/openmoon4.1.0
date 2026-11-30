package com.moon.client.script;

import com.moon.client.hud.MoonClass_op;
import com.moon.client.script.api.ClientFunctionsImpl;
import com.moon.client.setting.MoonClass_zc;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.OneArgFunction;
import org.luaj.vm2.lib.ZeroArgFunction;

public class MoonClass_vu extends MoonClass_wb {
    private final ClientFunctionsImpl KV = new ClientFunctionsImpl();

    public MoonClass_vu() {
        super("client");
    }

    @Override
    public void compose(LuaTable table) {
        table.set("print", new LuaPrintFunc());

        table.set("message", new LuaMessageFunc());

        table.set("set_timer_speed", new LuaSetTimerSpeedFunc());

        table.set("force_effects_redraw", new LuaForceEffectsRedrawFunc());

        table.set("is_key_down", new LuaIsKeyDownFunc());

        table.set("is_mouse_down", new LuaIsMouseDownFunc());

        table.set("accent_color", new LuaAccentColorFunc());

        table.set("theme_color", new LuaThemeColorFunc());

        table.set("fps", new LuaFpsFunc());

        table.set("time", new LuaTimeFunc());

        table.set("current_kill_aura_target", new LuaCurrentKillAuraTargetFunc());

        table.set("get_scaled_width", new LuaGetScaledWidthFunc());

        table.set("get_scaled_height", new LuaGetScaledHeightFunc());

        table.set("get_width", new LuaGetWidthFunc());

        table.set("get_height", new LuaGetHeightFunc());
    }

    private String a(LuaValue value) {
        return value.isnil() ? "nil" : value.tojstring();
    }

    private final class LuaPrintFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue value) {
            MoonClass_vu.this.KV.print(MoonClass_vu.this.a(value));
            return LuaValue.NIL;
        }
    }

    private final class LuaMessageFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue value) {
            MoonClass_vu.this.KV.message(MoonClass_vu.this.a(value));
            return LuaValue.NIL;
        }
    }

    private final class LuaSetTimerSpeedFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue value) {
            if (!value.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + value.typename());
            }

            double speed = value.todouble();
            MoonClass_vu.this.KV.set_timer_speed(speed);
            return LuaValue.NIL;
        }
    }

    private final class LuaForceEffectsRedrawFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            MoonClass_vu.this.KV.force_effects_redraw();
            return LuaValue.NIL;
        }
    }

    private final class LuaIsKeyDownFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue value) {
            if (!value.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + value.typename());
            }

            int speed = value.toint();
            return LuaValue.valueOf(MoonClass_vu.this.KV.is_key_down(speed));
        }
    }

    private final class LuaIsMouseDownFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue value) {
            if (!value.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + value.typename());
            }

            int speed = value.toint();
            return LuaValue.valueOf(MoonClass_vu.this.KV.is_mouse_down(speed));
        }
    }

    private final class LuaAccentColorFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_zc.zm().zK());
        }
    }

    private final class LuaThemeColorFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue value) {
            return LuaValue.valueOf(MoonClass_op.L((float)value.optdouble(0.0)));
        }
    }

    private final class LuaFpsFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue value) {
            return LuaValue.valueOf(MoonClass_vu.this.KV.fps());
        }
    }

    private final class LuaTimeFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue value) {
            return LuaValue.valueOf(MoonClass_vu.this.KV.time());
        }
    }

    private final class LuaCurrentKillAuraTargetFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vu.this.KV.current_kill_aura_target());
        }
    }

    private final class LuaGetScaledWidthFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vu.this.KV.get_scaled_width());
        }
    }

    private final class LuaGetScaledHeightFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vu.this.KV.get_scaled_height());
        }
    }

    private final class LuaGetWidthFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vu.this.KV.get_width());
        }
    }

    private final class LuaGetHeightFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vu.this.KV.get_height());
        }
    }
}
