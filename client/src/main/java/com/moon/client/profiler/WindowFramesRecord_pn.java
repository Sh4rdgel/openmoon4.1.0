package com.moon.client.profiler;

import java.util.List;

public record WindowFramesRecord_pn(
    int windowFrames,
    int gpuWindowFrames,
    boolean gpuTiming,
    double frameMillis,
    double frameMaxMillis,
    List<WindowFramesRecord_pn.NameData_c> sections,
    List<WindowFramesRecord_pn.NameData_a> counters,
    List<WindowFramesRecord_pn.NameData_b> dispatchers
) {
    public double framesPerSecond() {
        return this.frameMillis > 0.0 ? 1000.0 / this.frameMillis : 0.0;
    }

    public record NameData_a(String name, MoonClass_pq.CountType unit, double average, long max) {
    }

    public record NameData_b(String name, double draws, double vertices, double cpuMillis) {
    }

    public record NameData_c(
        String name,
        int depth,
        double cpuMillis,
        double selfCpuMillis,
        double cpuMaxMillis,
        double gpuMillis,
        double gpuMaxMillis,
        double calls,
        double draws,
        double vertices
    ) {
        public boolean hasGpu() {
            return this.gpuMillis >= 0.0;
        }
    }
}
