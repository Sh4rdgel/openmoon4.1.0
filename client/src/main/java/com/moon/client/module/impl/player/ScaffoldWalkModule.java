package com.moon.client.module.impl.player;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.EntityMoveEntityEvent2;
import com.moon.client.event.impl.EntityMoveFlyingEvent;
import com.moon.client.event.impl.EntityPlayerSPOnLivingUpdateEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.InventoryPlayerAkqEvent;
import com.moon.client.event.impl.MinecraftRunTickEvent;
import com.moon.client.event.impl.MinecraftRunTickEvent3;
import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.event.impl.RenderPlayerSetModelVisibilitiesEvent;
import com.moon.client.event.impl.gtEvent;
import com.moon.client.event.impl.ivEvent2;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.module.MoonClass_ls;
import com.moon.client.module.MoonClass_lt;
import com.moon.client.module.MoonClass_lu;
import com.moon.client.module.MoonClass_lx;
import com.moon.client.module.MoonClass_ly;
import com.moon.client.module.MoonClass_lz;
import com.moon.client.module.MoonClass_mb;
import com.moon.client.module.MoonClass_mc;
import com.moon.client.module.MoonClass_md;
import com.moon.client.module.MoonClass_me;
import com.moon.client.module.MoonClass_mf;
import com.moon.client.module.impl.combat.KillAuraModule;
import com.moon.client.setting.InventoryLayoutSetting;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_ys;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.setting.MoonClass_yk_yu;
import com.moon.client.setting.MoonClass_yk_yv;
import com.moon.client.setting.MoonClass_yk_yz;
import com.moon.client.setting.MoonClass_ym;
import com.moon.client.setting.MoonClass_zc;
import com.moon.client.target.SwordEnum_ze;
import com.moon.client.util.MoonClass_acg;
import com.moon.client.util.MoonClass_acl;
import com.moon.client.util.MoonClass_acn;
import com.moon.client.util.MoonClass_adg;
import com.moon.client.via.MoonClass_ma;
import com.moon.events.subscription.Subscribe;
import java.util.Arrays;
import lombok.Generated;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import org.lwjgl.input.Keyboard;

public class ScaffoldWalkModule extends Module {
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_ys<ScaffoldWalkModule.SimpleType> ms = MoonClass_yk_ys.b("edge-detection", ScaffoldWalkModule.SimpleType.class)
        .a("Edge detection", ScaffoldWalkModule.SimpleType.SIMPLE)
        .yO();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yt mt = MoonClass_yk_yt.br("edge-box-size")
        .a("Edge box size", 0.25F, 0.05F, 0.3F, 0.025F)
        .i(() -> this.ms.value() == ScaffoldWalkModule.SimpleType.BOX)
        .yS();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yt mu = MoonClass_yk_yt.br("search-radius").a("Search radius", 3.5F, 1.0F, 6.0F, 0.5F).yS();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yp mv = MoonClass_yk_yp.bj("switch-to-block").b("Switch to block", true).yK();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yp mw = MoonClass_yk_yp.bj("switch-silently").b("Switch silently", false).e(this.mv::value).yK();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yu mx = MoonClass_yk_yu.yT().a("General Settings", this.ms, this.mt, this.mu, this.mv, this.mw).yU();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yp my = MoonClass_yk_yp.bj("tower").b("Tower", false).yK();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_ys<ScaffoldWalkModule.HypixelType> mz = MoonClass_yk_ys.b("tower-mode", ScaffoldWalkModule.HypixelType.class)
        .a("Tower Mode", ScaffoldWalkModule.HypixelType.HYPIXEL)
        .h(this.my::value)
        .yO();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yp mA = MoonClass_yk_yp.bj("allow-sprinting").b("Allow sprinting", false).yK();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_ys<ScaffoldWalkModule.NormalType> mB = MoonClass_yk_ys.b("sprint-mode", ScaffoldWalkModule.NormalType.class)
        .a("Sprint mode", ScaffoldWalkModule.NormalType.NORMAL)
        .h(this.mA::value)
        .yO();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yp mC = MoonClass_yk_yp.bj("hypixel-slow-sprint")
        .b("Slow Sprint", true)
        .e(() -> this.mA.value() && this.mB.value() == ScaffoldWalkModule.NormalType.HYPIXEL)
        .yK();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yp mD = MoonClass_yk_yp.bj("un-sprint-on-place").b("Un-sprint on place", false).e(this.mA::value).yK();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yp mE = MoonClass_yk_yp.bj("keep-y").b("Maintain same y", false).yK();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yp mF = MoonClass_yk_yp.bj("breezly-pattern").b("Breezly pattern", false).yK();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yv mG = MoonClass_yk_yv.bu("breezlyDelay").a("Breezly switch delay", 2, 1, 5, 1).k(this.mF::value).yY();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_ys<ScaffoldWalkModule.NoneType> mH = MoonClass_yk_ys.b("safe-walk-mode", ScaffoldWalkModule.NoneType.class)
        .a("Safe-walk mode", ScaffoldWalkModule.NoneType.NORMAL)
        .yO();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yp mI = MoonClass_yk_yp.bj("correct-movement").b("Correct movement", true).yK();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yp mJ = MoonClass_yk_yp.bj("limit-movement-speed").b("Limit speed", false).yK();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yt mK = MoonClass_yk_yt.br("speed-limit").a("Speed limit", 0.2F, 0.01F, 0.5F, 0.001F).i(this.mJ::value).yS();
    @Accessors(fluent = true)
    @Getter
    public final MoonClass_yk_yz<ScaffoldWalkModule.EdgeType> mL = MoonClass_yk_yz.c("sneak-features", ScaffoldWalkModule.EdgeType.class)
        .a("Sneak methods", ScaffoldWalkModule.EdgeType.EDGE)
        .zi();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yv mM = MoonClass_yk_yv.bu("min-sneak-duration")
        .a("Min sneak duration", 1, 1, 10, 1)
        .k(() -> Arrays.stream(ScaffoldWalkModule.EdgeType.VALUES).anyMatch(this.mL::b))
        .yY();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yv mN = MoonClass_yk_yv.bu("max-sneak-duration").a("Max sneak duration", 1, 1, 10, 1).h((oldValue, newValue) -> {
        if (newValue < this.mM.value()) {
            this.mM.bv(newValue - this.mM.yX());
        }
    }).k(() -> Arrays.stream(ScaffoldWalkModule.EdgeType.VALUES).anyMatch(this.mL::b)).yY();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yv mO = MoonClass_yk_yv.bu("sneak-activation-delay")
        .a("Sneak activation delay", 1, 1, 30, 1)
        .k(() -> this.mL.b(ScaffoldWalkModule.EdgeType.DELAY))
        .yY();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yt mP = MoonClass_yk_yt.br("sneak-activation-distance")
        .a("Sneak activation distance", 1.5F, 0.075F, 10.0F, 0.075F)
        .i(() -> this.mL.b(ScaffoldWalkModule.EdgeType.DISTANCE))
        .yS();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yp mQ = MoonClass_yk_yp.bj("swing-after-place").b("Swing after place", false).yK();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yp mR = MoonClass_yk_yp.bj("raytrace").b("Raytrace", true).yK();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yv mS_2 = MoonClass_yk_yv.bu("miss-click-chance")
        .a("Miss click chance", 0, 0, 100, 1)
        .bv("The chance for a random click while not placing a block")
        .yY();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yv mT_2 = MoonClass_yk_yv.bu("double-click-chance").a("Double click chance", 10, 1, 100, 1).k(() -> this.mS_2.value() > 0).yY();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yu mU_2 = MoonClass_yk_yu.yT().a("Placement Settings", this.mQ, this.mR, this.mS_2, this.mT_2).yU();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yu mV_2 = MoonClass_yk_yu.yT()
        .a("Movement Settings", this.my, this.mE, this.mA, this.mC, this.mD, this.mF, this.mI, this.mJ, this.mK, this.mG, this.mz, this.mB, this.mH)
        .yU();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yu mW_2 = MoonClass_yk_yu.yT().a("Sneak Settings", this.mL, this.mM, this.mN, this.mO, this.mP).yU();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yp mX_2 = MoonClass_yk_yp.bj("rotate").b("Rotate", true).yK();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yp mY_2 = MoonClass_yk_yp.bj("back-on-start")
        .b("Back on start", true)
        .bk("Applies backwards rotations on enabling of the module")
        .e(this.mX_2::value)
        .yK();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yp mZ_2 = MoonClass_yk_yp.bj("keep-rotation").b("Keep rotation", true).e(this.mX_2::value).yK();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yp na = MoonClass_yk_yp.bj("only-rotate-if-required")
        .b("Only rotate if required", false)
        .e(() -> this.mX_2.value() && this.mZ_2.value())
        .yK();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yp nb = MoonClass_yk_yp.bj("middle-point").b("Middle point", false).e(this.mX_2::value).yK();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yp nc = MoonClass_yk_yp.bj("use-sensitivity")
        .b("Use sensitivity", false)
        .bk("More legit, can cause rotation inaccuracies")
        .e(this.mX_2::value)
        .yK();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yv nd = MoonClass_yk_yv.bu("rotation-speed").a("Rotation Speed", 180, 1, 180, 1).k(this.mX_2::value).yY();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_ys<ScaffoldWalkModule.CalculatedType> ne = MoonClass_yk_ys.b("rotation-mode", ScaffoldWalkModule.CalculatedType.class)
        .a("Rotation Mode", ScaffoldWalkModule.CalculatedType.BRUTEFORCE)
        .h(this.mX_2::value)
        .yO();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yu nf = MoonClass_yk_yu.yT().a("Rotation Settings", this.mX_2, this.mY_2, this.mZ_2, this.na, this.nb, this.nc, this.ne, this.nd).yU();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_lt ng = new MoonClass_lt(this);
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_lu nh = new MoonClass_lu();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_ls ni = new MoonClass_ls(this);
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean nj;
    @Accessors(fluent = true)
    @Getter
    private int nk;
    @Accessors(fluent = true)
    @Getter
    private double nl;
    @Accessors(fluent = true)
    @Getter
    private boolean nm;
    @Accessors(fluent = true)
    @Getter
    private int nn;
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_lx no = new MoonClass_lx();
    @Accessors(fluent = true)
    @Getter
    private KillAuraModule gq;
    @Accessors(fluent = true)
    @Getter
    private boolean np;

    public ScaffoldWalkModule(String name, String displayName, String text, CombatEnum_gk category) {
        super(name, displayName, text, category);
    }

    @Override
    public void dW() {
        if (eb.thePlayer != null) {
            this.nl = Math.floor(eb.thePlayer.getCollisionBoundingBox().minY);
            eb.thePlayer.itemSearch.jA();
            this.ng.dW();
            this.nk = eb.thePlayer.inventory.currentItem;
            if (this.mA.value()) {
                this.mB.value().sprint().fE(this);
                this.mB.value().sprint().dW();
            }

            super.dW();
            this.nm = false;
            this.nn = 0;
        }
    }

    @Override
    public void disable() {
        if (eb.thePlayer != null) {
            eb.thePlayer.itemSearch.w(this.nk);
            eb.thePlayer.itemSearch.jB();
            if (this.mA.value()) {
                this.mB.value().sprint().fE(this);
                this.mB.value().sprint().disable();
            }

            this.no.clear();
            int leftKey = eb.gameSettings.keyBindLeft.getKeyCode();
            int rightKey = eb.gameSettings.keyBindRight.getKeyCode();
            KeyBinding.setKeyBindState(rightKey, Keyboard.isKeyDown(rightKey));
            KeyBinding.setKeyBindState(leftKey, Keyboard.isKeyDown(leftKey));
            super.disable();
        }
    }

    private int hK() {
        return MoonClass_acl.P(this.mM.value(), Math.max(this.mN.value(), this.mM.value()));
    }

    @Subscribe
    public void a(InventoryPlayerAkqEvent event) {
        if (this.mw.value()) {
            event.currentItem(this.nk);
        }
    }

    @Subscribe
    public void a(RenderPlayerSetModelVisibilitiesEvent event) {
        if (this.mw.value()) {
            event.de(this.nk);
        }
    }

    @Subscribe
    public void a(MinecraftRunTickEvent event) {
        if (this.mw.value()) {
            this.nk = event.slot();
        }

        event.cP(true);
    }

    @Subscribe
    public void a(EntityMoveEntityEvent2 event) {
        if (this.mH.value() == ScaffoldWalkModule.NoneType.NORMAL && eb.thePlayer.onGround) {
            event.cP(true);
        }
    }

    @Subscribe
    public void a(EntityMoveFlyingEvent event) {
        if (!this.hM()) {
            MoonClass_adg rotation = this.ng.getOL().jv();
            float moveLengthSq = event.cZ() * event.cZ() + event.da() * event.da();
            if ((this.nj || this.mZ_2().value()) && moveLengthSq > 1.0E-6F & this.mI.value() && this.mX_2.value()) {
                float targetYaw = rotation.x();
                float[] correctedStrafe = MoonClass_acg.s(eb.thePlayer.rotationYaw, targetYaw);
                float speedMultiplier = 0.98F * (eb.thePlayer.isUsingItem() ? 0.2F : 1.0F) * (eb.thePlayer.canRenderOnFire() ? 0.3F : 1.0F);
                event.yaw(targetYaw);
                event.cZ(correctedStrafe[0] * speedMultiplier);
                event.da(correctedStrafe[1] * speedMultiplier);
            }
        }
    }

    @Subscribe
    public void a(EntityPlayerSPOnLivingUpdateEvent event) {
        if (this.mI.value() && !this.hM() && eb.thePlayer.isMoving()) {
            float targetYaw = this.ng.getOL().jv().x();
            float[] correctedStrafe = MoonClass_acg.s(eb.thePlayer.rotationYaw, targetYaw);
            event.cZ(correctedStrafe[0]);
        }
    }

    private boolean hL() {
        if (this.gq == null) {
            this.gq = MoonClass_ah.aJ().ak().f(KillAuraModule.class);
        }

        return this.gq != null && this.gq.cT() && this.gq.getFA_2().value() && !this.np;
    }

    private boolean hM() {
        return this.hL() && this.gq.getFB_2().gj();
    }

    private int hN() {
        InventoryLayoutSetting layout = MoonClass_zc.zp().getLayout();
        int preferredSlot = layout.c(SwordEnum_ze.SWORD);
        if (preferredSlot != -1 && SwordEnum_ze.SWORD.matches(eb.thePlayer.inventory.getStackInSlot(preferredSlot))) {
            return preferredSlot;
        }

        for (int i = 0; i < 9; i++) {
            if (SwordEnum_ze.SWORD.matches(eb.thePlayer.inventory.getStackInSlot(i))) {
                return i;
            }
        }

        return -1;
    }

    private void hO() {
        if (this.hM()) {
            int swordSlot = this.hN();
            if (swordSlot != -1) {
                eb.thePlayer.itemSearch.w(swordSlot);
            }
        } else {
            if (this.mv.value()) {
                MoonClass_ly itemSearch = eb.thePlayer.itemSearch;
                if (itemSearch.jE()) {
                    MoonClass_lz searchResult = itemSearch.jF();
                    if (searchResult.jI()) {
                        eb.thePlayer.itemSearch.w(searchResult.jG());
                    }
                }
            }
        }
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        if (event.dn() == MinecraftRunTickEvent4.PreType.PRE && eb.thePlayer != null) {
            double playerFloorY = Math.floor(eb.thePlayer.getCollisionBoundingBox().minY);
            if (!this.hV() || eb.thePlayer.onGround || playerFloorY < this.nl) {
                this.nl = playerFloorY;
            }

            this.np = this.hP() || this.hQ();
            this.hO();
            BlockPos targetPos = new BlockPos(eb.thePlayer.posX, this.nl - 0.5, eb.thePlayer.posZ);
            boolean needsPlace = this.hP();
            if (needsPlace || this.hQ()) {
                this.nh.a(targetPos, this.mu.value().floatValue());
                BlockPos placePos = this.nh.getBlockPos();
                EnumFacing facing = this.nh.getFacing();
                if (needsPlace && placePos != null) {
                    this.ng.c(placePos, facing);
                }
            }

            this.ng.getOL().a(this.nd().value().intValue(), this.nc().value());
        }
    }

    private boolean hV() {
        return this.mE.value() && !eb.gameSettings.keyBindJump.isKeyDown();
    }

    private boolean hP() {
        BlockPos pos = new BlockPos(eb.thePlayer.posX, this.nl - 0.5, eb.thePlayer.posZ);

        return switch ((ScaffoldWalkModule.SimpleType)this.ms.value()) {
            case SIMPLE -> eb.theWorld.getBlockState(pos).getBlock().isReplaceable(eb.theWorld, pos);
            case BOX -> !this.hR();
        };
    }

    private boolean hQ() {
        BlockPos pos = new BlockPos(eb.thePlayer.posX, this.nl - 0.5, eb.thePlayer.posZ);
        return eb.theWorld.getBlockState(pos).getBlock().isReplaceable(eb.theWorld, pos) || !this.hR();
    }

    private boolean hR() {
        double offsetY = -0.1;
        AxisAlignedBB playerBox = new AxisAlignedBB(eb.thePlayer.posX, eb.thePlayer.posY, eb.thePlayer.posZ)
            .expand(this.mt.value().floatValue(), 0.0, this.mt.value().floatValue());

        for (AxisAlignedBB collidingBox : eb.thePlayer.worldObj.getCollidingBoundingBoxes(eb.thePlayer, playerBox.addCoord(0.0, offsetY, 0.0))) {
            offsetY = collidingBox.calculateYOffset(playerBox, offsetY);
        }

        return offsetY == 0.0;
    }

    @Subscribe
    public void a(MinecraftRunTickEvent3 event) {
        if (this.hQ() && this.nh.getBlockPos() != null) {
            BlockPos targetPos = new BlockPos(eb.thePlayer.posX, this.nl - 0.5, eb.thePlayer.posZ);

            for (int i = 0; i < 3; i++) {
                boolean canPlace = !this.mR().value() || this.ng.b(this.nh.getBlockPos(), this.nh.getFacing());
                if (!canPlace) {
                    break;
                }

                this.ni.a(this.nh.getBlockPos(), this.nh.getFacing());
                if (this.hR()) {
                    break;
                }

                this.nh.a(targetPos, this.mu.value().floatValue());
                if (this.nh.getBlockPos() == null) {
                    break;
                }
            }

            boolean supported = this.hR();
            if (eb.thePlayer.onGround && !supported && this.mH.value() == ScaffoldWalkModule.NoneType.JUMP) {
                eb.thePlayer.jump();
            }

            if (this.mL.b(ScaffoldWalkModule.EdgeType.EDGE)) {
                this.no.v(this.hK());
            }

            if (this.mD.value()) {
                KeyBinding.setKeyBindState(eb.gameSettings.keyBindSprint.getKeyCode(), false);
                eb.thePlayer.setSprinting(false);
            }

            if (this.my.value() && (!this.hV() || !eb.thePlayer.isMoving())) {
                this.mz.value().tower().jJ();
            }
        } else if (eb.objectMouseOver != null) {
            this.hO();
            boolean shouldMissClick = this.mS_2.value() >= MoonClass_acl.P(1, 100);
            BlockPos lookPos = eb.objectMouseOver.getBlockPos();
            ItemStack heldItem = eb.thePlayer.getCurrentEquippedItem();
            if (shouldMissClick && lookPos != null && eb.thePlayer.itemSearch.a(heldItem)) {
                eb.playerController.sendUseItem(eb.thePlayer, eb.theWorld, heldItem);
                if (this.mT_2.value() >= MoonClass_acl.P(1, 100)) {
                    eb.playerController.sendUseItem(eb.thePlayer, eb.theWorld, heldItem);
                }
            }
        }

        if (this.mL.b(ScaffoldWalkModule.EdgeType.DISTANCE) && this.no.getOT() >= this.mP.value().floatValue()) {
            this.no.v(this.hK());
        }

        if (this.mL.b(ScaffoldWalkModule.EdgeType.DELAY) && eb.thePlayer.ticksExisted % this.mO.value() == 0) {
            this.no.v(this.hK());
        }

        this.no.jy();
    }

    @Subscribe
    public void a(ivEvent2 event) {
        MoonClass_adg rotation = this.ng.getOL().jv();
        if (rotation != null && !this.hM()) {
            event.yaw(rotation.x());
            event.pitch(rotation.y());
        }
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (!this.mA.value()) {
            KeyBinding.setKeyBindState(eb.gameSettings.keyBindSprint.getKeyCode(), false);
            eb.thePlayer.setSprinting(false);
        }

        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            int leftKey = eb.gameSettings.keyBindLeft.getKeyCode();
            int rightKey = eb.gameSettings.keyBindRight.getKeyCode();
            KeyBinding.setKeyBindState(rightKey, Keyboard.isKeyDown(rightKey) && eb.currentScreen == null);
            KeyBinding.setKeyBindState(leftKey, Keyboard.isKeyDown(leftKey) && eb.currentScreen == null);
            boolean movingForward = eb.thePlayer.onGround && eb.thePlayer.moveForward > 0.0F && eb.currentScreen == null;
            if (movingForward && this.mF.value()) {
                if (this.nn++ >= this.mG.value()) {
                    this.nm = !this.nm;
                    this.nn = 0;
                }

                if (this.nm) {
                    KeyBinding.setKeyBindState(leftKey, true);
                } else {
                    KeyBinding.setKeyBindState(rightKey, true);
                }
            }
        }

        if (this.mJ.value()
            && event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE
            && MoonClass_acn.hz() > this.mK.value().floatValue()
            && eb.thePlayer.isMoving()
            && eb.thePlayer.onGround) {
            MoonClass_acn.b(this.mK.value().floatValue());
        }

        MoonClass_adg rotation = this.ng.getOL().jv();
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE && this.mX_2.value() && rotation != null && !this.hM() && (this.nj || this.mZ_2().value())) {
            event.yaw(rotation.x());
            event.pitch(rotation.y());
            this.nj = false;
        }

        if (this.my.value() && (!this.hV() || !eb.thePlayer.isMoving())) {
            this.mz.value().tower().a(event);
        }

        if (this.mA.value()) {
            this.mB.value().sprint().fE(this);
            this.mB.value().sprint().a(event);
        }
    }

    @Subscribe
    public void a(EntityMoveEntityEvent event) {
        if (this.my.value() && (!this.hV() || !eb.thePlayer.isMoving())) {
            this.mz.value().tower().a(event);
        }

        if (this.mA.value()) {
            this.mB.value().sprint().fE(this);
            this.mB.value().sprint().a(event);
        }
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        if (this.mA.value()) {
            this.mB.value().sprint().fE(this);
            this.mB.value().sprint().a(event);
        }
    }

    @Subscribe
    public void a(gtEvent event) {
        if (!this.hL()) {
            event.cP(true);
        }
    }

    public enum CalculatedType implements MoonClass_ym {
        CALCULATED("Calculated"),
        BRUTEFORCE("Bruteforce"),
        BACKWARDS("Backwards (180°)"),
        STATIC("Static"),
        ECONOMIC("Economic");

        private final String displayName;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        CalculatedType(String name) {
            this.displayName = name;
        }
    }

    public enum EdgeType implements MoonClass_ym {
        EDGE("Edge"),
        DISTANCE("Traveled distance"),
        DELAY("Delay");

        private final String name;
        private static final ScaffoldWalkModule.EdgeType[] VALUES = values();

        @Override
        public String displayName() {
            return this.name;
        }

        @Generated
        EdgeType(String name) {
            this.name = name;
        }
    }

    public enum HypixelType implements MoonClass_ym {
        HYPIXEL("Hypixel", new MoonClass_md()),
        NCP("NCP", new MoonClass_me());

        private final String displayName;
        private final MoonClass_mf tower;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        public MoonClass_mf tower() {
            return this.tower;
        }

        @Generated
        HypixelType(String name, MoonClass_mf towerMode) {
            this.displayName = name;
            this.tower = towerMode;
        }
    }

    public enum NoneType implements MoonClass_ym {
        NONE("None"),
        NORMAL("Normal"),
        JUMP("Jump");

        private final String displayName;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        NoneType(String name) {
            this.displayName = name;
        }
    }

    public enum NormalType implements MoonClass_ym {
        NORMAL("Normal", new MoonClass_mb()),
        HYPIXEL("Hypixel", new MoonClass_ma());

        private final String displayName;
        private final MoonClass_mc sprint;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        public MoonClass_mc sprint() {
            return this.sprint;
        }

        @Generated
        NormalType(String name, MoonClass_mc sprintMode) {
            this.displayName = name;
            this.sprint = sprintMode;
        }
    }

    public enum SimpleType implements MoonClass_ym {
        SIMPLE("Simple"),
        BOX("Box");

        private final String displayName;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        SimpleType(String name) {
            this.displayName = name;
        }
    }
}
