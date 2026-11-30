package com.moon.client.util;
import lombok.Getter;

import com.moon.client.event.impl.GuiVideoSettingsActionPerformedEvent;
import com.moon.client.event.impl.MinecraftToggleFullscreenEvent;
import com.moon.events.subscription.Subscribe;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;

public class MoonClass_acv {
    private static final Minecraft aae = Minecraft.getMinecraft();
    @Getter
    private static ScaledResolution aaf = new ScaledResolution(aae);

    @Subscribe
    public void b(MinecraftToggleFullscreenEvent event) {
        this.Et();
    }

    @Subscribe
    public void b(GuiVideoSettingsActionPerformedEvent event) {
        this.Et();
    }

    private void Et() {
        aaf = new ScaledResolution(aae);
    }
}
