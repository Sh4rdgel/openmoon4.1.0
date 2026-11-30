package com.moon.client.account;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Collection;

public class MoonClass_am {
    private static final String bk = "accounts.json";
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private final Path file;

    public MoonClass_am(Path directory) {
        try {
            if (Files.notExists(directory)) {
                Files.createDirectory(directory);
            }
        } catch (IOException exception) {
            MoonClass_ah.aJ().ai().error("Could not create storage file, do you have enough permissions on the host pc?", new Object[]{exception});
            exception.printStackTrace();
        }

        this.file = directory.resolve("accounts.json");
    }

    public void a(Collection<MoonClass_aj> accounts) {
        JsonElement[] elements = accounts.stream().map(MoonClass_aj::aO).toArray(JsonElement[]::new);
        String json = this.gson.toJson(elements);

        try {
            Files.writeString(this.file, json, StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException exception) {
            MoonClass_ah.aJ().ai().error("Failed to save the account storage to the disk, saved alts purged", new Object[]{exception});
            exception.printStackTrace();
        }
    }

    public void load() {
        if (!Files.exists(this.file)) {
            MoonClass_ah.aJ().ai().info("No account storage found on disk, skipping load of saved alts");
        } else {
            JsonElement rootElement;
            try {
                rootElement = JsonParser.parseString(Files.readString(this.file));
            } catch (IOException exception) {
                MoonClass_ah.aJ().ai().error("Unable to parse module storage file", new Object[]{exception});
                exception.printStackTrace();
                return;
            }

            if (rootElement.isJsonArray()) {
                for (JsonElement element : rootElement.getAsJsonArray()) {
                    MoonClass_aj account = MoonClass_aj.a(element);
                    if (account != null) {
                        MoonClass_ah.aJ().aX().b(account);
                    }
                }
            }
        }
    }
}
