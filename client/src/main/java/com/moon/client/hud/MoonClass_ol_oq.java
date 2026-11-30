package com.moon.client.hud;
import lombok.Getter;
import lombok.experimental.Accessors;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.core.MoonClass_mImpl_n_s_y;
import com.moon.client.module.impl.visual.HUDModule;
import com.moon.client.render.MoonClass_bImpl_vn;
import com.moon.client.render.MoonClass_sjImpl_sn;
import com.moon.client.render.MoonClass_sjImpl_so;
import com.moon.client.render.MoonClass_sjImpl_sp;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.MoonClass_vk;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.ui.MoonClass_aah;
import com.moon.client.ui.MoonClass_aai;
import com.moon.client.util.MoonClass_acx;
import com.moon.client.via.MoonClass_qd;
import com.moon.client.via.MoonClass_qg;
import com.moon.client.via.MoonClass_qh;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;

public class MoonClass_ol_oq extends MoonClass_ol {
    private static final String yO = "Pit Events";
    private static final String yP = "\ue878";
    private static final String yQ = "Major";
    private static final String yR = "LIVE";
    private static final int[] yS = new int[]{
        0, 170, 43520, 43690, 11141120, 11141290, 16755200, 11184810, 5592405, 5592575, 5635925, 5636095, 16733525, 16733695, 16777045, 16777215
    };
    private static final Map<String, Character> yT = Map.ofEntries(
        Map.entry("quickmaths", '5'),
        Map.entry("2xrewards", '2'),
        Map.entry("doublerewards", '2'),
        Map.entry("ragepit", 'c'),
        Map.entry("giantcake", 'd'),
        Map.entry("cake", 'd'),
        Map.entry("kotl", 'e'),
        Map.entry("kingoftheladder", 'e'),
        Map.entry("koth", '3'),
        Map.entry("kingofthehill", '3'),
        Map.entry("dragonegg", '5'),
        Map.entry("allbounty", '6'),
        Map.entry("blockhead", '9'),
        Map.entry("raffle", 'e'),
        Map.entry("carepackage", '6'),
        Map.entry("teamdeathmatch", 'd'),
        Map.entry("tdm", 'd'),
        Map.entry("robbery", 'e'),
        Map.entry("squads", 'b'),
        Map.entry("spire", 'd'),
        Map.entry("auction", '7'),
        Map.entry("beast", 'a'),
        Map.entry("pizza", 'c')
    );
    private static final Set<String> yU = Set.of("of", "the", "a", "an", "and", "in", "on", "at", "to");
    private static final Set<String> yV = Set.of("kotl", "koth", "tdm", "xp");
    private static final float yW = 8.0F;
    private static final float yX = 8.0F;
    private static final float yY = 22.0F;
    private static final float yZ = 9.0F;
    private static final float za = 10.0F;
    private static final float zb = 5.0F;
    private static final float zc = 4.0F;
    private static final float zd = 20.0F;
    private static final float ze = 7.75F;
    private static final float zf = 5.75F;
    private static final float zg = 11.0F;
    private static final float zh = 4.0F;
    private static final float zi = 3.0F;
    private static final float zj = 14.0F;
    private static final float zk = 22.0F;
    private static final float zl = 7.0F;
    private static final float zm = 130.0F;
    private static final int zn = -639573792;
    private static final int zo = 3;
    private static final int zp = 12;
    private static final int zq = 10;
    private static final int zr = 12;
    private static final int zs = 110;
    private static final int zt = 1711276032;
    private static final int zu = 1342177280;
    @Accessors(fluent = true)
    @Getter
    private final DraggableComponentProperties qK = DraggableComponentProperties.builder().title("Pit Events").disableBackground(true).disableTitle(true).build();
    private final List<MoonClass_ol_oq.NameData_a> zw = new ArrayList<>();
    private final List<MoonClass_qg> zx = new ArrayList<>();
    private MoonClass_qg yl;
    private MoonClass_qg tw;
    private String zy;
    private boolean zz;
    private float zA_2;

    public MoonClass_ol_oq(String name, HUDModule hudModule) {
        super(name, hudModule);
    }

    @Override
    public void e(MoonClass_qg renderer) {
        if (this.re()) {
            this.qZ();
        }
    }

    @Override
    public void g(MoonClass_qg renderer) {
        if (this.re()) {
            renderer.a(MoonClass_sjImpl_sq.a(this.x(), this.y(), this.yG(), this.yH(), 8.0F, -16777216));
        }
    }

    @Override
    public void f(MoonClass_qg renderer) {
        if (this.re()) {
            renderer.a(MoonClass_sjImpl_sq.a(this.x(), this.y(), this.yG(), this.yH(), 8.0F, -870704614));
        }
    }

    @Override
    public void h(MoonClass_qg renderer) {
        this.rf();
        if (this.re()) {
            MoonClass_un semiBoldFont = rg();
            MoonClass_un mediumFont = ri();
            MoonClass_qg rectBatch = this.a(RectangleEnum_sk.RECTANGLE, null);
            this.yl = this.a(RectangleEnum_sk.GRADIENT, null);
            MoonClass_qg roundedBatch = this.a(RectangleEnum_sk.ROUNDED_RECTANGLE, null);
            MoonClass_qg iconTextBatch = this.a(RectangleEnum_sk.MSDF, rh());
            MoonClass_qg semiBoldTextBatch = this.a(RectangleEnum_sk.MSDF, semiBoldFont);
            MoonClass_qg mediumTextBatch = this.a(RectangleEnum_sk.MSDF, mediumFont);
            this.tw = this.a(RectangleEnum_sk.OUTLINE_ROUNDED_RECTANGLE, null);
            this.tw.a(MoonClass_sjImpl_so.a(this.x() - 0.5F, this.y() - 0.5F, this.yG() + 1.0F, this.yH() + 1.0F, 8.0F, 0.25F, -12763843));
            float leftX = this.x() + 8.0F;
            float rightX = this.x() + this.yG() - 8.0F;
            if (this.zz) {
                MoonClass_un iconFont = rh();
                float headerCenterY = this.y() + 11.0F;
                iconFont.a(iconTextBatch, "\ue878", 10.0F, leftX, MoonClass_aah.a(iconFont, "\ue878", 10.0F, headerCenterY), -1, false);
                semiBoldFont.a(semiBoldTextBatch, "Pit Events", 9.0F, leftX + iconFont.a("\ue878", 10.0F) + 5.0F, MoonClass_aah.a(semiBoldFont, 9.0F, headerCenterY), -1, false);
                rectBatch.a(MoonClass_sjImpl_sp.b(leftX, this.y() + 22.0F - 0.5F, this.yG() - 16.0F, 0.5F, 419430399));
            }

            if (this.zy != null) {
                mediumFont.a(
                    mediumTextBatch,
                    this.zy,
                    7.0F,
                    this.x() + this.yG() / 2.0F - mediumFont.a(this.zy, 7.0F) / 2.0F,
                    MoonClass_aah.a(mediumFont, 7.0F, this.zA_2 + 11.0F),
                    -9539986,
                    false
                );
            } else {
                long now = System.currentTimeMillis();

                for (MoonClass_ol_oq.NameData_a eventData : this.zw) {
                    float rowCenterY = eventData.y() + 10.0F;
                    this.yl
                        .a(
                            MoonClass_sjImpl_sn.a(
                                this.x(), eventData.y(), this.yG(), 20.0F, MoonClass_aai.a(eventData.color(), 0.42F), MoonClass_aai.a(eventData.color(), 0.08F), false
                            )
                        );
                    mediumFont.a(mediumTextBatch, eventData.name(), 7.75F, leftX, MoonClass_aah.a(mediumFont, 7.75F, rowCenterY), -1, false);
                    String timeLabel = eventData.label(now);
                    float pillWidth = semiBoldFont.a(timeLabel, 5.75F) + 8.0F;
                    float pillX = rightX - pillWidth;
                    roundedBatch.a(MoonClass_sjImpl_sq.a(pillX, rowCenterY - 5.5F, pillWidth, 11.0F, 3.0F, 1073741824));
                    semiBoldFont.a(semiBoldTextBatch, timeLabel, 5.75F, pillX + 4.0F, MoonClass_aah.a(semiBoldFont, 5.75F, rowCenterY), -639573792, false);
                }
            }
        }
    }

    @Override
    public void qJ() {
        if (!this.re()) {
            this.rb();
        } else if (!this.zx.isEmpty()) {
            MoonClass_qd.e(this.yF.sh().value(), this.yF.sh().value(), 1.0F);
            if (this.yl != null && !this.zw.isEmpty()) {
                this.ra();
                this.yl.render();
                MoonClass_acx.Ev();
            }

            for (MoonClass_qg batch : this.zx) {
                if (batch != this.yl && batch != this.tw) {
                    batch.render();
                }
            }

            if (this.tw != null) {
                this.tw.render();
            }

            MoonClass_qd.sI();
        }
    }

    @Override
    public boolean qL() {
        return this.yF.tk().value();
    }

    private void qZ() {
        MoonClass_un semiBoldFont = rg();
        MoonClass_un mediumFont = ri();
        long now = System.currentTimeMillis();
        ArrayList events = new ArrayList();
        ArrayList activeFlags = new ArrayList();
        this.a(events, activeFlags);
        this.zz = !this.yF.to().value();
        this.zy = events.isEmpty() ? this.rc() : null;
        this.zA_2 = this.zz ? this.y() + 22.0F : this.y();
        this.zw.clear();
        float contentWidth = this.zz ? rh().a("\ue878", 10.0F) + 5.0F + semiBoldFont.a("Pit Events", 9.0F) : 0.0F;
        float bodyHeight;
        if (this.zy != null) {
            contentWidth = Math.max(contentWidth, mediumFont.a(this.zy, 7.0F));
            bodyHeight = 22.0F;
        } else {
            float rowY = this.zz ? this.zA_2 + 4.0F : this.zA_2;

            for (int i = 0; i < events.size(); i++) {
                MoonClass_mImpl_n_s_y.Inner_a pitEvent = (MoonClass_mImpl_n_s_y.Inner_a)events.get(i);
                MoonClass_ol_oq.NameData_a eventData = new MoonClass_ol_oq.NameData_a(
                    c(pitEvent), b(pitEvent), pitEvent.W(), pitEvent.X(), pitEvent.Y(), (Boolean)activeFlags.get(i), rowY
                );
                this.zw.add(eventData);
                contentWidth = Math.max(contentWidth, mediumFont.a(eventData.name(), 7.75F) + 14.0F + semiBoldFont.a(eventData.label(now), 5.75F) + 8.0F);
                rowY += 20.0F;
            }

            bodyHeight = rowY - this.zA_2;
        }

        this.yG(Math.max(130.0F, contentWidth + 16.0F));
        this.yH(this.zA_2 - this.y() + bodyHeight + 1.0F);
    }

    private void ra() {
        float prevAlpha = MoonClass_qd.getAlpha();
        MoonClass_qd.X(1.0F);
        MoonClass_acx.aB(false);
        MoonClass_qg maskBatch = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_sjImpl_sq maskRect = MoonClass_sjImpl_sq.a(this.x() + 0.5F, this.y() + 0.5F, this.yG() - 1.0F, this.yH() - 1.0F, 8.0F, -1);
        maskRect.Fr(false);
        maskBatch.a(maskRect);
        MoonClass_vk.a(maskBatch::render);
        MoonClass_acx.aC(true);
        MoonClass_qd.X(prevAlpha);
    }

    private void rb() {
        FontRenderer fontRenderer = yC.fontRendererObj;
        long now = System.currentTimeMillis();
        ArrayList events = new ArrayList();
        ArrayList activeFlags = new ArrayList();
        this.a(events, activeFlags);
        boolean showHeader = !this.yF.to().value();
        String headerTitle = "§e§lPit Events";
        ArrayList leftLines = new ArrayList();
        ArrayList rightLines = new ArrayList();
        if (events.isEmpty()) {
            leftLines.add("§7" + this.rc());
            rightLines.add("");
        }

        for (int i = 0; i < events.size(); i++) {
            MoonClass_mImpl_n_s_y.Inner_a pitEvent = (MoonClass_mImpl_n_s_y.Inner_a)events.get(i);
            boolean isLive = (Boolean)activeFlags.get(i);
            String formattedName = "§" + a(pitEvent) + (pitEvent.W() ? "§l" : "") + c(pitEvent);
            if (isLive) {
                leftLines.add("§a§lLIVE §r" + formattedName);
                rightLines.add("§7" + (pitEvent.Y() > now ? i(pitEvent.Y() - now) + " left" : "Ending"));
            } else {
                leftLines.add(formattedName);
                rightLines.add(pitEvent.X() > now ? "§7in §f" + i(pitEvent.X() - now) : "§aStarting");
            }
        }

        int panelWidth = showHeader ? fontRenderer.getStringWidth(headerTitle) + 6 : 0;

        for (int rowIndex = 0; rowIndex < leftLines.size(); rowIndex++) {
            int rightWidth = ((String)rightLines.get(rowIndex)).isEmpty() ? 0 : 12 + fontRenderer.getStringWidth((String)rightLines.get(rowIndex));
            panelWidth = Math.max(panelWidth, fontRenderer.getStringWidth((String)leftLines.get(rowIndex)) + rightWidth + 6);
        }

        panelWidth = Math.max(110, panelWidth);
        int headerHeight = showHeader ? 12 : 0;
        int panelHeight = headerHeight + 6 + leftLines.size() * 10 - 1;
        this.yG(panelWidth);
        this.yH(panelHeight);
        int panelX = Math.round(this.x());
        int panelY = Math.round(this.y());
        if (showHeader) {
            Gui.drawRect(panelX, panelY, panelX + panelWidth, panelY + headerHeight, 1711276032);
            fontRenderer.drawStringWithShadow(headerTitle, panelX + panelWidth / 2.0F - fontRenderer.getStringWidth(headerTitle) / 2.0F, panelY + 2, -1);
        }

        Gui.drawRect(panelX, panelY + headerHeight, panelX + panelWidth, panelY + panelHeight, 1342177280);
        float textY = panelY + headerHeight + 3 + 0.5F;

        for (int lineIndex = 0; lineIndex < leftLines.size(); lineIndex++) {
            fontRenderer.drawStringWithShadow((String)leftLines.get(lineIndex), panelX + 3, textY, -1);
            String rightText = (String)rightLines.get(lineIndex);
            if (!rightText.isEmpty()) {
                fontRenderer.drawStringWithShadow(rightText, panelX + panelWidth - 3 - fontRenderer.getStringWidth(rightText), textY, -1);
            }

            textY += 10.0F;
        }

        GlStateManager.enableBlend();
        GlStateManager.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
    }

    private void a(List<MoonClass_mImpl_n_s_y.Inner_a> eventsOut, List<Boolean> liveFlagsOut) {
        MoonClass_mImpl_n_s_y pitSchedule = this.rd();
        if (pitSchedule != null) {
            boolean majorOnly = this.yF.tn().value();
            if (this.yF.tm().value()) {
                pitSchedule.T().filter(activeCandidate -> !majorOnly || activeCandidate.W()).ifPresent(activeEvent -> {
                    eventsOut.add(activeEvent);
                    liveFlagsOut.add(true);
                });
            }

            for (MoonClass_mImpl_n_s_y.Inner_a upcomingEvent : pitSchedule.U()) {
                if (!majorOnly || upcomingEvent.W()) {
                    eventsOut.add(upcomingEvent);
                    liveFlagsOut.add(false);
                }
            }
        }
    }

    private String rc() {
        MoonClass_bImpl_vn rewoundHandler = MoonClass_ah.aJ().bh();
        if (rewoundHandler == null || !rewoundHandler.g()) {
            return "Join The Pit on Rewound";
        } else if (rewoundHandler.getKK() == null) {
            return "Waiting for The Pit";
        } else {
            return this.yF.tn().value() ? "No major events scheduled" : "No events scheduled";
        }
    }

    private MoonClass_mImpl_n_s_y rd() {
        MoonClass_bImpl_vn rewoundHandler = MoonClass_ah.aJ().bh();
        return rewoundHandler == null ? null : rewoundHandler.getKK();
    }

    private boolean re() {
        return this.yF.tl().value() == HUDModule.ModernType.MODERN;
    }

    private MoonClass_qg a(RectangleEnum_sk shapeType, MoonClass_un font) {
        MoonClass_qh builder = MoonClass_qg.tf().b(shapeType).tj().tl();
        if (font != null) {
            builder.b(font);
        }

        MoonClass_qg batch = builder.tm();
        this.zx.add(batch);
        return batch;
    }

    private void rf() {
        for (MoonClass_qg batch : this.zx) {
            batch.Dq().rV();
        }

        this.zx.clear();
        this.yl = null;
        this.tw = null;
    }

    private static MoonClass_un rg() {
        return MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_SEMI_BOLD);
    }

    private static MoonClass_un rh() {
        return MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.MATERIAL_ICONS);
    }

    private static MoonClass_un ri() {
        return MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
    }

    private static char a(MoonClass_mImpl_n_s_y.Inner_a pitEvent) {
        Character colorCode = yT.get(aq(pitEvent.V()));
        if (colorCode == null) {
            colorCode = yT.get(aq(pitEvent.getName()));
        }

        if (colorCode == null) {
            colorCode = Character.valueOf((char)(pitEvent.W() ? '6' : 'f'));
        }

        return colorCode;
    }

    private static int b(MoonClass_mImpl_n_s_y.Inner_a pitEvent) {
        int baseColor = yS[Character.digit(a(pitEvent), 16)];
        return MoonClass_aai.d(baseColor | 0xFF000000, -1, 0.2F);
    }

    private static String aq(String text) {
        return text == null ? "" : text.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]", "");
    }

    private static String c(MoonClass_mImpl_n_s_y.Inner_a pitEvent) {
        String rawName = pitEvent.getName();
        if (rawName == null || rawName.isBlank()) {
            rawName = pitEvent.V() == null ? "Unknown" : pitEvent.V().replace('-', ' ');
        }

        String[] words = rawName.trim().toLowerCase(Locale.ROOT).split("\\s+");
        StringBuilder formatted = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (i > 0) {
                formatted.append(' ');
            }

            if (yV.contains(word)) {
                formatted.append(word.toUpperCase(Locale.ROOT));
            } else if (i > 0 && yU.contains(word)) {
                formatted.append(word);
            } else {
                formatted.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1));
            }
        }

        return formatted.toString();
    }

    private static String i(long millis) {
        long totalSeconds = Math.max(0L, (millis + 999L) / 1000L);
        long hours = totalSeconds / 3600L;
        long minutes = totalSeconds % 3600L / 60L;
        long seconds = totalSeconds % 60L;
        if (hours > 0L) {
            return hours + "h " + minutes + "m";
        } else {
            return minutes > 0L ? minutes + "m " + seconds + "s" : seconds + "s";
        }
    }

    private record NameData_a(String name, int color, boolean major, long start, long end, boolean running, float y) {
        String label(long now) {
            ArrayList parts = new ArrayList();
            if (this.running) {
                parts.add("Live");
            }

            if (this.major) {
                parts.add("Major");
            }

            if (this.running) {
                parts.add(this.end > now ? MoonClass_ol_oq.i(this.end - now) : "Ending");
            } else {
                parts.add(this.start > now ? MoonClass_ol_oq.i(this.start - now) : "Starting");
            }

            return String.join(" · ", parts);
        }
    }
}
