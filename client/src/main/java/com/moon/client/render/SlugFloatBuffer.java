package com.moon.client.render;

import java.util.Arrays;
import lombok.Generated;

public class SlugFloatBuffer {
    private float[] Kg = new float[4096];
    private int size;

    public int e(float x, float y, float z, float w) {
        if (this.size + 4 > this.Kg.length) {
            this.Kg = Arrays.copyOf(this.Kg, this.Kg.length * 2);
        }

        int texelIndex = this.size / 4;
        this.Kg[this.size++] = x;
        this.Kg[this.size++] = y;
        this.Kg[this.size++] = z;
        this.Kg[this.size++] = w;
        return texelIndex;
    }

    public void a(int texelIndex, float x, float y, float z, float w) {
        int offset = texelIndex * 4;
        this.Kg[offset] = x;
        this.Kg[offset + 1] = y;
        this.Kg[offset + 2] = z;
        this.Kg[offset + 3] = w;
    }

    public int a(SlugFloatBuffer other) {
        int startTexel = this.wE();
        if (this.size + other.size > this.Kg.length) {
            this.Kg = Arrays.copyOf(this.Kg, Math.max(this.Kg.length * 2, this.size + other.size));
        }

        System.arraycopy(other.Kg, 0, this.Kg, this.size, other.size);
        this.size = this.size + other.size;
        return startTexel;
    }

    public int wE() {
        return this.size / 4;
    }

    public int size() {
        return this.size;
    }

    @Generated
    public float[] wF() {
        return this.Kg;
    }
}
