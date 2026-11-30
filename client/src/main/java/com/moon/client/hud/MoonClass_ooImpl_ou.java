package com.moon.client.hud;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.impl.visual.HUDModule;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_sjImpl_sw;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.MoonClass_un_ut;
import com.moon.client.render.MoonClass_vf_vg;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.util.Color_acm;
import com.moon.client.util.MoonClass_acf;
import com.moon.client.via.MoonClass_qd;
import com.moon.client.via.MoonClass_qg;
import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class MoonClass_ooImpl_ou implements MoonClass_oo {
    private static final float zQ = 7.25F;
    private static final float zR = 8.25F;
    private static final float zS = 5.5F;
    private static final float zT = 5.85F;
    private final ResourceLocation zU = new ResourceLocation("logo.png");
    private HUDModule pr = null;
    private MoonClass_nl bg;
    private boolean zV = false;

    @Override
    public void e(MoonClass_qg batch) {
    }

    @Override
    public void f(MoonClass_qg batch) {
        if (this.bg == null) {
            this.bg = MoonClass_ah.aJ().bg();
        }

        this.eo();
        MoonClass_un textFont = this.pr.sg().value().supplier().get();
        MoonClass_un iconFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.MATERIAL_ICONS);
        if (this.pr.sQ_2().value() && this.pr.sR_2().value() == HUDModule.TextType.INFORMATIVE) {
            String[] infoParts = this.rr();
            String[] icons = this.rs();
            String joinedText = String.join("    §7·  §r", infoParts);
            String joinedIcons = String.join("", icons);
            float width = textFont.a(joinedText, 5.85F) + iconFont.a(joinedIcons, 5.85F) + 11.0F;
            float height = textFont.M(5.85F) + 11.0F;
            int color = this.a(0.0F, this.pr, this.pr.sU_2().value(), this.pr.sV_2().value(), this.pr.sW_2().value());
            batch.a(MoonClass_sjImpl_sq.a(7.25F, 8.25F, width, height, 6.5F, new Color_acm(Color.BLACK.getRGB()).cs(this.bg.pr() ? 0.275F : 0.4F).getRGB()));
        }
    }

    @Override
    public void g(MoonClass_qg batch) {
        this.eo();
        MoonClass_un textFont = this.pr.sg().value().supplier().get();
        MoonClass_un iconFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.MATERIAL_ICONS);
        if (this.pr.sQ_2().value() && this.pr.sR_2().value() == HUDModule.TextType.INFORMATIVE) {
            String[] infoParts = this.rr();
            String[] icons = this.rs();
            String joinedText = String.join("    §7·  §r", infoParts);
            String joinedIcons = String.join("", icons);
            float width = textFont.a(joinedText, 5.85F) + iconFont.a(joinedIcons, 5.85F) + 11.0F;
            float height = textFont.M(5.85F) + 11.0F;
            int color = this.a(0.0F, this.pr, this.pr.sU_2().value(), this.pr.sV_2().value(), this.pr.sW_2().value());
            batch.a(MoonClass_sjImpl_sq.a(7.0F, 8.0F, width + 0.5F, height + 0.5F, 6.5F, Color.BLACK.getRGB()));
        }
    }

    @Override
    public void h(MoonClass_qg batch) {
        this.eo();
        MoonClass_un_ut textFont = (MoonClass_un_ut)this.pr.sg().value().supplier().get();
        MoonClass_un_ut iconFont = (MoonClass_un_ut)MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.MATERIAL_ICONS);
        if (this.pr.tt() != null && this.pr.sQ_2().value()) {
            switch ((HUDModule.TextType)this.pr.sR_2().value()) {
                case TEXT:
                    if (this.pr.sT_2().value()) {
                        textFont.b(
                            this.pr.tt(),
                            this.pr.sS_2().value().replace("&", "§"),
                            9.0F,
                            2.0F,
                            2.0F,
                            this.a(0.0F, this.pr, this.pr.sU_2().value(), this.pr.sV_2().value(), this.pr.sW_2().value())
                        );
                    }
                    break;
                case INFORMATIVE:
                    String[] infoParts = this.rr();
                    String[] icons = this.rs();
                    float offsetX = 0.0F;
                    float height = textFont.M(5.85F) + 11.0F;

                    for (int i = 0; i < infoParts.length; i++) {
                        String part = infoParts[i];
                        boolean hasIcon = i > 0;
                        boolean hasSeparator = i < infoParts.length - 1;
                        int iconIndex = i - 1;
                        float iconWidth = hasIcon ? iconFont.a(icons[iconIndex], 5.85F) : 0.0F;
                        float separatorWidth = hasSeparator ? textFont.a("  §7§l·§r  ", 5.85F) : 0.0F;
                        String separator = hasSeparator ? "  §7§l·§r  " : "";
                        String partText = hasIcon ? "  " + part : part;
                        textFont.a(
                            this.pr.tt(),
                            partText + separator,
                            5.85F,
                            12.75F + offsetX + iconWidth,
                            8.25F + height / 2.0F - textFont.M(5.85F) / 2.0F + 0.5F,
                            hasIcon ? -1 : this.a(0.0F, this.pr, this.pr.sU_2().value(), this.pr.sV_2().value(), this.pr.sW_2().value()),
                            true,
                            false,
                            0.0F,
                            -0.02F
                        );
                        if (hasIcon) {
                            iconFont.a(
                                this.pr.tv(),
                                icons[iconIndex],
                                5.85F,
                                12.75F + offsetX,
                                8.25F + height / 2.0F - iconFont.b(icons[iconIndex], 5.85F) / 4.0F,
                                -3355444,
                                true,
                                false,
                                0.0F
                            );
                        }

                        offsetX += textFont.a(partText, 5.85F) + separatorWidth + iconWidth;
                    }
            }
        }
    }

    @Override
    public void qJ() {
        this.eo();
        if (this.pr.sQ_2().value()) {
            switch ((HUDModule.TextType)this.pr.sR_2().value()) {
                case TEXT:
                    if (!this.pr.sT_2().value()) {
                        yM.fontRendererObj
                            .drawStringWithShadow(
                                this.pr.sS_2().value().replace("&", "§"), 2.0F, 2.0F, this.a(0.0F, this.pr, this.pr.sU_2().value(), this.pr.sV_2().value(), this.pr.sW_2().value())
                            );
                    }
                    break;
                case LOGO:
                    GlStateManager.enableLighting();
                    Minecraft.getMinecraft().getTextureManager().bindTexture(this.zU);
                    if (!this.zV) {
                        GL11.glTexParameteri(3553, 10241, 9729);
                        GL11.glTexParameteri(3553, 10240, 9729);
                        this.zV = true;
                    }

                    MoonClass_qg batch = MoonClass_qg.tf().b(RectangleEnum_sk.TEXTURE).tm();
                    batch.a(MoonClass_sjImpl_sw.a(4.0F, 4.0F, 68.0F, 68.0F, 0.0F, 0.0F, 1.0F, 1.0F, this.pr.sV_2().value()));
                    int startColor = -1;
                    int endColor = -1;
                    if (this.pr.sU_2().value() != HUDModule.SyncType.STATIC) {
                        switch ((HUDModule.SyncType)this.pr.sU_2().value()) {
                            case GRADIENT:
                                startColor = this.pr.sV_2().value();
                                endColor = this.pr.sW_2().value();
                                break;
                            case PULSING:
                                startColor = this.pr.sV_2().value();
                                endColor = new Color(this.pr.sV_2().value()).darker().darker().getRGB();
                        }

                        batch.a(MoonClass_vf_vg.a(startColor, endColor, 1.0F, 0.0F, false));
                    }

                    if (this.pr.sU_2().value() == HUDModule.SyncType.SYNC) {
                        switch (MoonClass_op.qX()) {
                            case GRADIENT:
                                startColor = MoonClass_op.qV();
                                endColor = MoonClass_op.qW();
                                break;
                            case PULSING:
                                startColor = MoonClass_op.qV();
                                endColor = new Color(MoonClass_op.qV()).darker().darker().getRGB();
                                break;
                            case MOON:
                            case ASTOLFO:
                                startColor = this.P(0.0F);
                                endColor = this.P(10.0F);
                        }

                        batch.a(MoonClass_vf_vg.a(startColor, endColor, 1.0F, 0.0F, false));
                    }

                    MoonClass_qd.e(this.pr.sh().value(), this.pr.sh().value(), 1.0F);
                    batch.render();
                    MoonClass_qd.sI();
                    GlStateManager.bindTexture(0);
            }
        }
    }

    public int P(float offset) {
        return this.c(offset, 4500.0);
    }

    public int c(float offset, double duration) {
        int color = -1;
        long currentTime = System.currentTimeMillis();
        switch (MoonClass_op.qX()) {
            case MOON:
                long moonCycle = (long)(1.5 * duration);
                int[] moonColors = new int[]{-7196417, -50248, -14423809, -7196417, -50248, -14423809};
                color = MoonClass_acf.a(moonColors, (float)((currentTime + (int)offset * -100L) % moonCycle) / ((float)moonCycle / 2.0F));
                break;
            case ASTOLFO:
                long astolfoCycle = (long)(1.5 * duration);
                int[] astolfoColors = new int[]{-295297, -8093701, -8523526, -8523526, -8093701, -295297};
                color = MoonClass_acf.a(astolfoColors, (float)((currentTime + (int)offset * -100L) % astolfoCycle) / ((float)astolfoCycle / 2.0F));
                break;
            default:
                return MoonClass_op.qV();
        }

        return color;
    }

    private String[] rr() {
        String serverIp = "Singleplayer";
        if (yM.getCurrentServerData() != null) {
            serverIp = yM.getCurrentServerData().serverIP;
        }

        return new String[]{"moon", "9e5f43429c1b7b5f6d732c36ec31bf5c24b940f2".substring(0, 7), MoonClass_ah.aJ().username(), serverIp, Minecraft.getDebugFPS() + " fps"};
    }

    private String[] rs() {
        return new String[]{"\ue86f", "\ue7fd", "\ue157", "\ue8e5"};
    }

    private void eo() {
        if (this.pr == null) {
            this.pr = MoonClass_ah.aJ().ak().f(HUDModule.class);
        }
    }
}
