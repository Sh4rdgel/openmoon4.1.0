package com.moon.client.misc;

public class MoonClass_czf {
    private int[] bso = null;
    private int position = 0;
    private int bsp = 0;

    public MoonClass_czf(int capacity) {
        this.bso = new int[capacity];
    }

    public void kG(int value) {
        this.bso[this.position] = value;
        this.position++;
        if (this.bsp < this.position) {
            this.bsp = this.position;
        }
    }

    public void ct(int index, int value) {
        this.bso[index] = value;
        if (this.bsp < index) {
            this.bsp = index;
        }
    }

    public void kH(int pos) {
        this.position = pos;
    }

    public void r(int[] values) {
        int length = values.length;

        for (int value : values) {
            this.bso[this.position] = value;
            this.position++;
        }

        if (this.bsp < this.position) {
            this.bsp = this.position;
        }
    }

    public int kI(int index) {
        return this.bso[index];
    }

    public int[] aQx() {
        return this.bso;
    }

    public void clear() {
        this.position = 0;
        this.bsp = 0;
    }

    public int aQy() {
        return this.bsp;
    }

    public int aLL() {
        return this.position;
    }
}
