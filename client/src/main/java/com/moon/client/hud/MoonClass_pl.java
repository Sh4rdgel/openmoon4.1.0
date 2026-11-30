package com.moon.client.hud;

import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public final class MoonClass_pl {
    private final MoonClass_pm Cf;
    private final MoonClass_pl Cg;
    private final int Ch;
    private final Map<MoonClass_pm, MoonClass_pl> Ci = new LinkedHashMap<>();
    private final long[] Cj = new long[240];
    private final long[] Ck = new long[240];
    private final long[] Cl = new long[240];
    private final long[] Cm = new long[240];
    private final long[] Cn = new long[240];
    private final long[] Co = new long[240];
    private long Cp;
    private int Cq = -1;
    private long BK;
    private long Cr;
    private long Cs;
    private long BI;
    private long BJ;

    public MoonClass_pl(MoonClass_pm section, MoonClass_pl parent) {
        this.Cf = section;
        this.Cg = parent;
        this.Ch = parent == null ? 0 : parent.Ch + 1;
    }

    public MoonClass_pm sj() {
        return this.Cf;
    }

    public MoonClass_pl sk() {
        return this.Cg;
    }

    public int depth() {
        return this.Ch;
    }

    public int sl() {
        return this.Cq;
    }

    public Collection<MoonClass_pl> sm() {
        return this.Ci.values();
    }

    public long[] sd() {
        return this.Cj;
    }

    public long[] sn() {
        return this.Ck;
    }

    public long[] so() {
        return this.Cl;
    }

    public long[] sp() {
        return this.Cm;
    }

    public long[] sb() {
        return this.Cn;
    }

    public long[] sc() {
        return this.Co;
    }

    public MoonClass_pl a(MoonClass_pm section) {
        return this.Ci.computeIfAbsent(section, childSection -> new MoonClass_pl(childSection, this));
    }

    public void a(long startTime, int startQuery) {
        this.Cp = startTime;
        this.Cq = startQuery;
    }

    public void m(long endTime) {
        long elapsed = endTime - this.Cp;
        this.BK += elapsed;
        this.Cr = Math.max(this.Cr, elapsed);
        this.Cs++;
        this.Cq = -1;
    }

    public void n(long value) {
        this.BI++;
        this.BJ += value;
    }

    void a(int frameIndex, long gpuDuration) {
        this.Cl[frameIndex] = this.Cl[frameIndex] + gpuDuration;
    }

    public void F(int frameIndex) {
        this.Cj[frameIndex] = this.BK;
        this.Ck[frameIndex] = this.Cr;
        this.Cl[frameIndex] = 0L;
        this.Cm[frameIndex] = this.Cs;
        this.Cn[frameIndex] = this.BI;
        this.Co[frameIndex] = this.BJ;
        this.BK = 0L;
        this.Cr = 0L;
        this.Cs = 0L;
        this.BI = 0L;
        this.BJ = 0L;

        for (MoonClass_pl child : this.Ci.values()) {
            child.F(frameIndex);
        }
    }

    public void clear() {
        this.Ci.clear();
        Arrays.fill(this.Cj, 0L);
        Arrays.fill(this.Ck, 0L);
        Arrays.fill(this.Cl, 0L);
        Arrays.fill(this.Cm, 0L);
        Arrays.fill(this.Cn, 0L);
        Arrays.fill(this.Co, 0L);
        this.BK = 0L;
        this.Cr = 0L;
        this.Cs = 0L;
        this.BI = 0L;
        this.BJ = 0L;
        this.Cq = -1;
    }
}
