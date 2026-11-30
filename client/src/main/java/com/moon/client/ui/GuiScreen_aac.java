package com.moon.client.ui;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.niRenderEvent;
import com.moon.client.event.impl.nlEvent;
import com.moon.client.hud.MoonClass_nj_np;
import com.moon.client.hud.MoonClass_nl;
import com.moon.client.hud.MoonClass_pm;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.impl.visual.ClickGUIModule;
import com.moon.client.profiler.MoonClass_pr;
import com.moon.client.render.MoonClass_sjImpl_so;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.setting.MoonClass_zc;
import com.moon.client.util.Easing;
import com.moon.client.util.MoonClass_ada;
import com.moon.client.util.MoonClass_adc;
import com.moon.client.via.MoonClass_qd;
import com.moon.client.via.MoonClass_qg;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.util.ChatAllowedCharacters;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class GuiScreen_aac extends GuiScreen {
    private static final MoonClass_pm Qq = MoonClass_pr.av("ClickGUI");
    private static final float Qr = 4.0F;
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_nj_np Qs = new MoonClass_nj_np(4.0F);
    private final MoonClass_nj_np Qt = new MoonClass_nj_np(4.0F);
    private static final long Qu = 150L;
    private static final long Qv = 320L;
    private MoonClass_adc Qw = new MoonClass_adc(320L, Easing.LINEAR);
    private boolean Qx = true;
    private final MoonClass_aae Qy = new MoonClass_aae();
    private final MoonClass_aad Qz = new MoonClass_aad();
    private final MoonClass_aab QA = new MoonClass_aab();
    private static final float QB = 0.15F;
    private static final float QC = 5.0F;
    private static final float QD = 6.0F;
    private static final float QE = 20.0F;
    private static final float QF = 200.0F;
    private static final float QG = 6.0F;
    private static final float QH = 5.0F;
    private static final long QI = 450L;
    private static final float QJ = 33.0F;
    private static final float QK = 140.0F;
    private static final int QL = -1073741824;
    private static final String QM = "   |   ";
    private final List<MoonClass_abw> QN = new ArrayList<>();
    private final List<MoonClass_abw> QO = new ArrayList<>();
    private final MoonClass_ada QP = new MoonClass_ada();
    private final MoonClass_ada QQ_2 = new MoonClass_ada();
    private final MoonClass_ada QR_2 = new MoonClass_ada();
    private final MoonClass_ada QS_2 = new MoonClass_ada();
    private final MoonClass_ada QT_2 = new MoonClass_ada();
    private long QU_2 = System.currentTimeMillis();
    @Accessors(fluent = true)
    @Getter
    private MoonClass_abu QV_2;
    private int QW_2;
    private int QX_2;
    @Accessors(fluent = true)
    @Getter
    private ClickGUIModule QY_2;
    private MoonClass_nl bg;
    private final MoonClass_aaf QZ_2 = new MoonClass_aaf();
    private boolean Ra;
    private boolean Rb;
    private boolean Rc;
    @Accessors(fluent = true)
    @Setter
    private MoonClass_aby Rd;
    @Accessors(fluent = true)
    @Getter
    private MoonClass_abm Re;
    private boolean Rf;
    private String Rg = "";
    private String Rh = "";
    private String Ri = "";
    private float Rj;
    private float Rk;
    @Accessors(fluent = true)
    @Getter
    private MoonClass_abb Rl;
    private TitleRecord_abd Rm;
    private long Rn;
    private boolean Ro;
    private long Rp = -1L;

    @Override
    public void updateScreen() {
        if (this.QY_2 == null) {
            this.QY_2 = MoonClass_ah.aJ().ak().f(ClickGUIModule.class);
        }

        if (this.Rc) {
            super.updateScreen();
        } else {
            this.Rc = true;
            this.Rp = -1L;
            MoonClass_aag.RF = this.QY_2.qt().value();
            this.QZ_2.pt();
            this.Ra = false;
            this.Qx = this.QY_2.qp().value() == ClickGUIModule.ScaleType.BLUR;
            this.Qw = new MoonClass_adc(this.Qx ? 320L : 150L, Easing.LINEAR);
            this.Qw.cw(0.0F);

            for (MoonClass_abw panel : this.QN) {
                panel.YA(true);
            }

            this.Rf = false;
            if (this.Rl != null) {
                this.Rl.si();
            }

            this.Ri = "";
            this.bO("");
            super.updateScreen();
        }
    }

    public void init() {
        this.Qs.wv(unused -> this.zU());
        this.Qt.wv(unused2 -> this.d(new niRenderEvent(true)));
        float x = 5.0F;
        float y = 33.0F;

        for (CombatEnum_gk category : CombatEnum_gk.values()) {
            MoonClass_abu panel = new MoonClass_abu(category, x, y, 140.0F, MoonClass_aag.AA() - 100.0F);
            panel.init();
            this.QN.add(panel);
            this.QO.add(panel);
            x += 145.0F;
            if (category == CombatEnum_gk.SCRIPTS) {
                this.QV_2 = panel;
            }
        }

        this.Rl = new MoonClass_abb(this.QN);
    }

    private void zU() {
        if (this.QY_2 == null) {
            this.QY_2 = MoonClass_ah.aJ().ak().f(ClickGUIModule.class);
        }

        this.An();

        for (MoonClass_abw panel : this.Ac()) {
            this.a(panel, () -> panel.t(this.QW_2, this.QX_2));
        }

        this.Aq();
    }

    public void zV() {
        this.QO.clear();
        this.QO.addAll(this.QN);

        for (MoonClass_abw panel : this.QN) {
            panel.YB(false);
        }

        if (this.Rl != null) {
            this.Rl.zV();
        }
    }

    public void c(nlEvent event) {
        if (this.QY_2 == null) {
            this.QY_2 = MoonClass_ah.aJ().ak().f(ClickGUIModule.class);
        }

        if (this.QY_2.qr().value() || this.QY_2.qq().value()) {
            this.Aq();
            float progress = this.Ao();
            if (this.QY_2.qr().value()) {
                this.QA.j(progress, this.QY_2.qs().value());
            }

            if (this.QY_2.qq().value()) {
                this.Qz.bx(progress);
            }
        }

        if (!this.Qw.EB() || System.currentTimeMillis() - this.QU_2 < 500L) {
            this.Am();
        }

        if (this.Rl != null && this.Rl.Bm()) {
            this.Am();
        }

        if (this.Aj() != this.Rj || this.Al() != this.Rk) {
            this.Rj = this.Aj();
            this.Rk = this.Al();
            this.Am();
        }

        this.An();

        for (MoonClass_abw panel : this.Ac()) {
            this.a(panel, panel::AC);
        }

        this.Aq();
    }

    public void d(niRenderEvent event) {
        if (this.Rb) {
            this.An();

            for (MoonClass_abw panel : this.Ac()) {
                this.a(panel, () -> panel.ao(event.isCQ()));
            }

            MoonClass_qg roundedRect = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
            roundedRect.a(MoonClass_sjImpl_sq.a(this.Aj(), this.Al(), 200.0F, 20.0F, 6.0F, event.isCQ() ? -872415232 : -1));
            roundedRect.a(MoonClass_sjImpl_sq.a(this.Ak(), this.Al(), 20.0F, 20.0F, 6.0F, event.isCQ() ? -872415232 : -1));
            roundedRect.render();
            this.Aq();
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        try (MoonClass_pr.Inner_a profileScope = Qq.sr()) {
            this.QZ_2.b(() -> this.b(mouseX, mouseY, partialTicks));
        }
    }

    private void b(int mouseX, int mouseY, float partialTicks) {
        if (this.QY_2 == null) {
            this.QY_2 = MoonClass_ah.aJ().ak().f(ClickGUIModule.class);
        }

        float scale = MoonClass_aag.RF;
        mouseX = (int)(mouseX / scale);
        mouseY = (int)(mouseY / scale);
        int mouseWheel = Mouse.getEventX();
        MoonClass_aag.RE = !this.Qw.EB() || this.Rl.Bm();
        this.QW_2 = mouseX;
        this.QX_2 = mouseY;
        GlStateManager.enableBlend();
        boolean applyBlur = this.Qx && (this.Ra || !this.Qw.EB()) && this.Qy.Ay();

        try {
            this.k(mouseX, mouseY, mouseWheel);
        } finally {
            if (applyBlur) {
                this.Qy.by(8.0F * (float)Math.sqrt(1.0F - this.Ap()));
            }
        }

        MoonClass_aag.RH = !this.Ra && (this.Rf || this.Ae());
        boolean finishedClosing = this.Qx ? this.Qw.EB() || this.Qw.EE() <= 0.02F : this.Qw.EE() < 0.5;
        if (this.Ra && finishedClosing) {
            this.mc.displayGuiScreen(null);
            if (this.mc.currentScreen == null) {
                this.mc.setIngameFocus();
            }
        }

        if (!this.Qw.EB()) {
            this.QU_2 = System.currentTimeMillis();
        }

        this.Qw.a(0.0F, 1.0F, !this.Ra);
        if (this.Re != null) {
            this.Re.C(mouseX, mouseY);
        }

        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private void k(int mouseX, int mouseY, int scrollDelta) {
        this.An();
        float panelX = this.Ai();

        for (MoonClass_abw categoryPanel : this.QN) {
            if (!categoryPanel.YB()) {
                categoryPanel.x(panelX);
                categoryPanel.y(33.0F);
            }

            panelX += 145.0F;
        }

        this.Rl.i(MoonClass_aag.Az(), MoonClass_aag.AA(), 33.0F);
        MoonClass_abw hoveredPanel = this.s(mouseX, mouseY);
        boolean leftMouseDown = Mouse.isButtonDown(0);
        if (leftMouseDown && !this.Ro && this.Re == null) {
            boolean overSearchArea = a(mouseX, mouseY, this.Aj(), this.Al(), 225.0F, 20.0F);
            MoonClass_abw dragTarget = overSearchArea ? null : hoveredPanel;

            for (MoonClass_abw dragCandidate : this.Ad()) {
                if (dragCandidate instanceof MoonClass_abv draggablePanel) {
                    draggablePanel.Yq(dragCandidate == dragTarget);
                    draggablePanel.Yr(dragCandidate == dragTarget && draggablePanel.J(mouseX, mouseY));
                }
            }
        }

        this.Ro = leftMouseDown;

        for (MoonClass_abw hoverPanel : this.Ad()) {
            hoverPanel.YC(hoverPanel == hoveredPanel && this.Re == null);
        }

        if (scrollDelta != 0 && this.Re == null && hoveredPanel instanceof MoonClass_abv scrollPanel && scrollPanel.J(mouseX, mouseY)) {
            scrollPanel.aN(scrollDelta);
        }

        if (this.bg == null) {
            this.bg = MoonClass_ah.aJ().bg();
        }

        long shadowVersion = this.bg.getVS().ww();
        if (shadowVersion != this.Rp) {
            this.Rp = shadowVersion;
            this.Qs.pJ();
            this.Qt.pJ();
        }

        this.zW();
        int effectiveMouseX = mouseX;
        int effectiveMouseY = mouseY;

        for (MoonClass_abw bgPanel : this.Ac()) {
            boolean bgInteractive = this.a(bgPanel);
            this.a(bgPanel, () -> bgPanel.v(bgInteractive ? effectiveMouseX : -1073741824, bgInteractive ? effectiveMouseY : -1073741824));
        }

        if (this.QY_2.qo().value()) {
            GlStateManager.enableRescaleNormal();
            this.Qs.pn();
            GlStateManager.disableRescaleNormal();
        }

        this.An();

        for (MoonClass_abw fgPanel : this.Ac()) {
            boolean fgInteractive = this.a(fgPanel);
            this.a(fgPanel, () -> fgPanel.u(fgInteractive ? effectiveMouseX : -1073741824, fgInteractive ? effectiveMouseY : -1073741824));
        }

        this.Rl.Bo();
        this.p(mouseX, mouseY);
        this.r(mouseX, mouseY);
        if (this.Rd != null) {
            if (!this.Ra && this.Qw.EB()) {
                this.Rd.zO();
            }

            this.Rd = null;
        }

        this.Aq();
    }

    private void zW() {
        this.Aq();
        this.Rb = true;

        try {
            Framebuffer blurBuffer = this.bg.getVR().vx();
            if (this.bg.pr() && blurBuffer.framebufferWidth == this.mc.displayWidth && blurBuffer.framebufferHeight == this.mc.displayHeight) {
                this.Qy.a(blurBuffer.framebufferTexture, () -> this.d(new niRenderEvent(false)));
            }

            if (this.bg.ps()) {
                MoonClass_nj_np shadowRenderer = this.bg.getVS();
                this.Qt.y(shadowRenderer.wu());
                this.Qt.z(shadowRenderer.strength());
                GlStateManager.enableRescaleNormal();

                try {
                    this.Qt.pn();
                } finally {
                    GlStateManager.disableRescaleNormal();
                }
            }
        } finally {
            this.Rb = false;
        }

        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        this.An();
    }

    @Override
    public void drawDefaultBackground() {
        MoonClass_aag.RH = false;
        this.Rf = false;
        this.Rc = false;
        Keyboard.enableRepeatEvents(false);
        MoonClass_zc.zs().zk();
    }

    public void a(MoonClass_abm overlay) {
        this.Re = overlay;
        if (overlay != null) {
            for (MoonClass_abw panel : this.Ad()) {
                if (panel instanceof MoonClass_abv draggable) {
                    draggable.Yq(false);
                    draggable.Yr(false);
                }
            }

            overlay.init();
        }
    }

    public void zX() {
        this.an(false);
        this.Ah();
        if (this.Rl.UZ()) {
            this.Rl.Bl();
            this.bO(this.Rh);
        } else {
            this.Rl.b(null);
            this.Rg = this.Ri;
            this.Rm = null;
        }
    }

    private void a(TitleRecord_abd destination) {
        String query = destination.carryQuery() ? this.Rg.trim() : "";
        this.an(false);
        this.Rh = "";
        MoonClass_aag.RI = "";
        this.Ah();
        this.Rl.b(destination);
        this.Rm = null;
        this.bO(query);
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        if (this.Re != null) {
            this.Re.b(mouseX, mouseY, mouseButton);
        } else {
            if (this.QY_2 == null) {
                this.QY_2 = MoonClass_ah.aJ().ak().f(ClickGUIModule.class);
            }

            float scale = MoonClass_aag.RF;
            mouseX = (int)(mouseX / scale);
            mouseY = (int)(mouseY / scale);
            boolean inSearchBar = a(mouseX, mouseY, this.Aj(), this.Al(), 200.0F, 20.0F);
            if (mouseButton == 0 && a(mouseX, mouseY, this.Ak(), this.Al(), 20.0F, 20.0F)) {
                this.zX();
            } else if (inSearchBar && mouseButton == 0 && this.Rm != null && this.q(mouseX, mouseY)) {
                this.a(this.Rm);
            } else {
                if (inSearchBar && mouseButton == 0) {
                    if (!this.Rg.isEmpty() && a(mouseX, mouseY, this.Aj() + 200.0F - 20.0F, this.Al(), 20.0F, 20.0F)) {
                        this.bO("");
                    }

                    this.an(true);
                } else if (this.Rf) {
                    this.an(false);
                }

                List panels = this.Ab();
                MoonClass_abw clickedPanel = inSearchBar ? null : this.s(mouseX, mouseY);
                if (clickedPanel != null) {
                    panels.remove(clickedPanel);
                    panels.add(clickedPanel);
                }

                if (mouseButton == 0) {
                    for (MoonClass_abw candidatePanel : this.Ad()) {
                        if (candidatePanel instanceof MoonClass_abv draggable) {
                            draggable.Yq(candidatePanel == clickedPanel);
                        }
                    }
                }

                if (clickedPanel instanceof MoonClass_abf settingsPanel) {
                    this.Rl.Vb(settingsPanel);
                }

                for (MoonClass_abw panel : (Iterable<MoonClass_abw>)(Object)new ArrayList(panels)) {
                    if (panel == clickedPanel) {
                        panel.b(mouseX, mouseY, mouseButton);
                    } else {
                        panel.b(-1073741824, -1073741824, mouseButton);
                    }
                }

                super.mouseClicked(mouseX, mouseY, mouseButton);
            }
        }
    }

    @Override
    public void mouseReleased(int mouseX, int mouseY, int state) {
        if (this.Re != null) {
            this.Re.l(mouseX, mouseY, state);
        } else {
            if (this.QY_2 == null) {
                this.QY_2 = MoonClass_ah.aJ().ak().f(ClickGUIModule.class);
            }

            float scale = MoonClass_aag.RF;
            mouseX = (int)(mouseX / scale);
            mouseY = (int)(mouseY / scale);

            for (MoonClass_abw panel : this.Ab()) {
                panel.l(mouseX, mouseY, state);
            }

            if (state == 0) {
                for (MoonClass_abw candidatePanel : this.Ad()) {
                    if (candidatePanel instanceof MoonClass_abv draggable) {
                        draggable.Yq(false);
                    }
                }
            }

            super.mouseReleased(mouseX, mouseY, state);
        }
    }

    @Override
    public void keyTyped(char typedChar, int keyCode) throws IOException {
        if (this.Re != null) {
            if (keyCode == 1) {
                this.a((MoonClass_abm)null);
            } else {
                this.Re.a(typedChar, keyCode);
            }
        } else {
            boolean bindingKey = this.Ae();
            if (keyCode == 51 && isCtrlKeyDown() && !bindingKey) {
                this.zX();
            } else if (this.Rf) {
                this.b(typedChar, keyCode);
            } else if (this.Rl.UZ()) {
                this.a(typedChar, keyCode, bindingKey);
            } else if (keyCode == 1) {
                if (bindingKey) {
                    this.Ah();
                } else if (!this.Rg.isEmpty()) {
                    this.bO("");
                } else {
                    if (!this.Ra) {
                        this.Qw.cw(1.0F);
                        this.Ra = true;
                    }
                }
            } else if (!bindingKey && keyCode == 33 && isCtrlKeyDown()) {
                this.an(true);
            } else {
                for (MoonClass_abw panel : this.QO) {
                    panel.a(typedChar, keyCode);
                }

                if (!bindingKey) {
                    super.keyTyped(typedChar, keyCode);
                }
            }
        }
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    private void a(char typedChar, int keyCode, boolean bindingKey) {
        if (keyCode == 1) {
            if (bindingKey && this.Rl.UX().BG()) {
                this.Rl.UX().a(typedChar, keyCode);
            } else if (bindingKey) {
                this.Ah();
            } else if (!this.Rg.isEmpty()) {
                this.bO("");
            } else {
                this.zX();
            }
        } else if (!bindingKey && isCtrlKeyDown() && keyCode == 33) {
            this.an(true);
        } else if (!bindingKey && isCtrlKeyDown() && keyCode == 49) {
            this.Rl.Vb(this.Rl.UX());
            this.Rl.UX().ap(false);
            this.Rl.UX().BF();
        } else {
            MoonClass_abf activeSection = this.Rl.Vb();
            if (bindingKey || activeSection == null || !activeSection.aG(keyCode)) {
                for (MoonClass_abf section : this.Rl.UW()) {
                    section.a(typedChar, keyCode);
                }
            }
        }
    }

    private void b(char typedChar, int keyCode) {
        switch (keyCode) {
            case 1:
                if (this.Rg.isEmpty()) {
                    this.an(false);
                } else {
                    this.bO("");
                }
                break;
            case 14:
                if (isCtrlKeyDown()) {
                    this.bO("");
                } else if (!this.Rg.isEmpty()) {
                    this.bO(this.Rg.substring(0, this.Rg.length() - 1));
                }
                break;
            case 28:
            case 156:
                if (this.Rm != null && !this.Ag()) {
                    this.a(this.Rm);
                } else {
                    this.an(false);
                }
                break;
            default:
                if (isCtrlKeyDown() && keyCode == 30) {
                    this.bO("");
                } else if (ChatAllowedCharacters.isAllowedCharacter(typedChar) && this.Rg.length() < 32) {
                    this.bO(this.Rg + typedChar);
                }
        }
    }

    private void an(boolean focused) {
        this.Rf = focused;
        Keyboard.enableRepeatEvents(focused);
    }

    private void bO(String query) {
        this.Rg = query;
        String normalizedQuery = query.trim().toLowerCase(Locale.ROOT);
        if (this.Rl != null && this.Rl.UZ()) {
            this.Ri = query;
            this.Rl.bQ(normalizedQuery);
            this.Rm = null;
        } else {
            this.Rh = query;
            MoonClass_aag.RI = normalizedQuery;
            this.Rm = this.Rl != null && normalizedQuery.length() >= 3 ? this.Rl.bR(normalizedQuery) : null;

            for (MoonClass_abw panel : this.QN) {
                if (panel instanceof MoonClass_abu categoryPanel) {
                    categoryPanel.bQ(normalizedQuery);
                }
            }
        }
    }

    private void p(int mouseX, int mouseY) {
        MoonClass_un textFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_un iconFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.MATERIAL_ICONS);
        int accentColor = MoonClass_zc.zm().getAccent().value();
        float barX = this.Aj();
        float barY = this.Al();
        boolean isListening = this.Af();
        boolean inSettings = this.Rl.UZ();
        boolean hovered = this.Re == null && a(mouseX, mouseY, barX, barY, 200.0F, 20.0F);
        this.QQ_2.d(hovered ? 1.0F : 0.0F, 0.35F);
        this.QP.d(!this.Rf && !isListening ? 0.0F : 1.0F, 0.35F);
        float activeProgress = this.QP.getAaj();
        float centerY = barY + 10.0F;
        MoonClass_qg rectBatch = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg outlineBatch = MoonClass_qg.tf().b(RectangleEnum_sk.OUTLINE_ROUNDED_RECTANGLE).tm();
        MoonClass_qg textBatch = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(textFont).tm();
        MoonClass_qg iconBatch = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(iconFont).tm();
        rectBatch.a(MoonClass_sjImpl_sq.a(barX, barY, 200.0F, 20.0F, 6.0F, -182707172));
        rectBatch.a(MoonClass_sjImpl_sq.a(barX, barY, 200.0F, 20.0F, 6.0F, MoonClass_aai.a(-1, 0.05F * Math.max(this.QQ_2.getAaj(), activeProgress))));
        outlineBatch.a(MoonClass_sjImpl_so.a(barX - 0.5F, barY - 0.5F, 201.0F, 21.0F, 6.0F, 0.25F + 0.25F * activeProgress, MoonClass_aai.d(-12763843, accentColor, activeProgress)));
        float iconSize = 9.5F;
        float textSize = 7.5F;
        float iconPadding = 7.0F;
        String leadingIcon = isListening ? "\ue312" : "\ue8b6";
        b(iconFont, iconBatch, leadingIcon, iconSize, barX + iconPadding, centerY, MoonClass_aai.d(-7566190, -1, activeProgress));
        float textX = barX + iconPadding + iconFont.a(leadingIcon, iconSize) + 4.0F;
        float maxTextWidth = 200.0F - (textX - barX) - 20.0F - 2.0F;
        if (this.Rm != null && !isListening && !this.Rg.isEmpty()) {
            maxTextWidth -= this.zZ() + 4.0F;
        }

        boolean showCaret = this.Rf && System.currentTimeMillis() / 500L % 2L == 0L;
        if (isListening) {
            String keybindHint = "Press a key   |   Del: unbind   |   Esc: cancel";
            a(textFont, textBatch, keybindHint, textSize, textX, centerY, -1);
        } else if (this.Rg.isEmpty()) {
            String placeholder = this.Rf ? "Type to search..." : (inSettings ? "Search client settings" : "Search modules");
            a(textFont, textBatch, placeholder, textSize, textX, centerY, -7566190);
            if (showCaret) {
                a(textFont, textBatch, "|", textSize, textX - 1.5F, centerY, -1);
            }

            if (!this.Rf) {
                String shortcutLabel = "Ctrl+F";
                float shortcutSize = 6.0F;
                float shortcutTextWidth = textFont.a(shortcutLabel, shortcutSize);
                float badgeHeight = 12.0F;
                float badgeWidth = shortcutTextWidth + 7.0F;
                float badgeX = barX + 200.0F - (20.0F - badgeHeight) / 2.0F - badgeWidth;
                rectBatch.a(MoonClass_sjImpl_sq.a(badgeX, centerY - badgeHeight / 2.0F, badgeWidth, badgeHeight, 3.0F, 486539263));
                a(textFont, textBatch, shortcutLabel, shortcutSize, badgeX + 3.5F, centerY, -6052957);
            }
        } else {
            String clippedQuery = textFont.a(this.Rg, (int)maxTextWidth, textSize, true);
            a(textFont, textBatch, clippedQuery, textSize, textX, centerY, -1);
            if (showCaret) {
                a(textFont, textBatch, "|", textSize, textX + textFont.a(clippedQuery, textSize) + 0.5F, centerY, -1);
            }

            String clearIcon = "\ue5cd";
            boolean clearHovered = hovered && a(mouseX, mouseY, barX + 200.0F - 20.0F, barY, 20.0F, 20.0F);
            b(iconFont, iconBatch, clearIcon, iconSize, barX + 200.0F - iconPadding - iconFont.a(clearIcon, iconSize), centerY, clearHovered ? -1 : -7566190);
            if (this.Rm != null) {
                this.a(rectBatch, textBatch, iconBatch, mouseX, mouseY, accentColor, hovered);
            }
        }

        rectBatch.render();
        outlineBatch.render();
        iconBatch.render();
        textBatch.render();
    }

    private void a(MoonClass_qg rectBatch, MoonClass_qg textBatch, MoonClass_qg iconBatch, int mouseX, int mouseY, int accentColor, boolean barHovered) {
        MoonClass_un textFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_un iconFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.MATERIAL_ICONS);
        boolean pillHovered = barHovered && this.q(mouseX, mouseY);
        this.QT_2.d(pillHovered ? 1.0F : 0.0F, 0.35F);
        float pillX = this.Aa();
        float pillWidth = this.zZ();
        float pillHeight = 13.0F;
        float centerY = this.Al() + 10.0F;
        rectBatch.a(MoonClass_sjImpl_sq.a(pillX, centerY - pillHeight / 2.0F, pillWidth, pillHeight, 4.0F, MoonClass_aai.a(accentColor, 0.25F + 0.2F * this.QT_2.getAaj())));
        String pillIcon = this.Rm.icon();
        b(iconFont, iconBatch, pillIcon, 7.5F, pillX + 4.0F, centerY, -1);
        float titleX = pillX + 4.0F + iconFont.a(pillIcon, 7.5F) + 3.0F;
        a(textFont, textBatch, this.Rm.title(), 6.5F, titleX, centerY, -1);
        String arrowIcon = "\ue5cc";
        b(iconFont, iconBatch, arrowIcon, 7.5F, titleX + textFont.a(this.Rm.title(), 6.5F) + 1.0F, centerY, -4934472);
        if (pillHovered) {
            this.Rd(new MoonClass_aby(new MoonClass_abx("Open " + this.Rm.title() + " in client settings") {
                @Override
                protected String Aw() {
                    return GuiScreen_aac.this.Ag() ? null : "Enter";
                }

                @Override
                public boolean Ax() {
                    return true;
                }
            }, mouseX, mouseY));
        }
    }

    private float zZ() {
        MoonClass_un textFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_un iconFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.MATERIAL_ICONS);
        return 4.0F + iconFont.a(this.Rm.icon(), 7.5F) + 3.0F + textFont.a(this.Rm.title(), 6.5F) + 1.0F + iconFont.a("\ue5cc", 7.5F) + 3.0F;
    }

    private float Aa() {
        return this.Aj() + 200.0F - 20.0F - this.zZ();
    }

    private boolean q(int mouseX, int mouseY) {
        return this.Rm != null && !this.Rg.isEmpty() && !this.Af() && a(mouseX, mouseY, this.Aa(), this.Al() + 2.0F, this.zZ(), 16.0F);
    }

    private void r(int mouseX, int mouseY) {
        MoonClass_un iconFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.MATERIAL_ICONS);
        int accentColor = MoonClass_zc.zm().getAccent().value();
        float buttonX = this.Ak();
        float buttonY = this.Al();
        boolean hovered = this.Re == null && a(mouseX, mouseY, buttonX, buttonY, 20.0F, 20.0F);
        this.QR_2.d(hovered ? 1.0F : 0.0F, 0.35F);
        this.QS_2.d(this.Rl.UZ() ? 1.0F : 0.0F, 0.3F);
        float settingsProgress = this.QS_2.getAaj();
        float highlightProgress = Math.max(this.QR_2.getAaj(), settingsProgress);
        MoonClass_qg rectBatch = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg outlineBatch = MoonClass_qg.tf().b(RectangleEnum_sk.OUTLINE_ROUNDED_RECTANGLE).tm();
        MoonClass_qg iconBatch = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(iconFont).tm();
        rectBatch.a(MoonClass_sjImpl_sq.a(buttonX, buttonY, 20.0F, 20.0F, 6.0F, -182707172));
        rectBatch.a(
            MoonClass_sjImpl_sq.a(
                buttonX, buttonY, 20.0F, 20.0F, 6.0F, MoonClass_aai.d(MoonClass_aai.a(-1, 0.05F * this.QR_2.getAaj()), MoonClass_aai.a(accentColor, 0.25F), settingsProgress)
            )
        );
        outlineBatch.a(MoonClass_sjImpl_so.a(buttonX - 0.5F, buttonY - 0.5F, 21.0F, 21.0F, 6.0F, 0.25F + 0.25F * settingsProgress, MoonClass_aai.d(-12763843, accentColor, settingsProgress)));
        float iconSize = 10.5F;
        int iconColor = MoonClass_aai.d(-4934472, -1, highlightProgress);
        String settingsIcon = "\ue8b8";
        String closeIcon = "\ue5c3";
        if (settingsProgress < 0.99F) {
            b(iconFont, iconBatch, settingsIcon, iconSize, buttonX + 10.0F - iconFont.a(settingsIcon, iconSize) / 2.0F, buttonY + 10.0F, MoonClass_aai.a(iconColor, 1.0F - settingsProgress));
        }

        if (settingsProgress > 0.01F) {
            b(iconFont, iconBatch, closeIcon, iconSize, buttonX + 10.0F - iconFont.a(closeIcon, iconSize) / 2.0F, buttonY + 10.0F, MoonClass_aai.a(iconColor, settingsProgress));
        }

        rectBatch.render();
        outlineBatch.render();
        iconBatch.render();
        long now = System.currentTimeMillis();
        if (hovered) {
            if (this.Rn == 0L) {
                this.Rn = now;
            }
        } else {
            this.Rn = 0L;
        }

        if (hovered && now - this.Rn >= 450L) {
            final boolean inSettings = this.Rl.UZ();
            this.Rd(new MoonClass_aby(new MoonClass_abx(inSettings ? "Back to modules" : "Client settings") {
                @Override
                protected String Aw() {
                    return inSettings ? "Esc   |   Ctrl+," : "Theme, effects, configs and scripts   |   Ctrl+,";
                }

                @Override
                public boolean Ax() {
                    return true;
                }
            }, mouseX, mouseY));
        }
    }

    private static void a(MoonClass_un font, MoonClass_qg batch, String text, float size, float x, float y, int color) {
        font.c(batch, text, size, x, MoonClass_aah.a(font, size, y), color);
    }

    private static void b(MoonClass_un font, MoonClass_qg batch, String text, float size, float x, float y, int color) {
        font.c(batch, text, size, x, MoonClass_aah.a(font, text, size, y), color);
    }

    private void a(MoonClass_abw panel, Runnable action) {
        if (panel instanceof MoonClass_abv draggable) {
            float savedAlpha = MoonClass_qd.getAlpha();
            float offsetY = draggable.XW().Bw();
            float savedY = panel.y();
            MoonClass_qd.X(savedAlpha * draggable.XW().sZ());
            if (offsetY != 0.0F) {
                panel.y(savedY + offsetY);
            }

            action.run();
            if (offsetY != 0.0F) {
                panel.y(savedY);
            }

            MoonClass_qd.X(savedAlpha);
        } else {
            action.run();
        }
    }

    private List<MoonClass_abw> Ab() {
        return this.Rl.UZ() ? (List<MoonClass_abw>)(List<?>)this.Rl.UW() : this.QO;
    }

    private List<MoonClass_abw> Ac() {
        ArrayList visiblePanels = new ArrayList();

        for (MoonClass_abw modulePanel : this.QO) {
            if (b(modulePanel) > 0.01F) {
                visiblePanels.add(modulePanel);
            }
        }

        if (this.Rl != null) {
            for (MoonClass_abw settingsPanel : this.Rl.UW()) {
                if (b(settingsPanel) > 0.01F) {
                    visiblePanels.add(settingsPanel);
                }
            }
        }

        return visiblePanels;
    }

    private List<MoonClass_abw> Ad() {
        ArrayList allPanels = new ArrayList<>(this.QN);
        allPanels.addAll(this.Rl.UU());
        return allPanels;
    }

    private boolean a(MoonClass_abw panel) {
        return !this.Ab().contains(panel) ? false : !(panel instanceof MoonClass_abv draggable && (!draggable.XW().Bx() || !(draggable.XW().By() > 0.5F)));
    }

    private static float b(MoonClass_abw panel) {
        return panel instanceof MoonClass_abv draggable ? draggable.XW().sZ() : 1.0F;
    }

    private MoonClass_abw s(int mouseX, int mouseY) {
        List panels = this.Ab();

        for (int i = panels.size() - 1; i >= 0; i--) {
            MoonClass_abw panel = (MoonClass_abw)panels.get(i);
            if (this.a(panel) && panel.a(mouseX, mouseY)) {
                return panel;
            }
        }

        return null;
    }

    private boolean Ae() {
        for (MoonClass_abw panel : this.Ab()) {
            if (panel.AD()) {
                return true;
            }
        }

        return false;
    }

    private boolean Af() {
        for (MoonClass_abw panel : this.QN) {
            if (panel instanceof MoonClass_abu categoryPanel && categoryPanel.AR()) {
                return true;
            }
        }

        return false;
    }

    private boolean Ag() {
        for (MoonClass_abw panel : this.QN) {
            if (panel instanceof MoonClass_abu categoryPanel && !categoryPanel.isXD()) {
                return true;
            }
        }

        return false;
    }

    private void Ah() {
        for (MoonClass_abw activePanel : this.Ab()) {
            activePanel.b(-1073741824, -1073741824, 0);
            activePanel.l(-1073741824, -1073741824, 0);
        }

        for (MoonClass_abw panel : this.Ad()) {
            if (panel instanceof MoonClass_abv draggable) {
                draggable.CQ();
                draggable.Yq(false);
            }
        }

        if (this.Rl.UZ()) {
            this.Rl.Bn();
        }
    }

    private float Ai() {
        return 5.0F;
    }

    private float Aj() {
        return Math.max(5.0F, MoonClass_aag.Az() / 2.0F - 112.5F);
    }

    private float Ak() {
        return this.Aj() + 200.0F + 5.0F;
    }

    private float Al() {
        return 6.0F;
    }

    private void Am() {
        if (this.bg == null) {
            this.bg = MoonClass_ah.aJ().bg();
        }

        this.bg.getVR().ua(true);
        this.bg.getVS().pJ();
    }

    private void An() {
        if (!this.Qx) {
            float progress = this.Qw.EE();
            float inverseProgress = 1.0F - progress;
            float offsetX = inverseProgress / 2.0F;
            float offsetY = inverseProgress / 2.0F;
            MoonClass_qd.e(progress * MoonClass_aag.RF, progress * MoonClass_aag.RF, 1.0F);
            MoonClass_qd.f(offsetX, offsetY, 0.0F);
            MoonClass_qd.X(progress);
        } else {
            float easedProgress = this.Ap();
            float zoomScale = 1.0F + 0.15F * (1.0F - easedProgress);
            float offset = (1.0F - zoomScale) / (2.0F * zoomScale * MoonClass_aag.RF);
            MoonClass_qd.e(zoomScale * MoonClass_aag.RF, zoomScale * MoonClass_aag.RF, 1.0F);
            MoonClass_qd.f(offset, offset, 0.0F);
            MoonClass_qd.X(Math.min(1.0F, easedProgress * 1.5F));
        }
    }

    private float Ao() {
        return this.Qx ? this.Ap() : Math.max(0.0F, Math.min(1.0F, this.Qw.EE()));
    }

    private float Ap() {
        float clamped = Math.max(0.0F, Math.min(1.0F, this.Qw.EE()));
        return 1.0F - (1.0F - clamped) * (1.0F - clamped) * (1.0F - clamped);
    }

    private void Aq() {
        MoonClass_qd.sL();
        MoonClass_qd.sI();
        MoonClass_qd.sJ();
    }

    private static boolean a(int mouseX, int mouseY, float x, float y, float width, float height) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }
}
