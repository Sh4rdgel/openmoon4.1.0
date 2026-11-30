package org.lwjgl.util.vector;

import java.io.Serializable;
import java.nio.FloatBuffer;

public abstract class Vector implements Serializable, ReadableVector {
    @Override
    public final float length() {
        return (float)Math.sqrt(this.lengthSquared());
    }

    @Override
    public abstract float lengthSquared();

    public abstract Vector load(FloatBuffer buf);

    public abstract Vector negate();

    public final Vector normalise() {
        float len = this.length();
        if (len != 0.0F) {
            float invLen = 1.0F / len;
            return this.scale(invLen);
        } else {
            throw new IllegalStateException("Zero length vector");
        }
    }

    @Override
    public abstract Vector store(FloatBuffer buf);

    public abstract Vector scale(float scale);
}
