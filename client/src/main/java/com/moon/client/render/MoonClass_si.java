package com.moon.client.render;

import java.util.HashMap;
import java.util.Map;

public class MoonClass_si {
    private static final Map<RectangleEnum_sk, MoonClass_sg> Ev = new HashMap<>();

    public static MoonClass_sg c(RectangleEnum_sk type) {
        return Ev.get(type);
    }

    private static void vh() {
        Ev.put(RectangleEnum_sk.RECTANGLE, new MoonClass_sg_ts());
        Ev.put(RectangleEnum_sk.ROUNDED_RECTANGLE, new MoonClass_sg_tt());
        Ev.put(RectangleEnum_sk.TEXTURE, new MoonClass_sg_ty());
        Ev.put(RectangleEnum_sk.OUTLINE_ROUNDED_RECTANGLE, new MoonClass_sg_tr());
        Ev.put(RectangleEnum_sk.STEPPED_SHAPE, new MoonClass_sg_tv());
        Ev.put(RectangleEnum_sk.GRADIENT, new MoonClass_sg_tq());
        Ev.put(RectangleEnum_sk.WORLD, new MoonClass_sg_ua());
        Ev.put(RectangleEnum_sk.KAWASE_DOWN, new MoonClass_ti());
        Ev.put(RectangleEnum_sk.KAWASE_UP, new MoonClass_sg_tl_tm());
        Ev.put(RectangleEnum_sk.SDF_SHADOW, new MoonClass_sg_tu());
        Ev.put(RectangleEnum_sk.ENTITY_OUTLINE, new MoonClass_sg_tn());
        Ev.put(RectangleEnum_sk.GLOW_DOWN, new MoonClass_tf());
        Ev.put(RectangleEnum_sk.GLOW_UP, new MoonClass_tg());
        Ev.put(RectangleEnum_sk.BLOOM_DOWN, new MoonClass_tb());
        Ev.put(RectangleEnum_sk.BLOOM_UP, new MoonClass_sg_tc_td());
        Ev.put(RectangleEnum_sk.BLOOM_COMPOSITE, new MoonClass_ta());
        Ev.put(RectangleEnum_sk.MSDF, new MoonClass_sg_te());
        Ev.put(RectangleEnum_sk.TEXTURE_COL, new MoonClass_sg_tw());
        Ev.put(RectangleEnum_sk.TEXTURE_ROUND, new MoonClass_sg_tx());
        Ev.put(RectangleEnum_sk.TRIANGLE, new MoonClass_sg_tz());
        Ev.put(RectangleEnum_sk.JUMP_FLOOD_OUTLINE, new MoonClass_sg_tp());
        Ev.put(RectangleEnum_sk.JUMP_FLOOD_OUTLINE_BASE, new MoonClass_sg_to());
        Ev.put(RectangleEnum_sk.SMOOTHING, new MoonClass_sg_sz());
        Ev.put(RectangleEnum_sk.KAWASE_FOG, new MoonClass_tj());
        Ev.put(RectangleEnum_sk.KAWASE_STENCIL, new MoonClass_tk());
        Ev.put(RectangleEnum_sk.GRAYSCALE, new MoonClass_th());

        for (MoonClass_sg dispatcher : Ev.values()) {
            dispatcher.te();
        }
    }

    static {
        vh();
    }
}
