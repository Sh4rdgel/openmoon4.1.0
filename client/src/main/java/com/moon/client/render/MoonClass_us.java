package com.moon.client.render;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.HashMap;
import java.util.Map;

public class MoonClass_us {
    @Accessors(fluent = true)
    @Getter
    private final Map<Character, Float> Ja = new HashMap<>();
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_ux Jb;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_uz metrics;
    @Accessors(fluent = true)
    @Getter
    private final float Jc;
    @Accessors(fluent = true)
    @Getter
    private final float Jd;
    @Accessors(fluent = true)
    @Getter
    private final float Je;
    @Accessors(fluent = true)
    @Getter
    private final float Jf;
    @Accessors(fluent = true)
    @Getter
    private final float Jg;
    @Accessors(fluent = true)
    @Getter
    private final float Jh;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float advance;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float size;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float Ji;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float lineHeight;

    public MoonClass_us(MoonClass_ux glyphData, MoonClass_uu atlas, MoonClass_uz fontMetrics) {
        this.advance = glyphData.advance();
        MoonClass_uv atlasBounds = glyphData.atlas();
        float left;
        float top;
        float right;
        float bottom;
        if (atlasBounds == null) {
            left = 0.0F;
            top = 0.0F;
            right = 0.0F;
            bottom = 0.0F;
            this.Jg = 0.0F;
            this.Jh = 0.0F;
            this.Ji = 0.0F;
        } else {
            left = atlasBounds.left();
            top = atlasBounds.top();
            right = atlasBounds.right();
            bottom = atlasBounds.bottom();
            MoonClass_uv planeBounds = glyphData.plane();
            if (planeBounds != null) {
                this.Jg = planeBounds.right() - planeBounds.left();
                this.Jh = planeBounds.top() - planeBounds.bottom();
                this.Ji = planeBounds.top();
            } else {
                this.Jg = 0.0F;
                this.Jh = 0.0F;
                this.Ji = 0.0F;
            }
        }

        float atlasWidth = atlas.width();
        float atlasHeight = atlas.height();
        this.Jc = 1.0F - top / atlasHeight;
        this.Jd = left / atlasWidth;
        this.Je = 1.0F - bottom / atlasHeight;
        this.Jf = right / atlasWidth;
        this.Jb = glyphData;
        this.metrics = fontMetrics;
    }

    public MoonClass_sjImpl_sm a(float x, float y, float smoothness, float boldModifier, float weightOffset, float baseWeight, boolean shadow, FontRenderContext context) {
        float baselineY = y + this.metrics.xh() * this.size;
        y = baselineY - this.Ji * this.size;
        MoonClass_uv planeBounds = this.Jb.plane();
        float weight = context.IO().bold() ? -1.0F + boldModifier : baseWeight + weightOffset;
        float italicSkew = context.IO().italic() ? 1.0F : 0.0F;
        return planeBounds == null
            ? MoonClass_sjImpl_sm.a(
                x,
                y,
                x + this.Jg * this.size,
                y + this.Jh * this.size,
                this.Jd,
                this.Jc,
                this.Jf,
                this.Je,
                smoothness,
                weight,
                italicSkew,
                shadow ? Integer.MIN_VALUE : (context.IS() ? context.IR() : context.IQ())
            )
            : MoonClass_sjImpl_sm.a(
                x + planeBounds.left() * this.size,
                y,
                x + planeBounds.right() * this.size,
                y + this.Jh * this.size,
                this.Jd,
                this.Jc,
                this.Jf,
                this.Je,
                smoothness,
                weight,
                italicSkew,
                shadow ? Integer.MIN_VALUE : (context.IS() ? context.IR() : context.IQ())
            );
    }

    public void a(char prevChar, float kerning) {
        this.Ja.put(prevChar, kerning);
    }

    public float a(char prevChar) {
        Float kerning = this.Ja.get(prevChar);
        return kerning == null ? 0.0F : kerning;
    }
}
