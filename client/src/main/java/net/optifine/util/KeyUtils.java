package net.optifine.util;

import java.util.Arrays;
import java.util.HashSet;
import net.minecraft.client.settings.KeyBinding;

public class KeyUtils {
    public static void fixKeyConflicts(KeyBinding[] var0, KeyBinding[] var1) {
        HashSet var2 = new HashSet();

        for (KeyBinding var6 : var1) {
            var2.add(var6.getKeyCode());
        }

        HashSet var7 = new HashSet<>(Arrays.asList(var0));
        Arrays.asList(var1).forEach(var7::remove);

        for (KeyBinding var9 : (Iterable<KeyBinding>)(Object)var7) {
            Integer var10 = var9.getKeyCode();
            if (var2.contains(var10)) {
                var9.setKeyCode(0);
            }
        }
    }
}
