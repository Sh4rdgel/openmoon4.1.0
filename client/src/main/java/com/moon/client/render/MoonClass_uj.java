package com.moon.client.render;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.apache.commons.io.IOUtils;

public class MoonClass_uj {
    private static final Gson ID = new GsonBuilder().setPrettyPrinting().create();
    private static final String IE = "/assets/minecraft/bit/";

    public static MoonClass_uh aM(String fontName) {
        InputStream stream = MoonClass_uj.class.getResourceAsStream("/assets/minecraft/bit/" + fontName + ".json");
        if (stream == null) {
            throw new RuntimeException("Failed to load font file " + fontName);
        }

        try {
            return ID.fromJson(IOUtils.toString(stream, StandardCharsets.UTF_8), MoonClass_uh.class);
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }
    }
}
