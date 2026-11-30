package com.moon.client.module;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.EntityMoveEntityEvent3;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.module.impl.movement.FlightModule;
import com.moon.client.module.impl.movement.SpeedModule;
import com.moon.client.module.impl.movement.StepModule;
import com.moon.client.module.impl.player.ScaffoldWalkModule;
import com.moon.client.util.MoonClass_acy;
import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer;

public class MoonClass_gl_ko extends MoonClass_gl<StepModule> {
    private final MoonClass_acy kM = new MoonClass_acy();
    private boolean kN;

    public MoonClass_gl_ko() {
        super(StepModule.class);
    }

    @Override
    public void ec() {
    }

    @Override
    public void ed() {
        if (ek.thePlayer != null) {
            ek.thePlayer.stepHeight = 0.6F;
        }

        ek.timer.timerSpeed = 1.0F;
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE && this.kM.u(65L) && this.kN) {
            ek.timer.timerSpeed = 1.0F;
            this.kN = false;
        }
    }

    @Subscribe
    public void a(EntityMoveEntityEvent3 event) {
        if (ek.thePlayer != null) {
            ModuleManager moduleManager = MoonClass_ah.aJ().ak();
            double x = ek.thePlayer.posX;
            double z = ek.thePlayer.posZ;
            double y = ek.thePlayer.posY;
            double stepHeight = ek.thePlayer.getCollisionBoundingBox().minY - ek.thePlayer.posY;
            boolean invalidState = ek.thePlayer.canRenderOnFire() || ek.thePlayer.isOnLadder() || !ek.thePlayer.onGround;
            boolean inLiquid = ek.thePlayer.canTriggerWalking() || ek.thePlayer.isInLava();
            boolean conflictingModule = moduleManager.<Module>f(SpeedModule.class).cT() || moduleManager.<Module>f(FlightModule.class).cT() || moduleManager.<Module>f(ScaffoldWalkModule.class).cT();
            if (this.kM.u(100L) && !invalidState && !conflictingModule && !inLiquid) {
                event.height(this.module().jB.value());
                if (!(stepHeight <= 0.6)) {
                    this.kN = true;
                    this.kM.si();
                    boolean useTimer = this.module().jC.value();
                    if (stepHeight < 1.0) {
                        if (useTimer) {
                            ek.timer.timerSpeed = 0.31F;
                        }

                        double[] subOneOffsets = new double[]{0.425, 0.821, 0.699, 0.599, 1.022};

                        for (double offset : subOneOffsets) {
                            ek.thePlayer.sendQueue.l(new C03PacketPlayer.C04PacketPlayerPosition(x, y + offset, z, true));
                        }
                    } else if (stepHeight < 1.1) {
                        if (useTimer) {
                            ek.timer.timerSpeed = 0.4F;
                        }

                        double[] oneBlockOffsets = new double[]{0.42F, 0.75};

                        for (double oneBlockOffset : oneBlockOffsets) {
                            ek.thePlayer.sendQueue.l(new C03PacketPlayer.C04PacketPlayerPosition(x, y + oneBlockOffset, z, true));
                        }
                    } else if (stepHeight < 1.6) {
                        if (useTimer) {
                            ek.timer.timerSpeed = 0.35F;
                        }

                        double[] oneHalfOffsets = new double[]{0.425, 0.75, 1.0, 1.16, 1.23, 1.2};

                        for (double oneHalfOffset : oneHalfOffsets) {
                            ek.thePlayer.sendQueue.l(new C03PacketPlayer.C04PacketPlayerPosition(x, y + oneHalfOffset, z, true));
                        }
                    } else if (stepHeight < 2.1) {
                        if (useTimer) {
                            ek.timer.timerSpeed = 0.25F;
                        }

                        double[] twoBlockOffsets = new double[]{0.425, 0.821, 0.699, 0.599, 1.022, 1.372, 1.652, 1.869};

                        for (double twoBlockOffset : twoBlockOffsets) {
                            ek.thePlayer.sendQueue.l(new C03PacketPlayer.C04PacketPlayerPosition(x, y + twoBlockOffset, z, true));
                        }
                    } else {
                        if (useTimer) {
                            ek.timer.timerSpeed = 0.21F;
                        }

                        double[] highStepOffsets = new double[]{0.425, 0.821, 0.699, 0.599, 1.022, 1.372, 1.652, 1.869, 2.019, 1.907};

                        for (double highStepOffset : highStepOffsets) {
                            ek.thePlayer.sendQueue.l(new C03PacketPlayer.C04PacketPlayerPosition(x, y + highStepOffset, z, true));
                        }
                    }
                }
            } else {
                event.height(0.6F);
            }
        }
    }
}
