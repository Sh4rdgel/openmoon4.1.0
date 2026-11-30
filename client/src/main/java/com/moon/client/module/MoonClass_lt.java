package com.moon.client.module;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import com.moon.client.module.impl.player.ScaffoldWalkModule;
import com.moon.client.util.MoonClass_acl;
import com.moon.client.util.MoonClass_act;
import com.moon.client.util.MoonClass_adg;
import com.moon.client.util.Vec3f;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

@RequiredArgsConstructor
public class MoonClass_lt {
    private static final List<float[]> oH = new ArrayList<>();
    private static final Minecraft oI = Minecraft.getMinecraft();
    private static final double oJ = 1.61803398875;
    @Getter
    private final ScaffoldWalkModule oK;
    @Getter
    private final MoonClass_lv oL = new MoonClass_lv();

    public void dW() {
        this.oL.d(oI.thePlayer.rotationYaw, oI.thePlayer.rotationPitch);
        boolean rotateBackwards = this.oK.mY_2().value();
        this.oL.f(rotateBackwards ? oI.thePlayer.rotationYaw - 180.0F : oI.thePlayer.rotationYaw, rotateBackwards ? 84.0F : oI.thePlayer.rotationPitch);
    }

    public void disable() {
    }

    public boolean b(BlockPos blockPos, EnumFacing facing) {
        return this.a(blockPos, facing, this.oL.jv().x(), this.oL.jv().y(), 4.5F);
    }

    private boolean a(BlockPos blockPos, EnumFacing facing, float yaw, float pitch, float range) {
        MovingObjectPosition hitResult = MoonClass_act.h(yaw, pitch, range, 1.0F);
        return hitResult != null && hitResult.getBlockPos() != null && hitResult.sideHit != null && hitResult.getBlockPos().equals(blockPos) && hitResult.sideHit == facing;
    }

    private void a(EnumFacing facing, Vec3 eyePos, Vec3f targetVec) {
        if (Math.abs(targetVec.z() - eyePos.zCoord) <= 0.5 && facing.getAxis() == EnumFacing.Axis.X) {
            eyePos.zCoord = targetVec.z();
        }

        if (Math.abs(targetVec.x() - eyePos.xCoord) <= 0.5 && facing.getAxis() == EnumFacing.Axis.Z) {
            eyePos.xCoord = targetVec.x();
        }
    }

    public void c(BlockPos blockPos, EnumFacing facing) {
        MoonClass_adg savedRotation = this.oL.jw().clone();
        Vec3 eyePos = oI.thePlayer.getPositionEyes(1.0F);
        float offsetY = facing.getFrontOffsetY() * 0.5F + 0.5F;
        Vec3f hitVec = Vec3f.center(blockPos).add(facing.getFrontOffsetX() * 0.5F, offsetY, facing.getFrontOffsetZ() * 0.5F);
        if (this.getOK().nb().value()) {
            this.a(facing, eyePos, hitVec);
        }

        Vec3f eyeVec = new Vec3f((float)eyePos.xCoord, (float)eyePos.yCoord, (float)eyePos.zCoord);
        float[] baseRotations = MoonClass_acl.b(eyeVec, hitVec);
        this.oL.e(baseRotations[0], baseRotations[1]);
        float baseYaw = this.oL.ju().x();
        label150:
        switch ((ScaffoldWalkModule.CalculatedType)this.oK.ne().value()) {
            case BRUTEFORCE:
                for (float[] bruteOffset : oH) {
                    float bruteYaw = baseYaw + bruteOffset[0];
                    float brutePitch = MathHelper.clamp_float(this.oL.ju().y() + bruteOffset[1], -90.0F, 90.0F);
                    boolean bruteHit = this.a(blockPos, facing, bruteYaw, brutePitch, 4.5F);
                    if (bruteHit) {
                        this.oL.e(bruteYaw, brutePitch);
                        break;
                    }
                }
                break;
            case BACKWARDS:
                this.oL.w(oI.thePlayer.rotationYaw - 180.0F);

                for (float backwardsPitch = 65.0F; backwardsPitch <= 84.0F; backwardsPitch = (float)(backwardsPitch + 0.005)) {
                    boolean backwardsHit = this.a(blockPos, facing, this.oL.jw().x(), backwardsPitch, 4.5F);
                    if (backwardsHit) {
                        this.oL.v(backwardsPitch);
                        break label150;
                    }
                }
                break;
            case STATIC:
                float strafeInput = 0.0F;
                float forwardInput = 0.0F;
                if (oI.gameSettings.keyBindForward.isKeyDown()) {
                    forwardInput++;
                }

                if (oI.gameSettings.keyBindBack.isKeyDown()) {
                    forwardInput--;
                }

                if (oI.gameSettings.keyBindLeft.isKeyDown()) {
                    strafeInput++;
                }

                if (oI.gameSettings.keyBindRight.isKeyDown()) {
                    strafeInput--;
                }

                float playerYaw = oI.thePlayer.rotationYaw;
                float moveAngle = playerYaw - 180.0F * (forwardInput == 0.0F ? 1.0F : Math.max(forwardInput, 0.0F)) + 90.0F * strafeInput / (forwardInput != 0.0F ? 2.0F * forwardInput : 1.0F);
                float wrappedPlayerYaw = oI.thePlayer.rotationYaw % 360.0F;
                float yawDelta = MathHelper.wrapAngleTo180_float(wrappedPlayerYaw - moveAngle);
                this.oL.w(oI.thePlayer.rotationYaw + yawDelta);

                for (float staticPitch = 65.0F; staticPitch <= 84.0F; staticPitch = (float)(staticPitch + 0.005)) {
                    boolean staticHit = this.a(blockPos, facing, this.oL.jw().x(), staticPitch, 4.5F);
                    if (staticHit) {
                        this.oL.v(staticPitch);
                        break label150;
                    }
                }
                break;
            case ECONOMIC:
                float bestDelta = Float.MAX_VALUE;
                float bestYaw = 0.0F;
                boolean foundYaw = false;

                for (float[] ecoOffset : oH) {
                    float candidateYaw = baseYaw + ecoOffset[0];
                    float candidatePitch = MathHelper.clamp_float(this.oL.ju().y() + ecoOffset[1], -90.0F, 90.0F);
                    boolean candidateHit = this.a(blockPos, facing, candidateYaw, candidatePitch, 4.5F);
                    if (candidateHit) {
                        float yawDiff = Math.abs(MathHelper.wrapAngleTo180_float(candidateYaw - (oI.thePlayer.rotationYaw - 180.0F)));
                        if (yawDiff < bestDelta) {
                            foundYaw = true;
                            bestYaw = candidateYaw;
                            bestDelta = yawDiff;
                            if (yawDiff <= 1.0F) {
                                break;
                            }
                        }
                    }
                }

                if (bestDelta > 5.0F) {
                    for (float[] fallbackOffset : oH) {
                        float fallbackYaw = baseYaw + fallbackOffset[0];
                        float fallbackPitch = MathHelper.clamp_float(this.oL.ju().y() + fallbackOffset[1], -90.0F, 90.0F);
                        boolean fallbackHit = this.a(blockPos, facing, fallbackYaw, fallbackPitch, 4.5F);
                        if (fallbackHit) {
                            float fallbackDiff = Math.abs(MathHelper.wrapAngleTo180_float(fallbackYaw - baseYaw));
                            if (fallbackDiff < bestDelta) {
                                foundYaw = true;
                                bestYaw = fallbackYaw;
                                bestDelta = fallbackDiff;
                                if (fallbackDiff <= 1.0F) {
                                    break;
                                }
                            }
                        }
                    }
                }

                if (foundYaw) {
                    bestDelta = Float.MAX_VALUE;
                    float bestPitch = this.oL.ju().y();
                    boolean foundPitch = false;

                    for (float[] pitchOffset : oH) {
                        float refinedPitch = MathHelper.clamp_float(this.oL.ju().y() + pitchOffset[1], -90.0F, 90.0F);
                        MovingObjectPosition hitResult = MoonClass_act.h(bestYaw, refinedPitch, 4.5F, 1.0F);
                        if (hitResult != null
                            && hitResult.getBlockPos() != null
                            && hitResult.sideHit != null
                            && hitResult.getBlockPos().equals(blockPos)
                            && hitResult.sideHit == facing
                            && refinedPitch < bestDelta) {
                            foundPitch = true;
                            bestPitch = refinedPitch;
                            bestDelta = refinedPitch;
                            if (refinedPitch <= 81.0F) {
                                break;
                            }
                        }
                    }

                    if (foundPitch) {
                        this.oL.e(bestYaw, bestPitch);
                    }
                }
        }

        boolean keepCurrent = this.oK.na().value() && this.a(blockPos, facing, this.oL.jv().x(), this.oL.jv().y(), 4.5F);
        if (keepCurrent) {
            this.oL.e(this.oL.jv().x(), this.oL.jv().y());
        }
    }

    private float a(float currentAngle, float targetAngle, float maxStep) {
        float delta = MathHelper.wrapAngleTo180_float(targetAngle - currentAngle);
        if (delta > maxStep) {
            delta = maxStep;
        }

        if (delta < -maxStep) {
            delta = -maxStep;
        }

        return currentAngle + delta;
    }

    static {
        float index = 0.0F;

        for (float radius = 0.0F; radius < 90.0F; radius = MathHelper.sqrt_float(++index)) {
            float angle = (float)(1.61803398875 * MathHelper.aJr * index);
            float yawOffset = MathHelper.sin(angle) * radius;
            float pitchOffset = MathHelper.cos(angle) * radius;
            oH.add(new float[]{yawOffset, pitchOffset});
        }
    }
}
