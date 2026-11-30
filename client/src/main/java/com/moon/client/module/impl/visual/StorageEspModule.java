package com.moon.client.module.impl.visual;
import lombok.Getter;

import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yr;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.setting.MoonClass_yk_yu;
import java.awt.Color;

public class StorageEspModule extends Module {
    @Getter
    private final MoonClass_yk_yp uB = MoonClass_yk_yp.bj("two-d").b("2D", true).yK();
    @Getter
    private final MoonClass_yk_yp uC = MoonClass_yk_yp.bj("two-d-box-enabled").b("Enabled", true).yK();
    @Getter
    private final MoonClass_yk_yp uD = MoonClass_yk_yp.bj("two-d-box-cornered").b("Cornered", false).e(this.uC::value).yK();
    @Getter
    private final MoonClass_yk_yp uE = MoonClass_yk_yp.bj("two-d-box-cornered-relative").b("Relative Corners", true).e(() -> this.uC.value() && this.uD.value()).yK();
    @Getter
    private final MoonClass_yk_yt uF = MoonClass_yk_yt.br("two-d-box-cornered-corner-factor")
        .a("Corner Factor", 2.0F, 2.0F, 4.0F, 0.1F)
        .i(() -> this.uC.value() && this.uD.value())
        .yS();
    @Getter
    private final MoonClass_yk_yp uG = MoonClass_yk_yp.bj("two-d-box-infill").b("Infill", false).e(this.uC::value).yK();
    @Getter
    private final MoonClass_yk_yr uH = MoonClass_yk_yr.bo("two-d-box-norm-color").c("Normal Color", -1).g(this.uC::value).yM();
    @Getter
    private final MoonClass_yk_yr uI = MoonClass_yk_yr.bo("two-d-box-red-color").c("Redstone Color", Color.RED.getRGB()).g(this.uC::value).yM();
    @Getter
    private final MoonClass_yk_yr uJ = MoonClass_yk_yr.bo("two-d-box-end-color").c("Ender Color", Color.PINK.getRGB()).g(this.uC::value).yM();
    @Getter
    private final MoonClass_yk_yu uK = MoonClass_yk_yu.yT().a("Box Settings", this.uC, this.uD, this.uE, this.uF, this.uG, this.uH, this.uI, this.uJ).yU();
    @Getter
    private final MoonClass_yk_yp uL = MoonClass_yk_yp.bj("glow").b("Glow", false).bk("Glow properties have to be configured inside ESP").yK();
    @Getter
    private final MoonClass_yk_yr uM = MoonClass_yk_yr.bo("glow-norm-color").c("Normal Color", Color.BLUE.getRGB()).yM();
    @Getter
    private final MoonClass_yk_yr uN = MoonClass_yk_yr.bo("glow-red-color").c("Redstone Color", Color.RED.getRGB()).yM();
    @Getter
    private final MoonClass_yk_yr uO = MoonClass_yk_yr.bo("glow-end-color").c("Ender Color", Color.PINK.getRGB()).yM();
    @Getter
    private final MoonClass_yk_yp uP = MoonClass_yk_yp.bj("outline").b("Outline", false).bk("Outline properties have to be configured inside ESP").yK();
    @Getter
    private final MoonClass_yk_yu uQ = MoonClass_yk_yu.yT().a("Color Settings", this.uM, this.uN, this.uO).yU();
    @Getter
    private final MoonClass_yk_yp uR = MoonClass_yk_yp.bj("box").b("Box", false).yK();
    @Getter
    private final MoonClass_yk_yp uS = MoonClass_yk_yp.bj("box-outline").b("Outline", true).yK();
    @Getter
    private final MoonClass_yk_yt uT = MoonClass_yk_yt.br("box-opacity").a("Opacity", 0.3F, 0.01F, 1.0F, 0.01F).yS();
    @Getter
    private final MoonClass_yk_yu uU = MoonClass_yk_yu.yT().a("Box Settings", this.uS, this.uT).yU();
    @Getter
    private final MoonClass_yk_yr uV = MoonClass_yk_yr.bo("box-norm-color").c("Normal Color", Color.BLUE.getRGB()).yM();
    @Getter
    private final MoonClass_yk_yr uW = MoonClass_yk_yr.bo("box-red-color").c("Redstone Color", Color.RED.getRGB()).yM();
    @Getter
    private final MoonClass_yk_yr uX = MoonClass_yk_yr.bo("box-end-color").c("Ender Color", Color.PINK.getRGB()).yM();
    @Getter
    private final MoonClass_yk_yu uY = MoonClass_yk_yu.yT().a("Color Settings", this.uV, this.uW, this.uX).yU();

    public StorageEspModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }
}
