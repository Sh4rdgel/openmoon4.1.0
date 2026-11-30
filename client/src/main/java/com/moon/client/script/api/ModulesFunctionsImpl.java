package com.moon.client.script.api;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.Module;
import com.moon.client.module.ModuleManager;
import com.moon.client.module.MoonClass_mn;
import com.moon.client.module.SupplierImpl_mo;
import com.moon.client.module.impl.misc.Module_wu;
import com.moon.client.module.impl.visual.ClickGUIModule;
import com.moon.client.module.impl.visual.HUDModule;
import com.moon.client.setting.MoonClass_yk;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yr;
import com.moon.client.setting.MoonClass_yk_ys;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.setting.MoonClass_yk_yv;
import com.moon.client.setting.MoonClass_yk_yx;
import com.moon.client.setting.MoonClass_yk_yz;
import com.moon.client.setting.MoonClass_yk_za;
import com.moon.client.util.MoonClass_ace;
import com.moon.scripting.api.functions.ModulesFunctions;
import java.util.List;
import net.minecraft.client.Minecraft;
import org.luaj.vm2.LuaTable;

public class ModulesFunctionsImpl implements ModulesFunctions {
    @Override
    public void register(String name, String displayName, String description, LuaTable table) {
        ModuleManager moduleManager = MoonClass_ah.aJ().ak();
        HUDModule hudModule = moduleManager.f(HUDModule.class);
        if (moduleManager.ah(name) != null) {
            MoonClass_ace.ci("<red>Unable to register script module " + name + " as another module already uses this name.");
        } else {
            Module_wu scriptModule = new Module_wu(name, displayName, description, table);
            List settings = scriptModule.getSettings();
            MoonClass_yk_yr arraylistColor = MoonClass_yk_yr.bo("individual-module-color")
                .c("Arraylist Color", -1)
                .g(new SupplierImpl_mo(hudModule))
                .e(new MoonClass_mn(hudModule, hudModule.pA()))
                .yM();
            settings.add(arraylistColor);
            MoonClass_ah.aJ().aN().a(scriptModule);
            moduleManager.a(scriptModule);
            this.be();
        }
    }

    @Override
    public boolean is_enabled(String moduleName) {
        ModuleManager moduleManager = MoonClass_ah.aJ().ak();
        Module module = moduleManager.ah(moduleName);
        return module == null ? false : module.cT();
    }

    @Override
    public void set_state(String moduleName, boolean enabled) {
        ModuleManager moduleManager = MoonClass_ah.aJ().ak();
        Module module = moduleManager.ah(moduleName);
        if (module != null) {
            Minecraft.getMinecraft().h(() -> module.r(enabled));
        }
    }

    @Override
    public void toggle(String moduleName) {
        ModuleManager moduleManager = MoonClass_ah.aJ().ak();
        Module module = moduleManager.ah(moduleName);
        if (module != null) {
            Minecraft.getMinecraft().h(() -> module.dX());
        }
    }

    @Override
    public void set_setting(String moduleName, String settingName, Object value) {
        ModuleManager moduleManager = MoonClass_ah.aJ().ak();
        Module module = moduleManager.ah(moduleName);
        if (module != null) {
            MoonClass_yk setting = module.bg(settingName);
            if (!(setting instanceof MoonClass_yk_yp) && !(setting instanceof MoonClass_yk_za)) {
                if (setting instanceof MoonClass_yk_yt) {
                    if (value != null) {
                        Number floatNumber = (Number)value;
                        setting.d(floatNumber.floatValue());
                    }
                } else if (!(setting instanceof MoonClass_yk_yv) && !(setting instanceof MoonClass_yk_yr)) {
                    if (setting instanceof MoonClass_yk_yx modeSetting) {
                        Enum modeEnum = modeSetting.yN()[(Integer)value];
                        Object castModeValue = this.c(modeEnum);
                        if (castModeValue != null) {
                            setting.d(this.c(modeEnum));
                        }
                    } else if (setting instanceof MoonClass_yk_ys enumSetting) {
                        Enum enumConstant = enumSetting.yN()[(Integer)value];
                        Object castEnumValue = this.c(enumConstant);
                        if (castEnumValue != null) {
                            setting.d(this.c(enumConstant));
                        }
                    } else if (setting instanceof MoonClass_yk_yz multiEnumSetting) {
                        Enum multiEnumConstant = multiEnumSetting.yN()[(Integer)value];
                        Object castMultiValue = this.c(multiEnumConstant);
                        if (castMultiValue != null) {
                            multiEnumSetting.a((Enum)this.c(multiEnumConstant));
                        }
                    }
                } else if (value != null) {
                    Number intNumber = (Number)value;
                    setting.d(intNumber.intValue());
                }
            } else if (value != null) {
                setting.d(value);
            }
        }
    }

    private <T> T c(Object value) {
        try {
            return (T)value;
        } catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public void create_boolean_setting(String moduleName, String key, String label, boolean defaultValue) {
        ModuleManager moduleManager = MoonClass_ah.aJ().ak();
        if (moduleManager.ah(moduleName) instanceof Module_wu scriptModule) {
            MoonClass_yk_yp setting = MoonClass_yk_yp.bj(key).b(label, defaultValue).yK();
            scriptModule.getSettings().add(setting);
            this.be();
        }
    }

    @Override
    public void create_integer_setting(String moduleName, String key, String label, int defaultValue, int min, int max, int increment) {
        ModuleManager moduleManager = MoonClass_ah.aJ().ak();
        if (moduleManager.ah(moduleName) instanceof Module_wu scriptModule) {
            MoonClass_yk_yv setting = MoonClass_yk_yv.bu(key).a(label, defaultValue, min, max, increment).yY();
            scriptModule.getSettings().add(setting);
            this.be();
        }
    }

    @Override
    public void create_float_setting(String moduleName, String key, String label, float defaultValue, float min, float max, float increment) {
        ModuleManager moduleManager = MoonClass_ah.aJ().ak();
        if (moduleManager.ah(moduleName) instanceof Module_wu scriptModule) {
            MoonClass_yk_yt setting = MoonClass_yk_yt.br(key).a(label, defaultValue, min, max, increment).yS();
            scriptModule.getSettings().add(setting);
            this.be();
        }
    }

    @Override
    public void create_color_setting(String moduleName, String key, String label, int defaultColor) {
        ModuleManager moduleManager = MoonClass_ah.aJ().ak();
        if (moduleManager.ah(moduleName) instanceof Module_wu scriptModule) {
            MoonClass_yk_yr setting = MoonClass_yk_yr.bo(key).c(label, defaultColor).yM();
            scriptModule.getSettings().add(setting);
            this.be();
        }
    }

    @Override
    public void create_text_setting(String moduleName, String key, String label, String defaultText) {
        ModuleManager moduleManager = MoonClass_ah.aJ().ak();
        if (moduleManager.ah(moduleName) instanceof Module_wu scriptModule) {
            MoonClass_yk_za setting = MoonClass_yk_za.bG(key).l(label, defaultText).zj();
            scriptModule.getSettings().add(setting);
            this.be();
        }
    }

    @Override
    public Object get_setting(String moduleName, String settingName) {
        ModuleManager moduleManager = MoonClass_ah.aJ().ak();
        Module module = moduleManager.ah(moduleName);
        if (module == null) {
            return null;
        }

        MoonClass_yk setting = module.bg(settingName);
        return setting.value();
    }

    private void be() {
        ModuleManager moduleManager = MoonClass_ah.aJ().ak();
        ClickGUIModule clickGui = moduleManager.f(ClickGUIModule.class);
        Minecraft.getMinecraft().addScheduledTask(() -> {
            if (clickGui.qn() != null) {
                clickGui.qn().QV_2().CG();
            }
        });
    }
}
