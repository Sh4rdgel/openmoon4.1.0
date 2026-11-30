package com.moon.client.render;

import com.moon.client.util.MoonClass_acv;
import com.moon.client.via.MoonClass_qg;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import org.lwjgl.util.vector.Matrix4f;

public class MoonClass_uc {
    private final Map<Integer, MoonClass_ub> Io = new HashMap<>();

    public MoonClass_uc(String fontName, float fontSize, BitmapEnum_ue fontType) {
        this.a(fontName, fontSize, fontType);
    }

    private void a(String fontName, float fontSize, BitmapEnum_ue fontType) {
        for (int scaleFactor = 1; scaleFactor < 6; scaleFactor++) {
            this.Io.put(scaleFactor, MoonClass_ud.a(fontName, fontSize, scaleFactor).a(fontType));
        }
    }

    public void a(MoonClass_qg batch, String text, float x, float y, int color) {
        this.ag(this.wh()).a(batch, text, x, y, color, false);
    }

    public void b(MoonClass_qg batch, String text, float x, float y, int color) {
        this.ag(this.wh()).a(batch, text, x + 0.5F, y + 0.5F, Integer.MIN_VALUE, true);
        this.ag(this.wh()).a(batch, text, x, y, color, false);
    }

    public void a(MoonClass_qg batch, String text, float x, float y, float outlineWidth, int color) {
        outlineWidth /= this.wh();
        MoonClass_ub font = this.ag(this.wh());
        font.a(batch, text, x - outlineWidth, y - outlineWidth, Color.BLACK.getRGB(), true);
        font.a(batch, text, x + outlineWidth, y + outlineWidth, Color.BLACK.getRGB(), true);
        font.a(batch, text, x + outlineWidth, y - outlineWidth, Color.BLACK.getRGB(), true);
        font.a(batch, text, x - outlineWidth, y + outlineWidth, Color.BLACK.getRGB(), true);
        font.a(batch, text, x, y - outlineWidth, Color.BLACK.getRGB(), true);
        font.a(batch, text, x, y + outlineWidth, Color.BLACK.getRGB(), true);
        font.a(batch, text, x - outlineWidth, y, Color.BLACK.getRGB(), true);
        font.a(batch, text, x + outlineWidth, y, Color.BLACK.getRGB(), true);
        font.a(batch, text, x, y, color, false);
    }

    public void c(Matrix4f matrix) {
        this.ag(this.wh()).c(matrix);
    }

    public void d(Matrix4f matrix) {
        this.ag(this.wh()).d(matrix);
    }

    public float aL(String text) {
        return this.ag(this.wh()).aL(text) / this.wh();
    }

    public float height() {
        return this.ag(this.wh()).height() / this.wh();
    }

    private int wh() {
        return MoonClass_acv.getAaf().getScaleFactor();
    }

    private MoonClass_ub ag(int scaleFactor) {
        return this.Io.get(scaleFactor);
    }
}
