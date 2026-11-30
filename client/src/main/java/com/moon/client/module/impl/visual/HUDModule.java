package com.moon.client.module.impl.visual;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.EntityRendererUpdateCameraAndRenderEvent2;
import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.event.impl.mxEvent;
import com.moon.client.event.impl.mxEvent2;
import com.moon.client.event.impl.nnEvent;
import com.moon.client.hud.DraggableComponentProperties;
import com.moon.client.hud.MoonClass_nk;
import com.moon.client.hud.MoonClass_ol;
import com.moon.client.hud.MoonClass_oo;
import com.moon.client.hud.MoonClass_ooImpl_or;
import com.moon.client.hud.MoonClass_pm;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.profiler.MoonClass_pr;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yr;
import com.moon.client.setting.MoonClass_yk_ys;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.setting.MoonClass_yk_yu;
import com.moon.client.setting.MoonClass_yk_yv;
import com.moon.client.setting.MoonClass_yk_yz;
import com.moon.client.setting.MoonClass_yk_za;
import com.moon.client.setting.MoonClass_ym;
import com.moon.client.via.MoonClass_qd;
import com.moon.client.via.MoonClass_qg;
import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import lombok.Generated;
import net.minecraft.client.renderer.GlStateManager;

public class HUDModule extends Module {
    private static final MoonClass_pm sd = MoonClass_pr.au("HUD rebuild");
    private static final MoonClass_pm se = MoonClass_pr.av("HUD components");
    @Accessors(fluent = true)
    @Setter
    @Getter
    private boolean sf = true;
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_ys<HUDModule.RobotoType> sg = MoonClass_yk_ys.b("custom-font-type", HUDModule.RobotoType.class)
        .a("Font", HUDModule.RobotoType.ROBOTO)
        .bq("Font used by every HUD element that has Custom Font enabled")
        .yO();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yt sh = MoonClass_yk_yt.br("scale").a("Scale", 1.0F, 0.5F, 4.0F, 0.1F).g((oldValue, newValue) -> this.sf = true).yS();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yp si = MoonClass_yk_yp.bj("al-enabled").b("Enabled", true).yK();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yz<CombatEnum_gk> sj = MoonClass_yk_yz.c("shown-categories", CombatEnum_gk.class)
        .a("Shown Categories", CombatEnum_gk.values())
        .o(() -> this.si.value())
        .l((oldMap, newMap) -> {
            for (CombatEnum_gk category : oldMap.keySet()) {
                boolean wasShown = (Boolean)oldMap.get(category);
                boolean isShown = (Boolean)newMap.get(category);
                if (isShown != wasShown) {
                    MoonClass_ah.aJ().aj().publish(new mxEvent2(category, isShown));
                    break;
                }
            }
        })
        .zi();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yp sk = MoonClass_yk_yp.bj("al-custom-font").b("Custom Font", true).yK();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yt sl = MoonClass_yk_yt.br("al-font-size").a("Font Size", 9.0F, 5.0F, 14.0F, 0.25F).i(() -> this.sk.value()).yS();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yp sm = MoonClass_yk_yp.bj("al-text-shadow").b("Shadow", true).yK();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_ys<HUDModule.NormalType> sn = MoonClass_yk_ys.b("al-module-name-formatting", HUDModule.NormalType.class)
        .a("Name Formatting", HUDModule.NormalType.NORMAL)
        .f((oldValue, newValue) -> eb.addScheduledTask(() -> MoonClass_ah.aJ().aj().publish(new mxEvent())))
        .yO();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_ys<HUDModule.SpaceType> so = MoonClass_yk_ys.b("al-suffix-type", HUDModule.SpaceType.class)
        .a("Suffix Style", HUDModule.SpaceType.SPACE)
        .f((oldValue, newValue) -> eb.addScheduledTask(() -> MoonClass_ah.aJ().aj().publish(new mxEvent())))
        .yO();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yu sp = MoonClass_yk_yu.yT().a("Text", this.sk, this.sl, this.sm, this.sn, this.so).j(() -> this.si.value()).yU();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_ys<HUDModule.StaticType> sq = MoonClass_yk_ys.b("al-text-color", HUDModule.StaticType.class)
        .a("Color Mode", HUDModule.StaticType.GRADIENT)
        .yO();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yp sr = MoonClass_yk_yp.bj("al-clickgui-color")
        .b("Use Click GUI Color", false)
        .bk("Uses the click-gui accent as the primary color")
        .e(() -> this.sq.value() != HUDModule.StaticType.INDIVIDUAL && this.sq.value() != HUDModule.StaticType.MOON && this.sq.value() != HUDModule.StaticType.ASTOLFO)
        .yK();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yr ss = MoonClass_yk_yr.bo("al-color-one").c("Color", -10295554).g(() -> !this.sr.value()).yM();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yr st = MoonClass_yk_yr.bo("al-color-two")
        .c("Second Color", -7458050)
        .g(() -> this.sq.value() == HUDModule.StaticType.GRADIENT)
        .yM();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yt su = MoonClass_yk_yt.br("al-fade-offset")
        .a("Fade Offset", 0.8F, 0.1F, 1.5F, 0.1F)
        .i(() -> this.sq.value() != HUDModule.StaticType.STATIC && this.sq.value() != HUDModule.StaticType.INDIVIDUAL)
        .yS();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yu sv = MoonClass_yk_yu.yT().a("Colors", this.sq, this.sr, this.ss, this.st, this.su).j(() -> this.si.value()).yU();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yp sw = MoonClass_yk_yp.bj("al-background").b("Enabled", true).yK();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yr sx = MoonClass_yk_yr.bo("al-background-color").c("Color", -16777216).g(() -> this.sw.value()).yM();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yv sy = MoonClass_yk_yv.bu("al-background-opacity").a("Opacity", 80, 0, 255, 1).k(() -> this.sw.value()).yY();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yp sz = MoonClass_yk_yp.bj("al-background-colored-glow")
        .b("Colored Glow", false)
        .bk("Tints the background glow with the text color")
        .e(() -> this.sw.value())
        .yK();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yp sA = MoonClass_yk_yp.bj("al-rounded").b("Rounded", false).yK();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yt sB = MoonClass_yk_yt.br("al-radius")
        .a("Radius", 4.0F, 1.0F, 10.0F, 0.5F)
        .bs("Corner radius of the module list, limited by the row height")
        .i(() -> this.sA.value())
        .yS();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yu sC = MoonClass_yk_yu.yT().a("Background", this.sw, this.sx, this.sy, this.sz, this.sA, this.sB).j(() -> this.si.value()).yU();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yp sD_2 = MoonClass_yk_yp.bj("al-sidebar").b("Enabled", true).yK();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_ys<HUDModule.RightType> sE_2 = MoonClass_yk_ys.b("al-sidebar-type", HUDModule.RightType.class)
        .a("Style", HUDModule.RightType.RIGHT)
        .h(() -> this.sD_2.value())
        .yO();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yt sF_2 = MoonClass_yk_yt.br("al-outline-width")
        .a("Outline Width", 1.0F, 0.5F, 3.0F, 0.25F)
        .i(() -> this.sD_2.value() && this.sE_2.value() == HUDModule.RightType.OUTLINE)
        .yS();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_ys<HUDModule.SyncType2> sG_2 = MoonClass_yk_ys.b("al-sidebar-color", HUDModule.SyncType2.class)
        .a("Color Mode", HUDModule.SyncType2.SYNC)
        .h(() -> this.sD_2.value())
        .yO();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yr sH_2 = MoonClass_yk_yr.bo("al-color-one-sb")
        .c("Color", -1)
        .g(() -> this.sD_2.value() && this.sG_2.value() != HUDModule.SyncType2.SYNC)
        .yM();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yr sI_2 = MoonClass_yk_yr.bo("al-color-two-sb")
        .c("Second Color", -1)
        .g(() -> this.sD_2.value() && this.sG_2.value() == HUDModule.SyncType2.GRADIENT)
        .yM();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yt sJ_2 = MoonClass_yk_yt.br("al-fade-offset-sb")
        .a("Fade Offset", 0.8F, 0.1F, 1.5F, 0.1F)
        .i(() -> this.sD_2.value() && (this.sG_2.value() == HUDModule.SyncType2.GRADIENT || this.sG_2.value() == HUDModule.SyncType2.PULSING))
        .yS();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yu sK_2 = MoonClass_yk_yu.yT()
        .a("Sidebar", this.sD_2, this.sE_2, this.sF_2, this.sG_2, this.sH_2, this.sI_2, this.sJ_2)
        .j(() -> this.si.value())
        .yU();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yv sL_2 = MoonClass_yk_yv.bu("al-offset")
        .a("Screen Offset", 0, 0, 10, 1)
        .bv("Distance between the module list and the screen corner")
        .yY();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yv sM_2 = MoonClass_yk_yv.bu("al-spacing").a("Vertical Spacing", 3, 1, 10, 1).yY();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yt sN_2 = MoonClass_yk_yt.br("al-hor-spacing").a("Horizontal Spacing", 3.0F, 1.0F, 5.0F, 0.5F).yS();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yu sO_2 = MoonClass_yk_yu.yT().a("Layout", this.sL_2, this.sM_2, this.sN_2).j(() -> this.si.value()).yU();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_yk_yu sP_2 = MoonClass_yk_yu.yT().a("Module List", this.si, this.sj, this.sp, this.sv, this.sC, this.sK_2, this.sO_2).yU();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yp sQ_2 = MoonClass_yk_yp.bj("wm-enabled").b("Enabled", true).yK();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_ys<HUDModule.TextType> sR_2 = MoonClass_yk_ys.b("wm-mode", HUDModule.TextType.class)
        .a("Mode", HUDModule.TextType.LOGO)
        .h(() -> this.sQ_2.value())
        .yO();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_za sS_2 = MoonClass_yk_za.bG("wm-clientname")
        .l("Client Name", "Moon")
        .p(() -> this.sQ_2.value() && this.sR_2.value() == HUDModule.TextType.TEXT)
        .zj();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yp sT_2 = MoonClass_yk_yp.bj("wm-custom-font")
        .b("Custom Font", true)
        .e(() -> this.sQ_2.value() && this.sR_2.value() == HUDModule.TextType.TEXT)
        .yK();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_ys<HUDModule.SyncType> sU_2 = MoonClass_yk_ys.b("wm-color", HUDModule.SyncType.class)
        .a("Color Mode", HUDModule.SyncType.SYNC)
        .h(() -> this.sQ_2.value())
        .yO();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yr sV_2 = MoonClass_yk_yr.bo("wm-color-one")
        .c("Color", -1)
        .g(() -> this.sQ_2.value() && this.sU_2.value() != HUDModule.SyncType.SYNC)
        .yM();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yr sW_2 = MoonClass_yk_yr.bo("wm-color-two")
        .c("Second Color", -1)
        .g(() -> this.sQ_2.value() && this.sU_2.value() == HUDModule.SyncType.GRADIENT)
        .yM();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yu sX_2 = MoonClass_yk_yu.yT().a("Watermark", this.sQ_2, this.sR_2, this.sS_2, this.sT_2, this.sU_2, this.sV_2, this.sW_2).yU();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yp sY_2 = MoonClass_yk_yp.bj("info-fps-enabled").b("Show FPS", true).yK();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yp sZ_2 = MoonClass_yk_yp.bj("info-bps-enabled").b("Show BPS", true).yK();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yp ta = MoonClass_yk_yp.bj("info-build-enabled").b("Show Build", true).yK();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yp tb = MoonClass_yk_yp.bj("info-custom-font").b("Custom Font", true).yK();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_ys<HUDModule.SyncType> tc = MoonClass_yk_ys.b("info-prefix-color", HUDModule.SyncType.class)
        .a("Prefix Color Mode", HUDModule.SyncType.SYNC)
        .yO();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yr td = MoonClass_yk_yr.bo("info-prefix-col-one").c("Prefix Color", -1).g(() -> this.tc.value() != HUDModule.SyncType.SYNC).yM();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yr te = MoonClass_yk_yr.bo("info-prefix-col-two")
        .c("Second Prefix Color", -1)
        .g(() -> this.tc.value() == HUDModule.SyncType.GRADIENT)
        .yM();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yu tf = MoonClass_yk_yu.yT().a("Information", this.sY_2, this.sZ_2, this.ta, this.tb, this.tc, this.td, this.te).yU();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yp tg = MoonClass_yk_yp.bj("pot-enabled").b("Enabled", true).yK();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yp th = MoonClass_yk_yp.bj("pot-show-icons").b("Show Icons", true).e(() -> this.tg.value()).yK();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yp ti = MoonClass_yk_yp.bj("pot-custom-font").b("Custom Font", true).e(() -> this.tg.value()).yK();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yu tj = MoonClass_yk_yu.yT().a("Potions", this.tg, this.th, this.ti).yU();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yp tk = MoonClass_yk_yp.bj("pit-event-tracker").b("Enabled", false).yK();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_ys<HUDModule.ModernType> tl = MoonClass_yk_ys.b("pit-event-tracker-style", HUDModule.ModernType.class)
        .a("Style", HUDModule.ModernType.MODERN)
        .h(() -> this.tk.value())
        .yO();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yp tm = MoonClass_yk_yp.bj("pit-event-tracker-running").b("Show Running Event", true).e(() -> this.tk.value()).yK();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yp tn = MoonClass_yk_yp.bj("pit-event-tracker-major").b("Only Major Events", false).e(() -> this.tk.value()).yK();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yp to = MoonClass_yk_yp.bj("pit-event-tracker-hide-title").b("Hide Title", false).e(() -> this.tk.value()).yK();
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_yk_yu tp = MoonClass_yk_yu.yT().a("Pit Event Tracker", this.tk, this.tl, this.tm, this.tn, this.to).yU();
    @Accessors(fluent = true)
    @Getter
    private MoonClass_qg qB;
    @Accessors(fluent = true)
    @Getter
    private MoonClass_qg qC;
    @Accessors(fluent = true)
    @Getter
    private MoonClass_qg tq;
    @Accessors(fluent = true)
    @Getter
    private MoonClass_qg tr;
    @Accessors(fluent = true)
    @Getter
    private MoonClass_qg ts;
    @Accessors(fluent = true)
    @Getter
    private MoonClass_qg qA;
    @Accessors(fluent = true)
    @Getter
    private MoonClass_qg tt;
    @Accessors(fluent = true)
    @Getter
    private MoonClass_qg tu;
    @Accessors(fluent = true)
    @Getter
    private MoonClass_qg tv;
    @Accessors(fluent = true)
    @Getter
    private MoonClass_qg tw;
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_nk tx = new MoonClass_nk();
    @Accessors(fluent = true)
    @Getter
    private long ty;
    @Accessors(fluent = true)
    @Getter
    public final List<MoonClass_ol> tz = new ArrayList<>();
    @Accessors(fluent = true)
    @Getter
    public final List<MoonClass_oo> tA_2 = new ArrayList<>();
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_ooImpl_or pA;

    public HUDModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        this.sf(true);
    }

    @Subscribe(priority = Priority.LOWEST)
    public void a(EntityRendererUpdateCameraAndRenderEvent2 event) {
        try (MoonClass_pr.Inner_a rebuildScope = sd.sr()) {
            MoonClass_un font = this.sg.value().supplier().get();
            if (this.sf) {
                this.sf = false;
                this.ty++;
                if (this.qB != null) {
                    this.qB.Dq().rV();
                }

                if (this.qC != null) {
                    this.qC.Dq().rV();
                }

                if (this.tq != null) {
                    this.tq.Dq().rV();
                }

                if (this.tr != null) {
                    this.tr.Dq().rV();
                }

                if (this.ts != null) {
                    this.ts.Dq().rV();
                }

                if (this.qA != null) {
                    this.qA.Dq().rV();
                }

                if (this.tu != null) {
                    this.tu.Dq().rV();
                }

                if (this.tt != null) {
                    this.tt.Dq().rV();
                }

                if (this.tv != null) {
                    this.tv.Dq().rV();
                }

                if (this.tw != null) {
                    this.tw.Dq().rV();
                }

                this.qB = MoonClass_qg.tf().b(RectangleEnum_sk.RECTANGLE).tj().tl().tm();
                this.tr = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tj().tl().tm();
                this.ts = MoonClass_qg.tf().b(RectangleEnum_sk.STEPPED_SHAPE).tj().tl().tm();
                this.qA = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).tj().tl().b(font).tm();
                this.tv = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).tj().tl().b(MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.MATERIAL_ICONS)).tm();
                this.qC = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tj().tl().tm();
                this.tq = MoonClass_qg.tf().b(RectangleEnum_sk.STEPPED_SHAPE).tj().tl().tm();
                this.tu = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tj().tl().tm();
                this.tt = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).tj().tl().b(font).tm();
                this.tw = MoonClass_qg.tf().b(RectangleEnum_sk.OUTLINE_ROUNDED_RECTANGLE).tj().tl().tm();

                for (MoonClass_oo hudElement : this.tA_2) {
                    hudElement.e(this.qB);
                    hudElement.f(this.tr);
                    hudElement.g(this.qC);
                    hudElement.h(this.qA);
                }

                for (MoonClass_ol component : this.tz) {
                    if (component.qL()) {
                        DraggableComponentProperties properties = component.qK();
                        if (!properties.disableTitle()) {
                            float titleWidth = font.a(properties.title(), 12.0F);
                            font.b(this.tt, properties.title(), 12.0F, component.x() + component.yG() / 2.0F - titleWidth / 2.0F, component.y() + 4.0F, -1);
                            component.yG(Math.max(component.yG(), titleWidth + 8.0F));
                        }

                        component.yH(Math.max(component.yH(), properties.disableTitle() ? 4.0F : 8.0F + font.M(12.0F)));
                        if (!properties.disableBackground()) {
                            this.tr.a(MoonClass_sjImpl_sq.a(component.x() - 1.0F, component.y() - 1.0F, component.yG() + 2.0F, component.yH() + 2.0F, 6.0F, Integer.MIN_VALUE));
                            this.qC
                                .a(MoonClass_sjImpl_sq.a(component.x() - 1.0F, component.y() - 1.0F, component.yG() + 2.0F, component.yH() + 2.0F, 6.0F, Color.BLACK.getRGB()));
                        }

                        component.yI(component.x() + 4.0F);
                        component.yJ(component.y() + (properties.disableTitle() ? 4.0F : 8.0F + font.M(12.0F)));
                        component.e(this.qB);
                        component.g(this.qC);
                        component.f(this.tr);
                        component.h(this.tt);
                    }
                }
            }
        }
    }

    @Subscribe(priority = Priority.LOWEST)
    public void b(nnEvent event) {
        try (MoonClass_pr.Inner_a componentsScope = se.sr()) {
            if (eb.gameSettings.showDebugInfo) {
                return;
            }

            if (this.qC != null) {
                this.tx.a(this.ty, this::na);
            }

            GlStateManager.enableRescaleNormal();
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            MoonClass_qd.e(this.sh.value(), this.sh.value(), 1.0F);
            this.qB.render();
            this.tr.render();
            this.ts.render();
            this.tw.render();
            this.tu.render();
            this.tt.render();
            this.qA.render();
            this.tv.render();
            MoonClass_qd.sI();
            GlStateManager.enableLighting();
            GlStateManager.enableBlend();
            GlStateManager.scale(this.sh.value(), this.sh.value(), 1.0F);

            for (MoonClass_oo hudElement : this.tA_2) {
                hudElement.qJ();
            }

            for (MoonClass_ol component : this.tz) {
                if (component.qL()) {
                    component.qJ();
                }
            }

            GlStateManager.scale(1.0F / this.sh.value(), 1.0F / this.sh.value(), 1.0F);
            GlStateManager.disableRescaleNormal();
        }
    }

    private void na() {
        MoonClass_qd.e(this.sh.value(), this.sh.value(), 1.0F);
        this.qC.render();
        this.tq.render();
        MoonClass_qd.sI();
    }

    public void a(MoonClass_ooImpl_or hudElement) {
        hudElement.zE().clear();
    }

    public enum ModernType implements MoonClass_ym {
        MODERN("Modern"),
        VANILLA("Vanilla");

        private final String displayName;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        ModernType(String displayName) {
            this.displayName = displayName;
        }
    }

    public enum NormalType implements MoonClass_ym {
        NORMAL("Normal", text -> text),
        LOWER("Lower", String::toLowerCase);

        private final String displayName;
        private final Function<String, String> formatter;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        public Function<String, String> formatter() {
            return this.formatter;
        }

        @Generated
        NormalType(String displayName, Function<String, String> formatter) {
            this.displayName = displayName;
            this.formatter = formatter;
        }
    }

    public enum RightType implements MoonClass_ym {
        RIGHT("Right"),
        LEFT("Left"),
        OUTLINE("Outline");

        private final String displayName;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        RightType(String displayName) {
            this.displayName = displayName;
        }
    }

    public enum RobotoType implements MoonClass_ym {
        ROBOTO("Roboto", () -> MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.ROBOTO_MEDIUM)),
        PRODUCT_SANS("Product Sans", () -> MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.PRODUCT_SANS)),
        SF_UI("San Francisco", () -> MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.SF_UI)),
        VOLTE("Volte", () -> MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.VOLTE_SEMI_BOLD));

        private final String displayName;
        private final Supplier<MoonClass_un> supplier;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        public Supplier<MoonClass_un> supplier() {
            return this.supplier;
        }

        @Generated
        RobotoType(String displayName, Supplier<MoonClass_un> supplier) {
            this.displayName = displayName;
            this.supplier = supplier;
        }
    }

    public enum SpaceType implements MoonClass_ym {
        SPACE("Space"),
        DASH("Dash (-)"),
        BRACES("Braces ()"),
        NONE("None");

        private final String displayName;

        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        SpaceType(String displayName) {
            this.displayName = displayName;
        }
    }

    public enum StaticType implements MoonClass_ym {
        STATIC("Static"),
        GRADIENT("Gradient"),
        PULSING("Pulsing"),
        INDIVIDUAL("Individual"),
        MOON("Moon"),
        ASTOLFO("Astolfo");

        private final String displayName;

        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        StaticType(String displayName) {
            this.displayName = displayName;
        }
    }

    public enum SyncType implements MoonClass_ym {
        SYNC("Sync with Modules"),
        STATIC("Static"),
        GRADIENT("Gradient"),
        PULSING("Pulsing");

        private final String displayName;

        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        SyncType(String displayName) {
            this.displayName = displayName;
        }
    }

    public enum SyncType2 implements MoonClass_ym {
        SYNC("Sync"),
        STATIC("Static"),
        GRADIENT("Gradient"),
        PULSING("Pulsing");

        private final String displayName;

        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        SyncType2(String displayName) {
            this.displayName = displayName;
        }
    }

    public enum TextType implements MoonClass_ym {
        TEXT("Text"),
        LOGO("Logo"),
        INFORMATIVE("Informative");

        private final String displayName;

        @Generated
        @Override
        public String displayName() {
            return this.displayName;
        }

        @Generated
        TextType(String displayName) {
            this.displayName = displayName;
        }
    }
}
