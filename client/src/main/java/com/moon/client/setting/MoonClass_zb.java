package com.moon.client.setting;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.moon.client.account.MoonClass_ah;
import com.moon.client.target.MoonClass_yl_zi;
import com.moon.client.target.MoonClass_yl_zi_zj;
import com.moon.client.target.MoonClass_zd;
import com.moon.client.target.MoonClass_zf;
import com.moon.client.target.MoonClass_zg;
import com.moon.client.target.MoonClass_zh;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class MoonClass_zb {
    private static final String Px = "settings.json";
    private static final String Py = "modules.json";
    private static final Gson Pz = new GsonBuilder().setPrettyPrinting().create();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yl_zi_zj theme = new MoonClass_yl_zi_zj();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_zf effects = new MoonClass_zf();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_zg general = new MoonClass_zg();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_zh inventory = new MoonClass_zh();
    @Accessors(fluent = true)
    @Getter
    private final List<MoonClass_yl_zi> sections = List.of(this.theme, this.effects, this.general, this.inventory);
    @Accessors(fluent = true)
    @Getter
    private final List<MoonClass_yl_zi> appearanceSections = List.of(this.theme, this.effects);
    @Accessors(fluent = true)
    @Getter
    private Path file;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private String activeConfig;

    public MoonClass_zb() {
        for (MoonClass_yl_zi section : this.sections) {
            section.init();
        }
    }

    public void a(Path directory) {
        this.file = directory.resolve("settings.json");
        if (Files.exists(this.file)) {
            this.uD();
        } else {
            this.b(directory.resolve("modules.json"));
        }
    }

    private void uD() {
        try {
            JsonElement rootElement = JsonParser.parseString(Files.readString(this.file));
            if (!rootElement.isJsonObject()) {
                return;
            }

            JsonObject rootObject = rootElement.getAsJsonObject();
            if (rootObject.has("sections") && rootObject.get("sections").isJsonObject()) {
                a(rootObject.getAsJsonObject("sections"), this.sections);
            }

            if (rootObject.has("active-config") && rootObject.get("active-config").isJsonPrimitive()) {
                this.activeConfig = rootObject.get("active-config").getAsString();
            }
        } catch (Exception exception) {
            MoonClass_ah.aJ().ai().error("Unable to read global settings", new Object[]{exception});
        }
    }

    public void zk() {
        if (this.file != null) {
            JsonObject rootObject = new JsonObject();
            rootObject.add("sections", i(this.sections));
            if (this.activeConfig != null) {
                rootObject.addProperty("active-config", this.activeConfig);
            }

            try {
                Files.writeString(this.file, Pz.toJson(rootObject), StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
            } catch (IOException exception) {
                MoonClass_ah.aJ().ai().error("Unable to save global settings", new Object[]{exception});
            }
        }
    }

    public JsonObject zl() {
        return i(this.appearanceSections);
    }

    public void a(JsonObject sectionsJson, JsonArray legacyModules) {
        if (this.general.getApplyConfigTheme().value()) {
            if (sectionsJson != null) {
                a(sectionsJson, this.appearanceSections);
            } else if (legacyModules != null) {
                MoonClass_zd.a(this, legacyModules, false);
            }
        }
    }

    public MoonClass_yl_zi bI(String query) {
        for (MoonClass_yl_zi section : this.sections) {
            if (section.bL(query)) {
                return section;
            }
        }

        return null;
    }

    private void b(Path legacyFile) {
        if (Files.exists(legacyFile)) {
            try {
                JsonElement rootElement = JsonParser.parseString(Files.readString(legacyFile));
                if (rootElement.isJsonArray()) {
                    MoonClass_zd.a(this, rootElement.getAsJsonArray(), true);
                    MoonClass_ah.aJ().ai().info("Migrated global settings from the module storage");
                }
            } catch (Exception exception) {
                MoonClass_ah.aJ().ai().error("Unable to migrate global settings", new Object[]{exception});
            }
        }
    }

    private static JsonObject i(List<MoonClass_yl_zi> sectionList) {
        JsonObject result = new JsonObject();

        for (MoonClass_yl_zi section : sectionList) {
            result.add(section.id(), section.zH());
        }

        return result;
    }

    private static void a(JsonObject sectionsJson, List<MoonClass_yl_zi> sectionList) {
        for (MoonClass_yl_zi section : sectionList) {
            JsonElement sectionElement = sectionsJson.get(section.id());
            if (sectionElement != null && sectionElement.isJsonArray()) {
                section.b(sectionElement.getAsJsonArray());
            }
        }
    }
}
