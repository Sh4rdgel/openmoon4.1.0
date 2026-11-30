package com.moon.client.module.impl.visual;
import lombok.Getter;

import com.moon.client.event.impl.EntityRendererUpdateCameraAndRenderEvent;
import com.moon.client.hud.MoonClass_pm;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.profiler.MoonClass_pp;
import com.moon.client.profiler.MoonClass_pr;
import com.moon.client.profiler.WindowFramesRecord_pn;
import com.moon.client.render.MoonClass_sd;
import com.moon.client.render.MoonClass_ve;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.setting.MoonClass_yk_yv;
import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;

public class RenderProfilerModule extends Module {
    private static final MoonClass_pm ue = MoonClass_pr.av("Profiler overlay");
    private static final long uf = 250L;
    private static final int[] ug = new int[]{0, 1, 2, 4, 7};
    private static final int[] uh = new int[]{0, 1, 2, 3};
    private static final int[] ui = new int[]{0, 1, 2};
    private static final int uj = 4;
    private static final int uk = 4;
    private static final int ul = 10;
    private static final int um = 6;
    private static final int un = -1341124588;
    private static final int uo = -11141121;
    private static final int up = -6645082;
    private static final int uq = -1644821;
    private static final int ur = -20400;
    @Getter
    private final MoonClass_yk_yp us = MoonClass_yk_yp.bj("gpu-timing")
        .b("GPU Timing", true)
        .bk("Measures GPU time with timer queries, results arrive a few frames late")
        .c((oldValue, newValue) -> MoonClass_pr.L(newValue))
        .yK();
    @Getter
    private final MoonClass_yk_yv ut = MoonClass_yk_yv.bu("window-frames").a("Average Frames", 120, 10, 240, 10).yY();
    @Getter
    private final MoonClass_yk_yt uu = MoonClass_yk_yt.br("hide-below").a("Hide Below (ms)", 0.02F, 0.0F, 1.0F, 0.01F).yS();
    @Getter
    private final MoonClass_yk_yp uv = MoonClass_yk_yp.bj("show-dispatchers").b("Show Dispatchers", true).yK();
    @Getter
    private final MoonClass_yk_yp uw = MoonClass_yk_yp.bj("show-counters").b("Show Counters", true).yK();
    @Getter
    private final MoonClass_yk_yt ux = MoonClass_yk_yt.br("overlay-scale").a("Overlay Scale", 0.75F, 0.5F, 1.0F, 0.05F).yS();
    @Getter
    private final Framebuffer uy = new Framebuffer(1, 1, false);
    @Getter
    private long uz;
    @Getter
    private boolean uA;

    public RenderProfilerModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    @Override
    public void dW() {
        MoonClass_pr.K(this.us.value());
        this.uA = false;
    }

    @Override
    public void disable() {
        MoonClass_pr.disable();
        this.uA = false;
    }

    @Subscribe(priority = Priority.LOWEST)
    public void a(EntityRendererUpdateCameraAndRenderEvent event) {
        try (MoonClass_pr.Inner_a overlayScope = ue.sr()) {
            if (this.uy.framebufferWidth != eb.displayWidth || this.uy.framebufferHeight != eb.displayHeight) {
                MoonClass_sd.a(this.uy, eb.displayWidth, eb.displayHeight);
                this.uA = false;
            }

            long now = System.currentTimeMillis();
            if (!this.uA || now - this.uz >= 250L) {
                this.a(MoonClass_pr.H(this.ut.value()));
                this.uz = now;
                this.uA = true;
            }

            this.oH();
        }
    }

    private void a(WindowFramesRecord_pn snapshot) {
        Framebuffer mainFramebuffer = eb.getFramebuffer();
        this.uy.bindFramebuffer(true);
        MoonClass_sd.clear();
        GlStateManager.bq(true);

        try {
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            this.b(snapshot);
        } finally {
            GlStateManager.bq(false);
            mainFramebuffer.bindFramebuffer(true);
        }
    }

    private void oH() {
        GlStateManager.enableRescaleNormal();
        GlStateManager.disableAlpha();
        GlStateManager.enableBlend();
        GlStateManager.enableLighting();
        GlStateManager.tryBlendFuncSeparate(1, 771, 1, 771);
        MoonClass_ve.a(this.uy.framebufferTexture, 1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.bindTexture(0);
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.enableAlpha();
        GlStateManager.disableRescaleNormal();
    }

    private void b(WindowFramesRecord_pn snapshot) {
        FontRenderer fontRenderer = eb.fontRendererObj;
        float scale = this.ux.value();
        GlStateManager.pushMatrix();
        GlStateManager.scale(scale, scale, 1.0F);
        GlStateManager.enableRescaleNormal();
        GlStateManager.enableBlend();
        String summaryLine = MoonClass_pp.c(snapshot);
        MoonClass_pp.HeaderData_b scopesTable = MoonClass_pp.a(snapshot, this.uu.value().floatValue());
        MoonClass_pp.HeaderData_b dispatchersTable = MoonClass_pp.d(snapshot);
        MoonClass_pp.HeaderData_b countersTable = MoonClass_pp.e(snapshot);
        int contentWidth = fontRenderer.getStringWidth(summaryLine);
        int contentHeight = fontRenderer.FONT_HEIGHT;
        contentWidth = Math.max(contentWidth, this.a(fontRenderer, scopesTable, ug));
        contentHeight += 6 + this.a(fontRenderer, scopesTable);
        if (this.uv.value() && !dispatchersTable.rows().isEmpty()) {
            contentWidth = Math.max(contentWidth, this.a(fontRenderer, dispatchersTable, uh));
            contentHeight += 6 + this.a(fontRenderer, dispatchersTable);
        }

        if (this.uw.value() && !countersTable.rows().isEmpty()) {
            contentWidth = Math.max(contentWidth, this.a(fontRenderer, countersTable, ui));
            contentHeight += 6 + this.a(fontRenderer, countersTable);
        }

        Gui.drawRect(4, 4, 4 + contentWidth + 8, 4 + contentHeight + 8, -1341124588);
        byte startX = 8;
        int currentY = 8;
        fontRenderer.drawStringWithShadow(summaryLine, startX, currentY, -11141121);
        currentY += fontRenderer.FONT_HEIGHT + 6;
        currentY = this.a(fontRenderer, scopesTable, ug, startX, currentY);
        if (this.uv.value() && !dispatchersTable.rows().isEmpty()) {
            currentY = this.a(fontRenderer, dispatchersTable, uh, startX, currentY + 6);
        }

        if (this.uw.value() && !countersTable.rows().isEmpty()) {
            this.a(fontRenderer, countersTable, ui, startX, currentY + 6);
        }

        GlStateManager.disableRescaleNormal();
        GlStateManager.popMatrix();
    }

    private int a(FontRenderer fontRenderer, MoonClass_pp.HeaderData_b table, int[] columns, int startX, int currentY) {
        int[] columnWidths = this.b(fontRenderer, table, columns);
        this.a(fontRenderer, table.header(), columns, columnWidths, startX, currentY, -6645082);
        currentY += fontRenderer.FONT_HEIGHT + 1;

        for (MoonClass_pp.CellsData_a row : table.rows()) {
            this.a(fontRenderer, row.cells(), columns, columnWidths, startX, currentY, row.heavy() ? -20400 : -1644821);
            currentY += fontRenderer.FONT_HEIGHT + 1;
        }

        return currentY;
    }

    private void a(FontRenderer fontRenderer, String[] cells, int[] columns, int[] columnWidths, int startX, int y, int color) {
        int cursorX = startX;

        for (int i = 0; i < columns.length; i++) {
            String text = cells[columns[i]];
            int drawX = i == 0 ? cursorX : cursorX + columnWidths[i] - fontRenderer.getStringWidth(text);
            fontRenderer.drawStringWithShadow(text, drawX, y, color);
            cursorX += columnWidths[i] + 10;
        }
    }

    private int a(FontRenderer fontRenderer, MoonClass_pp.HeaderData_b table, int[] columns) {
        int totalWidth = 0;

        for (int columnWidth : this.b(fontRenderer, table, columns)) {
            totalWidth += columnWidth;
        }

        return totalWidth + 10 * (columns.length - 1);
    }

    private int a(FontRenderer fontRenderer, MoonClass_pp.HeaderData_b table) {
        return (table.rows().size() + 1) * (fontRenderer.FONT_HEIGHT + 1);
    }

    private int[] b(FontRenderer fontRenderer, MoonClass_pp.HeaderData_b table, int[] columns) {
        int[] widths = new int[columns.length];

        for (int i = 0; i < columns.length; i++) {
            widths[i] = fontRenderer.getStringWidth(table.header()[columns[i]]);

            for (MoonClass_pp.CellsData_a row : table.rows()) {
                widths[i] = Math.max(widths[i], fontRenderer.getStringWidth(row.cells()[columns[i]]));
            }
        }

        return widths;
    }
}
