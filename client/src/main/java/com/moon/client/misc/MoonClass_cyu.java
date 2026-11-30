package com.moon.client.misc;

public class MoonClass_cyu {
    private int maxX = 18;
    private int maxY = 128;
    private int maxZ = 18;
    private int wn = 0;
    private int wo = 0;
    private int brV = 0;
    private int[][][] brW = null;
    private int[] brX = null;
    private int brY = 0;

    public MoonClass_cyu(int sizeX, int sizeY, int sizeZ) {
        this.maxX = sizeX;
        this.maxY = sizeY;
        this.maxZ = sizeZ;
        this.brW = new int[sizeX][sizeY][sizeZ];
        this.rX();
    }

    public void rX() {
        for (int x = 0; x < this.maxX; x++) {
            int[][] sliceYZ = this.brW[x];

            for (int y = 0; y < this.maxY; y++) {
                int[] rowZ = sliceYZ[y];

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

    public int W(int x, int y, int z) {
        try {
            this.brX = this.brW[x - this.wn][y - this.wo];
            this.brY = z - this.brV;
            return this.brX[this.brY];
        } catch (ArrayIndexOutOfBoundsException exception) {
            exception.printStackTrace();
            return -1;
        }
    }

    public void kC(int value) {
        try {
            this.brX[this.brY] = value;
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}
