package com.moon.client.module;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.moon.client.account.MoonClass_ah;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Collection;

public class MoonClass_go {
    private static final String ep = "modules.json";
    private final Gson eq = new GsonBuilder().setPrettyPrinting().create();
    private final Path er;

    public MoonClass_go(Path directory) {
        try {
            if (Files.notExists(directory)) {
                Files.createDirectory(directory);
            }
        } catch (IOException exception) {
            MoonClass_ah.aJ().ai().error("Could not create storage file, do you have enough permissions on the host pc?", new Object[]{exception});
            exception.printStackTrace();
        }

        this.er = directory.resolve("modules.json");
    }

    public void a(Collection<Module> modules) {
        JsonElement[] serializedModules = modules.stream().map(Module::aO).toArray(JsonElement[]::new);
        String json = this.eq.toJson(serializedModules);

        try {
            Files.writeString(this.er, json, StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException exception) {
            MoonClass_ah.aJ().ai().error("Failed to save the module storage to the disk, user configurations purged", new Object[]{exception});
            exception.printStackTrace();
        }
    }

    public boolean a(MoonClass_gn registry) {
        if (!Files.exists(this.er)) {
            MoonClass_ah.aJ().ai().info("No module storage found on disk, skipping load of user configuration");
            return false;
        }

        JsonElement rootElement;
        try {
            rootElement = JsonParser.parseString(Files.readString(this.er));
        } catch (IOException ioException) {
            MoonClass_ah.aJ().ai().error("Unable to parse module storage file", new Object[]{ioException});
            ioException.printStackTrace();
            return false;
        }

        if (rootElement.isJsonArray()) {
            for (JsonElement element : rootElement.getAsJsonArray()) {
                if (element.isJsonObject()) {
                    JsonObject moduleJson = element.getAsJsonObject();
                    Module module = registry.ah(moduleJson.get("name").getAsString().toLowerCase());
                    if (module != null) {
                        try {
                            module.a(moduleJson, true);
                        } catch (Exception loadException) {
                            MoonClass_ah.aJ().ai().error("Unable to load " + module.ed() + " module!");
                        }
                    }
                }
            }
        }

        return true;
    }
}
