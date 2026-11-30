package com.moon.client.render;

import com.moon.client.hud.MoonClass_pm;
import com.moon.client.profiler.MoonClass_pq;
import com.moon.client.profiler.MoonClass_pr;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import net.optifine.render.GlBlendState;

public final class MoonClass_vk {
    private static final float Ks = 0.5F;
    private static final float Kt = 3.0F;
    private static final GlBlendState Ku = new GlBlendState(true, 1, 1, 1, 1);
    private static final GlBlendState Kv = new GlBlendState(true, 0, 771, 0, 771);
    private static final MoonClass_pm Kw = MoonClass_pr.av("SDF shadow");
    private static final MoonClass_pm Kx = MoonClass_pr.av("SDF accumulate");
    private static final MoonClass_pm Ky = MoonClass_pr.av("SDF cutout");
    private static final MoonClass_pq Kz = MoonClass_pr.aw("SDF shadow redraws");
    private static MoonClass_vk.NoneType KA = MoonClass_vk.NoneType.NONE;
    private static float wu;
    private static float strength = 1.0F;
    private static int KB;

    public static float xM() {
        return bl(wu);
    }

    public static float xN() {
        return bm(wu);
    }

    public static float strength() {
        return strength;
    }

    public static float bl(float radius) {
        return Math.max(radius * 0.5F, 0.001F);
    }

    public static float bm(float radius) {
        return bl(radius) * 3.0F;
    }

    public static MoonClass_sg e(MoonClass_sg shaderData) {
        if (KB > 0) {
            return shaderData;
        }

        return switch (KA) {
            case NONE -> shaderData;
            case ACCUMULATE -> shaderData.uM();
            case CUTOUT -> shaderData.uN() ? shaderData : null;
        };
    }

    public static void a(Framebuffer framebuffer, float radius, float shadowStrength, Runnable drawTask) {
        try (MoonClass_pr.Inner_a profilerSection = Kw.sr()) {
            Kz.ss();
            b(framebuffer, radius, shadowStrength, drawTask);
        }
    }

    private static void b(Framebuffer framebuffer, float radius, float shadowStrength, Runnable drawTask) {
        framebuffer.bindFramebuffer(true);
        MoonClass_sd.clear();
        GlStateManager.enableAlpha();
        GlStateManager.disableAlpha();
        GlBlendState previousBlendState = GlStateManager.Sk();
        wu = radius;
        strength = shadowStrength;

        try {
            a(MoonClass_vk.NoneType.ACCUMULATE, Ku, Kx, drawTask);
            a(MoonClass_vk.NoneType.CUTOUT, Kv, Ky, drawTask);
        } finally {
            KA = MoonClass_vk.NoneType.NONE;
            GlStateManager.b(previousBlendState);
            GlStateManager.enableAlpha();
        }
    }

    public static void a(Runnable task) {
        KB++;

        try {
            task.run();
        } finally {
            KB--;
        }
    }

    public static void xO() {
        GlStateManager.enableBlend();
        GlStateManager.enableLighting();
        GlStateManager.disableAlpha();
        GlStateManager.tryBlendFuncSeparate(1, 771, 1, 771);
    }

    private static void a(MoonClass_vk.NoneType passMode, GlBlendState blendState, MoonClass_pm profilerNode, Runnable drawTask) {
        KA = passMode;
        GlStateManager.lockBlend(blendState);

        try (MoonClass_pr.Inner_a profilerSection = profilerNode.sr()) {
            drawTask.run();
        } finally {
            GlStateManager.unlockBlend();
        }
    }

    private enum NoneType {
        NONE,
        ACCUMULATE,
        CUTOUT;
    }
}
