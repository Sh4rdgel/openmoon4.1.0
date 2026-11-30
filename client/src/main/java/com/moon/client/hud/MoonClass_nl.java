package com.moon.client.hud;
import lombok.Getter;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.GuiIngameRenderGameOverlayEvent4;
import com.moon.client.event.impl.GuiIngameRenderGameOverlayEvent5;
import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.event.impl.niRenderEvent2;
import com.moon.client.event.impl.nlEvent;
import com.moon.client.profiler.MoonClass_pr;
import com.moon.client.target.MoonClass_zf;
import com.moon.client.ui.GuiScreen_aac;
import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;

public class MoonClass_nl {
    private static final Minecraft vM = Minecraft.getMinecraft();
    private static final MoonClass_pm vN = MoonClass_pr.av("Effects");
    private static final MoonClass_pm vO = MoonClass_pr.au("Pre-blur hooks");
    private static final MoonClass_pm vP = MoonClass_pr.av("ESP");
    @Getter
    private final MoonClass_zf vQ;
    @Getter
    private final MoonClass_ni vR;
    @Getter
    private final MoonClass_nj_np vS;
    @Getter
    private final MoonClass_nn vT;
    @Getter
    private Boolean vU = null;

    public MoonClass_nl(MoonClass_zf settings) {
        this.vQ = settings;
        this.vR = new MoonClass_ni(settings.getBlurIterations().value(), settings.getBlurOffset().value());
        this.vS = new MoonClass_nj_np(settings.getShadowRadius().value());
        this.vS.z(settings.getShadowStrength().value());
        this.vT = new MoonClass_nn(settings);
    }

    public boolean pr() {
        return this.vQ.getBlur().value();
    }

    public boolean ps() {
        return this.vQ.getShadow().value();
    }

    public void pt() {
        this.vR.ua(true);
        this.vS.pJ();
        this.vT.pt();
    }

    @Subscribe(priority = Priority.HIGH)
    public void b(MinecraftRunTickEvent4 event) {
        if (event.dn() == MinecraftRunTickEvent4.PreType.PRE) {
            this.vS.pJ();
        }
    }

    @Subscribe
    public void a(GuiIngameRenderGameOverlayEvent5 event) {
        if (this.pr()) {
            this.vR.pl();
        }
    }

    @Subscribe(priority = Priority.HIGH)
    public void b(GuiIngameRenderGameOverlayEvent4 event) {
        if (event.getDH() == GuiIngameRenderGameOverlayEvent4.PreType.PRE) {
            if (this.vU == null) {
                this.vU = System.getProperty("UltraSecretFogging") != null;
            }

            if (!this.vU) {
                this.vQ.getFogBlur().d(false);
            } else {
                this.vQ.getFogBlur().OP(this::pr);
                this.vQ.getFogBlurDistance().OP(() -> this.pr() && this.vQ.getFogBlur().value());
            }

            try (MoonClass_pr.Inner_a effectsScope = vN.sr()) {
                try (MoonClass_pr.Inner_a preBlurScope = vO.sr()) {
                    nlEvent renderEvent = new nlEvent();
                    if (vM.currentScreen instanceof GuiScreen_aac screen) {
                        screen.c(renderEvent);
                    }

                    MoonClass_ah.aJ().aj().publish(renderEvent);
                }

                GlStateManager.disablePolygonOffset();
                GlStateManager.enableBlend();
                GlStateManager.enableRescaleNormal();
                GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                if (this.pr()) {
                    this.vR.pn();
                } else {
                    try (MoonClass_pr.Inner_a espScope = vP.sr()) {
                        MoonClass_ah.aJ().aj().publish(new niRenderEvent2());
                    }
                }

                GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                GlStateManager.enableRescaleNormal();
                if (this.ps()) {
                    this.vS.pn();
                }

                GlStateManager.disableRescaleNormal();
            }
        }
    }

    @Subscribe(priority = Priority.LOWEST)
    public void d(GuiIngameRenderGameOverlayEvent4 event) {
        if (event.getDH() == GuiIngameRenderGameOverlayEvent4.PreType.POST) {
            this.vT.render();
        }
    }
}
