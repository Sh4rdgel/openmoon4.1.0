package net.optifine.util;

import java.lang.reflect.Method;
import java.util.ArrayList;
import net.minecraft.src.Config;

public class NativeMemory {
    private static final LongSupplier bufferAllocatedSupplier = makeLongSupplier(
        new String[][]{
            {"sun.misc.SharedSecrets", "getJavaNioAccess", "getDirectBufferPool", "getMemoryUsed"},
            {"jdk.internal.misc.SharedSecrets", "getJavaNioAccess", "getDirectBufferPool", "getMemoryUsed"}
        }
    );
    private static final LongSupplier bufferMaximumSupplier = makeLongSupplier(
        new String[][]{{"sun.misc.VM", "maxDirectMemory"}, {"jdk.internal.misc.VM", "maxDirectMemory"}}
    );

    public static long getBufferAllocated() {
        return bufferAllocatedSupplier == null ? -1L : bufferAllocatedSupplier.getAsLong();
    }

    public static long getBufferMaximum() {
        return bufferMaximumSupplier == null ? -1L : bufferMaximumSupplier.getAsLong();
    }

    private static LongSupplier makeLongSupplier(String[][] var0) {
        ArrayList var1 = new ArrayList();

        for (String[] var5 : var0) {
            try {
                return makeLongSupplier(var5);
            } catch (Throwable var7) {
                var1.add(var7);
            }
        }

        for (Throwable var9 : (Iterable<Throwable>)(Object)var1) {
            Config.error(var9.getClass().getName() + ": " + var9.getMessage());
        }

        return null;
    }

    private static LongSupplier makeLongSupplier(String[] var0) throws Exception {
        if (var0.length < 2) {
            return null;
        }

        Class var1 = Class.forName(var0[0]);
        Method var2 = var1.getMethod(var0[1]);
        var2.setAccessible(true);
        Object var3 = null;

        for (int var4 = 2; var4 < var0.length; var4++) {
            String var5 = var0[var4];
            var3 = var2.invoke(var3);
            var2 = var3.getClass().getMethod(var5);
            var2.setAccessible(true);
        }

        final Method var6 = var2;
        final Object var7 = var3;
        return new LongSupplier() {
            private boolean disabled = false;

            @Override
            public long getAsLong() {
                if (this.disabled) {
                    return -1L;
                }

                try {
                    return (Long)var6.invoke(var7);
                } catch (Throwable var2x) {
                    Config.error(var2x.getClass().getName() + ": " + var2x.getMessage());
                    this.disabled = true;
                    return -1L;
                }
            }
        };
    }
}
