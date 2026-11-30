package com.moon.client.hud;

import com.moon.client.profiler.MoonClass_pq;
import com.moon.client.profiler.MoonClass_pr;

public final class MoonClass_pj {
    private static final int BL = 4;
    private static final int BM = 4;
    private static final MoonClass_pq BN = MoonClass_pr.aw("Framebuffer allocations");
    private static final MoonClass_pq BO = MoonClass_pr.a("Framebuffer memory allocated", MoonClass_pq.CountType.BYTES);

    private MoonClass_pj() {
    }

    public static void a(int width, int height, boolean hasDepth) {
        BN.ss();
        int bytesPerPixel = 4 + (hasDepth ? 4 : 0);
        BO.h((long)width * height * bytesPerPixel);
    }
}
