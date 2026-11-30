package com.moon.client.module;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moon.client.account.MoonClass_ah;
import com.moon.client.command.KeyboardEnum_br;
import com.moon.client.command.MoonClass_bq;
import com.moon.client.command.PressEnum_bs;
import com.moon.client.event.impl.ModuleEvent;
import com.moon.client.event.impl.ModuleEvent2;
import com.moon.client.event.impl.ModuleEvent3;
import com.moon.client.setting.MoonClass_yj;
import com.moon.client.setting.MoonClass_yk;
import com.moon.client.setting.MoonClass_yk_yx;
import com.moon.client.setting.MoonClass_yl;
import com.moon.client.util.Easing;
import com.moon.client.util.MoonClass_adc;
import com.moon.events.EventBus;
import java.util.Objects;
import lombok.Generated;
import net.minecraft.client.Minecraft;

public class Module extends MoonClass_yl implements MoonClass_bq {
    protected static final Minecraft eb = Minecraft.getMinecraft();
    @Accessors(fluent = true)
    @Getter
    private final String ec;
    @Accessors(fluent = true)
    @Getter
    private final String ed;
    @Accessors(fluent = true)
    @Getter
    private final String ee;
    @Accessors(fluent = true)
    @Getter
    private String suffix = "";
    @Accessors(fluent = true)
    @Getter
    private final CombatEnum_gk ef;
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_adc eg = new MoonClass_adc(300L, Easing.LINEAR);
    @Accessors(fluent = true)
    @Getter
    private boolean cT;
    @Accessors(fluent = true)
    @Getter
    private boolean eh;
    @Accessors(fluent = true)
    @Setter
    private int key = Integer.MIN_VALUE;
    @Accessors(fluent = true)
    @Setter
    private KeyboardEnum_br ei = KeyboardEnum_br.KEYBOARD;
    @Accessors(fluent = true)
    @Setter
    private PressEnum_bs ej = PressEnum_bs.PRESS;
    @Accessors(fluent = true)
    @Getter
    private float x;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float y;

    public Module(String name, String displayName, String text, CombatEnum_gk category) {
        this.ec = name;
        this.ed = displayName;
        this.ee = text;
        this.ef = category;
    }

    public void dW() {
    }

    public void disable() {
    }

    public void r(boolean enabled) {
        if (this.cT != enabled) {
            EventBus eventBus = MoonClass_ah.aJ().aj();
            if (eventBus != null) {
                eventBus.publish(new ModuleEvent2(enabled, this));
                this.cT = enabled;
                if (enabled) {
                    this.dW();
                    eventBus.subscribe(this);
                } else {
                    this.disable();
                    eventBus.unsubscribe(this);
                }
            }

            for (MoonClass_yk setting : this.getSettings()) {
                if (setting instanceof MoonClass_yk_yx) {
                    MoonClass_yj modeSetting = (MoonClass_yj)setting.value();
                    if (modeSetting.mode() != null) {
                        if (enabled) {
                            modeSetting.mode().ec();
                            eventBus.subscribe(modeSetting.mode());
                        } else {
                            modeSetting.mode().ed();
                            eventBus.unsubscribe(modeSetting.mode());
                        }
                    }
                }
            }
        }
    }

    public void s(boolean hidden) {
        EventBus eventBus = MoonClass_ah.aJ().aj();
        eventBus.publish(new ModuleEvent(hidden, this.cT, this));
        this.eh = hidden;
    }

    public void ag(String newSuffix) {
        if (!Objects.equals(this.suffix, newSuffix)) {
            this.suffix = newSuffix;
            MoonClass_ah.aJ().aj().publish(new ModuleEvent3(newSuffix, this));
        }
    }

    public void dX() {
        this.r(!this.cT);
    }

    @Override
    public int bO() {
        return this.key;
    }

    @Override
    public KeyboardEnum_br bP() {
        return this.ei;
    }

    @Override
    public PressEnum_bs bQ() {
        return this.ej;
    }

    @Override
    public void bR() {
        this.dX();
    }

    public JsonObject aO() {
        JsonObject moduleJson = new JsonObject();
        moduleJson.addProperty("name", this.ec);
        moduleJson.addProperty("state", this.cT);
        moduleJson.addProperty("hidden", this.eh);
        moduleJson.addProperty("key", this.key);
        moduleJson.addProperty("inputSource", this.ei.ordinal());
        moduleJson.addProperty("pressType", this.ej.ordinal());
        JsonArray settingsArray = new JsonArray();

        for (MoonClass_yk setting : this.getSettings()) {
            settingsArray.add(setting.yt());
        }

        moduleJson.add("settings", settingsArray);
        return moduleJson;
    }

    public void a(JsonObject json, boolean loadKeybind) {
        this.r(json.get("state").getAsBoolean());
        int keyCode = json.get("key").getAsInt();
        KeyboardEnum_br inputSource = KeyboardEnum_br.values()[json.get("inputSource").getAsInt()];
        PressEnum_bs pressType = PressEnum_bs.values()[json.get("pressType").getAsInt()];
        if (loadKeybind && json.has("inputSource") && json.has("pressType") && json.has("key")) {
            this.key = keyCode;
            this.ei = inputSource;
            this.ej = pressType;
        }

        if (json.has("hidden")) {
            this.s(json.get("hidden").getAsBoolean());
        }

        JsonElement settingsElement = json.get("settings");
        if (settingsElement.isJsonArray()) {
            for (JsonElement element : settingsElement.getAsJsonArray()) {
                if (element.isJsonObject()) {
                    JsonObject settingObject = element.getAsJsonObject();
                    if (settingObject.has("name")) {
                        MoonClass_yk setting = this.bg(settingObject.get("name").getAsString());
                        if (setting != null) {
                            try {
                                setting.b(settingObject);
                            } catch (Exception exception) {
                                MoonClass_ah.aJ().ai().error("Unable to load " + setting.displayName() + " setting of module " + this.ed);
                            }
                        }
                    }
                }
            }
        }
    }

    @Generated
    public Module t(float posX) {
        this.x = posX;
        return this;
    }
}
