package net.optifine.util;

import java.util.HashMap;
import java.util.Map;

public class TimedEvent {
    private static final Map<String, Long> mapEventTimes = new HashMap<>();

    public static boolean isActive(String var0, long var1) {
        synchronized (mapEventTimes) {
            long var4 = System.currentTimeMillis();
            Long var6 = mapEventTimes.computeIfAbsent(var0, var2 -> var4);
            long var7 = var6;
            if (var4 < var7 + var1) {
                return false;
            }

            mapEventTimes.put(var0, var4);
            return true;
        }
    }
}
