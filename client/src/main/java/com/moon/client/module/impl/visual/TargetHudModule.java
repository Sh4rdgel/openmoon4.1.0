package com.moon.client.module.impl.visual;
import lombok.Getter;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.niRenderEvent;
import com.moon.client.event.impl.nlEvent;
import com.moon.client.event.impl.nnEvent;
import com.moon.client.hud.MoonClass_nl;
import com.moon.client.hud.MoonClass_ow;
import com.moon.client.hud.MoonClass_ow_ox;
import com.moon.client.hud.MoonClass_ow_oy;
import com.moon.client.hud.MoonClass_pm;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.profiler.MoonClass_pr;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yr;
import com.moon.client.setting.MoonClass_yk_ys;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.setting.MoonClass_ym;
import com.moon.client.util.MoonClass_acv;
import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import java.awt.Color;
import lombok.Generated;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.util.Tuple;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;

public class TargetHudModule extends Module {
    private static final MoonClass_pm uZ = MoonClass_pr.av("Target HUD");
    @Getter
    private final MoonClass_yk_ys<TargetHudModule.MoonType> va = MoonClass_yk_ys.b("design", TargetHudModule.MoonType.class)
        .a("Design", TargetHudModule.MoonType.MOON)
        .yO();
    @Getter
    private final MoonClass_yk_yp vb = MoonClass_yk_yp.bj("sync-with-module-list")
        .b("Sync with module-list", true)
        .e(() -> this.va.value() == TargetHudModule.MoonType.MOON)
        .yK();
    @Getter
    private final MoonClass_yk_yr vc = MoonClass_yk_yr.bo("moon-color")
        .c("Color", Color.RED.getRGB())
        .g(() -> this.va.value() == TargetHudModule.MoonType.MOON && !this.vb.value())
        .yM();
    @Getter
    private final MoonClass_yk_yp vd = MoonClass_yk_yp.bj("blur-animation")
        .b("Blur Animation", false)
        .bk("Fades the target-hud in and out with the same blur as the click-gui")
        .yK();
    @Getter
    private final MoonClass_yk_yt ve = MoonClass_yk_yt.br("x").a("X", 0.0F, 0.0F, 100000.0F, 1.0F).i(() -> false).yS();
    @Getter
    private final MoonClass_yk_yt vf = MoonClass_yk_yt.br("y").a("Y", 0.0F, 0.0F, 100000.0F, 1.0F).i(() -> false).yS();
    @Getter
    private MoonClass_nl bg;
    @Getter
    private float nQ;
    @Getter
    private float nR;
    @Getter
    private boolean vg;
    @Getter
    private boolean dragging;

    public TargetHudModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    @Subscribe(priority = Priority.LOWEST)
    public void a(nnEvent event) {
        try (MoonClass_pr.Inner_a hudScope = uZ.sr()) {
            this.eo();
            MoonClass_ow targetHud = this.pa();
            Tuple mousePos = this.iP();
            int mouseX = (Integer)mousePos.getFirst();
            int mouseY = (Integer)mousePos.getSecond();
            this.vg = this.a(mouseX, mouseY, this.ve.value(), this.vf.value(), targetHud.width(), targetHud.height());
            if (!Mouse.isButtonDown(0)) {
                this.dragging = false;
            }

            if ((this.vg || this.dragging) && Mouse.isButtonDown(0) && eb.currentScreen instanceof GuiChat) {
                if (!this.dragging) {
                    this.nQ = this.ve.value() - mouseX;
                    this.nR = this.vf.value() - mouseY;
                    this.dragging = true;
                }

                this.ve.d(mouseX + this.nQ);
                this.vf.d(mouseY + this.nR);
                this.bg.getVS().pJ();
            }

            targetHud.render();
        }
    }

    @Subscribe(priority = Priority.LOWEST)
    public void a(niRenderEvent event) {
        this.pa().E(event.isCQ());
    }

    @Subscribe
    public void a(nlEvent event) {
        this.pa().ry();
    }

    private MoonClass_ow pa() {
        MoonClass_ow targetHud = this.va.value().targetHud();
        targetHud.Af(this);
        return targetHud;
    }

    private boolean a(int mouseX, int mouseY, float x, float y, float width, float height) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }

    private void eo() {
        this.bg = MoonClass_ah.aJ().bg();
    }

    private Tuple<Integer, Integer> iP() {
        int mouseX = Mouse.getY();
        int mouseY = Display.getHeight() - Mouse.getButtonCount();
        float scaleFactor = MoonClass_acv.getAaf().getScaleFactor();
        mouseX = (int)(mouseX / scaleFactor);
        mouseY = (int)(mouseY / scaleFactor);
        return new Tuple<>(mouseX, mouseY);
    }

    public enum MoonType implements MoonClass_ym {
        MOON("Moon", new MoonClass_ow_oy()),
        BASIC("Basic", new MoonClass_ow_ox());

        private final String displayName;
        private final MoonClass_ow targetHud;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        public MoonClass_ow targetHud() {
            return this.targetHud;
        }

        @Generated
        MoonType(String displayName, MoonClass_ow targetHud) {
            this.displayName = displayName;
            this.targetHud = targetHud;
        }
    }
}
