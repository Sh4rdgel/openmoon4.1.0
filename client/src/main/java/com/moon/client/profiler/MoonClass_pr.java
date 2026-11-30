package com.moon.client.profiler;

import com.moon.client.hud.MoonClass_pi;
import com.moon.client.hud.MoonClass_pk;
import com.moon.client.hud.MoonClass_pl;
import com.moon.client.hud.MoonClass_pm;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class MoonClass_pr {
    public static final int CE = 240;
    private static final double CF = 1000000.0;
    private static final MoonClass_pl CG = new MoonClass_pl(new MoonClass_pm("Frame", true), null);
    private static final Map<String, MoonClass_pq> CH = new LinkedHashMap<>();
    private static final Map<String, MoonClass_pi> CI = new LinkedHashMap<>();
    private static final MoonClass_pk CJ = new MoonClass_pk();
    private static final long[] CK = new long[240];
    private static final MoonClass_pr.Inner_a CL = MoonClass_pr::sx;
    private static final MoonClass_pr.Inner_a CM = () -> {};
    private static boolean enabled;
    private static boolean gpuTiming = true;
    private static boolean CN;
    private static boolean CO;
    private static MoonClass_pl CP = CG;
    private static long BY;
    private static long CQ;

    public static MoonClass_pm au(String name) {
        return new MoonClass_pm(name, false);
    }

    public static MoonClass_pm av(String name) {
        return new MoonClass_pm(name, true);
    }

    public static MoonClass_pq aw(String name) {
        return a(name, MoonClass_pq.CountType.COUNT);
    }

    public static MoonClass_pq a(String name, MoonClass_pq.CountType unit) {
        return CH.computeIfAbsent(name, counterName -> new MoonClass_pq(counterName, unit));
    }

    public static MoonClass_pi ax(String name) {
        return CI.computeIfAbsent(name, MoonClass_pi::new);
    }

    public static boolean pG() {
        return enabled;
    }

    public static void K(boolean enableGpuTiming) {
        gpuTiming = enableGpuTiming;
        if (!enabled) {
            enabled = true;
            CN = true;
        }
    }

    public static void disable() {
        enabled = false;
        CN = true;
    }

    public static void L(boolean enableGpuTiming) {
        gpuTiming = enableGpuTiming;
    }

    public static void si() {
        CN = true;
    }

    public static boolean su() {
        return CO;
    }

    public static long aK() {
        return CO ? System.nanoTime() : 0L;
    }

    public static void a(MoonClass_pi dispatcher, long vertices, long startNanos) {
        if (CO) {
            dispatcher.a(vertices, System.nanoTime() - startNanos);
            CP.n(vertices);
        }
    }

    public static void sv() {
        if (CN) {
            sy();
        }

        if (enabled) {
            long nowNanos = System.nanoTime();
            if (CQ != 0L) {
                CK[o(BY)] = nowNanos - CQ;
            }

            CQ = nowNanos;
            CJ.sg();
            CO = true;
            CP = CG;
            CG.a(nowNanos, gpuTiming ? CJ.sf() : -1);
        }
    }

    public static void sw() {
        if (CO) {
            while (CP != CG) {
                sx();
            }

            int endQuery = CG.sl() >= 0 ? CJ.sf() : -1;
            if (endQuery >= 0) {
                CJ.a(CG, CG.sl(), endQuery);
            }

            CG.m(System.nanoTime());
            int slotIndex = o(BY);
            CG.F(slotIndex);

            for (MoonClass_pq counter : CH.values()) {
                counter.F(slotIndex);
            }

            for (MoonClass_pi dispatcher : CI.values()) {
                dispatcher.F(slotIndex);
            }

            CJ.l(BY);
            BY++;
            CO = false;
        }
    }

    public static WindowFramesRecord_pn H(int requestedFrames) {
        int windowFrames = (int)Math.max(1L, Math.min(Math.min(requestedFrames, 240), BY));
        long latestFrame = BY - 1L;
        long latestGpuFrame = Math.min(CJ.se(), latestFrame);
        long resolvedGpuCount = Math.min(latestGpuFrame + 1L, latestGpuFrame - (latestFrame - 240L));
        boolean hasGpuTiming = gpuTiming && CJ.pO();
        int gpuWindowFrames = hasGpuTiming ? (int)Math.max(0L, Math.min(windowFrames, resolvedGpuCount)) : 0;
        ArrayList sections = new ArrayList();
        a(CG, latestFrame, windowFrames, latestGpuFrame, gpuWindowFrames, sections);
        ArrayList counters = new ArrayList();

        for (MoonClass_pq counter : CH.values()) {
            counters.add(new WindowFramesRecord_pn.NameData_a(counter.name(), counter.unit(), a(counter.st(), latestFrame, windowFrames), b(counter.st(), latestFrame, windowFrames)));
        }

        ArrayList<WindowFramesRecord_pn.NameData_b> dispatchers = new ArrayList<>();

        for (MoonClass_pi dispatcher : CI.values()) {
            double avgDraws = a(dispatcher.sb(), latestFrame, windowFrames);
            if (!(avgDraws <= 0.0)) {
                dispatchers.add(new WindowFramesRecord_pn.NameData_b(dispatcher.name(), avgDraws, a(dispatcher.sc(), latestFrame, windowFrames), a(dispatcher.sd(), latestFrame, windowFrames) / 1000000.0));
            }
        }

        dispatchers.sort((first, second) -> Double.compare(second.cpuMillis(), first.cpuMillis()));
        double frameMillis = a(CK, latestFrame, windowFrames) / 1000000.0;
        double frameMaxMillis = b(CK, latestFrame, windowFrames) / 1000000.0;
        return new WindowFramesRecord_pn(windowFrames, gpuWindowFrames, hasGpuTiming, frameMillis, frameMaxMillis, sections, counters, dispatchers);
    }

    public static int o(long frameIndex) {
        return (int)Math.floorMod(frameIndex, 240L);
    }

    public static MoonClass_pr.Inner_a c(MoonClass_pm sectionDef) {
        if (!CO) {
            return CM;
        }

        MoonClass_pl node = CP.a(sectionDef);
        node.a(System.nanoTime(), sectionDef.sq() && gpuTiming ? CJ.sf() : -1);
        CP = node;
        return CL;
    }

    private static void sx() {
        if (CO && CP != CG) {
            MoonClass_pl node = CP;
            int startQuery = node.sl();
            if (startQuery >= 0) {
                int endQuery = CJ.sf();
                if (endQuery >= 0) {
                    CJ.a(node, startQuery, endQuery);
                }
            }

            node.m(System.nanoTime());
            CP = node.sk();
        }
    }

    private static void sy() {
        CN = false;
        CO = false;
        CP = CG;
        CG.clear();
        CH.values().forEach(MoonClass_pq::clear);
        CI.values().forEach(MoonClass_pi::clear);
        Arrays.fill(CK, 0L);
        CJ.clear();
        BY = 0L;
        CQ = 0L;
    }

    private static void a(MoonClass_pl node, long latestFrame, int windowFrames, long latestGpuFrame, int gpuWindowFrames, List<WindowFramesRecord_pn.NameData_c> outSections) {
        double avgCalls = a(node.sp(), latestFrame, windowFrames);
        if (node == CG || !(avgCalls <= 0.0)) {
            double totalCpuNanos = a(node.sd(), latestFrame, windowFrames);
            double childCpuNanos = 0.0;

            for (MoonClass_pl childForSum : node.sm()) {
                childCpuNanos += a(childForSum.sd(), latestFrame, windowFrames);
            }

            boolean hasGpu = node.sj().sq() && gpuWindowFrames > 0;
            outSections.add(
                new WindowFramesRecord_pn.NameData_c(
                    node.sj().name(),
                    node.depth(),
                    totalCpuNanos / 1000000.0,
                    Math.max(0.0, totalCpuNanos - childCpuNanos) / 1000000.0,
                    b(node.sn(), latestFrame, windowFrames) / 1000000.0,
                    hasGpu ? a(node.so(), latestGpuFrame, gpuWindowFrames) / 1000000.0 : -1.0,
                    hasGpu ? b(node.so(), latestGpuFrame, gpuWindowFrames) / 1000000.0 : -1.0,
                    avgCalls,
                    a(node.sb(), latestFrame, windowFrames),
                    a(node.sc(), latestFrame, windowFrames)
                )
            );

            for (MoonClass_pl childNode : node.sm()) {
                a(childNode, latestFrame, windowFrames, latestGpuFrame, gpuWindowFrames, outSections);
            }
        }
    }

    private static double a(long[] samples, long latestFrame, int windowFrames) {
        if (windowFrames > 0 && latestFrame >= 0L) {
            long sum = 0L;

            for (int i = 0; i < windowFrames; i++) {
                sum += samples[o(latestFrame - i)];
            }

            return (double)sum / windowFrames;
        } else {
            return 0.0;
        }
    }

    private static long b(long[] samples, long latestFrame, int windowFrames) {
        if (windowFrames > 0 && latestFrame >= 0L) {
            long max = 0L;

            for (int i = 0; i < windowFrames; i++) {
                max = Math.max(max, samples[o(latestFrame - i)]);
            }

            return max;
        } else {
            return 0L;
        }
    }

    @FunctionalInterface
    public interface Inner_a extends AutoCloseable {
        @Override
        void close();
    }
}
