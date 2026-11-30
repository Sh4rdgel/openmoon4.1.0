package com.moon.client.hud;

import com.moon.client.util.MoonClass_adh;
import java.util.Arrays;
import java.util.BitSet;
import net.minecraft.client.Minecraft;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;

public class MoonClass_pe {
    private static final Minecraft Bg = Minecraft.getMinecraft();
    private static final int Bh = 1;
    private static final int Bi = 2;
    private static final int Bj = 4;
    private static final int Bk = 8;
    private static final int Bl = 16;
    private static final int Bm = 32;
    private final int Bn;
    private final double Bo;
    private final MoonClass_pg Bp;
    private final BitSet Bq = new BitSet();
    private final MoonClass_adh[] Br = new MoonClass_adh[15];
    private final MoonClass_adh Bs = new MoonClass_adh(0.0, 0.0, 0.0);
    private final int[] Bt = new int[3];
    private final boolean[] Bu = new boolean[14];
    private boolean Bv = false;
    private final int[] Bw = new int[3];

    public MoonClass_pe(int range) {
        this(range, new MoonClass_pf(range), 0.1);
    }

    public MoonClass_pe(int range, MoonClass_pg cache, double expand) {
        this.Bn = range;
        this.Bp = cache;
        this.Bo = expand;

        for (int i = 0; i < this.Br.length; i++) {
            this.Br[i] = new MoonClass_adh(0.0, 0.0, 0.0);
        }
    }

    public boolean a(MoonClass_adh aabbMin, MoonClass_adh aabbMax, MoonClass_adh cameraPos) {
        try {
            int maxX = MathHelper.func_154353_e(aabbMax.x + this.Bo);
            int maxY = MathHelper.func_154353_e(aabbMax.y + this.Bo);
            int maxZ = MathHelper.func_154353_e(aabbMax.z + this.Bo);
            int minX = MathHelper.func_154353_e(aabbMin.x - this.Bo);
            int minY = MathHelper.func_154353_e(aabbMin.y - this.Bo);
            int minZ = MathHelper.func_154353_e(aabbMin.z - this.Bo);
            this.Bt[0] = MathHelper.func_154353_e(cameraPos.x);
            this.Bt[1] = MathHelper.func_154353_e(cameraPos.y);
            this.Bt[2] = MathHelper.func_154353_e(cameraPos.z);
            MoonClass_pe.InsideType relX = MoonClass_pe.InsideType.from(minX, maxX, this.Bt[0]);
            MoonClass_pe.InsideType relY = MoonClass_pe.InsideType.from(minY, maxY, this.Bt[1]);
            MoonClass_pe.InsideType relZ = MoonClass_pe.InsideType.from(minZ, maxZ, this.Bt[2]);
            if (relX == MoonClass_pe.InsideType.INSIDE && relY == MoonClass_pe.InsideType.INSIDE && relZ == MoonClass_pe.InsideType.INSIDE) {
                return true;
            }

            this.Bq.clear();
            int cellIndex = 0;

            for (int checkX = minX; checkX <= maxX; checkX++) {
                for (int checkY = minY; checkY <= maxY; checkY++) {
                    for (int checkZ = minZ; checkZ <= maxZ; checkZ++) {
                        int cachedState = this.f(checkX, checkY, checkZ);
                        if (cachedState == 1) {
                            return true;
                        }

                        if (cachedState != 0) {
                            this.Bq.set(cellIndex);
                        }

                        cellIndex++;
                    }
                }
            }

            this.Bv = false;
            cellIndex = 0;

            for (int rayX = minX; rayX <= maxX; rayX++) {
                byte visibleMaskX = 0;
                byte edgeMaskX = 0;
                edgeMaskX = (byte)(edgeMaskX | (rayX == minX ? 1 : 0));
                edgeMaskX = (byte)(edgeMaskX | (rayX == maxX ? 2 : 0));
                visibleMaskX = (byte)(visibleMaskX | (rayX == minX && relX == MoonClass_pe.InsideType.POSITIVE ? 1 : 0));
                visibleMaskX = (byte)(visibleMaskX | (rayX == maxX && relX == MoonClass_pe.InsideType.NEGATIVE ? 2 : 0));

                for (int rayY = minY; rayY <= maxY; rayY++) {
                    byte edgeMaskXY = edgeMaskX;
                    byte visibleMaskXY = visibleMaskX;
                    edgeMaskXY = (byte)(edgeMaskXY | (rayY == minY ? 4 : 0));
                    edgeMaskXY = (byte)(edgeMaskXY | (rayY == maxY ? 8 : 0));
                    visibleMaskXY = (byte)(visibleMaskXY | (rayY == minY && relY == MoonClass_pe.InsideType.POSITIVE ? 4 : 0));
                    visibleMaskXY = (byte)(visibleMaskXY | (rayY == maxY && relY == MoonClass_pe.InsideType.NEGATIVE ? 8 : 0));

                    for (int rayZ = minZ; rayZ <= maxZ; rayZ++) {
                        byte edgeMask = edgeMaskXY;
                        byte visibleMask = visibleMaskXY;
                        edgeMask = (byte)(edgeMask | (rayZ == minZ ? 16 : 0));
                        edgeMask = (byte)(edgeMask | (rayZ == maxZ ? 32 : 0));
                        visibleMask = (byte)(visibleMask | (rayZ == minZ && relZ == MoonClass_pe.InsideType.POSITIVE ? 16 : 0));
                        visibleMask = (byte)(visibleMask | (rayZ == maxZ && relZ == MoonClass_pe.InsideType.NEGATIVE ? 32 : 0));
                        if (this.Bq.get(cellIndex)) {
                            cellIndex++;
                        } else {
                            if (visibleMask != 0) {
                                this.Bs.f(rayX, rayY, rayZ);
                                if (this.a(cameraPos, this.Bs, edgeMask, visibleMask)) {
                                    return true;
                                }
                            }

                            cellIndex++;
                        }
                    }
                }
            }

            return false;
        } catch (Throwable throwable) {
            throwable.printStackTrace();
            return true;
        }
    }

    private boolean a(MoonClass_adh cameraPos, MoonClass_adh blockPos, byte edgeMask, byte visibleMask) {
        int targetCount = 0;
        Arrays.fill(this.Bu, false);
        if ((visibleMask & 1) == 1) {
            this.Bu[0] = true;
            if ((edgeMask & -2) != 0) {
                this.Bu[1] = true;
                this.Bu[4] = true;
                this.Bu[5] = true;
            }

            this.Bu[8] = true;
        }

        if ((visibleMask & 4) == 4) {
            this.Bu[0] = true;
            if ((edgeMask & -5) != 0) {
                this.Bu[3] = true;
                this.Bu[4] = true;
                this.Bu[7] = true;
            }

            this.Bu[9] = true;
        }

        if ((visibleMask & 16) == 16) {
            this.Bu[0] = true;
            if ((edgeMask & -17) != 0) {
                this.Bu[1] = true;
                this.Bu[4] = true;
                this.Bu[5] = true;
            }

            this.Bu[10] = true;
        }

        if ((visibleMask & 2) == 2) {
            this.Bu[4] = true;
            if ((edgeMask & -3) != 0) {
                this.Bu[5] = true;
                this.Bu[6] = true;
                this.Bu[7] = true;
            }

            this.Bu[11] = true;
        }

        if ((visibleMask & 8) == 8) {
            this.Bu[1] = true;
            if ((edgeMask & -9) != 0) {
                this.Bu[2] = true;
                this.Bu[5] = true;
                this.Bu[6] = true;
            }

            this.Bu[12] = true;
        }

        if ((visibleMask & 32) == 32) {
            this.Bu[2] = true;
            if ((edgeMask & -33) != 0) {
                this.Bu[3] = true;
                this.Bu[6] = true;
                this.Bu[7] = true;
            }

            this.Bu[13] = true;
        }

        if (this.Bu[0]) {
            this.Br[targetCount++].a(blockPos, 0.05, 0.05, 0.05);
        }

        if (this.Bu[1]) {
            this.Br[targetCount++].a(blockPos, 0.05, 0.95, 0.05);
        }

        if (this.Bu[2]) {
            this.Br[targetCount++].a(blockPos, 0.05, 0.95, 0.95);
        }

        if (this.Bu[3]) {
            this.Br[targetCount++].a(blockPos, 0.05, 0.05, 0.95);
        }

        if (this.Bu[4]) {
            this.Br[targetCount++].a(blockPos, 0.95, 0.05, 0.05);
        }

        if (this.Bu[5]) {
            this.Br[targetCount++].a(blockPos, 0.95, 0.95, 0.05);
        }

        if (this.Bu[6]) {
            this.Br[targetCount++].a(blockPos, 0.95, 0.95, 0.95);
        }

        if (this.Bu[7]) {
            this.Br[targetCount++].a(blockPos, 0.95, 0.05, 0.95);
        }

        if (this.Bu[8]) {
            this.Br[targetCount++].a(blockPos, 0.05, 0.5, 0.5);
        }

        if (this.Bu[9]) {
            this.Br[targetCount++].a(blockPos, 0.5, 0.05, 0.5);
        }

        if (this.Bu[10]) {
            this.Br[targetCount++].a(blockPos, 0.5, 0.5, 0.05);
        }

        if (this.Bu[11]) {
            this.Br[targetCount++].a(blockPos, 0.95, 0.5, 0.5);
        }

        if (this.Bu[12]) {
            this.Br[targetCount++].a(blockPos, 0.5, 0.95, 0.5);
        }

        if (this.Bu[13]) {
            this.Br[targetCount++].a(blockPos, 0.5, 0.5, 0.95);
        }

        return this.a(cameraPos, this.Br, targetCount);
    }

    private boolean a(int[] blockCoords, MoonClass_adh rayOrigin, MoonClass_adh rayDir) {
        MoonClass_adh invDir = new MoonClass_adh(1.0, 1.0, 1.0).d(rayDir);
        double tx1 = (blockCoords[0] - rayOrigin.x) * invDir.x;
        double tx2 = (blockCoords[0] + 1 - rayOrigin.x) * invDir.x;
        double ty1 = (blockCoords[1] - rayOrigin.y) * invDir.y;
        double ty2 = (blockCoords[1] + 1 - rayOrigin.y) * invDir.y;
        double tz1 = (blockCoords[2] - rayOrigin.z) * invDir.z;
        double tz2 = (blockCoords[2] + 1 - rayOrigin.z) * invDir.z;
        double tMin = Math.max(Math.max(Math.min(tx1, tx2), Math.min(ty1, ty2)), Math.min(tz1, tz2));
        double tMax = Math.min(Math.min(Math.max(tx1, tx2), Math.max(ty1, ty2)), Math.max(tz1, tz2));
        return tMax > 0.0 ? false : !(tMin > tMax);
    }

    private boolean a(MoonClass_adh cameraPos, MoonClass_adh[] targets, int targetCount) {
        int startX = this.Bt[0];
        int startY = this.Bt[1];
        int startZ = this.Bt[2];

        for (int i = 0; i < targetCount; i++) {
            MoonClass_adh target = targets[i];
            double diffX = cameraPos.x - target.getX();
            double diffY = cameraPos.y - target.getY();
            double diffZ = cameraPos.z - target.getZ();
            if (!this.Bv || !this.a(this.Bw, cameraPos, new MoonClass_adh(diffX, diffY, diffZ).Fc())) {
                double absX = Math.abs(diffX);
                double absY = Math.abs(diffY);
                double absZ = Math.abs(diffZ);
                double tDeltaX = 1.0 / absX;
                double tDeltaY = 1.0 / absY;
                double tDeltaZ = 1.0 / absZ;
                int steps = 1;
                byte stepX;
                double tNextX;
                if (absX == 0.0) {
                    stepX = 0;
                    tNextX = tDeltaX;
                } else if (target.x > cameraPos.x) {
                    stepX = 1;
                    steps += MathHelper.func_154353_e(target.x) - startX;
                    tNextX = (float)((startX + 1 - cameraPos.x) * tDeltaX);
                } else {
                    stepX = -1;
                    steps += startX - MathHelper.func_154353_e(target.x);
                    tNextX = (float)((cameraPos.x - startX) * tDeltaX);
                }

                byte stepY;
                double tNextY;
                if (absY == 0.0) {
                    stepY = 0;
                    tNextY = tDeltaY;
                } else if (target.y > cameraPos.y) {
                    stepY = 1;
                    steps += MathHelper.func_154353_e(target.y) - startY;
                    tNextY = (float)((startY + 1 - cameraPos.y) * tDeltaY);
                } else {
                    stepY = -1;
                    steps += startY - MathHelper.func_154353_e(target.y);
                    tNextY = (float)((cameraPos.y - startY) * tDeltaY);
                }

                byte stepZ;
                double tNextZ;
                if (absZ == 0.0) {
                    stepZ = 0;
                    tNextZ = tDeltaZ;
                } else if (target.z > cameraPos.z) {
                    stepZ = 1;
                    steps += MathHelper.func_154353_e(target.z) - startZ;
                    tNextZ = (float)((startZ + 1 - cameraPos.z) * tDeltaZ);
                } else {
                    stepZ = -1;
                    steps += startZ - MathHelper.func_154353_e(target.z);
                    tNextZ = (float)((cameraPos.z - startZ) * tDeltaZ);
                }

                boolean visible = this.a(cameraPos, startX, startY, startZ, tDeltaX, tDeltaY, tDeltaZ, steps, stepX, stepY, stepZ, tNextY, tNextX, tNextZ);
                if (visible) {
                    this.a(targets[0], true);
                    return true;
                }

                this.Bv = true;
            }
        }

        this.a(targets[0], false);
        return false;
    }

    private boolean a(
        MoonClass_adh cameraPos,
        int x,
        int y,
        int z,
        double tDeltaX,
        double tDeltaY,
        double tDeltaZ,
        int steps,
        int stepX,
        int stepY,
        int stepZ,
        double tNextY,
        double tNextX,
        double tNextZ
    ) {
        while (steps > 1) {
            int cachedState = this.f(x, y, z);
            if (cachedState == 2) {
                this.Bw[0] = x;
                this.Bw[1] = y;
                this.Bw[2] = z;
                return false;
            }

            if (cachedState == 0) {
                int chunkX = x >> 4;
                int chunkZ = z >> 4;
                if (Bg.theWorld == null) {
                    return false;
                }

                BlockPos blockPos = new BlockPos(x, y, z);
                if (Bg.theWorld.getBlockState(blockPos).getBlock().isFullBlock()) {
                    this.Bp.rZ();
                    this.Bw[0] = x;
                    this.Bw[1] = y;
                    this.Bw[2] = z;
                    return false;
                }

                this.Bp.rY();
            }

            if (tNextY < tNextX && tNextY < tNextZ) {
                y += stepY;
                tNextY += tDeltaY;
            } else if (tNextX < tNextY && tNextX < tNextZ) {
                x += stepX;
                tNextX += tDeltaX;
            } else {
                z += stepZ;
                tNextZ += tDeltaZ;
            }

            steps--;
        }

        return true;
    }

    private int f(int x, int y, int z) {
        x -= this.Bt[0];
        y -= this.Bt[1];
        z -= this.Bt[2];
        return Math.abs(x) <= this.Bn - 2 && Math.abs(y) <= this.Bn - 2 && Math.abs(z) <= this.Bn - 2
            ? this.Bp.i(x + this.Bn, y + this.Bn, z + this.Bn)
            : -1;
    }

    private void a(int x, int y, int z, boolean visible) {
        int cacheX = x - this.Bt[0] + this.Bn;
        int cacheY = y - this.Bt[1] + this.Bn;
        int cacheZ = z - this.Bt[2] + this.Bn;
        if (visible) {
            this.Bp.g(cacheX, cacheY, cacheZ);
        } else {
            this.Bp.h(cacheX, cacheY, cacheZ);
        }
    }

    private void a(MoonClass_adh pos, boolean visible) {
        int cacheX = MathHelper.func_154353_e(pos.x) - this.Bt[0] + this.Bn;
        int cacheY = MathHelper.func_154353_e(pos.y) - this.Bt[1] + this.Bn;
        int cacheZ = MathHelper.func_154353_e(pos.z) - this.Bt[2] + this.Bn;
        if (visible) {
            this.Bp.g(cacheX, cacheY, cacheZ);
        } else {
            this.Bp.h(cacheX, cacheY, cacheZ);
        }
    }

    public void rX() {
        this.Bp.rX();
    }

    private enum InsideType {
        INSIDE,
        POSITIVE,
        NEGATIVE;

        public static MoonClass_pe.InsideType from(int min, int max, int point) {
            if (max > point && min > point) {
                return POSITIVE;
            } else {
                return min < point && max < point ? NEGATIVE : INSIDE;
            }
        }
    }
}
