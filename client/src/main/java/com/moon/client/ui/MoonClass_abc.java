package com.moon.client.ui;

public class MoonClass_abc {
    private static final float Ve = 8.0F;
    private static final float Vf = -6.0F;
    private float Vg = 1.0F;
    private float Vh = 1.0F;
    private long start;
    private long Vi;
    private long AE = 1L;
    private float Vj;

    public void a(float target, long delayMs, long durationMs) {
        boolean wasRunning = !this.Bx();
        float currentOffset = this.Bw();
        this.Vg = this.sZ();
        this.Vh = target;
        this.start = System.currentTimeMillis();
        this.Vi = wasRunning ? 0L : delayMs;
        this.AE = Math.max(1L, durationMs);
        this.Vj = wasRunning ? currentOffset : (target >= this.Vg ? 8.0F : 0.0F);
    }

    public void bK(float value) {
        this.Vg = value;
        this.Vh = value;
        this.start = 0L;
        this.Vi = 0L;
        this.AE = 1L;
        this.Vj = 0.0F;
    }

    public float sZ() {
        float eased = this.Bz();
        return this.Vh >= this.Vg ? this.Vg + (this.Vh - this.Vg) * eased : this.Vg - (this.Vg - this.Vh) * eased;
    }

    public float Bw() {
        if (this.Bx()) {
            return 0.0F;
        }

        float eased = this.Bz();
        return this.Vh >= this.Vg ? this.Vj * (1.0F - eased) : this.Vj + (-6.0F - this.Vj) * eased;
    }

    public boolean Bx() {
        return this.pP() >= 1.0F;
    }

    public float By() {
        return this.Vh;
    }

    private float pP() {
        if (this.Vg == this.Vh) {
            return 1.0F;
        }

        float progress = (float)(System.currentTimeMillis() - this.start - this.Vi) / (float)this.AE;
        return Math.max(0.0F, Math.min(1.0F, progress));
    }

    private float Bz() {
        float progress = this.pP();
        return this.Vh >= this.Vg ? 1.0F - (1.0F - progress) * (1.0F - progress) * (1.0F - progress) : progress * progress;
    }
}
