package com.moon.client.module.impl.visual;
import lombok.Getter;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.RenderRenderNameEvent;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.module.impl.player.ThePitModule;
import com.moon.client.render.MoonClass_uc;
import com.moon.client.setting.MoonClass_yk_yo;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yr;
import com.moon.client.setting.MoonClass_yk_ys;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.setting.MoonClass_yk_yu;
import com.moon.client.setting.MoonClass_yk_yv;
import com.moon.client.setting.MoonClass_yk_yz;
import com.moon.client.setting.MoonClass_ym;
import com.moon.client.util.MoonClass_acj;
import com.moon.events.subscription.Subscribe;
import java.awt.Color;
import lombok.Generated;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.IChatComponent;
import org.lwjgl.util.vector.Vector4f;

public class ESPModule extends Module {
    @Getter
    private final MoonClass_uc qJ = MoonClass_ah.aJ().aO().wi();
    @Getter
    private final MoonClass_yk_yz<ESPModule.PlayerType> qK = MoonClass_yk_yz.c("targets", ESPModule.PlayerType.class)
        .a("Targets", ESPModule.PlayerType.PLAYER, ESPModule.PlayerType.SELF)
        .zi();
    @Getter
    private final MoonClass_yk_yp qL = MoonClass_yk_yp.bj("two-d").b("2D", true).yK();
    @Getter
    private final MoonClass_yk_yp qM = MoonClass_yk_yp.bj("two-d-box-enabled").b("Enabled", true).yK();
    @Getter
    private final MoonClass_yk_yr qN = MoonClass_yk_yr.bo("two-d-box-color").c("Color", -1).g(() -> this.qM.value()).yM();
    @Getter
    private final MoonClass_yk_yp qO = MoonClass_yk_yp.bj("two-d-box-infill").b("Infill", false).e(() -> this.qM.value()).yK();
    @Getter
    private final MoonClass_yk_yp qP = MoonClass_yk_yp.bj("two-d-box-cornered").b("Cornered", false).e(() -> this.qM.value()).yK();
    @Getter
    private final MoonClass_yk_yt qQ = MoonClass_yk_yt.br("two-d-box-cornered-corner-factor")
        .a("Corner Factor", 2.0F, 2.0F, 4.0F, 0.1F)
        .i(() -> this.qM.value() && this.qP.value())
        .yS();
    @Getter
    private final MoonClass_yk_yp qR = MoonClass_yk_yp.bj("two-d-box-cornered-relative").b("Relative Corners", true).e(() -> this.qM.value() && this.qP.value()).yK();
    @Getter
    private final MoonClass_yk_yu qS = MoonClass_yk_yu.yT().a("2D Box", this.qM, this.qN, this.qO, this.qP, this.qQ, this.qR).j(() -> this.qL.value()).yU();
    @Getter
    private final MoonClass_yk_yp qT = MoonClass_yk_yp.bj("two-d-name-enabled").b("Enabled", true).yK();
    @Getter
    private final MoonClass_yk_yp qU = MoonClass_yk_yp.bj("two-d-name-custom-color").b("Custom Color", false).e(() -> this.qT.value()).yK();
    @Getter
    private final MoonClass_yk_yr qV = MoonClass_yk_yr.bo("two-d-name-color").c("Color", -1).g(() -> this.qT.value() && this.qU.value()).yM();
    @Getter
    private final MoonClass_yk_yu qW = MoonClass_yk_yu.yT().a("2D Name", this.qT, this.qU, this.qV).j(() -> this.qL.value()).yU();
    @Getter
    private final MoonClass_yk_yp qX = MoonClass_yk_yp.bj("two-d-health-enabled").b("Enabled", true).yK();
    @Getter
    private final MoonClass_yk_yp qY = MoonClass_yk_yp.bj("two-d-show-health").b("Show Amount", true).e(() -> this.qX.value()).yK();
    @Getter
    private final MoonClass_yk_ys<ESPModule.NormalType2> qZ = MoonClass_yk_ys.b("two-d-health-color-type", ESPModule.NormalType2.class)
        .a("Color Mode", ESPModule.NormalType2.NORMAL)
        .h(() -> this.qX.value())
        .yO();
    @Getter
    private final MoonClass_yk_yr ra = MoonClass_yk_yr.bo("two-d-health-color-one")
        .c("Color", -1)
        .g(() -> this.qX.value() && this.qZ.value() != ESPModule.NormalType2.NORMAL)
        .yM();
    @Getter
    private final MoonClass_yk_yr rb = MoonClass_yk_yr.bo("two-d-health-color-two")
        .c("Second Color", Color.RED.getRGB())
        .g(() -> this.qX.value() && this.qZ.value() == ESPModule.NormalType2.GRADIENT)
        .yM();
    @Getter
    private final MoonClass_yk_yu rc = MoonClass_yk_yu.yT().a("2D Health", this.qX, this.qY, this.qZ, this.ra, this.rb).j(() -> this.qL.value()).yU();
    @Getter
    private final MoonClass_yk_yp rd = MoonClass_yk_yp.bj("two-d-armor-enabled").b("Enabled", true).yK();
    @Getter
    private final MoonClass_yk_ys<ESPModule.StaticType> re = MoonClass_yk_ys.b("two-d-armor-color-type", ESPModule.StaticType.class)
        .a("Color Mode", ESPModule.StaticType.STATIC)
        .h(() -> this.rd.value())
        .yO();
    @Getter
    private final MoonClass_yk_yr rf = MoonClass_yk_yr.bo("two-d-armor-color-one").c("Color", -1).g(() -> this.rd.value()).yM();
    @Getter
    private final MoonClass_yk_yr rg = MoonClass_yk_yr.bo("two-d-armor-color-two")
        .c("Second Color", Color.RED.getRGB())
        .g(() -> this.rd.value() && this.re.value() == ESPModule.StaticType.GRADIENT)
        .yM();
    @Getter
    private final MoonClass_yk_yu rh = MoonClass_yk_yu.yT().a("2D Armor", this.rd, this.re, this.rf, this.rg).j(() -> this.qL.value()).yU();
    @Getter
    private final MoonClass_yk_yp ri = MoonClass_yk_yp.bj("two-d-item-enabled").b("Enabled", true).yK();
    @Getter
    private final MoonClass_yk_yp rj = MoonClass_yk_yp.bj("two-d-item-name").b("Show Name", true).e(() -> this.ri.value()).yK();
    @Getter
    private final MoonClass_yk_yp rk = MoonClass_yk_yp.bj("two-d-item-tex").b("Show Texture", false).e(() -> this.ri.value()).yK();
    @Getter
    private final MoonClass_yk_yr rl = MoonClass_yk_yr.bo("two-d-item-color").c("Texture Color", -1).g(() -> this.ri.value() && this.rk.value()).yM();
    @Getter
    private final MoonClass_yk_yu rm = MoonClass_yk_yu.yT().a("2D Held Item", this.ri, this.rj, this.rk, this.rl).j(() -> this.qL.value()).yU();
    @Getter
    private final MoonClass_yk_yp rn = MoonClass_yk_yp.bj("two-d-indicator-enabled").b("Enabled", false).yK();
    @Getter
    private final MoonClass_yk_yz<ESPModule.BlockType> ro = MoonClass_yk_yz.c("two-d-indicator-types", ESPModule.BlockType.class)
        .a("Types", ESPModule.BlockType.BLOCK)
        .o(() -> this.rn.value())
        .zi();
    @Getter
    private final MoonClass_yk_yu rp = MoonClass_yk_yu.yT().a("2D Indicators", this.rn, this.ro).j(() -> this.qL.value()).yU();
    @Getter
    private final MoonClass_yk_yp rq = MoonClass_yk_yp.bj("glow").b("Glow", false).yK();
    @Getter
    private final MoonClass_yk_yv rr = MoonClass_yk_yv.bu("glow-outline-intensity").a("Radius", 16, 0, 100, 1).yY();
    @Getter
    private final MoonClass_yk_yo rs = MoonClass_yk_yo.bh("glow-alpha-bezier")
        .b("Alpha Curve", 1.0F, 0.3F)
        .b(new float[]{0.25F, 1.0F}, new float[]{0.6F, 1.0F})
        .yJ();
    @Getter
    private final MoonClass_yk_ys<ESPModule.KawaseType> rt = MoonClass_yk_ys.b("glow-blur-type", ESPModule.KawaseType.class)
        .a("Blur Type", ESPModule.KawaseType.KAWASE)
        .yO();
    @Getter
    private final MoonClass_yk_yv ru = MoonClass_yk_yv.bu("glow-iterations")
        .a("Blur Iterations", 2, 1, 5, 1)
        .k(() -> this.rt.value() == ESPModule.KawaseType.KAWASE)
        .yY();
    @Getter
    private final MoonClass_yk_yt rv = MoonClass_yk_yt.br("glow-radius")
        .a("Blur Offset", 3.0F, 1.0F, 10.0F, 0.1F)
        .i(() -> this.rt.value() == ESPModule.KawaseType.KAWASE)
        .yS();
    @Getter
    private final MoonClass_yk_yt rw = MoonClass_yk_yt.br("glow-alpha")
        .a("Blur Exposure", 1.0F, 1.0F, 3.0F, 0.1F)
        .i(() -> this.rt.value() == ESPModule.KawaseType.KAWASE)
        .yS();
    @Getter
    private final MoonClass_yk_yv rx = MoonClass_yk_yv.bu("glow-bloom-levels")
        .a("Bloom Levels", 5, 1, 8, 1)
        .k(() -> this.rt.value() == ESPModule.KawaseType.BLOOM)
        .yY();
    @Getter
    private final MoonClass_yk_yt ry = MoonClass_yk_yt.br("glow-bloom-spread")
        .a("Bloom Spread", 2.0F, 1.0F, 2.5F, 0.05F)
        .i(() -> this.rt.value() == ESPModule.KawaseType.BLOOM)
        .yS();
    @Getter
    private final MoonClass_yk_yt rz = MoonClass_yk_yt.br("glow-bloom-intensity")
        .a("Bloom Intensity", 1.0F, 0.1F, 5.0F, 0.1F)
        .i(() -> this.rt.value() == ESPModule.KawaseType.BLOOM)
        .yS();
    @Getter
    private final MoonClass_yk_yt rA_2 = MoonClass_yk_yt.br("glow-bloom-opacity")
        .a("Bloom Opacity", 0.3F, 0.0F, 1.0F, 0.05F)
        .i(() -> this.rt.value() == ESPModule.KawaseType.BLOOM)
        .yS();
    @Getter
    private final MoonClass_yk_yp rB_2 = MoonClass_yk_yp.bj("glow-cut-inside").b("Cut Entity", false).bk("Removes the blurred glow from inside the entity").yK();
    @Getter
    private final MoonClass_yk_yp rC_2 = MoonClass_yk_yp.bj("glow-distance-scale")
        .b("Distance Scaling", false)
        .bk("Shrinks the width for entities further away from the camera")
        .yK();
    @Getter
    private final MoonClass_yk_yt rD_2 = MoonClass_yk_yt.br("glow-scale-distance")
        .a("Full radius distance", 8.0F, 1.0F, 64.0F, 0.5F)
        .bs("Distance in blocks up to which the full radius is used")
        .i(this.rC_2::value)
        .yS();
    @Getter
    private final MoonClass_yk_yv rE_2 = MoonClass_yk_yv.bu("glow-min-radius").a("Min radius", 2, 0, 50, 1).k(this.rC_2::value).yY();
    @Getter
    private final MoonClass_yk_yu rF_2 = MoonClass_yk_yu.yT()
        .a("Glow Settings", this.rr, this.rs, this.rC_2, this.rD_2, this.rE_2, this.rt, this.ru, this.rv, this.rw, this.rx, this.ry, this.rz, this.rA_2, this.rB_2)
        .j(this.rq::value)
        .yU();
    @Getter
    private final MoonClass_yk_yp rG_2 = MoonClass_yk_yp.bj("outline").b("Outline", false).yK();
    @Getter
    private final MoonClass_yk_yv rH_2 = MoonClass_yk_yv.bu("outline-outline-intensity").a("Radius", 1, 0, 100, 1).yY();
    @Getter
    private final MoonClass_yk_yt rI_2 = MoonClass_yk_yt.br("outline-brightness").a("Brightness", 0.0F, 0.0F, 1.0F, 0.05F).yS();
    @Getter
    private final MoonClass_yk_yt rJ_2 = MoonClass_yk_yt.br("outline-contrast").a("Contrast", 1.0F, 0.0F, 5.0F, 0.05F).yS();
    @Getter
    private final MoonClass_yk_yt rK_2 = MoonClass_yk_yt.br("outline-saturation").a("Saturation", 1.0F, 0.0F, 5.0F, 0.05F).yS();
    @Getter
    private final MoonClass_yk_yu rL_2 = MoonClass_yk_yu.yT().a("Outline Settings", this.rH_2, this.rI_2, this.rJ_2, this.rK_2).j(() -> this.rG_2.value()).yU();
    @Getter
    private final MoonClass_yk_yr rM_2 = MoonClass_yk_yr.bo("glow-player-color").c("Player Color", -161275).g(() -> this.qK.b(ESPModule.PlayerType.PLAYER)).yM();
    @Getter
    private final MoonClass_yk_yr rN_2 = MoonClass_yk_yr.bo("glow-animal-color")
        .c("Animal Color", -15335949)
        .g(() -> this.qK.b(ESPModule.PlayerType.ANIMAL))
        .yM();
    @Getter
    private final MoonClass_yk_yr rO_2 = MoonClass_yk_yr.bo("glow-mobs-color").c("Mob Color", -13697734).g(() -> this.qK.b(ESPModule.PlayerType.MOB)).yM();
    @Getter
    private final MoonClass_yk_yr rP_2 = MoonClass_yk_yr.bo("glow-hurttime-color").c("Hurt Color", -175277).bp("Used while the entity is taking damage").yM();
    @Getter
    private final MoonClass_yk_yp rQ_2 = MoonClass_yk_yp.bj("glow-hurttime-fade").b("Fade Hurt Color", false).yK();
    @Getter
    private final MoonClass_yk_yu rR_2 = MoonClass_yk_yu.yT()
        .a("Glow & Outline Colors", this.rM_2, this.rN_2, this.rO_2, this.rP_2, this.rQ_2)
        .j(() -> this.rq.value() || this.rG_2.value())
        .yU();
    @Getter
    private final MoonClass_yk_yp rS_2 = MoonClass_yk_yp.bj("box").b("3D Box", false).yK();
    @Getter
    private final MoonClass_yk_yr rT_2 = MoonClass_yk_yr.bo("box-normal-color").c("Color", Color.BLUE.getRGB()).yM();
    @Getter
    private final MoonClass_yk_yp rU_2 = MoonClass_yk_yp.bj("box-mark-target").b("Mark Target", true).yK();
    @Getter
    private final MoonClass_yk_yr rV_2 = MoonClass_yk_yr.bo("box-target-color").c("Target Color", Color.RED.getRGB()).g(() -> this.rU_2.value()).yM();
    @Getter
    private final MoonClass_yk_yt rW_2 = MoonClass_yk_yt.br("box-opacity").a("Opacity", 0.3F, 0.01F, 1.0F, 0.01F).yS();
    @Getter
    private final MoonClass_yk_yp rX_2 = MoonClass_yk_yp.bj("box-outline").b("Outline", true).yK();
    @Getter
    private final MoonClass_yk_yt rY_2 = MoonClass_yk_yt.br("box-width-expansion").a("Width Expansion", 0.0F, 0.0F, 1.0F, 0.01F).yS();
    @Getter
    private final MoonClass_yk_yt rZ_2 = MoonClass_yk_yt.br("box-height-expansion").a("Height Expansion", 0.0F, 0.0F, 1.0F, 0.01F).yS();
    @Getter
    private final MoonClass_yk_yu sa = MoonClass_yk_yu.yT()
        .a("3D Box Settings", this.rT_2, this.rU_2, this.rV_2, this.rW_2, this.rX_2, this.rY_2, this.rZ_2)
        .j(() -> this.rS_2.value())
        .yU();
    @Getter
    private ThePitModule sb;

    public ESPModule(String name, String label, String description, CombatEnum_gk category) {
        super(name, label, description, category);
    }

    @Subscribe
    public void a(RenderRenderNameEvent event) {
        Entity entity = event.getDU();
        Vector4f projected = entity.projected();
        if (projected != null && this.j(entity) && MoonClass_acj.q(entity)) {
            if (this.qL.value() && this.qT.value()) {
                event.cP(true);
            }
        }
    }

    public boolean j(Entity entity) {
        this.eo();
        if (entity == eb.thePlayer) {
            return this.qK.b(ESPModule.PlayerType.SELF) && eb.gameSettings.thirdPersonView != 0;
        }

        if (entity.getMaxFallHeight() == -84 || entity.getMaxFallHeight() == -42) {
            return false;
        }

        if (entity.isSneaking() && !this.qK.b(ESPModule.PlayerType.INVISIBLE)) {
            return false;
        }

        if (entity instanceof EntityMob && this.qK.b(ESPModule.PlayerType.MOB)) {
            return true;
        }

        if ((entity instanceof EntityAnimal || entity instanceof EntityVillager || entity instanceof EntitySquid) && this.qK.b(ESPModule.PlayerType.ANIMAL)) {
            return true;
        }

        if (entity instanceof EntityPlayer player && this.qK.b(ESPModule.PlayerType.PLAYER)) {
            boolean pitEnabled = this.sb.cT() && this.sb.getOe().value();
            NetworkPlayerInfo playerInfo = eb.getNetHandler().getPlayerInfo(player.getUniqueID());
            if (playerInfo == null) {
                return true;
            }

            IChatComponent displayComponent = playerInfo.getDisplayName();
            if (displayComponent == null) {
                return true;
            }

            boolean validName = !playerInfo.Ql().startsWith("*");
            return !pitEnabled || !validName;
        } else {
            return false;
        }
    }

    public void eo() {
        if (this.sb == null) {
            this.sb = MoonClass_ah.aJ().ak().f(ThePitModule.class);
        }
    }

    public enum BlockType implements MoonClass_ym {
        BLOCK("Block"),
        SNEAK("Sneak"),
        LOW_HP("Low HP");

        private final String displayName;

        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        BlockType(String label) {
            this.displayName = label;
        }
    }

    public enum KawaseType implements MoonClass_ym {
        KAWASE("Kawase"),
        BLOOM("Bloom");

        private final String displayName;

        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        KawaseType(String label) {
            this.displayName = label;
        }
    }

    public enum NormalType implements MoonClass_ym {
        NORMAL("Normal"),
        STATIC("Static");

        private final String displayName;

        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        NormalType(String label) {
            this.displayName = label;
        }
    }

    public enum NormalType2 implements MoonClass_ym {
        NORMAL("Normal"),
        GRADIENT("Gradient"),
        STATIC("Static");

        private final String displayName;

        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        NormalType2(String label) {
            this.displayName = label;
        }
    }

    public enum PlayerType implements MoonClass_ym {
        PLAYER("Players"),
        SELF("Self"),
        ANIMAL("Animals"),
        MOB("Mobs"),
        INVISIBLE("Invisibles");

        private final String displayName;

        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        PlayerType(String label) {
            this.displayName = label;
        }
    }

    public enum StaticType implements MoonClass_ym {
        STATIC("Static"),
        GRADIENT("Gradient");

        private final String displayName;

        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        StaticType(String label) {
            this.displayName = label;
        }
    }
}
