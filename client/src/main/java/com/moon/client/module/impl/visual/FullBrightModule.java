package com.moon.client.module.impl.visual;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.events.subscription.Subscribe;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;

public class FullBrightModule extends Module {
    public FullBrightModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    @Override
    public void disable() {
        if (eb.thePlayer != null && eb.thePlayer.isPotionActive(Potion.nightVision)) {
            eb.thePlayer.removePotionEffect(Potion.nightVision.id);
        }
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        PotionEffect nightVision = new PotionEffect(Potion.nightVision.id, 16350, 1336);
        eb.thePlayer.addPotionEffect(nightVision);
    }
}
