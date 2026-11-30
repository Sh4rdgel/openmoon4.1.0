package com.moon.client.module;
import lombok.Getter;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.Keyboard;

public class MoonClass_lx {
    static final Minecraft oS = Minecraft.getMinecraft();
    private int duration;
    @Getter
    private double oT;

    public void jy() {
        int sneakKeyCode = oS.gameSettings.keyBindSneak.getKeyCode();
        boolean sneaking = Keyboard.isKeyDown(oS.gameSettings.keyBindSneak.getKeyCode()) && oS.currentScreen == null || this.duration-- > 0;
        if (sneaking) {
            this.oT = 0.0;
        } else {
            this.oT = this.oT + oS.thePlayer.previousHorizontalSpeed;
        }

        KeyBinding.setKeyBindState(sneakKeyCode, sneaking);
    }

    public void v(int ticks) {
        this.duration = Math.max(this.duration, ticks);
    }

    public void clear() {
        this.duration = 0;
        this.oT = 0.0;
        this.jy();
    }
}
