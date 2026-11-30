package com.moon.client.render;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.via.MoonClass_qd;
import org.lwjgl.system.MemoryUtil;

public class MoonClass_sf {
    @Accessors(fluent = true)
    @Getter
    @Setter
    public long Ef;
    @Accessors(fluent = true)
    @Getter
    @Setter
    public int oq;
    @Accessors(fluent = true)
    @Getter
    @Setter
    public int capacity;

    public MoonClass_sf(int initialCapacity) {
        this.Ef = MemoryUtil.nmemAlloc(initialCapacity);
        this.capacity = initialCapacity;
    }

    private void uF() {
        int newCapacity = (int)(this.capacity * 1.5F);
        long newAddress = MemoryUtil.nmemRealloc(this.Ef, newCapacity);
        this.capacity = newCapacity;
        this.Ef = newAddress;
    }

    public void Z(int additionalBytes) {
        if (this.capacity - this.oq < additionalBytes) {
            int newCapacity = this.oq + additionalBytes;
            long newAddress = MemoryUtil.nmemRealloc(this.Ef, newCapacity);
            this.capacity = newCapacity;
            this.Ef = newAddress;
        }
    }

    public void uG() {
        MemoryUtil.nmemFree(this.Ef);
    }

    public MoonClass_sf al(float value) {
        while (this.capacity - this.oq < 4) {
            this.uF();
        }

        return this.am(value);
    }

    public MoonClass_sf h(float x, float y) {
        this.al(x).al(y);
        return this;
    }

    public MoonClass_sf h(float x, float y, float z) {
        this.al(x).al(y).al(z);
        return this;
    }

    public MoonClass_sf a(double x, double y, double z) {
        this.al((float)x).al((float)y).al((float)z);
        return this;
    }

    @Deprecated(forRemoval = true)
    public MoonClass_sf b(float x, float y, float width, float height) {
        this.al(x / width).al(y / height);
        return this;
    }

    public MoonClass_sf i(float u, float v) {
        this.al(u).al(v);
        return this;
    }

    public MoonClass_sf aa(int argb) {
        float globalAlpha = MoonClass_qd.getAlpha();
        float red = (argb >> 16 & 0xFF) / 255.0F;
        float green = (argb >> 8 & 0xFF) / 255.0F;
        float blue = (argb & 0xFF) / 255.0F;
        float alpha = (argb >> 24 & 0xFF) / 255.0F * globalAlpha;
        this.al(red).al(green).al(blue).al(alpha);
        return this;
    }

    public MoonClass_sf c(float x, float y, float z, float w) {
        this.al(x).al(y).al(z).al(w);
        return this;
    }

    private MoonClass_sf am(float value) {
        MemoryUtil.memPutFloat(this.Ef + this.oq, value);
        this.oq += 4;
        return this;
    }
}
