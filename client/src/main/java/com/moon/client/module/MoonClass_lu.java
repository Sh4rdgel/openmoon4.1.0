package com.moon.client.module;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.BlockSand;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import net.minecraft.util.Vector3d;

public class MoonClass_lu {
    @Getter
    private final Minecraft oN = Minecraft.getMinecraft();
    @Getter
    private final List<Vector3d> oO = new ArrayList<>();
    @Getter
    private BlockPos blockPos;
    @Getter
    private EnumFacing facing;

    public MoonClass_lu() {
        for (int x = -5; x <= 5; x++) {
            for (int y = 0; y > -3; y--) {
                for (int z = -5; z <= 5; z++) {
                    this.oO.add(new Vector3d(x, y, z));
                }
            }
        }
    }

    public void a(BlockPos targetPos, double maxRange) {
        BlockPos bestPos = null;
        double bestDistance = 2.147483647E9;

        for (Vector3d offset : this.oO) {
            BlockPos candidatePos = targetPos.add(offset.x, offset.y, offset.z);
            Vec3 centerVec = new Vec3(candidatePos.getX() + 0.5F, candidatePos.getY() + 0.5F, candidatePos.getZ() + 0.5F);
            double distance = this.oN.thePlayer.getPositionVector().distanceTo(centerVec);
            Block block = this.oN.theWorld.getBlockState(candidatePos).getBlock();
            if (this.a(block, candidatePos) && distance <= maxRange && distance < bestDistance) {
                bestPos = candidatePos;
                bestDistance = distance;
            }
        }

        if (bestPos != null) {
            EnumFacing placeFacing = EnumFacing.getFacingFromVector(targetPos.getX() - bestPos.getX(), targetPos.getY() - bestPos.getY(), targetPos.getZ() - bestPos.getZ());
            if (placeFacing != null) {
                this.blockPos = bestPos;
                this.facing = placeFacing;
                return;
            }
        }

        this.blockPos = null;
        this.facing = null;
    }

    private boolean a(Block block, BlockPos pos) {
        if (MoonClass_lw.c(block)) {
            return false;
        }

        if (block instanceof BlockFalling) {
            if (!(block instanceof BlockSand)) {
                return false;
            }

            IBlockState belowState = this.oN.theWorld.getBlockState(pos.down(1));
            Block belowBlock = belowState.getBlock();
            return belowBlock.getMaterial() != Material.air && !(belowBlock instanceof BlockFalling);
        } else {
            return block.getMaterial().isToolNotRequired();
        }
    }
}
