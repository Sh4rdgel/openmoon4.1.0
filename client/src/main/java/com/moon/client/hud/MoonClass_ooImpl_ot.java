package com.moon.client.hud;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.module.impl.visual.HUDModule;
import com.moon.client.render.MoonClass_sjImpl_sw;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.util.MoonClass_acv;
import com.moon.client.via.MoonClass_qd;
import com.moon.client.via.MoonClass_qg;
import com.moon.events.subscription.Subscribe;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;

public class MoonClass_ooImpl_ot implements MoonClass_oo {
    private final ResourceLocation zL = new ResourceLocation("textures/gui/container/inventory.png");
    private static final float zM = 0.00390625F;
    private static final int zN = 9;
    private final Map<Potion, PotionEffect> zO = new HashMap<>();
    private final List<Potion> zP = new ArrayList<>();
    private HUDModule pr;
    private MoonClass_qg tv;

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
        if (this.pr.ti().value() && this.pr.tg().value()) {
            MoonClass_un font = this.pr.sg().value().supplier().get();
            ScaledResolution scaledResolution = MoonClass_acv.getAaf();
            scaledResolution.dd(1.0F / this.pr.sh().value());
            if (this.tv != null) {
                this.tv.Dq().rV();
            }

            this.tv = MoonClass_qg.tf().b(RectangleEnum_sk.TEXTURE_COL).tj().tl().tm();
            float yOffset = yM.currentScreen instanceof GuiChat ? 12.0F / this.pr.sh().value() : 0.0F;
            if (this.pr.ta().value() && !(yM.currentScreen instanceof GuiChat)) {
                yOffset += this.E(9);
            }

            for (Potion potion : this.zP) {
                PotionEffect effect = this.zO.get(potion);
                String label = this.a(potion, effect);
                float textX = scaledResolution.getScaledWidth() - font.a(label, 9.0F) - 2.0F;
                float lineHeight = font.M(9.0F);
                float textY = scaledResolution.getScaledHeight() - lineHeight - 2.0F - yOffset;
                int iconIndex = potion.getStatusIconIndex();
                font.b(this.pr.tt(), label, 9.0F, textX, textY, potion.getLiquidColor() | 0xFF000000);
                float iconU = iconIndex % 8 * 18;
                float iconV = 198 + iconIndex / 8 * 18;
                float iconSize = 11.0F;
                if (this.pr.th().value()) {
                    this.tv
                        .a(
                            MoonClass_sjImpl_sw.a(
                                textX - iconSize - 2.0F,
                                textY,
                                textX - 2.0F,
                                textY + iconSize,
                                iconU * 0.00390625F,
                                iconV * 0.00390625F,
                                (iconU + 18.0F) * 0.00390625F,
                                (iconV + 18.0F) * 0.00390625F,
                                -1
                            )
                        );
                }

                yOffset += lineHeight;
            }

            scaledResolution.si();
        }
    }

    @Override
    public void qJ() {
        this.eo();
        if (!this.pr.ti().value() && this.pr.tg().value()) {
            ScaledResolution scaledResolution = MoonClass_acv.getAaf();
            scaledResolution.dd(1.0F / this.pr.sh().value());
            if (this.tv != null) {
                this.tv.Dq().rV();
            }

            this.tv = MoonClass_qg.tf().b(RectangleEnum_sk.TEXTURE_COL).tj().tl().tm();
            float yOffset = yM.currentScreen instanceof GuiChat ? 13.0F / this.pr.sh().value() : 0.0F;
            if (this.pr.ta().value() && !(yM.currentScreen instanceof GuiChat)) {
                yOffset += this.E(9) + 2.0F;
            }

            for (Potion potion : this.zP) {
                PotionEffect effect = this.zO.get(potion);
                String label = this.a(potion, effect);
                float textX = scaledResolution.getScaledWidth() - this.b(label, 9) - 2.0F;
                float lineHeight = this.E(9);
                float textY = scaledResolution.getScaledHeight() - lineHeight - 2.0F - yOffset;
                int iconIndex = potion.getStatusIconIndex();
                yM.fontRendererObj.drawStringWithShadow(label, textX, textY, potion.getLiquidColor() | 0xFF000000);
                float iconU = iconIndex % 8 * 18;
                float iconV = 198 + iconIndex / 8 * 18;
                float iconSize = 11.0F;
                if (this.pr.th().value()) {
                    this.tv
                        .a(
                            MoonClass_sjImpl_sw.a(
                                textX - iconSize - 2.0F,
                                textY - 1.0F,
                                textX - 2.0F,
                                textY - 1.0F + iconSize,
                                iconU * 0.00390625F,
                                iconV * 0.00390625F,
                                (iconU + 18.0F) * 0.00390625F,
                                (iconV + 18.0F) * 0.00390625F,
                                -1
                            )
                        );
                }

                yOffset += lineHeight + 2.0F;
            }

            scaledResolution.si();
        }

        if (this.pr.tg().value() && this.pr.th().value()) {
            yM.getTextureManager().bindTexture(this.zL);
            MoonClass_qd.e(this.pr.sh().value(), this.pr.sh().value(), 1.0F);
            this.tv.render();
            MoonClass_qd.sI();
            GlStateManager.bindTexture(0);
        }
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        if (yM.thePlayer != null) {
            if (event.dn() == MinecraftRunTickEvent4.PreType.POST && this.pr != null) {
                MoonClass_un font = this.pr.sg().value().supplier().get();
                this.zO.clear();
                this.zP.clear();

                for (Potion potion : Potion.potionTypes) {
                    if (potion != null && yM.thePlayer.isPotionActive(potion)) {
                        this.zO.put(potion, yM.thePlayer.getActivePotionEffect(potion));
                    }
                }

                this.zP.addAll(this.zO.keySet());
                this.zP.sort(Comparator.comparingDouble(sortPotion -> {
                    PotionEffect effect = this.zO.get(sortPotion);
                    String label = this.a(sortPotion, effect);
                    return -font.a(label, 9.0F);
                }));
            }
        }
    }

    private String a(Potion potion, PotionEffect effect) {
        return StatCollector.translateToLocal(potion.getName()) + " §7" + (effect.deincrementDuration() + 1) + " (" + Potion.getDurationString(effect) + ")";
    }

    private float b(String text, int fontSize) {
        if (this.pr.ti().value()) {
            MoonClass_un font = this.pr.sg().value().supplier().get();
            return font.a(text, fontSize);
        } else {
            return yM.fontRendererObj.getStringWidth(text);
        }
    }

    private float E(int fontSize) {
        if (this.pr.ti().value()) {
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
