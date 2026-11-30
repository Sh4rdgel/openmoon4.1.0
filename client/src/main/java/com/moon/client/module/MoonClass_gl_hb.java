package com.moon.client.module;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.hfEvent;
import com.moon.client.module.impl.combat.CriticalsModule;
import com.moon.client.module.impl.movement.SpeedModule;
import com.moon.client.util.MoonClass_acy;
import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer;

public class MoonClass_gl_hb extends MoonClass_gl<CriticalsModule> {
    private final MoonClass_acy gk = new MoonClass_acy();

    public MoonClass_gl_hb() {
        super(CriticalsModule.class);
    }

    @Subscribe
    public void a(hfEvent event) {
        if (this.fF()) {
            if (this.gk.u(this.module().getEP().value().intValue())) {
                if (event.getTarget().hurtResistantTime <= 13) {
                    double[] offsets = new double[]{0.0624F, 0.0, 1.13E-4F, 0.0};

                    for (double offset : offsets) {
                        ek.thePlayer
                            .sendQueue
                            .l(new C03PacketPlayer.C04PacketPlayerPosition(ek.thePlayer.posX, ek.thePlayer.posY + offset, ek.thePlayer.posZ, false));
                    }

                    this.gk.si();
                }
            }
        }
    }

    private boolean fF() {
        return ek.thePlayer.onGround
            && !MoonClass_ah.aJ().ak().<Module>f(SpeedModule.class).cT()
            && !ek.gameSettings.keyBindJump.isKeyDown()
            && ek.thePlayer.fallDistance == 0.0F;
    }
}
