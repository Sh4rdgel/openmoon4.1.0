package com.moon.client.command;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.annotations.SerializedName;
import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.Module;
import com.moon.client.module.MoonClass_gn;
import com.moon.client.util.MoonClass_ace;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;

public class MoonClass_db {
    private static final Gson cJ = new GsonBuilder().setPrettyPrinting().create();
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("name")
    private String name;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("modules")
    private JsonArray modules;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("globals")
    private JsonObject globals;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private transient long cK;

    public MoonClass_db(String configName) {
        this.name = configName;
    }

    public boolean c(File directory) {
        File configFile = new File(directory, this.name + ".json");
        MoonClass_gn moduleRegistry = MoonClass_ah.aJ().ak().ee();
        JsonArray moduleArray = new JsonArray();

        for (Module module : moduleRegistry.values()) {
            moduleArray.add(module.aO());
        }

        this.modules = moduleArray;
        this.globals = MoonClass_ah.aJ().bf().zl();
        String json = cJ.toJson(this);

        try {
            Files.writeString(configFile.toPath(), json, StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException exception) {
            MoonClass_ace.ci("<red>Failed to save the configuration " + this.name + " (" + exception.getMessage() + ")");
            return false;
        }

        this.cK = configFile.lastModified();
        return true;
    }

    public boolean d(File directory) {
        File configFile = new File(directory, this.name + ".json");
        if (!Files.exists(configFile.toPath())) {
            MoonClass_ace.ci("<red>Failed to load configuration " + this.name + " as it could not be found on the disk.");
            return false;
        }

        MoonClass_db loadedConfig;
        try {
            loadedConfig = cJ.fromJson(Files.readString(configFile.toPath()), MoonClass_db.class);
        } catch (IOException | JsonParseException readException) {
            MoonClass_ace.ci("<red>Unable to read configuration file " + this.name + " (" + readException.getMessage() + ")");
            return false;
        }

        if (loadedConfig != null && loadedConfig.modules() != null) {
            this.modules = loadedConfig.modules();
            this.globals = loadedConfig.globals();
            MoonClass_gn moduleRegistry = MoonClass_ah.aJ().ak().ee();

            for (Module existingModule : MoonClass_ah.aJ().ak().ee().values()) {
                existingModule.r(false);
            }

            if (this.modules.isJsonArray()) {
                for (JsonElement element : this.modules.getAsJsonArray()) {
                    if (element.isJsonObject() && b(element.getAsJsonObject().get("name"))) {
                        JsonObject moduleJson = element.getAsJsonObject();
                        Module targetModule = moduleRegistry.ah(moduleJson.get("name").getAsString().toLowerCase());
                        if (targetModule != null) {
                            try {
                                targetModule.a(moduleJson, false);
                            } catch (Exception loadException) {
                                MoonClass_ah.aJ().ai().error("Unable to load " + targetModule.ed() + " from configuration " + this.name);
                            }
                        }
                    }
                }
            }

            MoonClass_ah.aJ().bf().a(this.globals, this.modules);
            return true;
        } else {
            MoonClass_ace.ci("<red>The configuration file " + this.name + " is empty or corrupted");
            return false;
        }
    }

    private static boolean b(JsonElement element) {
        return element != null && element.isJsonPrimitive() && element.getAsJsonPrimitive().isString();
    }

    public boolean e(File directory) {
        File configFile = new File(directory, this.name + ".json");
        if (!Files.exists(configFile.toPath())) {
            MoonClass_ace.ci("<red>Failed to delete configuration " + this.name + " as it could not be found on the disk.");
            return false;
        }

        try {
            Files.delete(configFile.toPath());
            return true;
        } catch (IOException exception) {
            MoonClass_ace.ci("<red>Failed to delete configuration " + this.name + " (" + exception.getMessage() + ")");
            return false;
        }
    }
}
