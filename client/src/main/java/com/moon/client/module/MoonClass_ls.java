package com.moon.client.module;
import lombok.RequiredArgsConstructor;

import com.moon.client.module.impl.player.ScaffoldWalkModule;
import com.moon.client.util.MoonClass_acl;
import com.moon.client.util.MoonClass_adg;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

@RequiredArgsConstructor
public class MoonClass_ls {
    private static final Minecraft oE = Minecraft.getMinecraft();
    private final ScaffoldWalkModule oF;

    public void a(BlockPos pos, EnumFacing facing) {
        ItemStack heldStack = oE.thePlayer.inventory.getCurrentItem();
        if (oE.thePlayer.itemSearch.a(heldStack)) {
            Vec3 hitVec = this.a(pos, this.oF.ng().getOL().jv());
            if (this.a(heldStack, pos, facing, hitVec)) {
                this.jn();
            }
        }
    }

    public void jm() {
        if (!oE.playerController.getIsHittingBlock()) {
            oE.rightClickDelayTimer = 4;
            boolean shouldProceed = true;
            if (oE.objectMouseOver != null) {
                switch (oE.objectMouseOver.typeOfHit) {
                    case ENTITY:
                        if (oE.playerController.isPlayerRightClickingOnEntity(oE.thePlayer, oE.objectMouseOver.entityHit, oE.objectMouseOver)) {
                            shouldProceed = false;
                        } else if (oE.playerController.interactWithEntitySendPacket(oE.thePlayer, oE.objectMouseOver.entityHit)) {
                            shouldProceed = false;
                        }
                        break;
                    case BLOCK:
                        ItemStack heldStack = oE.thePlayer.inventory.getCurrentItem();
                        int currentSlot = oE.thePlayer.inventory.currentItem;
                        BlockPos targetPos = oE.objectMouseOver.getBlockPos();
                        IBlockState blockState = oE.theWorld.getBlockState(targetPos);
                        if (blockState.getBlock().getMaterial() != Material.air && targetPos.equals(this.oF.nh().getBlockPos())) {
                            int initialStackSize = heldStack != null ? heldStack.stackSize : 0;
                            if (oE.playerController
                                .onPlayerRightClick(oE.thePlayer, oE.theWorld, heldStack, targetPos, oE.objectMouseOver.sideHit, oE.objectMouseOver.hitVec)) {
                                shouldProceed = false;
                                this.jn();
                            }

                            if (heldStack == null) {
                                return;
                            }

                            if (heldStack.stackSize == 0) {
                                oE.thePlayer.inventory.mainInventory[currentSlot] = null;
                            } else if ((heldStack.stackSize != initialStackSize || oE.playerController.isInCreativeMode()) && this.oF.mQ().value()) {
                                oE.entityRenderer.itemRenderer.resetEquippedProgress();
                            }
                        }
                }
            }

            if (oE.objectMouseOver != null && oE.objectMouseOver.typeOfHit == MovingObjectPosition.MovingObjectType.MISS) {
                boolean missHit = true;
            } else {
                boolean nonMissHit = false;
            }
        }
    }

    private Vec3 a(BlockPos pos, MoonClass_adg rotation) {
        MovingObjectPosition rayResult = this.a(rotation);
        Vec3 hitVec;
        if (rayResult == null) {
            hitVec = new Vec3(pos.getX(), pos.getY(), pos.getZ());
        } else {
            hitVec = rayResult.hitVec;
        }

        return hitVec;
    }

    private MovingObjectPosition a(MoonClass_adg rotation) {
        Vec3 eyePos = oE.thePlayer.getPositionEyes(1.0F);
        Vec3 lookVec = MoonClass_acl.t(rotation.x(), rotation.y());
        Vec3 rayEnd = eyePos.add(lookVec.fb(oE.playerController.getBlockReachDistance()));
        return oE.theWorld.rayTraceBlocks(eyePos, rayEnd, false);
    }

    private boolean a(ItemStack heldStack, BlockPos pos, EnumFacing facing, Vec3 hitVec) {
        return oE.playerController.onPlayerRightClick(oE.thePlayer, oE.theWorld, heldStack, pos, facing, hitVec);
    }

    private void jn() {
        this.oF.nj(true);
        if (this.oF.mQ().value()) {
            oE.thePlayer.swingItem();
        } else {
            oE.thePlayer.sendQueue.addToSendQueue(new C0APacketAnimation());
        }
    }
}
