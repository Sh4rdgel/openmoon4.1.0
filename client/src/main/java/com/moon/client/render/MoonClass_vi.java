package com.moon.client.render;
import lombok.Getter;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.StringReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.SneakyThrows;
import org.apache.commons.io.IOUtils;
import org.lwjgl.opengl.GL20;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class MoonClass_vi {
    private static final Pattern Km = Pattern.compile("#include <(?<path>.*)>");
    private static final TaggedLogger Kn = Logger.tag("engine/shaders");
    @Getter
    private int Ko;

    public MoonClass_vi(String vertexPath, String fragmentPath, boolean secondaryColor) {
        MoonClass_rw backend = MoonClass_rx.uy();
        int vertexShader = this.a(vertexPath, 35633, backend.a(35633, this.aS(vertexPath)));
        int fragmentShader = this.a(fragmentPath, 35632, backend.a(35632, this.aS(fragmentPath)));
        if (vertexShader != -1 && fragmentShader != -1) {
            this.Ko = GL20.glCreateProgram();
            GL20.glAttachShader(this.Ko, vertexShader);
            GL20.glAttachShader(this.Ko, fragmentShader);
            if (secondaryColor) {
                Kn.info("Enabling optional / secondary color for " + vertexPath + " and " + fragmentPath);
            }

            backend.a(this.Ko, secondaryColor);
            GL20.glLinkProgram(this.Ko);
            if (GL20.glGetProgrami(this.Ko, 35714) != 1) {
                Kn.error(
                    "Failed to link shaders with vertex path: {} and fragment path: {} ({}): {}",
                    vertexPath,
                    fragmentPath,
                    backend.name(),
                    GL20.glGetProgramInfoLog(this.Ko, 2048)
                );
                return;
            }

            Kn.info("Successfully linked shaders with vertex path: {} and fragment path: {}", vertexPath, fragmentPath);
        }
    }

    public void xH() {
        GL20.glUseProgram(this.Ko);
    }

    private int a(String path, int type, String source) {
        int shaderId = GL20.glCreateShader(type);
        GL20.glShaderSource(shaderId, source);
        GL20.glCompileShader(shaderId);
        boolean compiled = GL20.glGetShaderi(shaderId, 35713) == 1;
        if (!compiled) {
            String infoLog = GL20.glGetShaderInfoLog(shaderId, 2048);
            Kn.error("Failed to compile shader {} ({}): {}", path, MoonClass_rx.uy().name(), infoLog);
            return -1;
        } else {
            return shaderId;
        }
    }

    @SneakyThrows
    private String aS(String path) {
        InputStream inputStream = this.getClass().getResourceAsStream(String.format("/engine/shaders/%s", path));
        if (inputStream == null) {
            Kn.error("Could not find input shader file {}", new Object[]{path});
            return null;
        } else {
            byte[] bytes = IOUtils.toByteArray(inputStream);
            return this.aT(new String(bytes));
        }
    }

    private String aT(String source) {
        StringBuilder result = new StringBuilder();

        String line;
        try (BufferedReader reader = new BufferedReader(new StringReader(source))) {
            while ((line = reader.readLine()) != null) {
                result.append(line.startsWith("#include") ? this.aU(line) : line).append("\n");
            }
        } catch (Exception exception) {
            exception.printStackTrace();
        }

        return result.toString();
    }

    private String aU(String line) {
        Matcher matcher = Km.matcher(line);
        if (!matcher.matches()) {
            Kn.error("Invalid import statement: {}", new Object[]{line});
            return line;
        } else {
            String includePath = matcher.group("path");
            return this.aS(includePath);
        }
    }
}
