package com.moon.client.render;
import lombok.Getter;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.Module;
import com.moon.client.module.ModuleManager;
import com.moon.client.module.impl.visual.ClickGUIModule;
import com.moon.client.script.MoonClass_vp;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.Minecraft;

public class MoonClass_vq {
    private static final Gson KO = new GsonBuilder().setPrettyPrinting().create();
    @Getter
    private final MoonClass_vp KP = new MoonClass_vp();
    @Getter
    private final Map<String, MoonClass_vo> KQ = new HashMap<>();
    @Getter
    private File directory;
    @Getter
    private File KR;

    public void a(File baseDir, boolean loadPrevious) {
        this.directory = new File(baseDir, "scripts");
        this.KR = new File(baseDir, "loaded.json");
        if (!this.directory.exists()) {
            this.directory.mkdirs();
        }

        for (File file : Objects.requireNonNull(this.directory.listFiles())) {
            String fileName = file.getName();
            if (fileName.endsWith(".lua")) {
                String scriptName = fileName.substring(0, fileName.length() - ".lua".length());

                try {
                    if (!this.KQ.containsKey(scriptName)) {
                        FileInputStream inputStream = new FileInputStream(file);
                        byte[] bytes = inputStream.readAllBytes();
                        MoonClass_vo script = new MoonClass_vo(scriptName);
                        script.KN(new String(bytes));
                        this.KQ.put(scriptName, script);
                    }
                } catch (Exception readException) {
                    MoonClass_ah.aJ().ai().error(readException);
                }
            }
        }

        if (this.KR.exists() && loadPrevious) {
            try {
                MoonClass_vs loadedConfig = KO.fromJson(new FileReader(this.KR), MoonClass_vs.class);

                for (MoonClass_vr entry : loadedConfig.scripts()) {
                    MoonClass_vo loadedScript = this.ba(entry.name());
                    if (loadedScript != null) {
                        MoonClass_ah.aJ().ai().info("Loading script named " + entry.name() + " as it was enabled in the previous instance");
                        this.KP.c(loadedScript);
                        MoonClass_ah.aJ().ai().info("Loaded script named " + entry.name() + " as it was enabled in the previous instance");
                    }
                }
            } catch (Exception loadException) {
                MoonClass_ah.aJ().ai().error(loadException);
            }
        }
    }

    public void yi() {
        MoonClass_vs config = new MoonClass_vs();
        ArrayList enabledScripts = new ArrayList();

        for (MoonClass_vo script : this.KQ.values()) {
            if (script.enabled()) {
                String scriptName = script.KM();
                enabledScripts.add(new MoonClass_vr(scriptName, scriptName + ".lua"));
            }
        }

        config.scripts(enabledScripts);

        try {
            Files.writeString(this.KR.toPath(), KO.toJson(config), StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }

    public List<MoonClass_vo> yj() {
        ArrayList scripts = new ArrayList<>(this.KQ.values());
        scripts.sort(Comparator.comparing(MoonClass_vo::KM, String.CASE_INSENSITIVE_ORDER));
        return scripts;
    }

    public void cz() {
        this.a(MoonClass_ah.aJ().aU(), false);
        this.KQ.values().removeIf(script -> !script.enabled() && !this.d(script).exists());
    }

    public File d(MoonClass_vo script) {
        return new File(this.directory, script.KM() + ".lua");
    }

    public void e(MoonClass_vo script) {
        this.h(script);
        this.KP.c(script);
        this.yk();
    }

    public void f(MoonClass_vo script) {
        ModuleManager moduleManager = MoonClass_ah.aJ().ak();

        for (Module module : script.KL()) {
            if (module.cT()) {
                module.r(false);
            }

            Minecraft.getMinecraft().addScheduledTask(() -> {
                moduleManager.b(module);
                MoonClass_ah.aJ().aN().b(module);
            });
        }

        script.KL().clear();
        script.enabled(false);
        script.error(null);
        this.yk();
    }

    public void g(MoonClass_vo script) {
        this.f(script);
        this.e(script);
    }

    public void yk() {
        Minecraft.getMinecraft().addScheduledTask(() -> {
            ModuleManager moduleManager = MoonClass_ah.aJ().ak();
            ClickGUIModule clickGui = moduleManager.f(ClickGUIModule.class);
            if (clickGui.qn() != null) {
                clickGui.qn().QV_2().CG();
            }
        });
    }

    public void h(MoonClass_vo script) {
        File scriptFile = new File(this.directory, script.KM() + ".lua");
        if (scriptFile.exists()) {
            try {
                FileInputStream inputStream = new FileInputStream(scriptFile);
                byte[] bytes = inputStream.readAllBytes();
                script.KN(new String(bytes));
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void aY(String name) {
        MoonClass_vo script = this.aZ(name);
        if (script != null) {
            this.KQ.remove(name);
        }
    }

    public MoonClass_vo aZ(String name) {
        this.a(MoonClass_ah.aJ().aU(), false);
        return this.KQ.get(name);
    }

    public MoonClass_vo ba(String name) {
        return this.KQ.get(name);
    }
}
