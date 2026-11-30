package com.moon.client.target;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moon.client.setting.MoonClass_yk;
import com.moon.client.setting.MoonClass_zb;
import java.util.Map;

public final class MoonClass_zd {
    private static final Map<String, Map<String, String>> PA = Map.of(
        "clickgui",
        Map.of("color", "theme.accent"),
        "effects",
        Map.of(
            "blur",
            "effects.blur",
            "blur-iterations",
            "effects.blur-iterations",
            "blur-offset",
            "effects.blur-offset",
            "fog-blur",
            "effects.fog-blur",
            "fog-blur-distance",
            "effects.fog-blur-distance",
            "shadow",
            "effects.shadow",
            "shadow-alpha",
            "effects.shadow-alpha"
        )
    );

    MoonClass_zd() {
    }

    public static void a(MoonClass_zb settingsManager, JsonArray modulesArray, boolean includeGeneral) {
        for (JsonElement moduleElement : modulesArray) {
            if (moduleElement.isJsonObject()) {
                JsonObject moduleObj = moduleElement.getAsJsonObject();
                if (b(moduleObj.get("name"))) {
                    String moduleName = moduleObj.get("name").getAsString().toLowerCase();
                    Map settingMap = PA.get(moduleName);
                    if (settingMap != null && moduleObj.has("settings") && moduleObj.get("settings").isJsonArray()) {
                        for (JsonElement settingElement : moduleObj.getAsJsonArray("settings")) {
                            if (settingElement.isJsonObject()) {
                                JsonObject settingObj = settingElement.getAsJsonObject();
                                if (b(settingObj.get("name"))) {
                                    String targetKey = (String)settingMap.get(settingObj.get("name").getAsString().toLowerCase());
                                    if (targetKey != null) {
                                        a(settingsManager, targetKey, settingObj, includeGeneral);
                                    }
                                }
                            }
                        }

                        if (moduleName.equals("effects") && c(moduleObj.get("state")) && !moduleObj.get("state").getAsBoolean()) {
                            settingsManager.effects().getBlur().d(false);
                            settingsManager.effects().getShadow().d(false);
                        }
                    }
                }
            }
        }
    }

    private static boolean b(JsonElement element) {
        return element != null && element.isJsonPrimitive() && element.getAsJsonPrimitive().isString();
    }

    private static boolean c(JsonElement element) {
        return element != null && element.isJsonPrimitive() && element.getAsJsonPrimitive().isBoolean();
    }

    private static void a(MoonClass_zb settingsManager, String targetKey, JsonObject settingJson, boolean includeGeneral) {
        String[] parts = targetKey.split("\\.", 2);
        if (includeGeneral || !parts[0].equals(settingsManager.general().id())) {
            for (MoonClass_yl_zi section : settingsManager.sections()) {
                if (section.id().equals(parts[0])) {
                    MoonClass_yk setting = section.bg(parts[1]);
                    if (setting != null) {
                        try {
                            setting.b(settingJson);
                        } catch (Exception ignored) {
                        }
                    }
                }
            }
        }
    }
}
