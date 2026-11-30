package com.moon.client.misc;

import net.minecraft.src.Config;

public class MoonClass_cyz {
    private final Object[] bsh;
    private int bsi = 0;

    public MoonClass_cyz(Object[] elements) {
        this.bsh = (Object[])elements.clone();
    }

    public MoonClass_cyz(Object first, Object second) {
        this(new Object[]{first, second});
    }

    public MoonClass_cyz(Object first, Object second, Object third) {
        this(new Object[]{first, second, third});
    }

    @Override
    public int hashCode() {
        if (this.bsi == 0) {
            this.bsi = 7;

            for (Object element : this.bsh) {
                if (element != null) {
                    this.bsi = 31 * this.bsi + element.hashCode();
                }
            }
        }

        return this.bsi;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }

        if (obj == this) {
            return true;
        }

        if (obj instanceof MoonClass_cyz other) {
            Object[] otherElements = other.aQu();
            if (otherElements.length != this.bsh.length) {
                return false;
            }

            for (int i = 0; i < this.bsh.length; i++) {
                if (!d(this.bsh[i], otherElements[i])) {
                    return false;
                }
            }

            return true;
        } else {
            return false;
        }
    }

    private static boolean d(Object first, Object second) {
        return first == second || first != null && first.equals(second);
    }

    private Object[] aQu() {
        return this.bsh;
    }

    public Object[] aQv() {
        return (Object[])this.bsh.clone();
    }

    @Override
    public String toString() {
        return "[" + Config.arrayToString(this.bsh) + "]";
    }
}
