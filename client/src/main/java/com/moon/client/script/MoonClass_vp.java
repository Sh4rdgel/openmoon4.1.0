package com.moon.client.script;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.Module;
import com.moon.client.module.ModuleManager;
import com.moon.client.module.impl.misc.Module_wu;
import com.moon.client.render.MoonClass_vo;
import com.moon.client.util.MoonClass_ace;
import com.moon.scripting.api.enums.ClientStatusActions;
import com.moon.scripting.api.enums.CustomFontType;
import com.moon.scripting.api.enums.DiggingActions;
import com.moon.scripting.api.enums.EntityAction;
import com.moon.scripting.api.enums.Facing;
import com.moon.scripting.api.enums.HitType;
import com.moon.scripting.api.enums.InteractActions;
import com.moon.scripting.api.enums.TemplateType;
import com.moon.scripting.api.types.Vec2f;
import com.moon.scripting.api.types.Vec3d;
import com.moon.scripting.api.types.Vec3f;
import com.moon.scripting.api.types.Vec3i;
import com.moon.scripting.api.types.templates.GradientTemplate;
import com.moon.scripting.api.types.templates.OutlinedRoundedRectTemplate;
import com.moon.scripting.api.types.templates.RectTemplate;
import com.moon.scripting.api.types.templates.RoundedRectTemplate;
import com.moon.scripting.api.types.templates.TextTemplate;
import com.moon.scripting.api.types.templates.TriangleTemplate;
import java.util.ArrayList;
import org.luaj.vm2.Globals;
import org.luaj.vm2.LoadState;
import org.luaj.vm2.LuaError;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;
import org.luaj.vm2.compiler.LuaC;
import org.luaj.vm2.lib.Bit32Lib;
import org.luaj.vm2.lib.CoroutineLib;
import org.luaj.vm2.lib.PackageLib;
import org.luaj.vm2.lib.StringLib;
import org.luaj.vm2.lib.TableLib;
import org.luaj.vm2.lib.VarArgFunction;
import org.luaj.vm2.lib.ZeroArgFunction;
import org.luaj.vm2.lib.jse.CoerceJavaToLua;
import org.luaj.vm2.lib.jse.CoerceLuaToJava;
import org.luaj.vm2.lib.jse.JseBaseLib;
import org.luaj.vm2.lib.jse.JseIoLib;
import org.luaj.vm2.lib.jse.JseMathLib;
import org.luaj.vm2.lib.jse.JseOsLib;
import org.luaj.vm2.lib.jse.LuajavaLib;

public class MoonClass_vp {
    public void c(MoonClass_vo script) {
        ModuleManager moduleManager = MoonClass_ah.aJ().ak();
        ArrayList existingModules = new ArrayList<>(moduleManager.ee().values());
        Globals globals = new Globals();
        this.a(globals);
        LoadState.install(globals);
        LuaC.install(globals);
        script.error(null);

        try {
            LuaValue chunk = globals.load(script.KN());
            chunk.call();
        } catch (LuaError error) {
            script.error(error.getMessage());
            MoonClass_ace.ci("<red>" + error.getMessage());
        }

        for (Module module : moduleManager.ee().values()) {
            if (!existingModules.contains(module) && module instanceof Module_wu scriptModule) {
                scriptModule.OB(script);
                script.KL().add(scriptModule);
            }
        }

        script.enabled(true);
    }

    private void a(Globals globals) {
        globals.load(new JseBaseLib());
        globals.load(new PackageLib());
        globals.load(new Bit32Lib());
        globals.load(new TableLib());
        globals.load(new StringLib());
        globals.load(new CoroutineLib());
        globals.load(new JseMathLib());
        globals.load(new JseIoLib());
        globals.load(new JseOsLib());
        globals.load(new LuajavaLib());
        globals.set("collectgarbage", LuaValue.NIL);
        globals.set("dofile", LuaValue.NIL);
        globals.set("loadfile", LuaValue.NIL);
        globals.set("module", LuaValue.NIL);
        globals.set("require", LuaValue.NIL);
        globals.set("package", LuaValue.NIL);
        globals.set("io", LuaValue.NIL);
        globals.set("os", LuaValue.NIL);
        globals.set("print", LuaValue.NIL);
        globals.set("luajava", LuaValue.NIL);
        globals.set("debug", LuaValue.NIL);
        globals.set("newproxy", LuaValue.NIL);
        globals.set("__inext", LuaValue.NIL);
        MoonClass_wb[] libraries = new MoonClass_wb[]{
            new MoonClass_vu(), new MoonClass_vy(), new MoonClass_wb_wc(), new MoonClass_vz(), new MoonClass_vx(), new MoonClass_vv()
        };

        for (MoonClass_wb library : libraries) {
            LuaTable libTable = new LuaTable();
            library.compose(libTable);
            globals.set(library.getNB(), libTable);
        }

        LuaTable renderTable = new LuaTable();
        MoonClass_vw immediateLibrary = new MoonClass_vw();
        LuaTable immediateTable = new LuaTable();
        immediateLibrary.compose(immediateTable);
        renderTable.set("immediate", immediateTable);
        MoonClass_vt batchedLibrary = new MoonClass_vt();
        LuaTable batchedTable = new LuaTable();
        batchedLibrary.compose(batchedTable);
        renderTable.set("batched", batchedTable);
        MoonClass_wa stateLibrary = new MoonClass_wa();
        LuaTable stateTable = new LuaTable();
        stateLibrary.compose(stateTable);
        renderTable.set("state", stateTable);
        globals.set("render", renderTable);
        globals.set("enums", this.xV());
        globals.set("types", this.xW());
    }

    private LuaValue xV() {
        LuaTable table = new LuaTable();
        table.set("facing", CoerceJavaToLua.coerce(Facing.class));
        table.set("hittype", CoerceJavaToLua.coerce(HitType.class));
        table.set("digging_action", CoerceJavaToLua.coerce(DiggingActions.class));
        table.set("entity_action", CoerceJavaToLua.coerce(EntityAction.class));
        table.set("interact_actions", CoerceJavaToLua.coerce(InteractActions.class));
        table.set("custom_font_type", CoerceJavaToLua.coerce(CustomFontType.class));
        table.set("template_type", CoerceJavaToLua.coerce(TemplateType.class));
        table.set("client_status_actions", CoerceJavaToLua.coerce(ClientStatusActions.class));
        return table;
    }

    private LuaValue xW() {
        LuaTable table = new LuaTable();
        table.set("vec2f", this.ye());
        table.set("vec3f", this.yg());
        table.set("vec3d", this.yf());
        table.set("vec3i", this.yh());
        table.set("template", this.xX());
        return table;
    }

    private LuaTable xX() {
        LuaTable table = new LuaTable();
        table.set("outlined_rounded_rect", this.xY());
        table.set("gradient", this.xZ());
        table.set("rect", this.ya());
        table.set("rounded_rect", this.yb());
        table.set("text", this.yc());
        table.set("triangle", this.yd());
        return table;
    }

    private LuaTable xY() {
        LuaTable table = new LuaTable();

        table.set("new", new LuaNewFunc());
        return table;
    }

    private LuaTable xZ() {
        LuaTable table = new LuaTable();

        table.set("new", new LuaNewFunc8());
        return table;
    }

    private LuaTable ya() {
        LuaTable table = new LuaTable();

        table.set("new", new LuaNewFunc9());
        return table;
    }

    private LuaTable yb() {
        LuaTable table = new LuaTable();

        table.set("new", new LuaNewFunc10());
        return table;
    }

    private LuaTable yc() {
        LuaTable table = new LuaTable();

        table.set("new", new LuaNewFunc2());
        return table;
    }

    private LuaTable yd() {
        LuaTable table = new LuaTable();

        table.set("new", new LuaNewFunc3());
        return table;
    }

    private LuaTable ye() {
        LuaTable table = new LuaTable();

        table.set("empty", new LuaEmptyFunc());

        table.set("new", new LuaNewFunc4());
        return table;
    }

    private LuaTable yf() {
        LuaTable table = new LuaTable();

        table.set("empty", new LuaEmptyFunc2());

        table.set("new", new LuaNewFunc5());
        return table;
    }

    private LuaTable yg() {
        LuaTable table = new LuaTable();

        table.set("empty", new LuaEmptyFunc3());

        table.set("new", new LuaNewFunc6());
        return table;
    }

    private LuaTable yh() {
        LuaTable table = new LuaTable();

        table.set("empty", new LuaEmptyFunc4());

        table.set("new", new LuaNewFunc7());
        return table;
    }

    private final class LuaNewFunc extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue xArg = args.arg(1);
            LuaValue yArg = args.arg(2);
            LuaValue widthArg = args.arg(3);
            LuaValue heightArg = args.arg(4);
            LuaValue radiusArg = args.arg(5);
            LuaValue thicknessArg = args.arg(6);
            LuaValue colorArg = args.arg(7);
            if (!xArg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + xArg.typename());
            } else if (!yArg.isnumber()) {
                return LuaValue.error("Expected type number at 1, got " + yArg.typename());
            } else if (!widthArg.isnumber()) {
                return LuaValue.error("Expected type number at 2, got " + widthArg.typename());
            } else if (!heightArg.isnumber()) {
                return LuaValue.error("Expected type number at 3, got " + heightArg.typename());
            } else if (!radiusArg.isnumber()) {
                return LuaValue.error("Expected type number at 4, got " + radiusArg.typename());
            } else if (!thicknessArg.isnumber()) {
                return LuaValue.error("Expected type number at 5, got " + thicknessArg.typename());
            } else {
                return !colorArg.isnumber()
                    ? LuaValue.error("Expected type number at 6, got " + colorArg.typename())
                    : CoerceJavaToLua.coerce(
                        new OutlinedRoundedRectTemplate(
                            xArg.tofloat(), yArg.tofloat(), widthArg.tofloat(), heightArg.tofloat(), radiusArg.tofloat(), thicknessArg.tofloat(), colorArg.toint()
                        )
                    );
            }
        }
    }

    private final class LuaNewFunc8 extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue xArg = args.arg(1);
            LuaValue yArg = args.arg(2);
            LuaValue widthArg = args.arg(3);
            LuaValue heightArg = args.arg(4);
            LuaValue radiusArg = args.arg(5);
            LuaValue thicknessArg = args.arg(6);
            LuaValue colorArg = args.arg(7);
            if (!xArg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + xArg.typename());
            } else if (!yArg.isnumber()) {
                return LuaValue.error("Expected type number at 1, got " + yArg.typename());
            } else if (!widthArg.isnumber()) {
                return LuaValue.error("Expected type number at 2, got " + widthArg.typename());
            } else if (!heightArg.isnumber()) {
                return LuaValue.error("Expected type number at 3, got " + heightArg.typename());
            } else if (!radiusArg.isnumber()) {
                return LuaValue.error("Expected type number at 4, got " + radiusArg.typename());
            } else if (!thicknessArg.isnumber()) {
                return LuaValue.error("Expected type number at 5, got " + thicknessArg.typename());
            } else {
                return !colorArg.isboolean()
                    ? LuaValue.error("Expected type boolean at 6, got " + colorArg.typename())
                    : CoerceJavaToLua.coerce(
                        new GradientTemplate(xArg.tofloat(), yArg.tofloat(), widthArg.tofloat(), heightArg.tofloat(), radiusArg.toint(), thicknessArg.toint(), colorArg.toboolean())
                    );
            }
        }
    }

    private final class LuaNewFunc9 extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue xArg = args.arg(1);
            LuaValue yArg = args.arg(2);
            LuaValue widthArg = args.arg(3);
            LuaValue heightArg = args.arg(4);
            LuaValue radiusArg = args.arg(5);
            if (!xArg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + xArg.typename());
            } else if (!yArg.isnumber()) {
                return LuaValue.error("Expected type number at 1, got " + yArg.typename());
            } else if (!widthArg.isnumber()) {
                return LuaValue.error("Expected type number at 2, got " + widthArg.typename());
            } else if (!heightArg.isnumber()) {
                return LuaValue.error("Expected type number at 3, got " + heightArg.typename());
            } else {
                return !radiusArg.isnumber()
                    ? LuaValue.error("Expected type number at 4, got " + radiusArg.typename())
                    : CoerceJavaToLua.coerce(new RectTemplate(xArg.tofloat(), yArg.tofloat(), widthArg.tofloat(), heightArg.tofloat(), radiusArg.toint()));
            }
        }
    }

    private final class LuaNewFunc10 extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue xArg = args.arg(1);
            LuaValue yArg = args.arg(2);
            LuaValue widthArg = args.arg(3);
            LuaValue heightArg = args.arg(4);
            LuaValue radiusArg = args.arg(5);
            LuaValue thicknessArg = args.arg(6);
            if (!xArg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + xArg.typename());
            } else if (!yArg.isnumber()) {
                return LuaValue.error("Expected type number at 1, got " + yArg.typename());
            } else if (!widthArg.isnumber()) {
                return LuaValue.error("Expected type number at 2, got " + widthArg.typename());
            } else if (!heightArg.isnumber()) {
                return LuaValue.error("Expected type number at 3, got " + heightArg.typename());
            } else if (!radiusArg.isnumber()) {
                return LuaValue.error("Expected type number at 4, got " + radiusArg.typename());
            } else {
                return !thicknessArg.isnumber()
                    ? LuaValue.error("Expected type number at 5, got " + thicknessArg.typename())
                    : CoerceJavaToLua.coerce(
                        new RoundedRectTemplate(xArg.tofloat(), yArg.tofloat(), widthArg.tofloat(), heightArg.tofloat(), radiusArg.tofloat(), thicknessArg.toint())
                    );
            }
        }
    }

    private final class LuaNewFunc2 extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue xArg = args.arg(1);
            LuaValue yArg = args.arg(2);
            LuaValue widthArg = args.arg(3);
            LuaValue heightArg = args.arg(4);
            LuaValue radiusArg = args.arg(5);
            LuaValue thicknessArg = args.arg(6);
            LuaValue colorArg = args.arg(7);
            if (xArg.isnil()) {
                return LuaValue.error("Expected type customfonttype at 0, got " + xArg.typename());
            }

            if (CoerceLuaToJava.coerce(xArg, Object.class) instanceof CustomFontType fontType) {
                if (!yArg.isstring()) {
                    return LuaValue.error("Expected type string at 1, got " + yArg.typename());
                } else if (!widthArg.isstring()) {
                    return LuaValue.error("Expected type number at 1, got " + widthArg.typename());
                } else if (!heightArg.isnumber()) {
                    return LuaValue.error("Expected type number at 3, got " + heightArg.typename());
                } else if (!radiusArg.isnumber()) {
                    return LuaValue.error("Expected type number at 4, got " + radiusArg.typename());
                } else if (!thicknessArg.isnumber()) {
                    return LuaValue.error("Expected type number at 5, got " + thicknessArg.typename());
                } else {
                    return !colorArg.isboolean()
                        ? LuaValue.error("Expected type boolean at 6, got " + colorArg.typename())
                        : CoerceJavaToLua.coerce(
                            new TextTemplate(fontType, yArg.tojstring(), widthArg.tofloat(), heightArg.tofloat(), radiusArg.tofloat(), thicknessArg.toint(), colorArg.toboolean())
                        );
                }
            } else {
                return LuaValue.error("Expected type customfonttype at 0, got " + xArg.typename());
            }
        }
    }

    private final class LuaNewFunc3 extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue xArg = args.arg(1);
            LuaValue yArg = args.arg(2);
            LuaValue widthArg = args.arg(3);
            LuaValue heightArg = args.arg(4);
            LuaValue radiusArg = args.arg(5);
            LuaValue thicknessArg = args.arg(6);
            LuaValue colorArg = args.arg(7);
            if (!xArg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + xArg.typename());
            } else if (!yArg.isnumber()) {
                return LuaValue.error("Expected type number at 1, got " + yArg.typename());
            } else if (!widthArg.isnumber()) {
                return LuaValue.error("Expected type number at 2, got " + widthArg.typename());
            } else if (!heightArg.isnumber()) {
                return LuaValue.error("Expected type number at 3, got " + heightArg.typename());
            } else if (!radiusArg.isnumber()) {
                return LuaValue.error("Expected type number at 4, got " + radiusArg.typename());
            } else if (!thicknessArg.isnumber()) {
                return LuaValue.error("Expected type number at 5, got " + thicknessArg.typename());
            } else {
                return !colorArg.isnumber()
                    ? LuaValue.error("Expected type number at 6, got " + colorArg.typename())
                    : CoerceJavaToLua.coerce(
                        new TriangleTemplate(xArg.tofloat(), yArg.tofloat(), widthArg.tofloat(), heightArg.tofloat(), radiusArg.tofloat(), thicknessArg.tofloat(), colorArg.toint())
                    );
            }
        }
    }

    private final class LuaEmptyFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return CoerceJavaToLua.coerce(new Vec2f());
        }
    }

    private final class LuaNewFunc4 extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue xArg = args.arg(1);
            LuaValue yArg = args.arg(2);
            return CoerceJavaToLua.coerce(new Vec2f(xArg.tofloat(), yArg.tofloat()));
        }
    }

    private final class LuaEmptyFunc2 extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return CoerceJavaToLua.coerce(new Vec3d());
        }
    }

    private final class LuaNewFunc5 extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue xArg = args.arg(1);
            LuaValue yArg = args.arg(2);
            LuaValue widthArg = args.arg(3);
            return CoerceJavaToLua.coerce(new Vec3d(xArg.todouble(), yArg.todouble(), widthArg.todouble()));
        }
    }

    private final class LuaEmptyFunc3 extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return CoerceJavaToLua.coerce(new Vec3f());
        }
    }

    private final class LuaNewFunc6 extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue xArg = args.arg(1);
            LuaValue yArg = args.arg(2);
            LuaValue widthArg = args.arg(3);
            return CoerceJavaToLua.coerce(new Vec3f(xArg.tofloat(), yArg.tofloat(), widthArg.tofloat()));
        }
    }

    private final class LuaEmptyFunc4 extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return CoerceJavaToLua.coerce(new Vec3i());
        }
    }

    private final class LuaNewFunc7 extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue xArg = args.arg(1);
            LuaValue yArg = args.arg(2);
            LuaValue widthArg = args.arg(3);
            return CoerceJavaToLua.coerce(new Vec3i(xArg.toint(), yArg.toint(), widthArg.toint()));
        }
    }
}
