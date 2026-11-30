package com.moon.client.module;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.hfEvent;
import com.moon.client.module.impl.combat.CriticalsModule;
import com.moon.client.util.MoonClass_acy;
import com.moon.events.subscription.Subscribe;

public class MoonClass_gl_hc extends MoonClass_gl<CriticalsModule> {
    private final MoonClass_acy gl = new MoonClass_acy();
    private boolean gm = false;
    private int gn = 0;

    public MoonClass_gl_hc() {
        super(CriticalsModule.class);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            if (ek.thePlayer.onGround && this.gm) {
                this.gn++;
                switch (this.gn) {
                    case 1:
                        event.y(event.y() + 0.419999986886978);
                        break;
                    case 2:
                        event.y(event.y() + 0.341599985361099);
                        break;
                    case 3:
                        event.y(event.y() + 0.186367980844497);
                        this.gm = false;
                        break;
                    default:
                        this.gm = false;
                }

                event.dt(false);
            } else {
                this.gm = false;
                this.gn = 0;
            }
        }
    }

    @Subscribe
    public void a(hfEvent event) {
        if (ek.thePlayer.onGround && !ek.thePlayer.isOnLadder() && this.gl.v(this.module().getEP().value().intValue())) {
            if (event.getTarget().isDead) {
                return;
            }

            this.gm = true;
            ek.thePlayer.onEnchantmentCritical(event.getTarget());
        }
    }
}
