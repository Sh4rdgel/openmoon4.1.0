package com.moon.client.misc;

public class MoonClass_cyv {
    private int maxX = 18;
    private int maxY = 128;
    private int maxZ = 18;
    private int wn = 0;
    private int wo = 0;
    private int brV = 0;
    private byte[][][] brZ = null;
    private byte[] bsa = null;
    private int brY = 0;

    public MoonClass_cyv(int sizeX, int sizeY, int sizeZ) {
        this.maxX = sizeX;
        this.maxY = sizeY;
        this.maxZ = sizeZ;
        this.brZ = new byte[sizeX][sizeY][sizeZ];
        this.rX();
    }

    public void rX() {
        for (int x = 0; x < this.maxX; x++) {
            byte[][] sliceYZ = this.brZ[x];

            for (int y = 0; y < this.maxY; y++) {
                byte[] rowZ = sliceYZ[y];

                for (int z = 0; z < this.maxZ; z++) {
                    rowZ[z] = -1;
                }
            }
        }
    }

    public void ad(int offsetX, int offsetY, int offsetZ) {
        this.wn = offsetX;
        this.wo = offsetY;
        this.brV = offsetZ;
        this.rX();
    }

    public byte ar(int x, int y, int z) {
        try {
            this.bsa = this.brZ[x - this.wn][y - this.wo];
            this.brY = z - this.brV;
            return this.bsa[this.brY];
        } catch (ArrayIndexOutOfBoundsException exception) {
            exception.printStackTrace();
            return -1;
        }
    }

    public void c(byte value) {
        try {
            this.bsa[this.brY] = value;
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}
