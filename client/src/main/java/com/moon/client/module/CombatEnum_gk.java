package com.moon.client.module;

import com.moon.client.setting.MoonClass_ym;
import lombok.Generated;

public enum CombatEnum_gk implements MoonClass_ym {
    COMBAT("Combat", "\uea2c"),
    MOVEMENT("Movement", "\ue566"),
    PLAYER("Player", "\ue7fd"),
    EXPLOIT("Exploit", "\ue868"),
    VISUAL("Visual", "\ue8f4"),
    SCRIPTS("Scripts", "\ue86f");

    private final String fancyName;
    private final String iconCode;

    @Override
    public String displayName() {
        return this.fancyName;
    }

    @Generated
    public String fancyName() {
        return this.fancyName;
    }

    @Generated
    public String iconCode() {
        return this.iconCode;
    }

    @Generated
    CombatEnum_gk(String displayName, String icon) {
        this.fancyName = displayName;
        this.iconCode = icon;
    }
}
