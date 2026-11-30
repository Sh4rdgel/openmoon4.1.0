package com.moon.client.hud;

import java.util.Arrays;

public final class MoonClass_pi {
    private final String BE;
    private final long[] BF = new long[240];
    private final long[] BG = new long[240];
    private final long[] BH = new long[240];
    private long BI;
    private long BJ;
    private long BK;

    public MoonClass_pi(String name) {
        this.BE = name;
    }

    public String name() {
        return this.BE;
    }

    public long[] sb() {
        return this.BF;
    }

    public long[] sc() {
        return this.BG;
    }

    public long[] sd() {
        return this.BH;
    }

    public void a(long value1, long value2) {
        this.BI++;
        this.BJ += value1;
        this.BK += value2;
    }

    public void F(int frameIndex) {
        this.BF[frameIndex] = this.BI;
        this.BG[frameIndex] = this.BJ;
        this.BH[frameIndex] = this.BK;
        this.BI = 0L;
        this.BJ = 0L;
        this.BK = 0L;
    }

    public void clear() {
        Arrays.fill(this.BF, 0L);
        Arrays.fill(this.BG, 0L);
        Arrays.fill(this.BH, 0L);
        this.BI = 0L;
        this.BJ = 0L;
        this.BK = 0L;
    }
}
