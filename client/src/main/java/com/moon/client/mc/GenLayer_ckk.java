package com.moon.client.mc;

import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

public class GenLayer_ckk extends GenLayer {
    public GenLayer_ckk(long seed, GenLayer parentLayer) {
        super(seed);
        this.parent = parentLayer;
    }

    @Override
    public int[] getInts(int areaX, int areaY, int areaWidth, int areaHeight) {
        int parentX = areaX - 1;
        int parentY = areaY - 1;
        int parentWidth = areaWidth + 2;
        int parentHeight = areaHeight + 2;
        int[] parentInts = this.parent.getInts(parentX, parentY, parentWidth, parentHeight);
        int[] outInts = IntCache.getIntCache(areaWidth * areaHeight);

        for (int y = 0; y < areaHeight; y++) {
            for (int x = 0; x < areaWidth; x++) {
                int northWest = parentInts[x + y * parentWidth];
                int northEast = parentInts[x + 2 + y * parentWidth];
                int southWest = parentInts[x + (y + 2) * parentWidth];
                int southEast = parentInts[x + 2 + (y + 2) * parentWidth];
                int center = parentInts[x + 1 + (y + 1) * parentWidth];
                this.initChunkSeed(x + areaX, y + areaY);
                if (center == 0 && northWest == 0 && northEast == 0 && southWest == 0 && southEast == 0 && this.nextInt(100) == 0) {
                    outInts[x + y * areaWidth] = BiomeGenBase.mushroomIsland.biomeID;
                } else {
                    outInts[x + y * areaWidth] = center;
                }
            }
        }

        return outInts;
    }
}
