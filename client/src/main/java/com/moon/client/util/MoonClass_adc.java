package com.moon.client.util;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

public class MoonClass_adc {
    private final Easing aak;
    private final long aal;
    private boolean aam = false;
    private float aan;
    private float aao;
    private boolean aap;
    private float aaq;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private long aar;
    private long aas;
    private boolean aat;
    private boolean aau;

    public MoonClass_adc(long duration, Easing easing) {
        this.aal = duration;
        this.aar = System.currentTimeMillis();
        this.aak = easing;
    }

    public void cw(float value) {
        this.aaq = value;
        this.aar = System.currentTimeMillis();
        this.aau = false;
    }

    public void Ez() {
        this.aas = this.EA();
        if (this.aas < this.aal) {
            this.aat = true;
        }

        this.aar = System.currentTimeMillis();
        this.aau = false;
    }

    public long EA() {
        return Math.max(Math.min(this.aal - (this.aar + this.aal - System.currentTimeMillis()), this.aal), 0L);
    }

    public void a(float startValue, float endValue, boolean forward) {
        if (!this.aap) {
            this.aar = System.currentTimeMillis();
            this.aap = true;
        }

        if (!this.EB() && !this.aau) {
            if (forward) {
                this.aaq = startValue + (this.aaq + (endValue - startValue - this.aaq)) * this.EC();
            } else {
                this.aaq = endValue - (this.aaq + (endValue - startValue - this.aaq)) * this.EC();
            }

            this.aam = forward;
            this.aan = endValue;
            this.aao = startValue;
        }
    }

    public boolean EB() {
        long duration = this.aat ? this.aas : this.aal;
        if (System.currentTimeMillis() >= this.aar + duration) {
            this.aat = false;
        }

        return System.currentTimeMillis() >= this.aar + duration;
    }

    private float EC() {
        float progress = this.ED();
        switch (this.aak) {
            case EASE_IN_OUT_CUBIC:
                return progress < 0.5 ? 4.0F * progress * progress * progress : (float)(1.0 - Math.pow(-2.0F * progress + 2.0F, 3.0) / 2.0);
            case EASE_OUT_EXPO:
                return progress == 1.0F ? 1.0F : (float)(1.0 - Math.pow(2.0, -10.0F * progress));
            case EASE_IN_BACK:
                double inBackConstant = 1.70158;
                double inBackScale = inBackConstant + 1.0;
                return (float)(inBackScale * progress * progress * progress - inBackConstant * progress * progress);
            case EASE_OUT_BACK:
                double outBackConstant = 1.70158F;
                double outBackScale = outBackConstant + 1.0;
                return (float)(1.0 + outBackScale * Math.pow(progress - 1.0F, 3.0) + outBackConstant * Math.pow(progress - 1.0F, 2.0));
            case EASE_OUT_ELASTIC:
                float elasticPeriod = (float) (Math.PI * 2.0 / 3.0);
                return progress == 0.0F ? 0.0F : (float)(progress == 1.0F ? 1.0 : Math.pow(2.0, -10.0F * progress) * Math.sin((progress * 10.0F - 0.75) * elasticPeriod) + 1.0);
            case EASE_IN_SINE_OUT:
                return (float)(-(Math.cos(Math.PI * progress) - 1.0) / 2.0);
            case QUINT_SIN:
                return (float)(1.0 - Math.pow(1.0F - progress, 5.0));
            case EASE_OUT_CIRC:
                return 1.0F - (1.0F - progress) * (1.0F - progress);
            case TEST:
                return (float)Math.sqrt(1.0 - Math.pow(progress - 1.0F, 2.0));
            case EASE_IN_OUT_BACK:
                float inOutBackConstant = 1.70158F;
                float inOutBackScale = (float)(inOutBackConstant * 1.525);
                return (float)(
                    progress < 0.5
                        ? Math.pow(2.0F * progress, 2.0) * ((inOutBackScale + 1.0F) * 2.0F * progress - inOutBackScale) / 2.0
                        : (Math.pow(2.0F * progress - 2.0F, 2.0) * ((inOutBackScale + 1.0F) * (progress * 2.0F - 2.0F) + inOutBackScale) + 2.0) / 2.0
                );
            default:
                return this.ED();
        }
    }

    private float ED() {
        long duration = this.aat ? this.aas : this.aal;
        return (float)((double)(duration - (this.aar + duration - System.currentTimeMillis())) / duration);
    }

    public float EE() {
        if (this.EB() && !this.aau) {
            return this.aam ? this.aan : this.aao;
        } else {
            return this.aaq;
        }
    }

    public void cx(float value) {
        this.aaq = value;
    }

    public long EF() {
        return this.aal;
    }

    public Easing EG() {
        return this.aak;
    }

    public void EH() {
        this.aau = true;
    }
}
