package net.optifine.util;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;

public class FrameEvent {
    private static final Map<String, Integer> mapEventFrames = new HashMap<>();

    public static boolean isActive(String var0, int var1) {
        synchronized (mapEventFrames) {
            int var3 = Minecraft.getMinecraft().entityRenderer.frameCount;
            Integer var4 = mapEventFrames.computeIfAbsent(var0, var1x -> var3);
            int var5 = var4;
            if (var3 > var5 && var3 < var5 + var1) {
                return false;
            }

            mapEventFrames.put(var0, var3);
            return true;
        }
    }
}
