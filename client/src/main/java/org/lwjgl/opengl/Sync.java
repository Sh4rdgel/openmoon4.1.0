package org.lwjgl.opengl;

import org.lwjgl.Sys;

class Sync {
    private static final long NANOS_IN_SECOND = 1000000000L;
    private static long nextFrame = 0L;
    private static boolean initialised = false;
    private static final Sync.RunningAvg sleepDurations = new Sync.RunningAvg(10);
    private static final Sync.RunningAvg yieldDurations = new Sync.RunningAvg(10);

    public static void sync(int fps) {
        if (fps > 0) {
            if (!initialised) {
                initialise();
            }

            try {
                long t0 = getTime();

                while (nextFrame - t0 > sleepDurations.avg()) {
                    Thread.sleep(1L);
                    long t1;
                    sleepDurations.init((t1 = getTime()) - t0);
                    t0 = t1;
                }

                sleepDurations.dampenForLowResTicker();
                t0 = getTime();

                while (nextFrame - t0 > yieldDurations.avg()) {
                    Thread.yield();
                    long t2;
                    yieldDurations.init((t2 = getTime()) - t0);
                    t0 = t2;
                }
            } catch (InterruptedException ignored) {
            }

            nextFrame = Math.max(nextFrame + 1000000000L / fps, getTime());
        }
    }

    private static void initialise() {
        initialised = true;
        sleepDurations.add(1000000L);
        yieldDurations.add((int)(-(getTime() - getTime()) * 1.333));
        nextFrame = getTime();
        String osName = System.getProperty("os.name");
        if (osName.startsWith("Win")) {
            Thread timerThread = new Thread(() -> {
                try {
                    Thread.sleep(Long.MAX_VALUE);
                } catch (Exception ignored) {
                }
            });
            timerThread.setName("LWJGL Timer");
            timerThread.setDaemon(true);
            timerThread.start();
        }
    }

    private static long getTime() {
        return System.currentTimeMillis() * 1000000000L / Sys.getTimerResolution();
    }

    private static class RunningAvg {
        private final long[] slots;
        private int offset;
        private static final long DAMPEN_THRESHOLD = 10000000L;
        private static final float DAMPEN_FACTOR = 0.9F;

        public RunningAvg(int slotCount) {
            this.slots = new long[slotCount];
            this.offset = 0;
        }

        public void add(long value) {
            while (this.offset < this.slots.length) {
                this.slots[this.offset++] = value;
            }
        }

        public void init(long value) {
            this.slots[this.offset++ % this.slots.length] = value;
            this.offset = this.offset % this.slots.length;
        }

        public long avg() {
            long sum = 0L;

            for (long slot : this.slots) {
                sum += slot;
            }

            return sum / this.slots.length;
        }

        public void dampenForLowResTicker() {
            if (this.avg() > 10000000L) {
                for (int i = 0; i < this.slots.length; i++) {
                    this.slots[i] = (long)((float)this.slots[i] * 0.9F);
                }
            }
        }
    }
}
