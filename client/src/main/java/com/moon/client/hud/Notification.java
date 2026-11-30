package com.moon.client.hud;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;

import com.moon.client.render.MoonClass_sjImpl_so;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.setting.MoonClass_zc;
import com.moon.client.ui.MoonClass_aah;
import com.moon.client.ui.MoonClass_aai;
import com.moon.client.util.Easing;
import com.moon.client.util.MoonClass_acv;
import com.moon.client.util.MoonClass_adc;
import com.moon.client.via.MoonClass_qg;
import lombok.Generated;
import net.minecraft.client.gui.ScaledResolution;

@AllArgsConstructor(access = AccessLevel.PACKAGE)
public class Notification {
    private static final float Aq = 8.5F;
    private static final float Ar = 7.25F;
    private static final float As = 11.0F;
    private static final float At = 7.0F;
    private static final float Au = 22.0F;
    private static final float Av = 7.0F;
    private static final float Aw = 2.0F;
    private static final float Ax = 90.0F;
    private static final float Ay = 8.0F;
    private static final float Az = 6.0F;
    private static final float AA = 6.0F;
    @Accessors(fluent = true)
    @Getter
    private final String AB;
    @Accessors(fluent = true)
    @Getter
    private final String AC;
    @Accessors(fluent = true)
    @Getter
    private final SuccessEnum_pc AD;
    @Accessors(fluent = true)
    @Getter
    private final long AE;
    @Accessors(fluent = true)
    @Getter
    private float x;
    @Accessors(fluent = true)
    @Getter
    private float y;
    @Accessors(fluent = true)
    @Getter
    private float width;
    @Accessors(fluent = true)
    @Getter
    private float height;
    @Accessors(fluent = true)
    @Getter
    private float AF;
    @Accessors(fluent = true)
    @Getter
    private long AG;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean AH;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean finished;
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_adc AI = new MoonClass_adc(300L, Easing.EASE_IN_OUT_CUBIC);
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_ns AJ = new MoonClass_ns();

    public void rF() {
        this.rJ();
        this.rI();
        this.AF = this.width + 6.0F;
        this.AG = System.currentTimeMillis() + this.AE;
    }

    public void a(MoonClass_qg bgBatch, MoonClass_qg outlineBatch, MoonClass_qg iconBatch, MoonClass_qg titleBatch, MoonClass_qg messageBatch, MoonClass_qg maskBatch, float offsetY, boolean blurAnimation) {
        ScaledResolution scaledResolution = MoonClass_acv.getAaf();
        float animProgress = this.AI.EE();
        float alpha = blurAnimation ? 1.0F : animProgress;
        this.y = scaledResolution.getScaledHeight() - this.height - 6.0F + offsetY;
        this.x = scaledResolution.getScaledWidth() - this.AF * alpha;
        int accentColor = this.rG();
        int iconColor = this.AD == SuccessEnum_pc.ERROR ? -27246 : MoonClass_aai.aE(accentColor);
        bgBatch.a(MoonClass_sjImpl_sq.a(this.x, this.y, this.width, this.height, 8.0F, MoonClass_aai.a(-870704614, 0.8F * alpha)));
        outlineBatch.a(MoonClass_sjImpl_so.a(this.x - 0.5F, this.y - 0.5F, this.width + 1.0F, this.height + 1.0F, 8.0F, 0.25F, MoonClass_aai.a(-12763843, alpha)));
        float iconBoxX = this.x + 7.0F;
        float iconBoxY = this.y + this.height / 2.0F - 11.0F;
        bgBatch.a(MoonClass_sjImpl_sq.a(iconBoxX, iconBoxY, 22.0F, 22.0F, 6.0F, MoonClass_aai.a(accentColor, 0.2F * alpha)));
        String icon = this.AD.icon();
        MoonClass_pa.AO
            .c(
                iconBatch,
                icon,
                11.0F,
                iconBoxX + 11.0F - MoonClass_pa.AO.a(icon, 11.0F) / 2.0F,
                MoonClass_aah.a(MoonClass_pa.AO, icon, 11.0F, iconBoxY + 11.0F),
                MoonClass_aai.a(iconColor, alpha)
            );
        float textX = iconBoxX + 22.0F + 7.0F;
        float textY = this.y + this.height / 2.0F - this.rH() / 2.0F;
        MoonClass_pa.AN.c(titleBatch, this.AB, 8.5F, textX, textY, MoonClass_aai.a(-1, alpha));
        textY += MoonClass_pa.AN.M(8.5F) + 2.0F;
        MoonClass_pa.AM.c(messageBatch, this.AC, 7.25F, textX, textY, MoonClass_aai.a(-6052957, alpha));
        maskBatch.a(MoonClass_sjImpl_sq.a(this.x, this.y, this.width, this.height, 8.0F, MoonClass_aai.a(-16777216, alpha)));
        this.AI.a(0.0F, 1.0F, !this.AH);
        if (this.AH && animProgress == 0.0F) {
            this.finished = true;
        }
    }

    private int rG() {
        return this.AD == SuccessEnum_pc.ERROR ? -1750963 : MoonClass_zc.zm().zK();
    }

    private float rH() {
        return MoonClass_pa.AN.M(8.5F) + 2.0F + MoonClass_pa.AM.M(7.25F);
    }

    private void rI() {
        float titleWidth = MoonClass_pa.AN.a(this.AB, 8.5F);
        float messageWidth = MoonClass_pa.AM.a(this.AC, 7.25F);
        float contentWidth = Math.max(90.0F, Math.max(titleWidth, messageWidth));
        this.width = Math.round(36.0F + contentWidth + 7.0F);
    }

    private void rJ() {
        this.height = Math.round(Math.max(22.0F, this.rH()) + 14.0F);
    }

    public float jX() {
        return this.height * this.AI.EE();
    }

    @Generated
    public static Notification.NotificationBuilder builder() {
        return new Notification.NotificationBuilder();
    }

    @NoArgsConstructor(access = AccessLevel.PACKAGE)
    @ToString(doNotUseGetters = true)
    @Generated
    public static class NotificationBuilder {
        @Accessors(fluent = true)
        @Setter
        @Generated
        private String title;
        @Accessors(fluent = true)
        @Setter
        @Generated
        private String message;
        @Accessors(fluent = true)
        @Setter
        @Generated
        private SuccessEnum_pc type;
        @Accessors(fluent = true)
        @Setter
        @Generated
        private long duration;
        @Accessors(fluent = true)
        @Setter
        @Generated
        private float x;
        @Accessors(fluent = true)
        @Setter
        @Generated
        private float y;
        @Accessors(fluent = true)
        @Setter
        @Generated
        private float width;
        @Accessors(fluent = true)
        @Setter
        @Generated
        private float height;
        @Accessors(fluent = true)
        @Setter
        @Generated
        private float screenOffset;
        @Accessors(fluent = true)
        @Setter
        @Generated
        private long expirationTime;
        @Accessors(fluent = true)
        @Setter
        @Generated
        private boolean expired;
        @Accessors(fluent = true)
        @Setter
        @Generated
        private boolean finished;

        @Generated
        public Notification build() {
            return new Notification(
                this.title, this.message, this.type, this.duration, this.x, this.y, this.width, this.height, this.screenOffset, this.expirationTime, this.expired, this.finished
            );
        }

    }
}
