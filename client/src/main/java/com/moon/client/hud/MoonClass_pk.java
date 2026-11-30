package com.moon.client.hud;

import com.moon.client.profiler.MoonClass_pr;
import java.util.ArrayDeque;
import java.util.Arrays;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL33;
import org.lwjgl.opengl.GLCapabilities;

public final class MoonClass_pk {
    private static final int BP = 6;
    private static final int BQ = 1024;
    private final ArrayDeque<MoonClass_pk.Inner_a> BR = new ArrayDeque<>();
    private final ArrayDeque<MoonClass_pk.Inner_a> BS = new ArrayDeque<>();
    private int[] BT = new int[64];
    private int BU;
    private MoonClass_pk.Inner_a BV = new MoonClass_pk.Inner_a();
    private Boolean BW;
    private long BX = -1L;

    public boolean pO() {
        if (this.BW == null) {
            GLCapabilities capabilities = GL.getCapabilities();
            this.BW = capabilities.OpenGL33 || capabilities.GL_ARB_timer_query;
        }

        return this.BW;
    }

    public long se() {
        return this.BX;
    }

    public int sf() {
        if (this.pO() && this.BR.size() < 6 && this.BV.Ca < 1024) {
            int queryId = this.sh();
            GL33.glQueryCounter(queryId, 36392);
            this.BV.G(queryId);
            return queryId;
        } else {
            return -1;
        }
    }

    public void a(MoonClass_pl node, int startQuery, int endQuery) {
        this.BV.b(node, startQuery, endQuery);
    }

    public void l(long frame) {
        this.BV.BY = frame;
        this.BR.addLast(this.BV);
        this.BV = this.BS.isEmpty() ? new MoonClass_pk.Inner_a() : this.BS.pollFirst();
    }

    public void sg() {
        while (!this.BR.isEmpty()) {
            MoonClass_pk.Inner_a batch = this.BR.peekFirst();
            if (batch.Ca > 0) {
                int lastQuery = batch.BZ[batch.Ca - 1];
                if (GL15.glGetQueryObjecti(lastQuery, 34919) == 0) {
                    return;
                }
            }

            int frameIndex = MoonClass_pr.o(batch.BY);

            for (int i = 0; i < batch.Ce; i++) {
                long startTime = GL33.glGetQueryObjecti64(batch.Cb[i], 34918);
                long endTime = GL33.glGetQueryObjecti64(batch.Cc[i], 34918);
                batch.Cd[i].a(frameIndex, Math.max(0L, endTime - startTime));
            }

            this.BX = batch.BY;
            this.a(this.BR.pollFirst());
        }
    }

    public void clear() {
        for (MoonClass_pk.Inner_a batch : this.BR) {
            this.a(batch);
        }

        this.BR.clear();
        this.a(this.BV);
        this.BV = this.BS.isEmpty() ? new MoonClass_pk.Inner_a() : this.BS.pollFirst();
        if (this.BU > 0) {
            GL15.glDeleteQueries(Arrays.copyOf(this.BT, this.BU));
            this.BU = 0;
        }

        this.BX = -1L;
    }

    private int sh() {
        return this.BU > 0 ? this.BT[--this.BU] : GL15.glGenQueries();
    }

    private void a(MoonClass_pk.Inner_a batch) {
        for (int i = 0; i < batch.Ca; i++) {
            if (this.BU == this.BT.length) {
                this.BT = Arrays.copyOf(this.BT, this.BT.length * 2);
            }

            this.BT[this.BU++] = batch.BZ[i];
        }

        batch.si();
        this.BS.addLast(batch);
    }

    private static final class Inner_a {
        private long BY;
        private int[] BZ = new int[64];
        private int Ca;
        private int[] Cb = new int[32];
        private int[] Cc = new int[32];
        private MoonClass_pl[] Cd = new MoonClass_pl[32];
        private int Ce;

        private void G(int queryId) {
            if (this.Ca == this.BZ.length) {
                this.BZ = Arrays.copyOf(this.BZ, this.BZ.length * 2);
            }

            this.BZ[this.Ca++] = queryId;
        }

        private void b(MoonClass_pl node, int startQuery, int endQuery) {
            if (this.Ce == this.Cb.length) {
                this.Cb = Arrays.copyOf(this.Cb, this.Cb.length * 2);
                this.Cc = Arrays.copyOf(this.Cc, this.Cc.length * 2);
                this.Cd = Arrays.copyOf(this.Cd, this.Cd.length * 2);
            }

            this.Cb[this.Ce] = startQuery;
            this.Cc[this.Ce] = endQuery;
            this.Cd[this.Ce] = node;
            this.Ce++;
        }

        private void si() {
            this.Ca = 0;
            Arrays.fill(this.Cd, 0, this.Ce, null);
            this.Ce = 0;
        }
    }
}
