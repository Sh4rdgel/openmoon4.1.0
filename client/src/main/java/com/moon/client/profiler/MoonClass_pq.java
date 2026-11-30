package com.moon.client.profiler;

import java.util.Arrays;

public final class MoonClass_pq {
    private final String CA;
    private final MoonClass_pq.CountType CB;
    private final long[] CC = new long[240];
    private long CD;

    MoonClass_pq(String name, MoonClass_pq.CountType unit) {
        this.CA = name;
        this.CB = unit;
    }

    public void ss() {
        this.h(1L);
    }

    public void h(long delta) {
        if (MoonClass_pr.su()) {
            this.CD += delta;
        }
    }

    String name() {
        return this.CA;
    }

    MoonClass_pq.CountType unit() {
        return this.CB;
    }

    long[] st() {
        return this.CC;
    }

    void F(int slotIndex) {
        this.CC[slotIndex] = this.CD;
        this.CD = 0L;
    }

    void clear() {
        Arrays.fill(this.CC, 0L);
        this.CD = 0L;
    }

    public enum CountType {
        COUNT,
        PIXELS,
        BYTES;
    }
}
