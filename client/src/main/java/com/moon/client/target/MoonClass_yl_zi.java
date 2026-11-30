package com.moon.client.target;
import lombok.Getter;
import lombok.experimental.Accessors;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moon.client.account.MoonClass_ah;
import com.moon.client.setting.MoonClass_yk;
import com.moon.client.setting.MoonClass_yl;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public abstract class MoonClass_yl_zi extends MoonClass_yl {
    @Accessors(fluent = true)
    @Getter
    private final String id;
    @Accessors(fluent = true)
    @Getter
    private final String displayName;
    @Accessors(fluent = true)
    @Getter
    private final String description;
    @Accessors(fluent = true)
    @Getter
    private final String icon;
    @Accessors(fluent = true)
    @Getter
    private final Map<String, JsonObject> defaults = new HashMap<>();
    @Accessors(fluent = true)
    @Getter
    private final Map<MoonClass_yk<?>, String> headings = new HashMap<>();

    protected MoonClass_yl_zi(String sectionId, String sectionDisplayName, String sectionDescription, String sectionIcon) {
        this.id = sectionId;
        this.displayName = sectionDisplayName;
        this.description = sectionDescription;
        this.icon = sectionIcon;
    }

    public void init() {
        this.yA();

        for (MoonClass_yk setting : this.getSettings()) {
            JsonObject defaultJson = setting.yt();
            if (defaultJson != null) {
                this.defaults.put(setting.OL(), defaultJson);
            }
        }
    }

    protected void a(MoonClass_yk<?> setting, String heading) {
        this.headings.put(setting, heading);
    }

    public String a(MoonClass_yk<?> setting) {
        return this.headings.get(setting);
    }

    public void si() {
        for (MoonClass_yk setting : this.getSettings()) {
            JsonObject defaultJson = this.defaults.get(setting.OL());
            if (defaultJson != null) {
                setting.b(defaultJson.deepCopy());
            }
        }
    }

    public boolean zG() {
        for (MoonClass_yk setting : this.getSettings()) {
            JsonObject defaultJson = this.defaults.get(setting.OL());
            if (defaultJson != null && !defaultJson.equals(setting.yt())) {
                return true;
            }
        }

        return false;
    }

    public boolean bL(String query) {
        if (query.isEmpty()) {
            return false;
        }

        String lowerQuery = query.toLowerCase(Locale.ROOT);
        if (this.displayName.toLowerCase(Locale.ROOT).contains(lowerQuery)) {
            return true;
        }

        for (MoonClass_yk setting : this.getSettings()) {
            String settingName = setting.displayName();
            if (setting.qL() && settingName != null && settingName.toLowerCase(Locale.ROOT).contains(lowerQuery)) {
                return true;
            }
        }

        return false;
    }

    public JsonArray zH() {
        JsonArray array = new JsonArray();

        for (MoonClass_yk setting : this.getSettings()) {
            JsonObject settingJson = setting.yt();
            if (settingJson != null) {
                array.add(settingJson);
            }
        }

        return array;
    }

    public void b(JsonArray array) {
        for (JsonElement element : array) {
            if (element.isJsonObject()) {
                JsonObject settingJson = element.getAsJsonObject();
                if (settingJson.has("name")) {
                    MoonClass_yk setting = this.bg(settingJson.get("name").getAsString());
                    if (setting != null) {
                        try {
                            setting.b(settingJson);
                        } catch (Exception exception) {
                            MoonClass_ah.aJ().ai().error("Unable to load global setting " + this.id + "." + setting.OL());
                        }
                    }
                }
            }
        }
    }
}
