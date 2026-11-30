package com.moon.client.misc;

import org.lwjgl.util.vector.Matrix4f;

public class Matrix4f_cdo extends Matrix4f {
    public Matrix4f_cdo(float[] elements) {
        this.m00 = elements[0];
        this.m01 = elements[1];
        this.m02 = elements[2];
        this.m03 = elements[3];
        this.m10 = elements[4];
        this.m11 = elements[5];
        this.m12 = elements[6];
        this.m13 = elements[7];
        this.m20 = elements[8];
        this.m21 = elements[9];
        this.m22 = elements[10];
        this.m23 = elements[11];
        this.m30 = elements[12];
        this.m31 = elements[13];
        this.m32 = elements[14];
        this.m33 = elements[15];
    }

    public Matrix4f_cdo() {
        this.m00 = this.m01 = this.m02 = this.m03 = this.m10 = this.m11 = this.m12 = this.m13 = this.m20 = this.m21 = this.m22 = this.m23 = this.m30 = this.m31 = this.m32 = this.m33 = 0.0F;
    }
}
