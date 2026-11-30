package com.moon.client.hud;

import java.util.Arrays;

public class MoonClass_pf implements MoonClass_pg {
    private final int Bx;
    private final byte[] By;
    private int Bz;
    private int BA;
    private int vu;

    public MoonClass_pf(int range) {
        this.Bx = range * 2;
        this.By = new byte[this.Bx * this.Bx * this.Bx / 4];
    }

    @Override
    public void rX() {
        Arrays.fill(this.By, (byte)0);
    }

    @Override
    public void g(int x, int y, int z) {
        this.Bz = x + y * this.Bx + z * this.Bx * this.Bx;
        this.BA = this.Bz / 4;
        this.vu = this.Bz % 4 * 2;
        this.By[this.BA] = (byte)(this.By[this.BA] | 1 << this.vu);
    }

    @Override
    public void h(int x, int y, int z) {
        this.Bz = x + y * this.Bx + z * this.Bx * this.Bx;
        this.BA = this.Bz / 4;
        this.vu = this.Bz % 4 * 2;
        this.By[this.BA] = (byte)(this.By[this.BA] | 1 << this.vu + 1);
    }

    @Override
    public int i(int x, int y, int z) {
        this.Bz = x + y * this.Bx + z * this.Bx * this.Bx;
        this.BA = this.Bz / 4;
        this.vu = this.Bz % 4 * 2;
        return this.By[this.BA] >> this.vu & 3;
    }

    @Override
    public void rY() {
        this.By[this.BA] = (byte)(this.By[this.BA] | 1 << this.vu);
    }

    @Override
    public void rZ() {
        this.By[this.BA] = (byte)(this.By[this.BA] | 1 << this.vu + 1);
    }
}
