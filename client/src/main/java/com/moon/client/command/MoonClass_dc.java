package com.moon.client.command;
import lombok.Getter;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.setting.MoonClass_zb;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

public class MoonClass_dc {
    private static final Pattern cL = Pattern.compile("[A-Za-z0-9 _\\-]{1,32}");
    @Getter
    private final Map<String, MoonClass_db> configMap = new HashMap<>();
    @Getter
    private File directory;

    public void f(File rootDir) {
        this.directory = new File(rootDir, "configs");
        if (!this.directory.exists()) {
            this.directory.mkdirs();
        }

        HashMap discoveredConfigs = new HashMap();

        for (File file : Objects.requireNonNull(this.directory.listFiles())) {
            String fileName = file.getName();
            if (file.isFile() && fileName.endsWith(".json")) {
                String configName = fileName.substring(0, fileName.length() - ".json".length());
                MoonClass_db config = this.configMap.getOrDefault(configName, new MoonClass_db(configName));
                config.cK(file.lastModified());
                discoveredConfigs.put(configName, config);
            }
        }

        this.configMap.keySet().retainAll(discoveredConfigs.keySet());
        this.configMap.putAll(discoveredConfigs);
    }

    public void cz() {
        this.f(MoonClass_ah.aJ().aU());
    }

    public List<MoonClass_db> cA() {
        ArrayList<MoonClass_db> configs = new ArrayList<>(this.configMap.values());
        configs.sort(Comparator.comparing(MoonClass_db::name, String.CASE_INSENSITIVE_ORDER));
        return configs;
    }

    public boolean X(String configName) {
        MoonClass_db config = this.aa(configName);
        if (config == null) {
            config = new MoonClass_db(configName);
            this.configMap.put(configName, config);
        }

        boolean saved = config.c(this.directory);
        if (saved) {
            aG().activeConfig(config.name());
        }

        return saved;
    }

    public boolean Y(String configName) {
        MoonClass_db config = this.aa(configName);
        if (config != null && config.d(this.directory)) {
            aG().activeConfig(config.name());
            return true;
        } else {
            return false;
        }
    }

    public boolean Z(String configName) {
        MoonClass_db config = this.aa(configName);
        if (config != null && config.e(this.directory)) {
            this.configMap.remove(configName);
            if (configName.equals(aG().activeConfig())) {
                aG().activeConfig(null);
            }

            return true;
        } else {
            return false;
        }
    }

    public MoonClass_db aa(String configName) {
        this.f(MoonClass_ah.aJ().aU());
        return this.configMap.get(configName);
    }

    public String cB() {
        String activeConfig = aG().activeConfig();
        return activeConfig != null && this.configMap.containsKey(activeConfig) ? activeConfig : null;
    }

    public String ab(String configName) {
        for (String key : this.configMap.keySet()) {
            if (key.equalsIgnoreCase(configName)) {
                return key;
            }
        }

        return null;
    }

    public static boolean ac(String name) {
        return name != null && !name.isBlank() && cL.matcher(name).matches();
    }

    private static MoonClass_zb aG() {
        return MoonClass_ah.aJ().bf();
    }
}
