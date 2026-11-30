package com.moon.client.module.impl.visual;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.GuiIngameRenderGameOverlayEvent;
import com.moon.client.event.impl.GuiIngameRenderGameOverlayEvent2;
import com.moon.client.event.impl.GuiIngameRenderGameOverlayEvent4;
import com.moon.client.event.impl.GuiIngameRenderGameOverlayEvent4.PreType;
import com.moon.client.event.impl.niRenderEvent;
import com.moon.client.event.impl.nlEvent;
import com.moon.client.hud.MoonClass_nl;
import com.moon.client.hud.MoonClass_nm;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.render.MoonClass_sjImpl_so;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yy;
import com.moon.client.ui.MoonClass_aah;
import com.moon.client.util.MoonClass_acv;
import com.moon.client.via.MoonClass_qg;
import com.moon.client.via.MoonClass_qh;
import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import lombok.Generated;
import lombok.Getter;
import net.minecraft.client.gui.ChatLine;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer.EnumChatVisibility;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;

public class CustomMinecraftModule extends Module {
    @Getter
    private final MoonClass_yk_yp qv = MoonClass_yk_yp.bj("replace-ips").b("Replace ips", false).bk("Replaces ips in scoreboards with defined texts.").yK();
    @Getter
    private final MoonClass_yk_yy qw = MoonClass_yk_yy.bD("detection-strings")
        .k("Detection strings", "hypixel.net")
        .bE("What string to replace in the scoreboard")
        .n(this.qv::value)
        .zh();
    @Getter
    private final MoonClass_yk_yp qx = MoonClass_yk_yp.bj("scoreboard").b("Scoreboard", true).yK();
    @Getter
    public final MoonClass_yk_yp qy = MoonClass_yk_yp.bj("chat").b("Chat", true).c((setting, value) -> {
        if (eb.ingameGUI != null) {
            eb.ingameGUI.getChatGUI().refreshChat();
        }
    }).yK();
    public static final float qH_411_1 = 8.0F;
    public static final int qI_411_1 = 7;
    public static final int qJ = 4;
    private static final float qK = 6.0F;
    private static final float qL = 2.0F;
    private static final float qM = 3.0F;
    private static final float qN = 4.0F;
    private static final float qO = 3.0F;
    private static final float qP = 100.0F;
    private static final float qQ = 6.0F;
    private static final float qR = 12.0F;
    private static final float qS = 8.5F;
    private static final float qT = 2.0F;
    private static final float qU = 10.0F;
    private static final float qV = 8.0F;
    @Getter
    private CameraModule camera;
    @Getter
    private MoonClass_nl bg;
    @Getter
    private boolean qz;
    @Getter
    private MoonClass_qg qA;
    @Getter
    private MoonClass_qg qB;
    private MoonClass_qg qZ;
    private MoonClass_qg ra;
    @Getter
    private MoonClass_qg qC;
    @Getter
    private ScoreObjective dx;
    @Getter
    private int qD;
    @Getter
    private int qE;
    @Getter
    private float qF;
    @Getter
    private float qG;
    @Getter
    private float qH;
    @Getter
    private float qI;

    public CustomMinecraftModule(String name, String alias, String description, CombatEnum_gk category) {
        super(name, alias, description, category);
        MoonClass_nm ticker = new MoonClass_nm();
        new Thread(() -> {
            while (true) {
                ticker.C(20);
                this.qz = true;
            }
        }).start();
    }

    @Override
    public void disable() {
        this.kU();
    }

    @Override
    public void dW() {
        this.kU();
    }

    @Subscribe(priority = Priority.LOWEST)
    public void a(GuiIngameRenderGameOverlayEvent4 event) {
        if (this.camera == null) {
            this.camera = MoonClass_ah.aJ().ak().f(CameraModule.class);
        }

        if (event.getDH() == PreType.PRE) {
            if (this.qz) {
                for (MoonClass_qg batch : this.lb()) {
                    if (batch != null) {
                        batch.Dq().rV();
                    }
                }

                this.qA = a(RectangleEnum_sk.MSDF, ld());
                this.qB = a(RectangleEnum_sk.MSDF, lc());
                this.qZ = a(RectangleEnum_sk.ROUNDED_RECTANGLE, null);
                this.ra = a(RectangleEnum_sk.OUTLINE_ROUNDED_RECTANGLE, null);
                this.qC = a(RectangleEnum_sk.ROUNDED_RECTANGLE, null);
                if (this.qy.value()) {
                    this.z(eb.ingameGUI.getUpdateCounter());
                }

                if (this.qx.value() && this.dx != null) {
                    this.a(this.dx);
                }

                this.qz = false;
            }
        } else if (event.getDH() == PreType.POST && this.kT()) {
            this.kS();
        }
    }

    @Subscribe(priority = Priority.LOW)
    public void b(niRenderEvent event) {
        if (this.qC != null && (this.qy.value() || this.qx.value())) {
            this.qC.render();
        }
    }

    @Subscribe
    public void b(nlEvent event) {
        if (this.qD != this.qE) {
            if (this.bg == null) {
                this.bg = MoonClass_ah.aJ().bg();
            }

            this.bg.getVS().pJ();
            this.bg.getVR().ua(true);
            this.qD = this.qE;
        }

        if (this.qF != this.qH || this.qG != this.qI) {
            if (this.bg == null) {
                this.bg = MoonClass_ah.aJ().bg();
            }

            this.bg.getVS().pJ();
            this.bg.getVR().ua(true);
            this.qF = this.qH;
            this.qG = this.qI;
        }
    }

    @Subscribe
    public void a(GuiIngameRenderGameOverlayEvent2 event) {
        if (this.qx.value()) {
            if (this.camera == null) {
                this.camera = MoonClass_ah.aJ().ak().f(CameraModule.class);
            }

            this.dx = event.getDx();
            event.cP(true);
        }
    }

    @Subscribe
    public void a(GuiIngameRenderGameOverlayEvent event) {
        if (this.qy.value()) {
            event.cP(true);
        }
    }

    private void z(int updateCounter) {
        GuiNewChat chatGui = eb.ingameGUI.getChatGUI();
        MoonClass_un bodyFont = ld();
        float lineHeight = bodyFont.M(8.0F);
        ScaledResolution resolution = MoonClass_acv.getAaf();
        if (eb.gameSettings.chatVisibility != EnumChatVisibility.HIDDEN) {
            int maxLines = chatGui.getLineCount();
            boolean chatOpen = false;
            int visibleLines = 0;
            int totalLines = chatGui.getDrawnChatLines().size();
            float opacity = eb.gameSettings.chatOpacity * 0.9F + 0.1F;
            int chatWidth = MathHelper.ceiling_float_int(chatGui.getChatWidth());
            if (totalLines > 0) {
                if (chatGui.getChatOpen()) {
                    chatOpen = true;
                }

                for (int lineIndex = 0; lineIndex + chatGui.getScrollPos() < chatGui.getDrawnChatLines().size() && lineIndex < maxLines; lineIndex++) {
                    ChatLine chatLine = chatGui.getDrawnChatLines().get(lineIndex + chatGui.getScrollPos());
                    if (chatLine != null) {
                        int age = updateCounter - chatLine.getUpdatedCounter();
                        if (age < 200 || chatOpen) {
                            double fade = age / 200.0;
                            fade = 1.0 - fade;
                            fade *= 10.0;
                            fade = MathHelper.func_181160_c(fade, 0.0, 1.0);
                            fade *= fade;
                            int alpha = (int) (255.0 * fade);
                            if (chatOpen) {
                                alpha = 255;
                            }

                            alpha = (int) (alpha * opacity);
                            visibleLines++;
                            if (alpha > 3) {
                                String formattedText = chatLine.getChatComponent().getFormattedText();
                                float centerY = a(resolution, lineHeight, lineIndex) + lineHeight / 2.0F;
                                bodyFont.a(this.qA, formattedText, 8.0F, 7.0F, MoonClass_aah.a(bodyFont, 8.0F, centerY), -1, true);
                            }
                        }
                    }
                }

                if (visibleLines > 0) {
                    float boxY = a(resolution, lineHeight, visibleLines - 1) - 3.0F;
                    float boxHeight = visibleLines * lineHeight + 6.0F;
                    float boxWidth = chatWidth + 10.0F;
                    this.a(2.0F, boxY, boxWidth, boxHeight);
                }
            }

            this.qE = visibleLines;
        }
    }

    private void a(ScoreObjective objective) {
        MoonClass_un bodyFont = ld();
        MoonClass_un titleFont = lc();
        ScaledResolution resolution = MoonClass_acv.getAaf();
        Scoreboard scoreboard = objective.getScoreboard();
        Collection<Score> scores = scoreboard.getSortedScores(objective);
        ArrayList<Score> filtered = Lists.newArrayList(
            scores.stream().filter(score -> score.getPlayerName() != null && !score.getPlayerName().startsWith("#")).collect(Collectors.toList())
        );
        if (filtered.size() > 15) {
            scores = Lists.newArrayList(Iterables.skip(filtered, scores.size() - 15));
        } else {
            scores = filtered;
        }

        boolean showNumbers = !this.camera.cT() || !this.camera.getQc().value();
        String title = this.ap(objective.getDisplayName());
        List<String> names = new ArrayList<>();
        List<String> points = new ArrayList<>();
        float contentWidth = titleFont.a(title, 8.5F);

        for (Score score : scores) {
            ScorePlayerTeam team = scoreboard.getPlayersTeam(score.getPlayerName());
            String formattedName = this.ap(ScorePlayerTeam.formatPlayerName(team, score.getPlayerName()));
            String formattedScore = "" + EnumChatFormatting.RED + score.getScorePoints();
            names.add(formattedName);
            points.add(formattedScore);
            String combined = showNumbers ? formattedName + ": " + formattedScore : formattedName;
            contentWidth = Math.max(contentWidth, bodyFont.a(combined, 8.0F));
        }

        int rowCount = names.size();
        float rowsHeight = rowCount * 10.0F;
        float panelWidth = Math.max(contentWidth + 12.0F, 100.0F);
        float panelHeight = 20.0F + rowsHeight;
        float bottomY = (float) Math.ceil(resolution.getScaledHeight() / 2.0F + rowsHeight / 3.0F + 100.0F);
        float panelX = resolution.getScaledWidth() - 4.0F - panelWidth;
        float panelY = bottomY + 3.0F - panelHeight;
        float leftX = panelX + 6.0F;
        float rightX = panelX + panelWidth - 6.0F;
        float titleCenterY = panelY + 3.0F + 6.0F;
        titleFont.a(this.qB, title, 8.5F, panelX + panelWidth / 2.0F - titleFont.a(title, 8.5F) / 2.0F, MoonClass_aah.a(titleFont, 8.5F, titleCenterY), -1, true);

        for (int index = 0; index < rowCount; index++) {
            float rowCenterY = bottomY - index * 10.0F - 5.0F;
            float rowY = MoonClass_aah.a(bodyFont, 8.0F, rowCenterY);
            bodyFont.a(this.qA, names.get(index), 8.0F, leftX, rowY, -1, true);
            if (showNumbers) {
                String scoreText = points.get(index);
                bodyFont.a(this.qA, scoreText, 8.0F, rightX - bodyFont.a(scoreText, 8.0F), rowY, -1, true);
            }
        }

        this.qH = panelX;
        this.qI = panelY;
        this.a(panelX, panelY, panelWidth, panelHeight);
    }

    private void a(float x, float y, float width, float height) {
        this.qZ.a(MoonClass_sjImpl_sq.a(x, y, width, height, 6.0F, -870704614));
        this.ra.a(MoonClass_sjImpl_so.a(x - 0.5F, y - 0.5F, width + 1.0F, height + 1.0F, 6.0F, 0.25F, -12763843));
        this.qC.a(MoonClass_sjImpl_sq.a(x, y, width, height, 6.0F, -16777216));
    }

    private String ap(String text) {
        return this.qv.value() && text.replaceAll("§[0-9]", "").replaceAll("§[a-z]", "").replaceAll("[^\\x00-\\x7F]+", "").equals(this.qw.value())
            ? "§9§lmoonclient.xyz"
            : text;
    }

    private static float a(ScaledResolution resolution, float lineHeight, int lineIndex) {
        return resolution.getScaledHeight() - 35 - 4 - lineIndex * lineHeight;
    }

    private void kS() {
        GlStateManager.enableBlend();
        this.qZ.render();
        this.qA.render();
        this.qB.render();
        this.ra.render();
        GlStateManager.disableBlend();
    }

    private boolean kT() {
        for (MoonClass_qg batch : this.lb()) {
            if (batch == null) {
                return false;
            }
        }

        return true;
    }

    private MoonClass_qg[] lb() {
        return new MoonClass_qg[]{this.qA, this.qB, this.qZ, this.ra, this.qC};
    }

    private static MoonClass_qg a(RectangleEnum_sk type, MoonClass_un font) {
        MoonClass_qh builder = MoonClass_qg.tf().b(type).tl().tj();
        if (font != null) {
            builder.b(font);
        }

        return builder.tm();
    }

    private static MoonClass_un lc() {
        return MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_SEMI_BOLD);
    }

    private static MoonClass_un ld() {
        return MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
    }

    private void kU() {
        if (eb.ingameGUI != null) {
            eb.ingameGUI.getChatGUI().refreshChat();
        }
    }

    @Generated
    public MoonClass_qg ln() {
        return this.qZ;
    }

    @Generated
    public MoonClass_qg lo() {
        return this.ra;
    }
}
