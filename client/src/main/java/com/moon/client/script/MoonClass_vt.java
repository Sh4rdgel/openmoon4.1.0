package com.moon.client.script;

import com.moon.client.script.api.BatchedRenderFunctionsImpl;
import com.moon.scripting.api.enums.TemplateType;
import com.moon.scripting.api.types.render.RenderBatch;
import com.moon.scripting.api.types.templates.RenderTemplate;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;
import org.luaj.vm2.lib.VarArgFunction;
import org.luaj.vm2.lib.jse.CoerceLuaToJava;

public class MoonClass_vt extends MoonClass_wb {
    private final BatchedRenderFunctionsImpl KS = new BatchedRenderFunctionsImpl();

    public MoonClass_vt() {
        super("render.batched");
    }

    @Override
    public void compose(LuaTable table) {
        table.set("prepare_batch", new LuaPrepareBatchFunc());

        table.set("render_batch", new LuaRenderBatchFunc());
    }

    private final class LuaPrepareBatchFunc extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue typeArg = args.arg(1);
            if (typeArg.isnil()) {
                return LuaValue.error("Expected type template_type at 0, got " + typeArg.typename());
            } else if (CoerceLuaToJava.coerce(typeArg, Object.class) instanceof TemplateType templateType) {
                RenderBatch batch = MoonClass_vt.this.KS.prepare_batch(templateType);
                return MoonClass_wm.translate(batch);
            } else {
                return LuaValue.error("Expected type template_type at 0, got " + typeArg.typename());
            }
        }
    }

    private final class LuaRenderBatchFunc extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue typeArg = args.arg(1);
            if (typeArg.isnil()) {
                return LuaValue.error("Expected type template_type at 0, got " + typeArg.typename());
            }

            if (CoerceLuaToJava.coerce(typeArg, Object.class) instanceof TemplateType templateType) {
                LuaValue batch = args.arg(2);
                if (!batch.isnil() && batch.istable()) {
                    RenderTemplate[] templates = (RenderTemplate[])CoerceLuaToJava.coerce(batch, RenderTemplate[].class);
                    MoonClass_vt.this.KS.render_batch(templateType, templates);
                    return NIL;
                } else {
                    return LuaValue.error("Expected type table at 1, got " + batch.typename());
                }
            } else {
                return LuaValue.error("Expected type template_type at 0, got " + typeArg.typename());
            }
        }
    }
}
