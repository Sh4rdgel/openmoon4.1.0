package net.minecraft.profiler;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.minecraft.src.Config;
import net.optifine.Lagometer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Profiler {
    private static final Logger logger = LogManager.getLogger();
    private final List<String> sectionList = Lists.newArrayList();
    private final List<Long> timestampList = Lists.newArrayList();
    public boolean profilingEnabled;
    private String profilingSection = "";
    private final Map<String, Long> profilingMap = Maps.newHashMap();
    public boolean profilerGlobalEnabled = true;
    private boolean profilerLocalEnabled = this.profilerGlobalEnabled;
    private static final String SCHEDULED_EXECUTABLES = "scheduledExecutables";
    private static final String TICK = "tick";
    private static final String PRE_RENDER_ERRORS = "preRenderErrors";
    private static final String RENDER = "render";
    private static final String DISPLAY = "display";
    private static final int HASH_SCHEDULED_EXECUTABLES = "scheduledExecutables".hashCode();
    private static final int HASH_TICK = "tick".hashCode();
    private static final int HASH_PRE_RENDER_ERRORS = "preRenderErrors".hashCode();
    private static final int HASH_RENDER = "render".hashCode();
    private static final int HASH_DISPLAY = "display".hashCode();

    public void clearProfiling() {
        this.profilingMap.clear();
        this.profilingSection = "";
        this.sectionList.clear();
        this.profilerLocalEnabled = this.profilerGlobalEnabled;
    }

    public void startSection(String name) {
        if (Lagometer.isActive()) {
            int nameHash = name.hashCode();
            if (nameHash == HASH_SCHEDULED_EXECUTABLES && name.equals("scheduledExecutables")) {
                Lagometer.timerScheduledExecutables.reset();
            } else if (nameHash == HASH_TICK && name.equals("tick") && Config.isMinecraftThread()) {
                Lagometer.timerScheduledExecutables.start();
                Lagometer.timerTick.reset();
            } else if (nameHash == HASH_PRE_RENDER_ERRORS && name.equals("preRenderErrors")) {
                Lagometer.timerTick.start();
            }
        }

        if (this.profilerLocalEnabled && this.profilingEnabled) {
            if (this.profilingSection.length() > 0) {
                this.profilingSection = this.profilingSection + ".";
            }

            this.profilingSection = this.profilingSection + name;
            this.sectionList.add(this.profilingSection);
            this.timestampList.add(System.nanoTime());
        }
    }

    public void endSection() {
        if (this.profilerLocalEnabled && this.profilingEnabled) {
            long i = System.nanoTime();
            long j = this.timestampList.remove(this.timestampList.size() - 1);
            this.sectionList.remove(this.sectionList.size() - 1);
            long k = i - j;
            if (this.profilingMap.containsKey(this.profilingSection)) {
                this.profilingMap.put(this.profilingSection, this.profilingMap.get(this.profilingSection) + k);
            } else {
                this.profilingMap.put(this.profilingSection, k);
            }

            if (k > 100000000L) {
                logger.warn("Something's taking too long! '" + this.profilingSection + "' took aprox " + k / 1000000.0 + " ms");
            }

            this.profilingSection = !this.sectionList.isEmpty() ? this.sectionList.get(this.sectionList.size() - 1) : "";
        }
    }

    public List<Profiler.Result> getProfilingData(String profilerName) {
        if (!this.profilingEnabled) {
            return null;
        }

        long i = this.profilingMap.getOrDefault("root", 0L);
        long j = this.profilingMap.getOrDefault(profilerName, -1L);
        ArrayList list = Lists.newArrayList();
        if (profilerName.length() > 0) {
            profilerName = profilerName + ".";
        }

        long k = 0L;

        for (String s : this.profilingMap.keySet()) {
            if (s.length() > profilerName.length() && s.startsWith(profilerName) && s.indexOf(".", profilerName.length() + 1) < 0) {
                k += this.profilingMap.get(s);
            }
        }

        float f = (float)k;
        if (k < j) {
            k = j;
        }

        if (i < k) {
            i = k;
        }

        for (String s1 : this.profilingMap.keySet()) {
            if (s1.length() > profilerName.length() && s1.startsWith(profilerName) && s1.indexOf(".", profilerName.length() + 1) < 0) {
                long l = this.profilingMap.get(s1);
                double d0 = l * 100.0 / k;
                double d1 = l * 100.0 / i;
                String s2 = s1.substring(profilerName.length());
                list.add(new Profiler.Result(s2, d0, d1));
            }
        }

        this.profilingMap.replaceAll((key, value) -> this.profilingMap.get(key) * 950L / 1000L);
        if ((float)k > f) {
            list.add(new Profiler.Result("unspecified", ((float)k - f) * 100.0 / k, ((float)k - f) * 100.0 / i));
        }

        Collections.sort(list);
        list.add(0, new Profiler.Result(profilerName, 100.0, k * 100.0 / i));
        return list;
    }

    public void endStartSection(String name) {
        if (this.profilerLocalEnabled) {
            this.endSection();
            this.startSection(name);
        }
    }

    public String getNameOfLastSection() {
        return this.sectionList.size() == 0 ? "[UNKNOWN]" : this.sectionList.get(this.sectionList.size() - 1);
    }

    public void startSection(Class<?> name) {
        if (this.profilingEnabled) {
            this.startSection(name.getSimpleName());
        }
    }

    public static final class Result implements Comparable<Profiler.Result> {
        public double field_76332_a;
        public double field_76330_b;
        public String field_76331_c;

        public Result(String profilerName, double usePercentage, double totalUsePercentage) {
            this.field_76331_c = profilerName;
            this.field_76332_a = usePercentage;
            this.field_76330_b = totalUsePercentage;
        }

        public int compareTo(Profiler.Result p_compareTo_1_) {
            return p_compareTo_1_.field_76332_a < this.field_76332_a
                ? -1
                : (p_compareTo_1_.field_76332_a > this.field_76332_a ? 1 : p_compareTo_1_.field_76331_c.compareTo(this.field_76331_c));
        }

        public int getColor() {
            return (this.field_76331_c.hashCode() & 11184810) + 4473924;
        }
    }
}
