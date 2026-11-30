package com.moon.scripting.api.functions;

import com.moon.scripting.documentation.annotation.Description;
import com.moon.scripting.documentation.annotation.ExampleCode;
import com.moon.scripting.documentation.annotation.FunctionContainer;
import com.moon.scripting.documentation.annotation.Parameter;
import org.luaj.vm2.LuaTable;

@FunctionContainer(value = "modules", path = "functions/modules")
@Description("Contains functions to create modules and settings for them")
public interface ModulesFunctions {
    @Description("Used to register new modules in the client")
    @ExampleCode(
        "local module = {\n    on_enable = function()\n        client:print('The module has been enabled!')\n    end\n}\n-- Register\nmodules:register(\"YourModule\", \"Your Module\", module)"
    )
    void register(
        @Parameter("name") @Description("The name of the module") String var1,
        @Parameter("display_name") @Description("The display name of the module, used in arraylist and clickgui") String var2,
        @Parameter("description") @Description("The description of the module, shown in the clickgui") String var3,
        @Parameter("table") @Description("The module table containing all event hooks, you can find all available events [here](../tables/events.md)") LuaTable var4
    );

    @Description("Returns whether a module is enabled or not")
    boolean is_enabled(@Parameter("name") @Description("The name of the module") String var1);

    @Description("Sets the enabled state of a module")
    void set_state(
        @Parameter("name") @Description("The name of the module to update the state of") String var1,
        @Parameter("state") @Description("The new module state") boolean var2
    );

    @Description("Toggles a module")
    void toggle(@Parameter("name") @Description("The name of the module to toggle") String var1);

    @Description(
        "Sets the value of a setting<br>Some settings have to be treated differently:<br>- Modes / Enums: Please use the number index of the setting (starts from 0)<br>Multiple Choice: Please use the number index, you can only toggle ONE at a time, please be aware of that (starts from 0)"
    )
    void set_setting(
        @Parameter("name") @Description("The name of the module which contains the setting you want to change") String var1,
        @Parameter("setting_id") @Description(
    "The id of the setting you want to change, if you don't know what it is just save a config and take a look at that"
) String var2,
        @Parameter("value") @Description("The new value<br>BEWARE: Observe the formats described in the methods description") Object var3
    );

    @Description("Used to create a boolean setting for a scripting module")
    void create_boolean_setting(
        @Parameter("module") @Description("The module the setting will be added to") String var1,
        @Parameter("id") @Description("The id of the setting (used for configs)") String var2,
        @Parameter("name") @Description("The name of the setting") String var3,
        @Parameter("default") @Description("The default value of the setting") boolean var4
    );

    @Description("Used to create a integer setting for a scripting module")
    void create_integer_setting(
        @Parameter("module") @Description("The module the setting will be added to") String var1,
        @Parameter("id") @Description("The id of the setting (used for configs)") String var2,
        @Parameter("name") @Description("The name of the setting") String var3,
        @Parameter("default") @Description("The default value of the setting (ideally in-between of min and max)") int var4,
        @Parameter("min") @Description("The minimum value allowed") int var5,
        @Parameter("max") @Description("The maximum value allowed") int var6,
        @Parameter("increment") @Description("The increment amount") int var7
    );

    @Description("Used to create a float setting for a scripting module")
    void create_float_setting(
        @Parameter("module") @Description("The module the setting will be added to") String var1,
        @Parameter("id") @Description("The id of the setting (used for configs)") String var2,
        @Parameter("name") @Description("The name of the setting") String var3,
        @Parameter("default") @Description("The default value of the setting (ideally in-between of min and max)") float var4,
        @Parameter("min") @Description("The minimum value allowed") float var5,
        @Parameter("max") @Description("The maximum value allowed") float var6,
        @Parameter("increment") @Description("The increment amount") float var7
    );

    @Description("Used to create a color setting for a scripting module")
    void create_color_setting(
        @Parameter("module") @Description("The module the setting will be added to") String var1,
        @Parameter("id") @Description("The id of the setting (used for configs)") String var2,
        @Parameter("name") @Description("The name of the setting") String var3,
        @Parameter("default") @Description("The default value of the setting") int var4
    );

    @Description("Used to create a text setting for a scripting module")
    void create_text_setting(
        @Parameter("module") @Description("The module the setting will be added to") String var1,
        @Parameter("id") @Description("The id of the setting (used for configs)") String var2,
        @Parameter("name") @Description("The name of the setting") String var3,
        @Parameter("default") @Description("The default value of the setting") String var4
    );

    @Description("Returns the value of a setting")
    Object get_setting(
        @Parameter("module") @Description("The module which contains the setting") String var1,
        @Parameter("id") @Description("The id of the setting") String var2
    );
}
