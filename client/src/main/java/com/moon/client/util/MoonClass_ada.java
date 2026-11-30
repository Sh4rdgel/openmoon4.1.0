package com.moon.client.util;
import lombok.Getter;

import com.moon.client.hud.MoonClass_nn;
import net.minecraft.util.MathHelper;

public class MoonClass_ada {
    @Getter
    private float aaj = 0.0F;

    private double a(float target, float current, double factor) {
        factor = MathHelper.func_181160_c(factor, 0.0, 1.0);
        return current + (target - current) * factor;
    }

    public void d(float target, double speed) {
        this.aaj = (float)this.a(target, this.aaj, speed * Ex());
    }

    public void bK(float value) {
        this.aaj = value;
    }

    public static float Ex() {
        int fps = Math.max(MoonClass_nn.pF(), 60);
        return 60.0F / fps;
    }
}
