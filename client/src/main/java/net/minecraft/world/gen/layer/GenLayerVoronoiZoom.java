package net.minecraft.world.gen.layer;

public class GenLayerVoronoiZoom extends GenLayer {
    public GenLayerVoronoiZoom(long p_i2133_1_, GenLayer p_i2133_3_) {
        super(p_i2133_1_);
        super.parent = p_i2133_3_;
    }

    @Override
    public int[] getInts(int areaX, int areaY, int areaWidth, int areaHeight) {
        areaX -= 2;
        areaY -= 2;
        int i = areaX >> 2;
        int j = areaY >> 2;
        int k = (areaWidth >> 2) + 2;
        int l = (areaHeight >> 2) + 2;
        int[] aint = this.parent.getInts(i, j, k, l);
        int i1 = k - 1 << 2;
        int j1 = l - 1 << 2;
        int[] aint1 = IntCache.getIntCache(i1 * j1);

        for (int k1 = 0; k1 < l - 1; k1++) {
            int l1 = 0;
            int i2 = aint[l1 + k1 * k];
            int k2 = aint[l1 + (k1 + 1) * k];

            while (l1 < k - 1) {
                double d0 = 3.6;
                this.initChunkSeed((long)l1 + i << 2, (long)k1 + j << 2);
                double d9 = (this.nextInt(1024) / 1024.0 - 0.5) * 3.6;
                double d10 = (this.nextInt(1024) / 1024.0 - 0.5) * 3.6;
                this.initChunkSeed((long)l1 + i + 1L << 2, (long)k1 + j << 2);
                double d11 = (this.nextInt(1024) / 1024.0 - 0.5) * 3.6 + 4.0;
                double d12 = (this.nextInt(1024) / 1024.0 - 0.5) * 3.6;
                this.initChunkSeed((long)l1 + i << 2, (long)k1 + j + 1L << 2);
                double d1 = (this.nextInt(1024) / 1024.0 - 0.5) * 3.6;
                double d2 = (this.nextInt(1024) / 1024.0 - 0.5) * 3.6 + 4.0;
                this.initChunkSeed((long)l1 + i + 1L << 2, (long)k1 + j + 1L << 2);
                double d3 = (this.nextInt(1024) / 1024.0 - 0.5) * 3.6 + 4.0;
                double d4 = (this.nextInt(1024) / 1024.0 - 0.5) * 3.6 + 4.0;
                int l2 = aint[l1 + 1 + k1 * k] & 0xFF;
                int j3 = aint[l1 + 1 + (k1 + 1) * k] & 0xFF;

                for (int i3 = 0; i3 < 4; i3++) {
                    int outIndex = ((k1 << 2) + i3) * i1 + (l1 << 2);

                    for (int k3 = 0; k3 < 4; k3++) {
                        double d5 = (i3 - d10) * (i3 - d10) + (k3 - d9) * (k3 - d9);
                        double d6 = (i3 - d12) * (i3 - d12) + (k3 - d11) * (k3 - d11);
                        double d7 = (i3 - d2) * (i3 - d2) + (k3 - d1) * (k3 - d1);
                        double d8 = (i3 - d4) * (i3 - d4) + (k3 - d3) * (k3 - d3);
                        if (d5 < d6 && d5 < d7 && d5 < d8) {
                            aint1[outIndex++] = i2;
                        } else if (d6 < d5 && d6 < d7 && d6 < d8) {
                            aint1[outIndex++] = l2;
                        } else if (d7 < d5 && d7 < d6 && d7 < d8) {
                            aint1[outIndex++] = k2;
                        } else {
                            aint1[outIndex++] = j3;
                        }
                    }
                }

                i2 = l2;
                k2 = j3;
                l1++;
            }
        }

        int[] aint2 = IntCache.getIntCache(areaWidth * areaHeight);

        for (int l3 = 0; l3 < areaHeight; l3++) {
            System.arraycopy(aint1, (l3 + (areaY & 3)) * i1 + (areaX & 3), aint2, l3 * areaWidth, areaWidth);
        }

        return aint2;
    }
}
