package com.moon.client.module;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.GuiIngameRenderGameOverlayEvent4;
import com.moon.client.event.impl.MinecraftRunTickEvent6;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.event.impl.niRenderEvent;
import com.moon.client.event.impl.nlEvent;
import com.moon.client.hud.MoonClass_nl;
import com.moon.client.hud.MoonClass_op;
import com.moon.client.module.impl.player.TimerModule;
import com.moon.client.module.impl.visual.HUDModule;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.util.Color_acm;
import com.moon.client.util.MoonClass_acv;
import com.moon.client.via.MoonClass_qg;
import com.moon.events.subscription.Subscribe;
import java.awt.Color;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;

public class MoonClass_gl_ml extends MoonClass_gl<TimerModule> {
    private HUDModule pr;
    private MoonClass_nl bg;
    private boolean ps;
    private boolean pt;
    private long iD;
    private long iE;
    private float pu;
    private float pv;
    private float pw;
    private float px;
    private String py = "";

    public MoonClass_gl_ml() {
        super(TimerModule.class);
    }

    @Override
    public void ed() {
        ek.timer.timerSpeed = 1.0F;
    }

    @Subscribe
    public void a(MinecraftRunTickEvent6 event) {
        if (event.getDA() == 2 && event.isDB()) {
            if (ek.gameSettings.keyBindSneak.isKeyDown()) {
                this.ps = !this.ps;
            } else {
                this.pt = !this.pt;
                this.ps = false;
            }
        }
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            if (ek.thePlayer.ticksExisted <= 1) {
                this.iD = 0L;
            }

            if (this.ps) {
                ek.timer.timerSpeed = this.module().getOu().value();
            } else if (this.pt && this.iD <= -50L) {
                ek.timer.timerSpeed = ek.thePlayer.ticksExisted % this.module().getOw().value() != 0.0F && this.module().getOv().value()
                    ? 1.0F
                    : Math.max(Math.min(this.module().getOt().value(), (float)(-this.iD) / 50.0F), 1.0F);
            } else {
                ek.timer.timerSpeed = 1.0F;
            }
        }
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        Packet packet = event.dD();
        if (packet instanceof S08PacketPlayerPosLook) {
            this.iD -= 49L;
        } else if (packet instanceof C03PacketPlayer) {
            long now = System.currentTimeMillis();
            if (this.iE != 0L) {
                long elapsed = now - this.iE;
                if (Math.abs(elapsed - 50L) <= 2L) {
                    elapsed = 50L;
                }

                this.iD += 50L - elapsed;
                this.iD = Math.min(this.iD, 0L);
            }

            this.iE = now;
        }
    }

    @Subscribe
    public void a(nlEvent event) {
        this.eo();
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.ROBOTO_MEDIUM);
        String balanceText = "Balance " + this.iD + "ms";
        float newWidth = font.a(balanceText, 10.0F);
        float prevWidth = font.a(this.py, 10.0F);
        if (newWidth != prevWidth) {
            this.bg.getVS().pJ();
            this.bg.getVR().ua(true);
        }
    }

    @Subscribe
    public void a(niRenderEvent event) {
        this.eo();
        if (this.module().getOx().value()) {
            int hudColor = MoonClass_op.qV();
            MoonClass_qg renderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
            renderer.a(MoonClass_sjImpl_sq.a(this.pu, this.pv, this.pw, this.px, 4.0F, event.isCQ() ? (this.module().getOy().value() ? hudColor : Color.BLACK.getRGB()) : -1));
            renderer.render();
        }
    }

    @Subscribe
    public void b(GuiIngameRenderGameOverlayEvent4 event) {
        this.eo();
        if (event.getDH() == GuiIngameRenderGameOverlayEvent4.PreType.POST && this.module().getOx().value()) {
            MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.ROBOTO_MEDIUM);
            ScaledResolution scaledResolution = MoonClass_acv.getAaf();
            String balanceText = "Balance " + this.iD + "ms";
            int hudColor = MoonClass_op.qV();
            float textWidth = font.a(balanceText, 10.0F);
            this.pu = scaledResolution.getScaledWidth() / 2.0F - textWidth / 2.0F - 4.0F;
            this.pv = scaledResolution.getScaledHeight() / 2.0F + 10.0F;
            this.pw = textWidth + 8.0F;
            this.px = font.M(8.0F) + 8.0F;
            MoonClass_qg bgRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
            bgRenderer.a(MoonClass_sjImpl_sq.a(this.pu, this.pv, this.pw, this.px, 4.0F, new Color_acm(-16777216).cs(0.4F).getRGB()));
            bgRenderer.a(
                MoonClass_sjImpl_sq.a(
                    this.pu, this.pv, this.pw, this.px, 4.0F, new Color_acm(this.module().getOy().value() ? hudColor : Color.BLACK.getRGB()).cs(0.2F).getRGB()
                )
            );
            bgRenderer.render();
            MoonClass_qg textRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
            font.b(textRenderer, balanceText, 10.0F, this.pu + 4.0F, this.pv + 3.5F, -1);
            textRenderer.render();
            this.py = balanceText;
        }
    }

    private void eo() {
        if (this.pr == null || this.bg == null) {
            this.pr = MoonClass_ah.aJ().ak().f(HUDModule.class);
            this.bg = MoonClass_ah.aJ().bg();
        }
    }
}
