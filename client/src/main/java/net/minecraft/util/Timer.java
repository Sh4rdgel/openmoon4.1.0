package net.minecraft.util;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.TimerUpdateTimerEvent;
import net.minecraft.client.Minecraft;

public class Timer {
    public int elapsedTicks;
    public float renderPartialTicks;
    public float timerSpeed = 1.0F;
    public float elapsedPartialTicks;
    public float ticksPerSecond;
    private double lastHRTime;
    private long lastSyncSysClock;
    private long lastSyncHRClock;
    private long counter;
    private double timeSyncAdjustment = 1.0;
    private double requestedPauseTicksStack = 0.0;

    public Timer(float tps) {
        this.ticksPerSecond = tps;
        this.lastSyncSysClock = Minecraft.getSystemTime();
        this.lastSyncHRClock = System.nanoTime() / 1000000L;
    }

    public void updateTimer() {
        long i = Minecraft.getSystemTime();
        long j = i - this.lastSyncSysClock;
        long k = System.nanoTime() / 1000000L;
        double d0 = k / 1000.0;
        TimerUpdateTimerEvent event = new TimerUpdateTimerEvent(this.requestedPauseTicksStack);
        MoonClass_ah.aJ().aj().publish(event);
        if (j <= 1000L && j >= 0L) {
            this.counter += j;
            if (this.counter > 1000L) {
                long l = k - this.lastSyncHRClock;
                double d1 = (double)this.counter / l;
                this.timeSyncAdjustment = this.timeSyncAdjustment + (d1 - this.timeSyncAdjustment) * 0.2F;
                this.lastSyncHRClock = k;
                this.counter = 0L;
            }

            if (this.counter < 0L) {
                this.lastSyncHRClock = k;
            }
        } else {
            this.lastHRTime = d0;
        }

        this.lastSyncSysClock = i;
        double d2 = (d0 - this.lastHRTime) * this.timeSyncAdjustment;
        this.lastHRTime = d0;
        d2 = MathHelper.func_181160_c(d2, 0.0, 1.0);
        this.elapsedPartialTicks = (float)(this.elapsedPartialTicks + d2 * this.timerSpeed * this.ticksPerSecond);
        if (this.requestedPauseTicksStack > this.elapsedPartialTicks) {
            this.requestedPauseTicksStack = this.requestedPauseTicksStack - this.elapsedPartialTicks;
            this.elapsedPartialTicks = 0.0F;
        } else {
            this.elapsedPartialTicks = (float)(this.elapsedPartialTicks - this.requestedPauseTicksStack);
            this.requestedPauseTicksStack = 0.0;
        }

        this.elapsedPartialTicks = this.elapsedPartialTicks + event.dp();
        this.requestedPauseTicksStack = Math.max(event.dq(), this.requestedPauseTicksStack);
        this.elapsedTicks = (int)this.elapsedPartialTicks;
        this.elapsedPartialTicks = this.elapsedPartialTicks - this.elapsedTicks;
        if (this.elapsedTicks > 10 + event.dp()) {
            this.elapsedTicks = 10 + event.dp();
        }

        this.renderPartialTicks = this.elapsedPartialTicks;
    }
}
