package com.moon.client.module.impl.player;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.events.subscription.Subscribe;
import net.minecraft.block.Block;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;

public class SpeedMineModule extends Module {
    private final MoonClass_yk_yp nZ = MoonClass_yk_yp.bj("use-percentage").b("Use percentage", false).yK();
    private final MoonClass_yk_yt oa = MoonClass_yk_yt.br("normal-speed").a("Speed", 0.2F, 0.0F, 1.0F, 0.05F).i(() -> !this.nZ.value()).yS();
    private final MoonClass_yk_yt ob = MoonClass_yk_yt.br("percentage-speed").a("Speed", 50.0F, 0.0F, 100.0F, 1.0F).i(this.nZ::value).yS();

    public SpeedMineModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            eb.playerController.blockHitDelay = 0;
            float breakSpeed = 0.0F;
            BedBreakerModule bedBreaker = MoonClass_ah.aJ().ak().f(BedBreakerModule.class);
            if (bedBreaker != null) {
                BlockPos bedPos = bedBreaker.lv();
                if (bedPos != null && bedBreaker.cT()) {
                    if (!this.nZ.value()) {
                        breakSpeed = this.oa.value();
                    } else {
                        Block bedBlock = eb.theWorld.getBlockState(bedPos).getBlock();
                        if (bedBlock != null) {
                            float bedHardness = bedBlock.getPlayerRelativeBlockHardness(eb.thePlayer, eb.theWorld, bedPos);
                            breakSpeed = bedHardness * (1.0F - this.ob.value() / 100.0F) * (1.0F / bedHardness);
                        }
                    }

                    if (bedBreaker.lu() > 1.0F - breakSpeed) {
                        bedBreaker.lu(1.0);
                    }
                } else {
                    if (!this.nZ.value()) {
                        breakSpeed = this.oa.value();
                    } else if (eb.objectMouseOver != null && eb.objectMouseOver.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
                        BlockPos targetPos = eb.objectMouseOver.getBlockPos();
                        Block targetBlock = eb.theWorld.getBlockState(targetPos).getBlock();
                        if (targetBlock != null) {
                            float targetHardness = targetBlock.getPlayerRelativeBlockHardness(eb.thePlayer, eb.theWorld, targetPos);
                            breakSpeed = targetHardness * (1.0F - this.ob.value() / 100.0F) * (1.0F / targetHardness);
                        }
                    }

                    if (eb.playerController.curBlockDamageMP > 1.0F - breakSpeed) {
                        eb.playerController.curBlockDamageMP = 1.0F;
                    }
                }
            }
        }
    }
}
