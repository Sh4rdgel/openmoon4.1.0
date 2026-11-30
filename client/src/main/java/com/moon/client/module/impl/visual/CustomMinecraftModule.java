package com.moon.client.module.impl.visual;
import lombok.Getter;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.GuiIngameRenderGameOverlayEvent;
import com.moon.client.event.impl.GuiIngameRenderGameOverlayEvent2;
import com.moon.client.event.impl.GuiIngameRenderGameOverlayEvent4;
import com.moon.client.event.impl.niRenderEvent;
import com.moon.client.event.impl.nlEvent;
import com.moon.client.hud.MoonClass_nl;
import com.moon.client.hud.MoonClass_nm;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yy;
import com.moon.client.util.MoonClass_acv;
import com.moon.client.via.MoonClass_qg;
import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.stream.Collectors;
import net.minecraft.client.gui.ChatLine;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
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
    public final MoonClass_yk_yp qy = MoonClass_yk_yp.bj("chat").b("Chat", true).c((oldValue, newValue) -> {
        if (eb.ingameGUI != null) {
            eb.ingameGUI.getChatGUI().refreshChat();
        }
    }).yK();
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

    public CustomMinecraftModule(String name, String label, String description, CombatEnum_gk category) {
        super(name, label, description, category);
        MoonClass_nm timer = new MoonClass_nm();
        new Thread(() -> {
            while (true) {
                timer.C(20);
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

        if (event.getDH() == GuiIngameRenderGameOverlayEvent4.PreType.PRE) {
            if (this.qz) {
                MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
                if (this.qA != null) {
                    this.qA.Dq().rV();
                }

                if (this.qB != null) {
                    this.qB.Dq().rV();
                }

                if (this.qC != null) {
                    this.qC.Dq().rV();
                }

                this.qA = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tl().tj().tm();
                this.qB = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tl().tj().tm();
                this.qC = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tl().tj().tm();
                if (this.qy.value()) {
                    this.z(eb.ingameGUI.getUpdateCounter());
                }

                if (this.qx.value() && this.dx != null) {
                    this.a(this.dx);
                }

                this.qz = false;
            }
        } else if (event.getDH() == GuiIngameRenderGameOverlayEvent4.PreType.POST && this.kT()) {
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
        float fontSize = 9.0F;
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        ScaledResolution scaledResolution = MoonClass_acv.getAaf();
        if (eb.gameSettings.chatVisibility != EntityPlayer.EnumChatVisibility.HIDDEN) {
            int lineCount = chatGui.getLineCount();
            boolean chatOpen = false;
            int visibleLines = 0;
            int totalLines = chatGui.getDrawnChatLines().size();
            float chatOpacity = eb.gameSettings.chatOpacity * 0.9F + 0.1F;
            int chatWidth = MathHelper.ceiling_float_int(chatGui.getChatWidth());
            if (totalLines > 0) {
                if (chatGui.getChatOpen()) {
                    chatOpen = true;
                }

                for (int i = 0; i + chatGui.getScrollPos() < chatGui.getDrawnChatLines().size() && i < lineCount; i++) {
                    ChatLine chatLine = chatGui.getDrawnChatLines().get(i + chatGui.getScrollPos());
                    if (chatLine != null) {
                        int age = updateCounter - chatLine.getUpdatedCounter();
                        if (age < 200 || chatOpen) {
                            double fadeFactor = age / 200.0;
                            fadeFactor = 1.0 - fadeFactor;
                            fadeFactor *= 10.0;
                            fadeFactor = MathHelper.func_181160_c(fadeFactor, 0.0, 1.0);
                            fadeFactor *= fadeFactor;
                            int alpha = (int)(255.0 * fadeFactor);
                            if (chatOpen) {
                                alpha = 255;
                            }

                            alpha = (int)(alpha * chatOpacity);
                            visibleLines++;
                            if (alpha > 3) {
                                byte baseX = 0;
                                float lineYOffset = -i * font.M(fontSize);
                                String formattedText = chatLine.getChatComponent().getFormattedText();
                                float drawY = scaledResolution.getScaledHeight() + (lineYOffset - 8.0F - 27.0F);
                                font.b(this.qA, formattedText, fontSize, baseX + 5, drawY, -1);
                            }
                        }
                    }
                }

                if (visibleLines > 0) {
                    float boxHeight = visibleLines * font.M(fontSize) + 5.0F;
                    float boxY = scaledResolution.getScaledHeight() - 27 - boxHeight + 4.5F;
                    float boxX = 2.0F;
                    this.qB.a(MoonClass_sjImpl_sq.a(boxX, boxY, chatWidth + 3, boxHeight, 4.0F, Integer.MIN_VALUE));
                    this.qC.a(MoonClass_sjImpl_sq.a(boxX, boxY, chatWidth + 3, boxHeight, 4.0F, Color.BLACK.getRGB()));
                }
            }

            this.qE = visibleLines;
        }
    }

    private void a(ScoreObjective objective) {
        float fontSize = 9.0F;
        float rightPadding = 6.0F;
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        ScaledResolution scaledResolution = MoonClass_acv.getAaf();
        Scoreboard scoreboard = objective.getScoreboard();
        Collection<Score> scores = scoreboard.getSortedScores(objective);
        ArrayList<Score> filteredScores = Lists.newArrayList(
            scores.stream().filter(scoreEntry -> scoreEntry.getPlayerName() != null && !scoreEntry.getPlayerName().startsWith("#")).collect(Collectors.toList())
        );
        if (filteredScores.size() > 15) {
            scores = Lists.newArrayList(Iterables.skip(filteredScores, scores.size() - 15));
        } else {
            scores = filteredScores;
        }

        float maxWidth = font.a(objective.getDisplayName(), fontSize);

        for (Score widthScore : scores) {
            ScorePlayerTeam widthTeam = scoreboard.getPlayersTeam(widthScore.getPlayerName());
            String lineText = ScorePlayerTeam.formatPlayerName(widthTeam, widthScore.getPlayerName()) + ": " + EnumChatFormatting.RED + widthScore.getScorePoints();
            maxWidth = Math.max(maxWidth, font.a(lineText, fontSize));
        }

        float lineHeight = font.M(fontSize);
        int totalHeight = (int)Math.ceil(scores.size() * lineHeight);
        int baseY = (int)Math.ceil(scaledResolution.getScaledHeight() / 2.0F + totalHeight / 3.0F + 100.0F);
        byte edgeMargin = 3;
        int leftX = (int)Math.ceil(scaledResolution.getScaledWidth() - maxWidth - edgeMargin - rightPadding);
        int rowIndex = 0;

        for (Score score : scores) {
            rowIndex++;
            ScorePlayerTeam team = scoreboard.getPlayersTeam(score.getPlayerName());
            String playerName = ScorePlayerTeam.formatPlayerName(team, score.getPlayerName());
            String scorePoints = "" + EnumChatFormatting.RED + score.getScorePoints();
            int rowY = (int)Math.ceil(baseY - rowIndex * lineHeight);
            int rightX = (int)Math.ceil(scaledResolution.getScaledWidth() - edgeMargin + 2 - rightPadding);
            if (this.qv.value() && playerName.replaceAll("§[0-9]", "").replaceAll("§[a-z]", "").replaceAll("[^\\x00-\\x7F]+", "").equals(this.qw.value())) {
                playerName = "§9§lmoonclient.xyz";
            }

            font.a(this.qA, playerName, fontSize, leftX, rowY, -1, true);
            if (!this.camera.cT() || !this.camera.getQc().value()) {
                font.a(this.qA, scorePoints, fontSize, rightX - font.a(scorePoints, fontSize), rowY, -1, true);
            }

            if (rowIndex == scores.size()) {
                String title = objective.getDisplayName();
                if (this.qv.value() && title.replaceAll("§[0-9]", "").replaceAll("§[a-z]", "").replaceAll("[^\\x00-\\x7F]+", "").equals(this.qw.value())) {
                    title = "§9§lmoonclient.xyz";
                }

                font.a(this.qA, title, fontSize, leftX + maxWidth / 2.0F - font.a(title, fontSize) / 2.0F, rowY - lineHeight, -1, true);
            }
        }

        float boxPadding = 3.0F;
        this.qH = leftX - boxPadding;
        this.qI = baseY - rowIndex * lineHeight - lineHeight - boxPadding;
        float boxWidth = scaledResolution.getScaledWidth() - edgeMargin + 2 - this.qH - rightPadding + boxPadding;
        float boxHeight = (scores.size() + 1) * lineHeight + boxPadding * 2.0F;
        this.qB.a(MoonClass_sjImpl_sq.a(this.qH, this.qI, boxWidth, boxHeight, 4.0F, Integer.MIN_VALUE));
        this.qC.a(MoonClass_sjImpl_sq.a(this.qH, this.qI, boxWidth, boxHeight, 4.0F, Color.BLACK.getRGB()));
    }

    private void kS() {
        GlStateManager.enableBlend();
        this.qB.render();
        this.qA.render();
        GlStateManager.disableBlend();
    }

    private boolean kT() {
        return this.qA != null && this.qB != null;
    }

    private void kU() {
        if (eb.ingameGUI != null) {
            eb.ingameGUI.getChatGUI().refreshChat();
        }
    }
}
