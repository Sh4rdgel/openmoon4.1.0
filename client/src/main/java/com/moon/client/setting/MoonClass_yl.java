package com.moon.client.setting;
import lombok.Getter;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class MoonClass_yl {
    private static final TaggedLogger OU = Logger.tag("settings/container");
    @Getter
    private final List<MoonClass_yk> settings = new ArrayList<>();

    public void yA() {
        for (Field field : this.getClass().getDeclaredFields()) {
            try {
                field.setAccessible(true);
                if (field.get(this) instanceof MoonClass_yk setting) {
                    this.settings.add(setting);
                }
            } catch (IllegalAccessException exception) {
                OU.error("Error while resolving properties in object " + this, new Object[]{exception});
            }
        }
    }

    public MoonClass_yk bg(String name) {
        for (MoonClass_yk setting : this.getSettings()) {
            if (setting.OL().equalsIgnoreCase(name)) {
                return setting;
            }
        }

        return null;
    }
}
