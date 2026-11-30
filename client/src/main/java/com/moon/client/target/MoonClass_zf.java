package com.moon.client.target;
import lombok.Getter;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.hud.MoonClass_nl;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.setting.MoonClass_yk_yv;
import java.util.function.Consumer;

public class MoonClass_zf extends MoonClass_yl_zi {
    public static final int PB = 3;
    public static final int PC = 3;
    public static final float PD = 12.0F;
    @Getter
    private final MoonClass_yk_yp blur = MoonClass_yk_yp.bj("blur")
        .b("Blur", true)
        .bk("Blurs the background behind HUD elements and menus")
        .c((oldValue, newValue) -> f(MoonClass_nl::pt))
        .yK();
    @Getter
    private final MoonClass_yk_yv blurIterations = MoonClass_yk_yv.bu("blur-iterations")
        .a("Blur Iterations", 3, 1, 5, 1)
        .k(this.blur::value)
        .h((oldValue, newValue) -> f(hudRenderer -> hudRenderer.getVR().vt(newValue)))
        .yY();
    @Getter
    private final MoonClass_yk_yv blurOffset = MoonClass_yk_yv.bu("blur-offset")
        .a("Blur Offset", 3, 0, 10, 1)
        .k(this.blur::value)
        .h((oldValue, newValue) -> f(hudRenderer -> hudRenderer.getVR().vu(newValue)))
        .yY();
    @Getter
    private final MoonClass_yk_yp fogBlur = MoonClass_yk_yp.bj("fog-blur").b("Blur fog", false).e(() -> false).yK();
    @Getter
    private final MoonClass_yk_yt fogBlurDistance = MoonClass_yk_yt.br("fog-blur-distance").a("Fog distance", 0.75F, 0.0F, 1.0F, 0.01F).i(() -> false).yS();
    @Getter
    private final MoonClass_yk_yp shadow = MoonClass_yk_yp.bj("shadow")
        .b("Shadow", true)
        .bk("Draws a soft drop shadow below HUD elements and menus")
        .c((oldValue, newValue) -> f(MoonClass_nl::pt))
        .yK();
    @Getter
    private final MoonClass_yk_yt shadowRadius = MoonClass_yk_yt.br("shadow-radius")
        .a("Shadow Radius", 12.0F, 2.0F, 64.0F, 1.0F)
        .i(this.shadow::value)
        .g((oldValue, newValue) -> f(hudRenderer -> hudRenderer.getVS().y(newValue)))
        .yS();
    @Getter
    private final MoonClass_yk_yt shadowStrength = MoonClass_yk_yt.br("shadow-alpha")
        .a("Shadow Strength", 1.0F, 0.1F, 4.0F, 0.05F)
        .bs("Values above 1 make the shadow denser and spread it further")
        .i(this.shadow::value)
        .g((oldValue, newValue) -> f(hudRenderer -> hudRenderer.getVS().z(newValue)))
        .yS();
    @Getter
    private final MoonClass_yk_yp hudLayer = MoonClass_yk_yp.bj("hud-layer")
        .b("Refresh Rate HUD", true)
        .bk("Redraws HUD elements at your monitor's refresh rate and reuses them between frames")
        .c((oldValue, newValue) -> f(MoonClass_nl::pt))
        .yK();
    @Getter
    private final MoonClass_yk_yp notificationBlurAnimation = MoonClass_yk_yp.bj("notification-blur-animation")
        .b("Blur Animation", false)
        .bk("Fades notifications in and out with the same blur as the click-gui")
        .yK();

    public MoonClass_zf() {
        super("effects", "Effects", "Post processing used by the HUD and menus", "\ue3a5");
    }

    @Override
    public void init() {
        super.init();
        this.a(this.blur, "Blur");
        this.a(this.shadow, "Shadow");
        this.a(this.hudLayer, "HUD");
        this.a(this.notificationBlurAnimation, "Notifications");
    }

    private static void f(Consumer<MoonClass_nl> action) {
        MoonClass_nl hudRenderer = MoonClass_ah.aJ().bg();
        if (hudRenderer != null) {
            action.accept(hudRenderer);
        }
    }
}
