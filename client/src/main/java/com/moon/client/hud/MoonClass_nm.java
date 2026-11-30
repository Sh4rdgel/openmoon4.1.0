package com.moon.client.hud;

import org.lwjgl.Sys;

public class MoonClass_nm {
    private static final long vV = 1000000000L;
    private long vW = 0L;
    private boolean vX = false;
    private final MoonClass_nm.Inner_a vY = new MoonClass_nm.Inner_a(10);
    private final MoonClass_nm.Inner_a vZ = new MoonClass_nm.Inner_a(10);

    public void C(int fps) {
        if (fps > 0) {
            if (!this.vX) {
                this.pA();
            }

            try {
                long lastTime = this.pB();

                while (this.vW - lastTime > this.vY.pD()) {
                    Thread.sleep(1L);
                    long afterSleepTime;
                    this.vY.h((afterSleepTime = this.pB()) - lastTime);
                    lastTime = afterSleepTime;
                }

                this.vY.pE();
                lastTime = this.pB();

                while (this.vW - lastTime > this.vZ.pD()) {
                    Thread.yield();
                    long afterYieldTime;
                    this.vZ.h((afterYieldTime = this.pB()) - lastTime);
                    lastTime = afterYieldTime;
                }
            } catch (InterruptedException exception) {
                exception.printStackTrace();
            }

            this.vW = Math.max(this.vW + 1000000000L / fps, this.pB());
        }
    }

    private void pA() {
        this.vX = true;
        this.vY.g(1000000L);
        this.vZ.g((int)(-(this.pB() - this.pB()) * 1.333));
        this.vW = this.pB();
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

    private long pB() {
        return System.currentTimeMillis() * 1000000000L / Sys.getTimerResolution();
    }

    private static class Inner_a {
        private final long[] wa;
        private int vu;
        private static final long wb = 10000000L;
        private static final float wc = 0.9F;

        public Inner_a(int slotCount) {
            this.wa = new long[slotCount];
            this.vu = 0;
        }

        public void g(long value) {
            while (this.vu < this.wa.length) {
                this.wa[this.vu++] = value;
            }
        }

        public void h(long value) {
            this.wa[this.vu++ % this.wa.length] = value;
            this.vu = this.vu % this.wa.length;
        }

        public long pD() {
            long sum = 0L;

            for (long sample : this.wa) {
                sum += sample;
            }

            return sum / this.wa.length;
        }

        public void pE() {
            if (this.pD() > 10000000L) {
                for (int i = 0; i < this.wa.length; i++) {
                    this.wa[i] = (long)((float)this.wa[i] * 0.9F);
                }
            }
        }
    }
}
