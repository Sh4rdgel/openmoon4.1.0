package com.moon.client.mc;

import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

public class GenLayer_cko extends GenLayer {
    public GenLayer_cko(long seed, GenLayer parent) {
        super(seed);
        this.parent = parent;
    }

    @Override
    public int[] getInts(int areaX, int areaY, int areaWidth, int areaHeight) {
        int parentX = areaX - 1;
        int parentY = areaY - 1;
        int parentWidth = areaWidth + 2;
        int parentHeight = areaHeight + 2;
        int[] parentInts = this.parent.getInts(parentX, parentY, parentWidth, parentHeight);
        int[] resultInts = IntCache.getIntCache(areaWidth * areaHeight);

        for (int y = 0; y < areaHeight; y++) {
            for (int x = 0; x < areaWidth; x++) {
                int northBiome = parentInts[x + 1 + (y + 1 - 1) * (areaWidth + 2)];
                int eastBiome = parentInts[x + 1 + 1 + (y + 1) * (areaWidth + 2)];
                int westBiome = parentInts[x + 1 - 1 + (y + 1) * (areaWidth + 2)];
                int southBiome = parentInts[x + 1 + (y + 1 + 1) * (areaWidth + 2)];
                int centerBiome = parentInts[x + 1 + (y + 1) * parentWidth];
                int oceanNeighbors = 0;
                if (northBiome == 0) {
                    oceanNeighbors++;
                }

                if (eastBiome == 0) {
                    oceanNeighbors++;
                }

                if (westBiome == 0) {
                    oceanNeighbors++;
                }

                if (southBiome == 0) {
                    oceanNeighbors++;
                }

                if (centerBiome == 0 && oceanNeighbors > 3) {
                    resultInts[x + y * areaWidth] = BiomeGenBase.deepOcean.biomeID;
                } else {
                    resultInts[x + y * areaWidth] = centerBiome;
                }
            }
        }

        return resultInts;
    }
}
