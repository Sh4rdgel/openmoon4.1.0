package net.optifine;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.profiler.Profiler;
import net.minecraft.src.Config;
import net.optifine.util.MemoryMonitor;
import org.lwjgl.opengl.GL11;

public class Lagometer {
    private static Minecraft mc;
    private static GameSettings gameSettings;
    private static Profiler profiler;
    public static boolean active = false;
    public static Lagometer.TimerNano timerTick = new Lagometer.TimerNano();
    public static Lagometer.TimerNano timerScheduledExecutables = new Lagometer.TimerNano();
    public static Lagometer.TimerNano timerChunkUpload = new Lagometer.TimerNano();
    public static Lagometer.TimerNano timerChunkUpdate = new Lagometer.TimerNano();
    public static Lagometer.TimerNano timerVisibility = new Lagometer.TimerNano();
    public static Lagometer.TimerNano timerTerrain = new Lagometer.TimerNano();
    public static Lagometer.TimerNano timerServer = new Lagometer.TimerNano();
    private static final long[] timesFrame = new long[512];
    private static final long[] timesTick = new long[512];
    private static final long[] timesScheduledExecutables = new long[512];
    private static final long[] timesChunkUpload = new long[512];
    private static final long[] timesChunkUpdate = new long[512];
    private static final long[] timesVisibility = new long[512];
    private static final long[] timesTerrain = new long[512];
    private static final long[] timesServer = new long[512];
    private static final boolean[] gcs = new boolean[512];
    private static int numRecordedFrameTimes = 0;
    private static long prevFrameTimeNano = -1L;
    private static long renderTimeNano = 0L;

    public static void updateLagometer() {
        if (mc == null) {
            mc = Minecraft.getMinecraft();
            gameSettings = mc.gameSettings;
            profiler = mc.mcProfiler;
        }

        if (gameSettings.showDebugInfo && (gameSettings.ofLagometer || gameSettings.showLagometer)) {
            active = true;
            long var0 = System.nanoTime();
            if (prevFrameTimeNano == -1L) {
                prevFrameTimeNano = var0;
            } else {
                int var2 = numRecordedFrameTimes & timesFrame.length - 1;
                numRecordedFrameTimes++;
                boolean var3 = MemoryMonitor.isGcEvent();
                timesFrame[var2] = var0 - prevFrameTimeNano - renderTimeNano;
                timesTick[var2] = timerTick.timeNano;
                timesScheduledExecutables[var2] = timerScheduledExecutables.timeNano;
                timesChunkUpload[var2] = timerChunkUpload.timeNano;
                timesChunkUpdate[var2] = timerChunkUpdate.timeNano;
                timesVisibility[var2] = timerVisibility.timeNano;
                timesTerrain[var2] = timerTerrain.timeNano;
                timesServer[var2] = timerServer.timeNano;
                gcs[var2] = var3;
                timerTick.end();
                timerScheduledExecutables.end();
                timerVisibility.end();
                timerChunkUpdate.end();
                timerChunkUpload.end();
                timerTerrain.end();
                timerServer.end();
                prevFrameTimeNano = System.nanoTime();
            }
        } else {
            active = false;
            prevFrameTimeNano = -1L;
        }
    }

    public static void showLagometer(ScaledResolution var0) {
        if (gameSettings != null && (gameSettings.ofLagometer || gameSettings.showLagometer)) {
            long var1 = System.nanoTime();
            GlStateManager.matrixMode(256);
            GlStateManager.cullFace(5889);
            GlStateManager.pushMatrix();
            GlStateManager.enableNormalize();
            GlStateManager.loadIdentity();
            GlStateManager.ortho(0.0, mc.displayWidth, mc.displayHeight, 0.0, 1000.0, 3000.0);
            GlStateManager.cullFace(5888);
            GlStateManager.pushMatrix();
            GlStateManager.loadIdentity();
            GlStateManager.translate(0.0F, 0.0F, -2000.0F);
            GL11.glLineWidth(1.0F);
            GlStateManager.disableLighting();
            Tessellator var3 = Tessellator.getInstance();
            WorldRenderer var4 = var3.getWorldRenderer();
            var4.begin(1, DefaultVertexFormats.aqE);

            for (int var5 = 0; var5 < timesFrame.length; var5++) {
                int var6 = (var5 - numRecordedFrameTimes & timesFrame.length - 1) * 100 / timesFrame.length;
                var6 += 155;
                float var7 = mc.displayHeight;
                long var8 = 0L;
                if (gcs[var5]) {
                    renderTime(var5, timesFrame[var5], var6, var6 / 2, 0, var7, var4);
                } else {
                    renderTime(var5, timesFrame[var5], var6, var6, var6, var7, var4);
                    var7 -= (float)renderTime(var5, timesServer[var5], var6 / 2, var6 / 2, var6 / 2, var7, var4);
                    var7 -= (float)renderTime(var5, timesTerrain[var5], 0, var6, 0, var7, var4);
                    var7 -= (float)renderTime(var5, timesVisibility[var5], var6, var6, 0, var7, var4);
                    var7 -= (float)renderTime(var5, timesChunkUpdate[var5], var6, 0, 0, var7, var4);
                    var7 -= (float)renderTime(var5, timesChunkUpload[var5], var6, 0, var6, var7, var4);
                    var7 -= (float)renderTime(var5, timesScheduledExecutables[var5], 0, 0, var6, var7, var4);
                    float var10 = var7 - (float)renderTime(var5, timesTick[var5], 0, var6, var6, var7, var4);
                }
            }

            renderTimeDivider(0, timesFrame.length, 33333333L, 196, 196, 196, mc.displayHeight, var4);
            renderTimeDivider(0, timesFrame.length, 16666666L, 196, 196, 196, mc.displayHeight, var4);
            var3.draw();
            GlStateManager.enableLighting();
            int var15 = mc.displayHeight - 80;
            int var17 = mc.displayHeight - 160;
            mc.fontRendererObj.b("30", 2.0F, var17 + 1, -8947849);
            mc.fontRendererObj.b("30", 1.0F, var17, -3881788);
            mc.fontRendererObj.b("60", 2.0F, var15 + 1, -8947849);
            mc.fontRendererObj.b("60", 1.0F, var15, -3881788);
            GlStateManager.cullFace(5889);
            GlStateManager.popMatrix();
            GlStateManager.cullFace(5888);
            GlStateManager.popMatrix();
            GlStateManager.enableLighting();
            float var24 = 1.0F - (float)((System.currentTimeMillis() - MemoryMonitor.getAllocationRateMb()) / 1000.0);
            var24 = Config.limit(var24, 0.0F, 1.0F);
            int var26 = (int)(170.0F + var24 * 85.0F);
            int var9 = (int)(100.0F + var24 * 55.0F);
            int var27 = (int)(10.0F + var24 * 10.0F);
            int var11 = var26 << 16 | var9 << 8 | var27;
            int var12 = 512 / var0.getScaleFactor() + 2;
            int var13 = mc.displayHeight / var0.getScaleFactor() - 8;
            GuiIngame var14 = mc.ingameGUI;
            GuiIngame.drawRect(var12 - 1, var13 - 1, var12 + 50, var13 + 10, -1605349296);
            mc.fontRendererObj.b(" " + MemoryMonitor.getStartMemoryMb() + " MB/s", var12, var13, var11);
            renderTimeNano = System.nanoTime() - var1;
        }
    }

    private static long renderTime(int var0, long var1, int var3, int var4, int var5, float var6, WorldRenderer var7) {
        long var8 = var1 / 200000L;
        if (var8 < 3L) {
            return 0L;
        }

        var7.pos(var0 + 0.5F, var6 - (float)var8 + 0.5F, 0.0).color(var3, var4, var5, 255).endVertex();
        var7.pos(var0 + 0.5F, var6 + 0.5F, 0.0).color(var3, var4, var5, 255).endVertex();
        return var8;
    }

    private static long renderTimeDivider(int var0, int var1, long var2, int var4, int var5, int var6, float var7, WorldRenderer var8) {
        long var9 = var2 / 200000L;
        if (var9 < 3L) {
            return 0L;
        }

        var8.pos(var0 + 0.5F, var7 - (float)var9 + 0.5F, 0.0).color(var4, var5, var6, 255).endVertex();
        var8.pos(var1 + 0.5F, var7 - (float)var9 + 0.5F, 0.0).color(var4, var5, var6, 255).endVertex();
        return var9;
    }

    public static boolean isActive() {
        return active;
    }

    public static class TimerNano {
        public long timeStartNano = 0L;
        public long timeNano = 0L;

        public void reset() {
            if (Lagometer.active && this.timeStartNano == 0L) {
                this.timeStartNano = System.nanoTime();
            }
        }

        public void start() {
            if (Lagometer.active && this.timeStartNano != 0L) {
                this.timeNano = this.timeNano + (System.nanoTime() - this.timeStartNano);
                this.timeStartNano = 0L;
            }
        }

        private void end() {
            this.timeNano = 0L;
            this.timeStartNano = 0L;
        }
    }
}
