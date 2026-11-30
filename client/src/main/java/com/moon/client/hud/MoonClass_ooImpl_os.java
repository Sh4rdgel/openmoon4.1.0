package com.moon.client.hud;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.impl.visual.HUDModule;
import com.moon.client.render.MoonClass_un;
import com.moon.client.util.MoonClass_acl;
import com.moon.client.util.MoonClass_acv;
import com.moon.client.via.MoonClass_qg;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.ScaledResolution;

public class MoonClass_ooImpl_os implements MoonClass_oo {
    private static final int zK = 9;
    private HUDModule pr;

    @Override
    public void e(MoonClass_qg renderer) {
    }

    @Override
    public void f(MoonClass_qg renderer) {
    }

    @Override
    public void g(MoonClass_qg renderer) {
    }

    @Override
    public void h(MoonClass_qg renderer) {
        this.eo();
        if (this.rq() && this.pr.tb().value()) {
            MoonClass_un font = this.pr.sg().value().supplier().get();
            ScaledResolution scaledResolution = MoonClass_acv.getAaf();
            scaledResolution.dd(1.0F / this.pr.sh().value());
            String[] leftLines = this.ro();
            String[] rightLines = this.rp();
            float yOffset = 0.0F;
            float baseY = scaledResolution.getScaledHeight() - this.E(9);

            for (String leftLine : leftLines) {
                font.b(this.pr.tt(), leftLine, 9.0F, 2.0F, baseY - 1.0F - yOffset, this.a(0.0F, this.pr, this.pr.tc().value(), this.pr.td().value(), this.pr.te().value()));
                yOffset += this.E(9);
            }

            yOffset = 0.0F;

            for (String rightLine : rightLines) {
                font.b(
                    this.pr.tt(),
                    rightLine,
                    9.0F,
                    scaledResolution.getScaledWidth() - this.b(rightLine, 9) - 2.0F,
                    baseY - 1.0F - yOffset,
                    this.a(0.0F, this.pr, this.pr.tc().value(), this.pr.td().value(), this.pr.te().value())
                );
                yOffset += this.E(9);
            }

            scaledResolution.si();
        }
    }

    @Override
    public void qJ() {
        this.eo();
        if (this.rq() && !this.pr.tb().value()) {
            ScaledResolution scaledResolution = MoonClass_acv.getAaf();
            scaledResolution.dd(1.0F / this.pr.sh().value());
            String[] leftLines = this.ro();
            String[] rightLines = this.rp();
            float yOffset = 0.0F;
            float baseY = scaledResolution.getScaledHeight() - this.E(9);

            for (String leftLine : leftLines) {
                yM.fontRendererObj
                    .drawStringWithShadow(leftLine, 2.0F, baseY - 1.0F - yOffset, this.a(0.0F, this.pr, this.pr.tc().value(), this.pr.td().value(), this.pr.te().value()));
                yOffset += this.E(9) + 1.0F;
            }

            yOffset = 0.0F;

            for (String rightLine : rightLines) {
                yM.fontRendererObj
                    .drawStringWithShadow(
                        rightLine,
                        scaledResolution.getScaledWidth() - this.b(rightLine, 9) - 2.0F,
                        baseY - 1.0F - yOffset,
                        this.a(0.0F, this.pr, this.pr.tc().value(), this.pr.td().value(), this.pr.te().value())
                    );
                yOffset += this.E(9);
            }

            scaledResolution.si();
        }
    }

    private String[] ro() {
        String text = "";
        if (this.pr.sY_2().value()) {
            text = text + "FPS§7: §f" + Minecraft.getDebugFPS() + "\n";
        }

        if (this.pr.sZ_2().value()) {
            text = text + "BPS§7: §f" + MoonClass_acl.a(MoonClass_ah.aJ().aW().getAaa(), 2);
        }

        if (this.pr.sZ_2().value()) {
        }

        return text.split("\n");
    }

    private String[] rp() {
        String text = "";
        if (this.pr.ta().value()) {
            text = text + "§74.1.0 - §f" + "9e5f43429c1b7b5f6d732c36ec31bf5c24b940f2".substring(0, 7) + " §7- " + MoonClass_ah.aJ().username();
        }

        return text.split("\n");
    }

    private boolean rq() {
        return (this.pr.sY_2().value() || this.pr.sZ_2().value() || this.pr.ta().value()) && !(yM.currentScreen instanceof GuiChat);
    }

    private float b(String text, int fontSize) {
        if (this.pr.tb().value()) {
            MoonClass_un font = this.pr.sg().value().supplier().get();
            return font.a(text, fontSize);
        } else {
            return yM.fontRendererObj.getStringWidth(text);
        }
    }

    private float E(int fontSize) {
        if (this.pr.tb().value()) {
            MoonClass_un font = this.pr.sg().value().supplier().get();
            return font.M(fontSize);
        } else {
            return yM.fontRendererObj.FONT_HEIGHT;
        }
    }

    private void eo() {
        if (this.pr == null) {
            this.pr = MoonClass_ah.aJ().ak().f(HUDModule.class);
        }
    }
}
