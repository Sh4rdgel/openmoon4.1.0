package com.moon.client.module.impl.visual;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.LayerArmorBaseDoRenderLayerEvent;
import com.moon.client.event.impl.puEvent;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.setting.MoonClass_yk_yz;
import com.moon.client.setting.MoonClass_ym;
import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import lombok.Generated;
import net.minecraft.entity.player.EntityPlayer;

public class ModelModifierModule extends Module {
    public final MoonClass_yk_yz<ModelModifierModule.BabyType> tB = MoonClass_yk_yz.c("self-modifiers", ModelModifierModule.BabyType.class)
        .a("Self modifiers", ModelModifierModule.BabyType.BABY)
        .zi();
    public final MoonClass_yk_yz<ModelModifierModule.BabyType> tC = MoonClass_yk_yz.c("other-modifiers", ModelModifierModule.BabyType.class)
        .a("Other modifiers", ModelModifierModule.BabyType.BABY)
        .zi();

    public ModelModifierModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    @Override
    public void disable() {
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
    }

    @Subscribe
    public void a(LayerArmorBaseDoRenderLayerEvent event) {
        if (event.getEntity() instanceof EntityPlayer) {
            if (event.getEntity().getMaxFallHeight() == eb.thePlayer.getMaxFallHeight()) {
                event.cP(this.tB.b(ModelModifierModule.BabyType.HIDE_ARMOR));
            } else {
                event.cP(this.tC.b(ModelModifierModule.BabyType.HIDE_ARMOR));
            }
        }
    }

    @Subscribe(priority = Priority.HIGH)
    public void a(puEvent event) {
        if (event.dR() instanceof EntityPlayer) {
            if (event.dR().getMaxFallHeight() == eb.thePlayer.getMaxFallHeight()) {
                event.dT(this.tB.b(ModelModifierModule.BabyType.BABY));
                event.dS(this.tB.b(ModelModifierModule.BabyType.RIDING));
            } else {
                event.dT(this.tC.b(ModelModifierModule.BabyType.BABY));
                event.dS(this.tC.b(ModelModifierModule.BabyType.RIDING));
            }
        }
    }

    public enum BabyType implements MoonClass_ym {
        BABY("Baby"),
        RIDING("Riding"),
        HIDE_ARMOR("Hide armor");

        private final String name;

        @Override
        public String displayName() {
            return this.name;
        }

        @Generated
        BabyType(String name) {
            this.name = name;
        }
    }
}
