package com.moon.client.script;

import com.moon.client.script.api.ModulesFunctionsImpl;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;
import org.luaj.vm2.lib.OneArgFunction;
import org.luaj.vm2.lib.ThreeArgFunction;
import org.luaj.vm2.lib.TwoArgFunction;
import org.luaj.vm2.lib.VarArgFunction;
import org.luaj.vm2.lib.jse.CoerceJavaToLua;
import org.luaj.vm2.lib.jse.CoerceLuaToJava;

public class MoonClass_vy extends MoonClass_wb {
    private final ModulesFunctionsImpl LK = new ModulesFunctionsImpl();

    public MoonClass_vy() {
        super("modules");
    }

    @Override
    public void compose(LuaTable table) {
        table.set("register", new LuaRegisterFunc());

        table.set("is_enabled", new LuaIsEnabledFunc());

        table.set("set_state", new LuaSetStateFunc());

        table.set("toggle", new LuaToggleFunc());

        table.set("set_setting", new LuaSetSettingFunc());

        table.set("create_boolean_setting", new LuaCreateBooleanSettingFunc());

        table.set("create_integer_setting", new LuaCreateIntegerSettingFunc());

        table.set("create_float_setting", new LuaCreateFloatSettingFunc());

        table.set("create_color_setting", new LuaCreateColorSettingFunc());

        table.set("create_text_setting", new LuaCreateTextSettingFunc());

        table.set("get_setting", new LuaGetSettingFunc());
    }

    private final class LuaRegisterFunc extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            if (args.narg() == 3) {
                LuaValue nameArg = args.arg(1);
                LuaValue secondArg = args.arg(2);
                LuaValue tableArg = args.arg(3);
                if (nameArg.isnil() || !nameArg.isstring()) {
                    return LuaValue.error("Expected type string at 0, got " + nameArg.typename());
                }

                if (secondArg.isnil() || !secondArg.isstring()) {
                    return LuaValue.error("Expected type string at 1, got " + secondArg.typename());
                }

                if (tableArg.isnil() || !tableArg.istable()) {
                    return LuaValue.error("Expected type table at 2, got " + tableArg.typename());
                }

                MoonClass_vy.this.LK.register(nameArg.tojstring(), secondArg.tojstring(), "No description", tableArg.checktable());
            } else {
                LuaValue fullNameArg = args.arg(1);
                LuaValue fullSecondArg = args.arg(2);
                LuaValue descriptionArg = args.arg(3);
                LuaValue fullTableArg = args.arg(4);
                if (fullNameArg.isnil() || !fullNameArg.isstring()) {
                    return LuaValue.error("Expected type string at 0, got " + fullNameArg.typename());
                }

                if (fullSecondArg.isnil() || !fullSecondArg.isstring()) {
                    return LuaValue.error("Expected type string at 1, got " + fullSecondArg.typename());
                }

                if (descriptionArg.isnil() || !descriptionArg.isstring()) {
                    return LuaValue.error("Expected type string at 2, got " + fullSecondArg.typename());
                }

                if (fullTableArg.isnil() || !fullTableArg.istable()) {
                    return LuaValue.error("Expected type table at 3, got " + fullTableArg.typename());
                }

                MoonClass_vy.this.LK.register(fullNameArg.tojstring(), fullSecondArg.tojstring(), descriptionArg.tojstring(), fullTableArg.checktable());
            }

            return LuaValue.NIL;
        }
    }

    private final class LuaIsEnabledFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue nameArg) {
            if (!nameArg.isstring()) {
                return LuaValue.error("Expected type string at 0, got " + nameArg.typename());
            }

            String moduleName = nameArg.tojstring();
            return LuaValue.valueOf(MoonClass_vy.this.LK.is_enabled(moduleName));
        }
    }

    private final class LuaSetStateFunc extends TwoArgFunction {
        @Override
        public LuaValue call(LuaValue nameArg, LuaValue stateArg) {
            if (nameArg.isnil() || !nameArg.isstring()) {
                return LuaValue.error("Expected type string at 0, got " + nameArg.typename());
            } else if (!stateArg.isnil() && stateArg.isboolean()) {
                MoonClass_vy.this.LK.set_state(nameArg.tojstring(), stateArg.toboolean());
                return LuaValue.NIL;
            } else {
                return LuaValue.error("Expected type boolean at 1, got " + stateArg.typename());
            }
        }
    }

    private final class LuaToggleFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue nameArg) {
            if (!nameArg.isstring()) {
                return LuaValue.error("Expected type string at 0, got " + nameArg.typename());
            }

            String moduleName = nameArg.tojstring();
            MoonClass_vy.this.LK.toggle(moduleName);
            return LuaValue.NIL;
        }
    }

    private final class LuaSetSettingFunc extends ThreeArgFunction {
        @Override
        public LuaValue call(LuaValue moduleNameArg, LuaValue settingNameArg, LuaValue valueArg) {
            if (moduleNameArg.isnil() || !moduleNameArg.isstring()) {
                return LuaValue.error("Expected type string at 0, got " + moduleNameArg.typename());
            }

            if (settingNameArg.isnil() || !settingNameArg.isstring()) {
                return LuaValue.error("Expected type string at 1, got " + settingNameArg.typename());
            }

            if (valueArg.isnil()) {
                return LuaValue.error("Expected type any at 2, got " + valueArg.typename());
            }

            String moduleName = moduleNameArg.tojstring();
            String settingName = settingNameArg.tojstring();
            Object coercedValue = CoerceLuaToJava.coerce(valueArg, Object.class);
            MoonClass_vy.this.LK.set_setting(moduleName, settingName, coercedValue);
            return LuaValue.NIL;
        }
    }

    private final class LuaCreateBooleanSettingFunc extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue nameArg = args.arg(1);
            LuaValue secondArg = args.arg(2);
            LuaValue tableArg = args.arg(3);
            LuaValue fullTableArg = args.arg(4);
            if (nameArg.isnil() || !nameArg.isstring()) {
                return LuaValue.error("Expected type string at 0, got " + nameArg.typename());
            } else if (secondArg.isnil() || !secondArg.isstring()) {
                return LuaValue.error("Expected type string at 1, got " + secondArg.typename());
            } else if (tableArg.isnil() || !tableArg.isstring()) {
                return LuaValue.error("Expected type string at 2, got " + tableArg.typename());
            } else if (!fullTableArg.isnil() && fullTableArg.isboolean()) {
                MoonClass_vy.this.LK.create_boolean_setting(nameArg.tojstring(), secondArg.tojstring(), tableArg.tojstring(), fullTableArg.toboolean());
                return LuaValue.NIL;
            } else {
                return LuaValue.error("Expected type boolean at 3, got " + fullTableArg.typename());
            }
        }
    }

    private final class LuaCreateIntegerSettingFunc extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue nameArg = args.arg(1);
            LuaValue secondArg = args.arg(2);
            LuaValue tableArg = args.arg(3);
            LuaValue fullTableArg = args.arg(4);
            LuaValue fullNameArg = args.arg(5);
            LuaValue fullSecondArg = args.arg(6);
            LuaValue descriptionArg = args.arg(7);
            if (nameArg.isnil() || !nameArg.isstring()) {
                return LuaValue.error("Expected type string at 0, got " + nameArg.typename());
            } else if (secondArg.isnil() || !secondArg.isstring()) {
                return LuaValue.error("Expected type string at 1, got " + secondArg.typename());
            } else if (tableArg.isnil() || !tableArg.isstring()) {
                return LuaValue.error("Expected type string at 2, got " + tableArg.typename());
            } else if (fullTableArg.isnil() || !fullTableArg.isnumber()) {
                return LuaValue.error("Expected type number at 3, got " + fullTableArg.typename());
            } else if (fullNameArg.isnil() || !fullNameArg.isnumber()) {
                return LuaValue.error("Expected type number at 4, got " + fullNameArg.typename());
            } else if (fullSecondArg.isnil() || !fullSecondArg.isnumber()) {
                return LuaValue.error("Expected type number at 5, got " + fullSecondArg.typename());
            } else if (!descriptionArg.isnil() && descriptionArg.isnumber()) {
                MoonClass_vy.this.LK
                    .create_integer_setting(nameArg.tojstring(), secondArg.tojstring(), tableArg.tojstring(), fullTableArg.toint(), fullNameArg.toint(), fullSecondArg.toint(), descriptionArg.toint());
                return LuaValue.NIL;
            } else {
                return LuaValue.error("Expected type number at 6, got " + descriptionArg.typename());
            }
        }
    }

    private final class LuaCreateFloatSettingFunc extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue nameArg = args.arg(1);
            LuaValue secondArg = args.arg(2);
            LuaValue tableArg = args.arg(3);
            LuaValue fullTableArg = args.arg(4);
            LuaValue fullNameArg = args.arg(5);
            LuaValue fullSecondArg = args.arg(6);
            LuaValue descriptionArg = args.arg(7);
            if (nameArg.isnil() || !nameArg.isstring()) {
                return LuaValue.error("Expected type string at 0, got " + nameArg.typename());
            } else if (secondArg.isnil() || !secondArg.isstring()) {
                return LuaValue.error("Expected type string at 1, got " + secondArg.typename());
            } else if (tableArg.isnil() || !tableArg.isstring()) {
                return LuaValue.error("Expected type string at 2, got " + tableArg.typename());
            } else if (fullTableArg.isnil() || !fullTableArg.isnumber()) {
                return LuaValue.error("Expected type number at 3, got " + fullTableArg.typename());
            } else if (fullNameArg.isnil() || !fullNameArg.isnumber()) {
                return LuaValue.error("Expected type number at 4, got " + fullNameArg.typename());
            } else if (fullSecondArg.isnil() || !fullSecondArg.isnumber()) {
                return LuaValue.error("Expected type number at 5, got " + fullSecondArg.typename());
            } else if (!descriptionArg.isnil() && descriptionArg.isnumber()) {
                MoonClass_vy.this.LK
                    .create_float_setting(
                        nameArg.tojstring(), secondArg.tojstring(), tableArg.tojstring(), fullTableArg.tofloat(), fullNameArg.tofloat(), fullSecondArg.tofloat(), descriptionArg.tofloat()
                    );
                return LuaValue.NIL;
            } else {
                return LuaValue.error("Expected type number at 6, got " + descriptionArg.typename());
            }
        }
    }

    private final class LuaCreateColorSettingFunc extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue nameArg = args.arg(1);
            LuaValue secondArg = args.arg(2);
            LuaValue tableArg = args.arg(3);
            LuaValue fullTableArg = args.arg(4);
            if (nameArg.isnil() || !nameArg.isstring()) {
                return LuaValue.error("Expected type string at 0, got " + nameArg.typename());
            } else if (secondArg.isnil() || !secondArg.isstring()) {
                return LuaValue.error("Expected type string at 1, got " + secondArg.typename());
            } else if (tableArg.isnil() || !tableArg.isstring()) {
                return LuaValue.error("Expected type string at 2, got " + tableArg.typename());
            } else if (!fullTableArg.isnil() && fullTableArg.isnumber()) {
                MoonClass_vy.this.LK.create_color_setting(nameArg.tojstring(), secondArg.tojstring(), tableArg.tojstring(), fullTableArg.toint());
                return LuaValue.NIL;
            } else {
                return LuaValue.error("Expected type number at 3, got " + fullTableArg.typename());
            }
        }
    }

    private final class LuaCreateTextSettingFunc extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue nameArg = args.arg(1);
            LuaValue secondArg = args.arg(2);
            LuaValue tableArg = args.arg(3);
            LuaValue fullTableArg = args.arg(4);
            if (nameArg.isnil() || !nameArg.isstring()) {
                return LuaValue.error("Expected type string at 0, got " + nameArg.typename());
            } else if (secondArg.isnil() || !secondArg.isstring()) {
                return LuaValue.error("Expected type string at 1, got " + secondArg.typename());
            } else if (tableArg.isnil() || !tableArg.isstring()) {
                return LuaValue.error("Expected type string at 2, got " + tableArg.typename());
            } else if (!fullTableArg.isnil() && fullTableArg.isstring()) {
                MoonClass_vy.this.LK.create_text_setting(nameArg.tojstring(), secondArg.tojstring(), tableArg.tojstring(), fullTableArg.tojstring());
                return LuaValue.NIL;
            } else {
                return LuaValue.error("Expected type string at 3, got " + fullTableArg.typename());
            }
        }
    }

    private final class LuaGetSettingFunc extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue nameArg = args.arg(1);
            LuaValue secondArg = args.arg(2);
            if (nameArg.isnil() || !nameArg.isstring()) {
                return LuaValue.error("Expected type string at 0, got " + nameArg.typename());
            } else {
                return !secondArg.isnil() && secondArg.isstring()
                    ? CoerceJavaToLua.coerce(MoonClass_vy.this.LK.get_setting(nameArg.tojstring(), secondArg.tojstring()))
                    : LuaValue.error("Expected type string at 1, got " + secondArg.typename());
            }
        }
    }
}
