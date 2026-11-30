package net.optifine;

import com.google.common.collect.AbstractIterator;
import java.util.Iterator;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3i;

public class BlockPosM extends BlockPos {
    private int mx;
    private int my;
    private int mz;
    private final int level;
    private BlockPosM[] facings;
    private boolean needsUpdate;

    public BlockPosM(int var1, int var2, int var3) {
        this(var1, var2, var3, 0);
    }

    public BlockPosM(double var1, double var3, double var5) {
        this(MathHelper.func_154353_e(var1), MathHelper.func_154353_e(var3), MathHelper.func_154353_e(var5));
    }

    public BlockPosM(int var1, int var2, int var3, int var4) {
        super(0, 0, 0);
        this.mx = var1;
        this.my = var2;
        this.mz = var3;
        this.level = var4;
    }

    @Override
    public int getX() {
        return this.mx;
    }

    @Override
    public int getY() {
        return this.my;
    }

    @Override
    public int getZ() {
        return this.mz;
    }

    public void setXyz(int var1, int var2, int var3) {
        this.mx = var1;
        this.my = var2;
        this.mz = var3;
        this.needsUpdate = true;
    }

    public void setXyz(double var1, double var3, double var5) {
        this.setXyz(MathHelper.func_154353_e(var1), MathHelper.func_154353_e(var3), MathHelper.func_154353_e(var5));
    }

    public BlockPosM set(Vec3i var1) {
        this.setXyz(var1.getX(), var1.getY(), var1.getZ());
        return this;
    }

    public BlockPosM set(int var1, int var2, int var3) {
        this.setXyz(var1, var2, var3);
        return this;
    }

    public BlockPos offsetMutable(EnumFacing var1) {
        return this.offset(var1);
    }

    @Override
    public BlockPos offset(EnumFacing var1) {
        if (this.level <= 0) {
            return super.offset(var1, 1);
        }

        if (this.facings == null) {
            this.facings = new BlockPosM[EnumFacing.VALUES.length];
        }

        if (this.needsUpdate) {
            this.update();
        }

        int var2 = var1.getIndex();
        BlockPosM var3 = this.facings[var2];
        if (var3 == null) {
            int var4 = this.mx + var1.getFrontOffsetX();
            int var5 = this.my + var1.getFrontOffsetY();
            int var6 = this.mz + var1.getFrontOffsetZ();
            var3 = new BlockPosM(var4, var5, var6, this.level - 1);
            this.facings[var2] = var3;
        }

        return var3;
    }

    @Override
    public BlockPos offset(EnumFacing var1, int var2) {
        return var2 == 1 ? this.offset(var1) : super.offset(var1, var2);
    }

    private void update() {
        for (int var1 = 0; var1 < 6; var1++) {
            BlockPosM var2 = this.facings[var1];
            if (var2 != null) {
                EnumFacing var3 = EnumFacing.VALUES[var1];
                int var4 = this.mx + var3.getFrontOffsetX();
                int var5 = this.my + var3.getFrontOffsetY();
                int var6 = this.mz + var3.getFrontOffsetZ();
                var2.setXyz(var4, var5, var6);
            }
        }

        this.needsUpdate = false;
    }

    public BlockPos toImmutable() {
        return new BlockPos(this.mx, this.my, this.mz);
    }

    public static Iterable getAllInBoxMutable(BlockPos from, BlockPos to) {
        final BlockPos var2 = new BlockPos(Math.min(from.getX(), to.getX()), Math.min(from.getY(), to.getY()), Math.min(from.getZ(), to.getZ()));
        final BlockPos var3 = new BlockPos(Math.max(from.getX(), to.getX()), Math.max(from.getY(), to.getY()), Math.max(from.getZ(), to.getZ()));
        return new Iterable() {
            @Override
            public Iterator iterator() {
                return new AbstractIterator() {
                    private BlockPosM theBlockPosM = null;

                    private BlockPosM computeNext0() {
                        if (this.theBlockPosM == null) {
                            this.theBlockPosM = new BlockPosM(var2.getX(), var2.getY(), var2.getZ(), 3);
                            return this.theBlockPosM;
                        }

                        if (this.theBlockPosM.equals(var3)) {
                            return (BlockPosM)this.endOfData();
                        }

                        int var1x = this.theBlockPosM.getX();
                        int var2x = this.theBlockPosM.getY();
                        int var3x = this.theBlockPosM.getZ();
                        if (var1x < var3.getX()) {
                            var1x++;
                        } else if (var2x < var3.getY()) {
                            var1x = var2.getX();
                            var2x++;
                        } else if (var3x < var3.getZ()) {
                            var1x = var2.getX();
                            var2x = var2.getY();
                            var3x++;
                        }

                        this.theBlockPosM.setXyz(var1x, var2x, var3x);
                        return this.theBlockPosM;
                    }

                    @Override
                    protected Object computeNext() {
                        return this.computeNext0();
                    }
                };
            }
        };
    }
}
