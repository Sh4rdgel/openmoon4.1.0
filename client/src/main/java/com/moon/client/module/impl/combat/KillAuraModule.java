package com.moon.client.module.impl.combat;
import lombok.Getter;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.EntityLivingBaseJumpEvent;
import com.moon.client.event.impl.EntityMoveFlyingEvent;
import com.moon.client.event.impl.EntityPlayerSPOnLivingUpdateEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.EntityRendererGetMouseOverEvent2;
import com.moon.client.event.impl.ItemRendererRenderItemInFirstPersonEvent;
import com.moon.client.event.impl.KeyBindingSetKeyBindStateEvent;
import com.moon.client.event.impl.MinecraftRunTickEvent2;
import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.event.impl.gtEvent;
import com.moon.client.event.impl.gtEvent2;
import com.moon.client.event.impl.ivEvent;
import com.moon.client.event.impl.ivEvent2;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.module.MoonClass_he;
import com.moon.client.module.MoonClass_he_hi;
import com.moon.client.module.MoonClass_he_hj;
import com.moon.client.module.MoonClass_he_hk;
import com.moon.client.module.MoonClass_he_hl;
import com.moon.client.module.MoonClass_he_hm;
import com.moon.client.module.MoonClass_he_hn;
import com.moon.client.module.MoonClass_he_ho;
import com.moon.client.module.MoonClass_he_hp;
import com.moon.client.module.MoonClass_he_hq;
import com.moon.client.module.MoonClass_hf;
import com.moon.client.module.MoonClass_hg;
import com.moon.client.module.MoonClass_hh;
import com.moon.client.module.MoonClass_hs;
import com.moon.client.module.MoonClass_hsImpl_ht;
import com.moon.client.module.MoonClass_hsImpl_hu;
import com.moon.client.module.MoonClass_hsImpl_hv;
import com.moon.client.module.impl.player.ScaffoldWalkModule;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_ys;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.setting.MoonClass_yk_yu;
import com.moon.client.setting.MoonClass_yk_yv;
import com.moon.client.setting.MoonClass_yk_yz;
import com.moon.client.setting.MoonClass_ym;
import com.moon.client.util.MoonClass_acg;
import com.moon.client.via.MoonClass_he_hr;
import com.moon.events.subscription.Subscribe;
import java.util.function.Predicate;
import lombok.Generated;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemSword;
import org.lwjgl.util.vector.Vector2f;

public class KillAuraModule extends Module {
    @Getter
    private final MoonClass_yk_yt eS = MoonClass_yk_yt.br("aim-reach").a("Aiming Reach", 3.0F, 3.0F, 7.0F, 0.1F).yS();
    @Getter
    private final MoonClass_yk_yt eT = MoonClass_yk_yt.br("reach").a("Attack Reach", 3.0F, 3.0F, 6.0F, 0.1F).g((oldValue, newValue) -> this.eS.bu(newValue)).yS();
    @Getter
    private final MoonClass_yk_yv eU = MoonClass_yk_yv.bu("cps").a("CPS", 8, 1, 20, 1).yY();
    @Getter
    private final MoonClass_yk_yp eV = MoonClass_yk_yp.bj("velocity-attack-sync").b("Attack sync with velocity", false).yK();
    @Getter
    private final MoonClass_yk_yz<KillAuraModule.PlayersType> eW = MoonClass_yk_yz.c("targets", KillAuraModule.PlayersType.class)
        .a("Targets", KillAuraModule.PlayersType.PLAYERS)
        .zi();
    @Getter
    private final MoonClass_yk_ys<KillAuraModule.SingleType> eX = MoonClass_yk_ys.b("selection-mode", KillAuraModule.SingleType.class)
        .a("Selection Mode", KillAuraModule.SingleType.SINGLE)
        .yO();
    @Getter
    private final MoonClass_yk_yv eY = MoonClass_yk_yv.bu("switch-delay")
        .a("Switch Delay", 50, 0, 1000, 10)
        .k(() -> this.eX.value() == KillAuraModule.SingleType.SWITCH)
        .yY();
    @Getter
    private final MoonClass_yk_ys<KillAuraModule.FovType> eZ = MoonClass_yk_ys.b("sorting-type", KillAuraModule.FovType.class)
        .a("Sorting Mode", KillAuraModule.FovType.FOV)
        .h(() -> this.eX.value() == KillAuraModule.SingleType.SINGLE)
        .yO();
    @Getter
    private final MoonClass_yk_yu fa = MoonClass_yk_yu.yT().a("Target Settings", this.eW, this.eX, this.eY, this.eZ).yU();
    @Getter
    private final MoonClass_yk_yp fb = MoonClass_yk_yp.bj("rotate").b("Rotate", true).yK();
    @Getter
    private final MoonClass_yk_yp fc = MoonClass_yk_yp.bj("correct-movement").b("Correct movement", false).yK();
    @Getter
    private final MoonClass_yk_yp fd = MoonClass_yk_yp.bj("silently-correct").b("Silently correct", false).e(this.fc::value).yK();
    @Getter
    private final MoonClass_yk_yt fe = MoonClass_yk_yt.br("rotation-speed").a("Rotation Speed", 90.0F, 1.0F, 180.0F, 1.0F).yS();
    @Getter
    private final MoonClass_yk_yp ff = MoonClass_yk_yp.bj("only-rotate-when-needed").b("Only rotate if required", false).yK();
    @Getter
    private final MoonClass_yk_yp fg = MoonClass_yk_yp.bj("dont-rotate-in-hitbox").b("Don't rotate in hit-box", true).yK();
    @Getter
    private final MoonClass_yk_yp fh = MoonClass_yk_yp.bj("prevent-back-snap").b("Prevent Back-snap", false).yK();
    @Getter
    private final MoonClass_yk_yz<KillAuraModule.NormalType> fi = MoonClass_yk_yz.c("randomization-types", KillAuraModule.NormalType.class)
        .a("Randomization Types")
        .zi();
    @Getter
    private final MoonClass_yk_yt fj = MoonClass_yk_yt.br("circular-speed")
        .a("Circular speed", 0.5F, 0.05F, 2.0F, 0.05F)
        .i(() -> this.fi.b(KillAuraModule.NormalType.CIRCULAR))
        .yS();
    @Getter
    private final MoonClass_yk_yt fk = MoonClass_yk_yt.br("randomization-amount")
        .a("Randomization Amount", 2.5F, 0.1F, 25.0F, 0.1F)
        .i(() -> this.fi.b(KillAuraModule.NormalType.NORMAL))
        .yS();
    @Getter
    private final MoonClass_yk_yu fl = MoonClass_yk_yu.yT()
        .a("Rotation Settings", this.fb, this.fc, this.fd, this.fe, this.fh, this.ff, this.fg, this.fi, this.fk, this.fj)
        .yU();
    @Getter
    private final MoonClass_yk_ys<KillAuraModule.BasicType> fm = MoonClass_yk_ys.b("click-pattern", KillAuraModule.BasicType.class)
        .a("Click Pattern", KillAuraModule.BasicType.ADVANCED)
        .yO();
    @Getter
    public final MoonClass_yk_yp fn = MoonClass_yk_yp.bj("double")
        .b("Double clicks", true)
        .e(() -> this.fm.value() == KillAuraModule.BasicType.ADVANCED || this.fm.value() == KillAuraModule.BasicType.HURT_TIME)
        .yK();
    @Getter
    public final MoonClass_yk_yp fo = MoonClass_yk_yp.bj("force-balanced-deviation")
        .b("Force balanced deviation", true)
        .e(() -> this.fm.value() == KillAuraModule.BasicType.ADVANCED || this.fm.value() == KillAuraModule.BasicType.HURT_TIME)
        .yK();
    @Getter
    public final MoonClass_yk_yp fp = MoonClass_yk_yp.bj("force-click-on-tickbase").b("Force click on tick-base", true).yK();
    @Getter
    public final MoonClass_yk_yp fq = MoonClass_yk_yp.bj("real-click").b("Real click", false).yK();
    @Getter
    public final MoonClass_yk_yp fr = MoonClass_yk_yp.bj("ignore-blocking").b("Ignore blocking", false).e(this.fq::value).yK();
    @Getter
    private final MoonClass_yk_yu fs = MoonClass_yk_yu.yT().a("Attack Settings", this.fm, this.fn, this.fo, this.fp, this.eV, this.fq, this.fr).yU();
    @Getter
    public final MoonClass_yk_yp ft = MoonClass_yk_yp.bj("auto-block").b("Auto block", false).yK();
    @Getter
    public final MoonClass_yk_yp fu = MoonClass_yk_yp.bj("click-auto-block").b("Click auto block", false).e(this.ft::value).yK();
    @Getter
    public final MoonClass_yk_yp fv = MoonClass_yk_yp.bj("unblock-on-attack").b("Unblock on attack", true).e(this.ft::value).yK();
    @Getter
    public final MoonClass_yk_ys<KillAuraModule.PreType> fw = MoonClass_yk_ys.b("auto-block-mode", KillAuraModule.PreType.class)
        .a("Blocking mode", KillAuraModule.PreType.POST)
        .h(() -> !this.fu.value() && this.ft.value())
        .yO();
    @Getter
    public final MoonClass_yk_ys<KillAuraModule.HurtTimeType> fx = MoonClass_yk_ys.b("click-auto-block-mode", KillAuraModule.HurtTimeType.class)
        .a("Blocking mode", KillAuraModule.HurtTimeType.HURT_TIME)
        .h(() -> this.fu.value() && this.ft.value())
        .yO();
    @Getter
    private final MoonClass_yk_yp fy = MoonClass_yk_yp.bj("watchdog-alternative")
        .b("Alternative bypass", false)
        .e(() -> this.fw.value() == KillAuraModule.PreType.WATCHDOG && this.ft.value() && !this.fu.value())
        .yK();
    @Getter
    private final MoonClass_yk_yu fz = MoonClass_yk_yu.yT().a("Block Settings", this.ft, this.fu, this.fv, this.fw, this.fx, this.fy).yU();
    @Getter
    private final MoonClass_yk_yp fA_2 = MoonClass_yk_yp.bj("allow-with-scaffold")
        .b("Allow with Scaffold", false)
        .bk("Attacks between block placements while Scaffold is enabled")
        .yK();
    @Getter
    private final MoonClass_hh fB_2 = new MoonClass_hh(this);
    @Getter
    private final MoonClass_hg fC_2 = new MoonClass_hg(this);
    @Getter
    private final MoonClass_hf fD_2 = new MoonClass_hf(this);
    @Getter
    private ScaffoldWalkModule fE_2;
    @Getter
    private boolean fF_2;

    public KillAuraModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    @Override
    public void dW() {
        if (this.em()) {
            this.en().dW();
        }

        this.fC_2.dW();
        this.fB_2.dW();
        super.dW();
    }

    @Override
    public void disable() {
        if (this.em()) {
            this.en().disable();
        }

        this.fC_2.disable();
        this.fB_2.disable();
        super.disable();
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        this.eS.bu(this.eT.value());
        if (event.dn() == MinecraftRunTickEvent4.PreType.PRE && eb.thePlayer != null && eb.theWorld != null) {
            if (!this.ep()) {
                this.fB_2.gi();
                this.fC_2.a(this.fB_2.getTarget());
            }
        }
    }

    @Subscribe
    public void a(EntityPlayerSPOnLivingUpdateEvent event) {
        if (!this.ep()) {
            if (this.fc.value() && this.fd.value() && eb.thePlayer.isMoving()) {
                float targetYaw = this.fC_2.getGD().getX();
                float[] rotatedMovement = MoonClass_acg.s(eb.thePlayer.rotationYaw, targetYaw);
                event.cZ(rotatedMovement[0]);
            }
        }
    }

    @Subscribe
    public void a(EntityMoveFlyingEvent event) {
        if (!this.ep()) {
            if (this.fC_2.gb() && this.fc.value()) {
                float movementSq = event.cZ() * event.cZ() + event.da() * event.da();
                float targetYaw = this.fC_2.getGD().getX();
                if (this.fd.value()) {
                    if (movementSq > 1.0E-6F) {
                        float[] rotatedMovement = MoonClass_acg.s(eb.thePlayer.rotationYaw, targetYaw);
                        float speedFactor = 0.98F;
                        if (eb.thePlayer.isUsingItem()) {
                            gtEvent2 itemSlowdownEvent = new gtEvent2(gtEvent2.SneakingType.ITEM);
                            MoonClass_ah.aJ().aj().publish(itemSlowdownEvent);
                            if (!itemSlowdownEvent.cP()) {
                                speedFactor *= 0.2F;
                            }
                        }

                        if (eb.thePlayer.canRenderOnFire()) {
                            gtEvent2 sneakSlowdownEvent = new gtEvent2(gtEvent2.SneakingType.SNEAKING);
                            MoonClass_ah.aJ().aj().publish(sneakSlowdownEvent);
                            if (!sneakSlowdownEvent.cP()) {
                                speedFactor *= 0.3F;
                            }
                        }

                        event.yaw(targetYaw);
                        event.cZ(rotatedMovement[0] * speedFactor);
                        event.da(rotatedMovement[1] * speedFactor);
                    }
                } else {
                    event.yaw(targetYaw);
                }
            }
        }
    }

    @Subscribe
    public void a(ivEvent event) {
        if (this.fp.value() && this.fB_2.gj()) {
            this.fD_2.fN();
            this.fD_2.elapsedTicks(0);
            this.fD_2.gw(true);
        }
    }

    @Subscribe
    public void a(KeyBindingSetKeyBindStateEvent event) {
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        if (!this.ep()) {
            if (this.em()) {
                this.en().a(event);
            }
        }
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (!this.ep()) {
            this.ag(this.eX.value().displayName);
            if (this.em()) {
                this.en().a(event);
            }

            if (this.fC_2.gb() && event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
                Vector2f rotations = this.fC_2.getGD();
                if (this.fb.value()) {
                    event.yaw(rotations.getX());
                    event.pitch(rotations.getY());
                }

                if (this.fB_2.gj()) {
                    this.fD_2.fM();
                }
            }
        }
    }

    @Subscribe
    public void a(ivEvent2 event) {
        if (!this.ep()) {
            if (this.fC_2.gb()) {
                Vector2f rotations = this.fC_2.getGD();
                event.yaw(rotations.getX());
                event.pitch(rotations.getY());
            }
        }
    }

    @Subscribe
    public void a(EntityLivingBaseJumpEvent event) {
        if (!this.ep()) {
            if (this.fC_2.gb() && this.fc.value()) {
                event.yaw(this.fC_2.getGD().getX());
            }
        }
    }

    @Subscribe
    public void a(ItemRendererRenderItemInFirstPersonEvent event) {
        if (!this.ep()) {
            if (this.em() && eb.thePlayer.getHeldItem() != null && eb.thePlayer.getHeldItem().getItem() instanceof ItemSword && this.fB_2.gj()) {
                event.dG(true);
            }
        }
    }

    @Subscribe
    public void a(EntityRendererGetMouseOverEvent2 event) {
        if (this.fq.value()) {
            event.dk(this.eT.value().floatValue());
        }
    }

    @Subscribe
    public void a(MinecraftRunTickEvent2 event) {
        if (this.fr.value() && this.fB_2.gj()) {
            event.cP(true);
        }
    }

    public boolean em() {
        return this.ft.value();
    }

    public MoonClass_he en() {
        MoonClass_he blockMode = this.fu.value() ? this.fx.value().template() : this.fw.value().template();
        blockMode.gq(this);
        return blockMode;
    }

    private void eo() {
        if (this.fE_2 == null) {
            this.fE_2 = MoonClass_ah.aJ().ak().f(ScaffoldWalkModule.class);
        }
    }

    private boolean ep() {
        gtEvent event = new gtEvent();
        MoonClass_ah.aJ().aj().publish(event);
        return event.cP();
    }

    public enum BasicType implements MoonClass_ym {
        BASIC("Basic"),
        ADVANCED("Advanced"),
        LATEST("1.9+"),
        HURT_TIME("Hurt time");

        private final String displayName;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        BasicType(String displayName) {
            this.displayName = displayName;
        }
    }

    public enum FovType implements MoonClass_ym {
        FOV("Field of View", new MoonClass_hsImpl_hu()),
        HEALTH("Health", new MoonClass_hsImpl_hv()),
        DISTANCE("Distance", new MoonClass_hsImpl_ht());

        private final String displayName;
        private final MoonClass_hs sorter;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        public MoonClass_hs sorter() {
            return this.sorter;
        }

        @Generated
        FovType(String displayName, MoonClass_hs sorter) {
            this.displayName = displayName;
            this.sorter = sorter;
        }
    }

    public enum HurtTimeType implements MoonClass_ym {
        HURT_TIME("Hurt time", new MoonClass_he_hl()),
        ATTACK_SYNC("Attack sync", new MoonClass_he_hi()),
        OPTIMIZED("Optimized", new MoonClass_he_hn()),
        FAKE("Fake", new MoonClass_he_hj()),
        HOLD("Hold", new MoonClass_he_hk());

        private final String displayName;
        private final MoonClass_he template;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        public MoonClass_he template() {
            return this.template;
        }

        @Generated
        HurtTimeType(String displayName, MoonClass_he template) {
            this.displayName = displayName;
            this.template = template;
        }
    }

    public enum NormalType implements MoonClass_ym {
        NORMAL("Normal"),
        ATTACK_POINT("Attack Point"),
        CIRCULAR("Circular");

        private final String displayName;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        NormalType(String displayName) {
            this.displayName = displayName;
        }
    }

    public enum PlayersType implements MoonClass_ym {
        PLAYERS("Players", entity -> entity instanceof EntityPlayer),
        ANIMALS("Animals", entity -> entity instanceof EntityAnimal || entity instanceof EntitySquid || entity instanceof EntityVillager),
        MOBS("Mobs", entity -> entity instanceof EntityMob || entity instanceof EntityIronGolem),
        INVISIBLES("Invisibles", Entity::isSneaking);

        private final String displayName;
        private final Predicate<Entity> predicate;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        public Predicate<Entity> predicate() {
            return this.predicate;
        }

        @Generated
        PlayersType(String displayName, Predicate<Entity> predicate) {
            this.displayName = displayName;
            this.predicate = predicate;
        }
    }

    public enum PreType implements MoonClass_ym {
        PRE("Pre", new MoonClass_he_hp()),
        POST("Post", new MoonClass_he_ho()),
        WATCHDOG("Watchdog", new MoonClass_he_hr()),
        FAKE("Fake", new MoonClass_he_hj()),
        SPOOF("Spoof", new MoonClass_he_hq()),
        INVALID("Invalid", new MoonClass_he_hm());

        private final String displayName;
        private final MoonClass_he template;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        public MoonClass_he template() {
            return this.template;
        }

        @Generated
        PreType(String displayName, MoonClass_he template) {
            this.displayName = displayName;
            this.template = template;
        }
    }

    public enum SingleType implements MoonClass_ym {
        SINGLE("Single"),
        SWITCH("Switch"),
        DYNAMIC("Dynamic");

        private final String displayName;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        SingleType(String displayName) {
            this.displayName = displayName;
        }
    }
}
