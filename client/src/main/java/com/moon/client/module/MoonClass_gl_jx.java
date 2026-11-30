package com.moon.client.module;

import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.WorldGetCollidingBoundingBoxesEvent;
import com.moon.client.module.impl.movement.LongJumpModule;
import com.moon.client.util.MoonClass_acn;
import com.moon.client.util.MoonClass_acr;
import com.moon.events.subscription.Subscribe;
import net.minecraft.block.BlockAir;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;

public class MoonClass_gl_jx extends MoonClass_gl<LongJumpModule> {
    private boolean kn;
    private boolean ko;
    private int kp = 0;
    private boolean kq;
    private int kr = 0;
    private double ks = 0.0;
    private int kt = 0;
    private int ku = 0;

    public MoonClass_gl_jx() {
        super(LongJumpModule.class);
    }

    @Override
    public void ec() {
        this.kn = false;
        this.ko = false;
        this.kq = false;
        this.kr = 0;
        this.ks = 0.0;
        this.kt = 0;
        this.ku = 0;
        if (ek.thePlayer != null) {
            this.kp = ek.thePlayer.ticksExisted;
            MoonClass_acr.Es();
            ek.timer.timerSpeed = 0.5F;
        }
    }

    @Override
    public void ed() {
        if (ek.thePlayer != null) {
            ek.timer.timerSpeed = 1.0F;
        }
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            this.ks++;
            if (++this.kt >= 5) {
                ek.timer.timerSpeed = 1.0F;
            }
        }
    }

    @Subscribe
    public void a(WorldGetCollidingBoundingBoxesEvent event) {
        if (ek.thePlayer.ticksExisted - this.kp == 8) {
            this.kq = true;
        }

        if (ek.thePlayer.ticksExisted - this.kp > 8 && this.kq) {
            event.dj().add(new AxisAlignedBB(ek.thePlayer.posX, Math.floor(ek.thePlayer.posY), ek.thePlayer.posZ));
        }
    }

    @Subscribe
    public void a(EntityMoveEntityEvent event) {
        boolean boostApplied = false;
        if (this.kn) {
            double boostSpeed = 0.6205;
            if (ek.thePlayer.isPotionActive(Potion.moveSpeed)) {
                boostSpeed *= 1.0 + 0.15 * ek.thePlayer.getActivePotionEffect(Potion.moveSpeed).deincrementDuration();
            }

            event.b(boostSpeed);
            if (this.ks >= 3.0) {
                this.kn = false;
            }

            boostApplied = true;
        }

        if (this.ko && ek.thePlayer.onGround && !this.kq) {
            this.module().r(false);
        } else {
            if (ek.thePlayer.onGround && !this.kq) {
                ek.thePlayer.motionY = 0.82;
                event.y(9.0);
                event.b(0.79);
                this.kn = true;
                this.ko = true;
            }

            if (this.kq && ek.thePlayer.onGround) {
                ek.thePlayer.motionY = 0.15;
                if (this.kr++ > 0) {
                    this.kq = false;
                    this.kr = 0;
                    this.kp = ek.thePlayer.ticksExisted;
                    this.ku++;
                }

                if (ek.theWorld.getBlockState(new BlockPos(ek.thePlayer.posX, ek.thePlayer.posY - 1.0, ek.thePlayer.posZ)).getBlock() instanceof BlockAir) {
                    double airSpeed = 0.605;
                    if (ek.thePlayer.isPotionActive(Potion.moveSpeed)) {
                        airSpeed *= 1.0 + 0.15 * ek.thePlayer.getActivePotionEffect(Potion.moveSpeed).deincrementDuration();
                    }

                    event.b(airSpeed);
                }
            }

            if (!ek.thePlayer.onGround || this.kq) {
                if (event.y() < 0.0 && ek.thePlayer.ticksExisted % 2 == 0) {
                    event.y(ek.thePlayer.motionY = -0.0971);
                } else if (event.y() <= 0.07) {
                    event.y(ek.thePlayer.motionY = -0.148);
                }

                if (!boostApplied) {
                    if (this.kq && this.ku % 5 == 0 && this.ku > 0) {
                        event.b(MoonClass_acn.v(0.38));
                    } else {
                        event.b(MoonClass_acn.v(0.38) * 1.25);
                    }
                }
            }
        }
    }
}
