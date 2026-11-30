package com.moon.client.module;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.EntityLivingBaseOnLivingUpdateEvent;
import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.EntityMoveEntityEvent3;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.module.impl.movement.FlightModule;
import com.moon.client.module.impl.movement.SpeedModule;
import com.moon.client.module.impl.movement.StepModule;
import com.moon.client.module.impl.player.ScaffoldWalkModule;
import com.moon.client.util.MoonClass_acn;
import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import java.util.List;
import net.minecraft.util.AxisAlignedBB;

public class MoonClass_gl_kp extends MoonClass_gl<StepModule> {
    private boolean km;
    private boolean kO;
    private boolean kP;
    private double x;
    private double y;
    private double z;
    private AxisAlignedBB kQ;
    private int gn;
    private double kR;

    public MoonClass_gl_kp() {
        super(StepModule.class);
    }

    @Subscribe(priority = Priority.LOWEST)
    public void a(EntityMoveEntityEvent event) {
        this.x = event.x();
        this.y = event.y();
        this.z = event.z();
        if (this.kP && ek.thePlayer.isMoving()) {
            if (this.kR >= 3.0) {
                MoonClass_acn.b(0.26);
                ek.thePlayer.motionY -= 0.042;
                this.kP = false;
                this.km = false;
                this.kO = false;
            } else {
                event.b(0.0);
            }
        }
    }

    @Subscribe
    public void a(EntityLivingBaseOnLivingUpdateEvent event) {
        if (this.kP || this.km || this.kO) {
            event.cP(true);
        }
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        if (ek.thePlayer != null && event.dn() != MinecraftRunTickEvent4.PreType.POST) {
            ModuleManager moduleManager = MoonClass_ah.aJ().ak();
            if (!moduleManager.<Module>f(ScaffoldWalkModule.class).cT() && !moduleManager.<Module>f(SpeedModule.class).cT() && !moduleManager.<Module>f(FlightModule.class).cT()) {
                if (this.kP) {
                    if (this.kO) {
                        if (ek.thePlayer.onGround) {
                            ek.thePlayer.jump();
                            ek.thePlayer.motionY = 0.41983;
                            this.km = true;
                            this.kO = false;
                            this.kR = 0.0;
                            MoonClass_acn.b(0.0);
                        }
                    } else if (!ek.thePlayer.onGround) {
                        if (++this.kR == 3.0 && ek.thePlayer.isMoving()) {
                            ek.thePlayer.motionY = 0.0;
                        }

                        this.km = false;
                    }

                    if (++this.gn >= 10) {
                        this.kP = false;
                        this.km = false;
                        this.kO = false;
                    }
                }
            }
        }
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
    }

    @Subscribe
    public void a(EntityMoveEntityEvent3 event) {
        ModuleManager moduleManager = MoonClass_ah.aJ().ak();
        if (!moduleManager.<Module>f(ScaffoldWalkModule.class).cT() && !moduleManager.<Module>f(SpeedModule.class).cT() && !moduleManager.<Module>f(FlightModule.class).cT()) {
            if (this.kP) {
                event.height(0.6F);
            } else if (event.dm() && !ek.thePlayer.onGround) {
                event.height(0.6F);
            } else {
                if (event.dm() && ek.thePlayer.isCollidedVertically && !ek.thePlayer.isOnLadder() && ek.thePlayer.onGround && ek.thePlayer.jumpTicks != 10) {
                    this.kQ = ek.thePlayer.getCollisionBoundingBox();
                    event.height(1.0F);
                }

                double stepHeight = ek.thePlayer.getCollisionBoundingBox().minY - ek.thePlayer.posY;
                boolean shouldStep = stepHeight > 0.6;
                if (shouldStep) {
                    double origX = this.x;
                    double origY = this.y;
                    double origZ = this.z;
                    double maxStepHeight = 0.6;
                    ek.thePlayer.setEntityBoundingBox(this.kQ);
                    List collidingBoxes = ek.theWorld.getCollidingBoundingBoxes(ek.thePlayer, ek.thePlayer.getCollisionBoundingBox().addCoord(this.x, this.y, this.z));
                    AxisAlignedBB initialBox = ek.thePlayer.getCollisionBoundingBox();

                    for (AxisAlignedBB yBox : (Iterable<AxisAlignedBB>)(Object)collidingBoxes) {
                        this.y = yBox.calculateYOffset(ek.thePlayer.getCollisionBoundingBox(), this.y);
                    }

                    ek.thePlayer.setEntityBoundingBox(ek.thePlayer.getCollisionBoundingBox().offset(0.0, this.y, 0.0));
                    boolean wasOnGround = ek.thePlayer.onGround || origY != this.y && origY < 0.0;

                    for (AxisAlignedBB xBox : (Iterable<AxisAlignedBB>)(Object)collidingBoxes) {
                        this.x = xBox.calculateXOffset(ek.thePlayer.getCollisionBoundingBox(), this.x);
                    }

                    ek.thePlayer.setEntityBoundingBox(ek.thePlayer.getCollisionBoundingBox().offset(this.x, 0.0, 0.0));

                    for (AxisAlignedBB zBox : (Iterable<AxisAlignedBB>)(Object)collidingBoxes) {
                        this.z = zBox.calculateZOffset(ek.thePlayer.getCollisionBoundingBox(), this.z);
                    }

                    ek.thePlayer.setEntityBoundingBox(ek.thePlayer.getCollisionBoundingBox().offset(0.0, 0.0, this.z));
                    if (wasOnGround && (origX != this.x || origZ != this.z)) {
                        double flatX = this.x;
                        double flatY = this.y;
                        double flatZ = this.z;
                        AxisAlignedBB flatBox = ek.thePlayer.getCollisionBoundingBox();
                        ek.thePlayer.setEntityBoundingBox(initialBox);
                        this.y = maxStepHeight;
                        List stepBoxes = ek.thePlayer
                            .worldObj
                            .getCollidingBoundingBoxes(ek.thePlayer, ek.thePlayer.getCollisionBoundingBox().addCoord(origX, this.y, origZ));
                        AxisAlignedBB stepUpBox = ek.thePlayer.getCollisionBoundingBox();
                        AxisAlignedBB expandedBox = stepUpBox.addCoord(origX, 0.0, origZ);
                        double stepUpY = this.y;

                        for (AxisAlignedBB stepUpYBox : (Iterable<AxisAlignedBB>)(Object)stepBoxes) {
                            stepUpY = stepUpYBox.calculateYOffset(expandedBox, stepUpY);
                        }

                        stepUpBox = stepUpBox.offset(0.0, stepUpY, 0.0);
                        double stepUpX = origX;

                        for (AxisAlignedBB stepUpXBox : (Iterable<AxisAlignedBB>)(Object)stepBoxes) {
                            stepUpX = stepUpXBox.calculateXOffset(stepUpBox, stepUpX);
                        }

                        stepUpBox = stepUpBox.offset(stepUpX, 0.0, 0.0);
                        double stepUpZ = origZ;

                        for (AxisAlignedBB stepUpZBox : (Iterable<AxisAlignedBB>)(Object)stepBoxes) {
                            stepUpZ = stepUpZBox.calculateZOffset(stepUpBox, stepUpZ);
                        }

                        stepUpBox = stepUpBox.offset(0.0, 0.0, stepUpZ);
                        AxisAlignedBB altStepBox = ek.thePlayer.getCollisionBoundingBox();
                        double altStepY = this.y;

                        for (AxisAlignedBB altStepYBox : (Iterable<AxisAlignedBB>)(Object)stepBoxes) {
                            altStepY = altStepYBox.calculateYOffset(altStepBox, altStepY);
                        }

                        altStepBox = altStepBox.offset(0.0, altStepY, 0.0);
                        double altStepX = origX;

                        for (AxisAlignedBB altStepXBox : (Iterable<AxisAlignedBB>)(Object)stepBoxes) {
                            altStepX = altStepXBox.calculateXOffset(altStepBox, altStepX);
                        }

                        altStepBox = altStepBox.offset(altStepX, 0.0, 0.0);
                        double altStepZ = origZ;

                        for (AxisAlignedBB altStepZBox : (Iterable<AxisAlignedBB>)(Object)stepBoxes) {
                            altStepZ = altStepZBox.calculateZOffset(altStepBox, altStepZ);
                        }

                        altStepBox = altStepBox.offset(0.0, 0.0, altStepZ);
                        double stepUpDistSq = stepUpX * stepUpX + stepUpZ * stepUpZ;
                        double altStepDistSq = altStepX * altStepX + altStepZ * altStepZ;
                        if (stepUpDistSq > altStepDistSq) {
                            this.x = stepUpX;
                            this.z = stepUpZ;
                            this.y = -stepUpY;
                            ek.thePlayer.setEntityBoundingBox(stepUpBox);
                        } else {
                            this.x = altStepX;
                            this.z = altStepZ;
                            this.y = -altStepY;
                            ek.thePlayer.setEntityBoundingBox(altStepBox);
                        }

                        for (AxisAlignedBB finalYBox : (Iterable<AxisAlignedBB>)(Object)stepBoxes) {
                            this.y = finalYBox.calculateYOffset(ek.thePlayer.getCollisionBoundingBox(), this.y);
                        }

                        ek.thePlayer.setEntityBoundingBox(ek.thePlayer.getCollisionBoundingBox().offset(0.0, this.y, 0.0));
                        if (flatX * flatX + flatZ * flatZ >= this.x * this.x + this.z * this.z) {
                            this.x = flatX;
                            this.y = flatY;
                            this.z = flatZ;
                            ek.thePlayer.setEntityBoundingBox(flatBox);
                        }
                    }

                    this.kO = true;
                    this.kP = true;
                    this.gn = 0;
                }
            }
        }
    }
}
