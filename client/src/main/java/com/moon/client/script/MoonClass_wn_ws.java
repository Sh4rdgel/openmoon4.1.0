package com.moon.client.script;

import com.moon.scripting.api.types.render.RenderBatch;
import com.moon.scripting.api.types.templates.RenderTemplate;
import java.util.Objects;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.OneArgFunction;
import org.luaj.vm2.lib.ZeroArgFunction;
import org.luaj.vm2.lib.jse.CoerceLuaToJava;

public class MoonClass_wn_ws extends MoonClass_wn<RenderBatch> {
    public LuaValue translate(final RenderBatch batch) {
        LuaTable table = new LuaTable();
        table.set("add", new LuaAddFunc(batch));
        table.set("render", new LuaRenderFunc(batch));
        return table;
    }

    private final class LuaAddFunc extends OneArgFunction {
        private final RenderBatch batch;

        LuaAddFunc(RenderBatch batch) {
            this.batch = batch;
        }

        @Override
        public LuaValue call(LuaValue arg) {
            if (arg.isnil()) {
                return LuaValue.error("Expected type render_template extension at 0, got " + arg.typename());
            } else if (CoerceLuaToJava.coerce(arg, Object.class) instanceof RenderTemplate template) {
                this.batch.add(template);
                return NIL;
            } else {
                return LuaValue.error("Expected type render_template extension at 0, got " + arg.typename());
            }
        }
    }

    private final class LuaRenderFunc extends ZeroArgFunction {
        private final RenderBatch batch;

        LuaRenderFunc(RenderBatch batch) {
            this.batch = batch;
        }

        @Override
        public LuaValue call() {
            this.batch.render();
            return NIL;
        }
    }
}
