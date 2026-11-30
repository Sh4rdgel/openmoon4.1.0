package com.moon.client.module;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.module.impl.combat.KillAuraModule;
import com.moon.client.module.impl.combat.WTapModule;
import com.moon.client.util.MoonClass_acl;
import com.moon.events.subscription.Subscribe;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MovingObjectPosition;

public class MoonClass_gl_ig extends MoonClass_gl<WTapModule> {
    private KillAuraModule gq;
    private boolean hf;
    private int hg;
    private int hh;

    public MoonClass_gl_ig() {
        super(WTapModule.class);
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        if (event.dn() == MinecraftRunTickEvent4.PreType.PRE) {
            this.module().ag("Legit");
            if (ek.thePlayer == null) {
                return;
            }

            WTapModule.HurtTimeType hurtTimeType = this.module().getFZ().value();
            int baseDelay = this.module().getGa().value();
            boolean disableRandom = this.module().getGb().value();
            int randomRange = disableRandom ? 0 : this.module().getGc().value();
            EntityLivingBase target = this.gr();
            if (target == null) {
                return;
            }

            if (target.hurtTime == 10) {
                this.hf = true;
            }

            if (this.hf) {
                switch (hurtTimeType) {
                    case PAST_ATTACK:
                        this.hg++;
                        if (target.hurtTime == 10) {
                            this.hg = 0;
                        }

                        if (this.hg != this.hh) {
                            return;
                        }

                        ek.thePlayer.stopEntityOnAttack = true;
                        this.hh = MoonClass_acl.P(Math.max(baseDelay - randomRange, 0), Math.min(baseDelay + randomRange, 10));
                        break;
                    case HURT_TIME:
                        if (target.hurtTime != 10 - this.hh) {
                            return;
                        }

                        ek.thePlayer.stopEntityOnAttack = true;
                        this.hh = MoonClass_acl.P(Math.max(baseDelay - randomRange, 0), Math.min(baseDelay + randomRange, 10));
                }
            }
        }
    }

    private EntityLivingBase gr() {
        if (this.gq == null) {
            this.gq = MoonClass_ah.aJ().ak().f(KillAuraModule.class);
        }

        EntityLivingBase target = this.gq.getFB_2().getTarget();
        if (target == null) {
            MovingObjectPosition mouseOver = ek.objectMouseOver;
            if (mouseOver != null && mouseOver.entityHit instanceof EntityLivingBase hitEntity) {
                target = hitEntity;
            }
        }

        return target;
    }
}
