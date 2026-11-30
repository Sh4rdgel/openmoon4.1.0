package com.moon.client.account;
import lombok.Getter;

import com.moon.client.hud.MoonClass_nj_np;
import com.moon.client.render.MoonClass_sjImpl_sn;
import com.moon.client.render.MoonClass_sjImpl_so;
import com.moon.client.render.MoonClass_sjImpl_sp;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_sjImpl_sv;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.MoonClass_vf_vh;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.setting.MoonClass_zc;
import com.moon.client.ui.MoonClass_aah;
import com.moon.client.ui.MoonClass_aai;
import com.moon.client.ui.MoonClass_abx;
import com.moon.client.util.MoonClass_acb;
import com.moon.client.util.MoonClass_acc;
import com.moon.client.util.MoonClass_acl;
import com.moon.client.util.MoonClass_ada;
import com.moon.client.via.MoonClass_qg;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class GuiScreen_aw extends GuiScreen {
    private static final float bu = 20.0F;
    private static final float bv = 440.0F;
    private static final float bw = 13.0F;
    private static final float bx = 42.0F;
    private static final float by = 30.0F;
    private static final float bz = 20.0F;
    private static final float bA = 30.0F;
    private static final float bB = 20.0F;
    private static final long bC = 400L;
    private static final long bD = 3000L;
    private static final float bE = 16.0F;
    @Getter
    private final MoonClass_nj_np shadow = new MoonClass_nj_np(16.0F);
    private final MoonClass_acc searchField = new MoonClass_acc("Search accounts", "\ue8b6");
    private final MoonClass_acb addButton = new MoonClass_acb("Add", "\ue145", MoonClass_acb.PrimaryType.PRIMARY);
    private final MoonClass_acb directButton = new MoonClass_acb("Direct Login", "\uea77", MoonClass_acb.PrimaryType.SECONDARY);
    private final MoonClass_acb randomButton = new MoonClass_acb(null, "\ue043", MoonClass_acb.PrimaryType.SECONDARY);
    private final MoonClass_acb clearButton = new MoonClass_acb(null, "\ue16c", MoonClass_acb.PrimaryType.SECONDARY);
    private final MoonClass_acb rowLoginButton = new MoonClass_acb(null, "\uea77", MoonClass_acb.PrimaryType.GHOST);
    private final MoonClass_acb rowDeleteButton = new MoonClass_acb(null, "\ue872", MoonClass_acb.PrimaryType.GHOST);
    private final MoonClass_ada scrollAnimation = new MoonClass_ada();
    private final MoonClass_ada scrollbarAlpha = new MoonClass_ada();
    private final List<MoonClass_aj> visibleAccounts = new ArrayList<>();
    private float panelX;
    private float panelY;
    private float panelWidth;
    private float panelHeight;
    private float listTop;
    private float listBottom;
    private float scrollTarget;
    private MoonClass_aj selected;
    private MoonClass_aj hovered;
    private MoonClass_aj lastClicked;
    private long lastClickTime;
    private long clearArmedUntil;
    private int lastAccountCount = -1;
    private MoonClass_av dialog;
    private Object tooltipOwner;
    private String tooltipText;
    private long tooltipSince;
    private Object pendingTooltipOwner;
    private String pendingTooltipText;

    public void bd() {
        if (this.mc.currentScreen == this) {
            MoonClass_qg renderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
            if (this.dialog != null) {
                renderer.a(MoonClass_sjImpl_sq.a(this.dialog.x(), this.dialog.y(), 236.0F, this.dialog.height(), 10.0F, -872415232));
            } else {
                renderer.a(MoonClass_sjImpl_sq.a(this.panelX, this.panelY, this.panelWidth, this.panelHeight, 13.0F, -872415232));
            }

            renderer.render();
        }
    }

    @Override
    public void updateScreen() {
        this.shadow.wv(ignored -> this.bd());
        this.searchField.Za(true);
        this.searchField.aw(false);
        this.dialog = null;
        this.clearArmedUntil = 0L;
        Keyboard.enableRepeatEvents(true);
        super.updateScreen();
    }

    @Override
    public void drawDefaultBackground() {
        Keyboard.enableRepeatEvents(false);
        super.drawDefaultBackground();
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        if (this.dialog != null && this.dialog.closed()) {
            this.dialog = null;
        }

        int accentColor = bk();
        this.bg();
        this.bi();
        boolean hasDialog = this.dialog != null;
        int effectiveMouseX = hasDialog ? -1073741824 : mouseX;
        int effectiveMouseY = hasDialog ? -1073741824 : mouseY;
        GlStateManager.enableBlend();
        GlStateManager.blendFunc(770, 771);
        GlStateManager.enableAlpha();
        MoonClass_qg backgroundRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.GRADIENT).tm();
        backgroundRenderer.a(MoonClass_sjImpl_sn.a(-1.0F, -1.0F, this.width + 2, this.height + 2, -15461354, -16053492, true));
        backgroundRenderer.render();
        this.c(effectiveMouseX, effectiveMouseY, accentColor);
        this.d(effectiveMouseX, effectiveMouseY, accentColor);
        this.e(effectiveMouseX, effectiveMouseY, accentColor);
        if (this.dialog != null) {
            MoonClass_qg overlayRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.RECTANGLE).tm();
            overlayRenderer.a(MoonClass_sjImpl_sp.b(-1.0F, -1.0F, this.width + 2, this.height + 2, -1610612736));
            overlayRenderer.render();
            this.dialog.a((float)this.width, (float)this.height);
            this.dialog.a(mouseX, mouseY, accentColor);
        }

        super.drawScreen(mouseX, mouseY, partialTicks);
        GlStateManager.enableBlend();
        GlStateManager.blendFunc(1, 0);
        GlStateManager.enableRescaleNormal();
        this.shadow.pJ();
        this.shadow.pn();
        GlStateManager.disableRescaleNormal();
        GlStateManager.blendFunc(770, 771);
        this.b(mouseX, mouseY);
    }

    private void bg() {
        this.panelWidth = Math.min(this.width - 40.0F, 440.0F);
        this.panelHeight = this.height - 40.0F;
        this.panelX = this.width / 2.0F - this.panelWidth / 2.0F;
        this.panelY = 20.0F;
        this.listTop = this.panelY + 42.0F + 30.0F + 6.0F;
        this.listBottom = this.panelY + this.panelHeight - 8.0F;
        float toolbarY = this.panelY + 42.0F + 5.0F - 2.0F;
        float rightEdgeX = this.panelX + this.panelWidth - 10.0F;
        boolean clearArmed = System.currentTimeMillis() < this.clearArmedUntil;
        this.clearButton.YQ(clearArmed ? MoonClass_acb.PrimaryType.DANGER : MoonClass_acb.PrimaryType.SECONDARY);
        this.clearButton.YP(clearArmed ? "Clear all?" : null);
        this.clearButton.enabled(!bj().getAccounts().isEmpty());
        this.randomButton.enabled(!bj().getAccounts().isEmpty());

        for (MoonClass_acb button : new MoonClass_acb[]{this.clearButton, this.randomButton, this.directButton, this.addButton}) {
            button.f(0.0F, toolbarY, 0.0F, 20.0F);
            float buttonWidth = button.DG();
            button.f(rightEdgeX - buttonWidth, toolbarY, buttonWidth, 20.0F);
            rightEdgeX -= buttonWidth + 5.0F;
        }

        this.searchField.g(this.panelX + 10.0F, toolbarY, rightEdgeX - (this.panelX + 10.0F), 20.0F);
    }

    private void c(int mouseX, int mouseY, int accentColor) {
        MoonClass_un titleFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_SEMI_BOLD);
        MoonClass_un subtitleFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_qg roundedRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg rectRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.RECTANGLE).tm();
        MoonClass_qg outlineRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.OUTLINE_ROUNDED_RECTANGLE).tm();
        MoonClass_qg titleTextRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(titleFont).tm();
        MoonClass_qg subtitleTextRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(subtitleFont).tm();
        roundedRenderer.a(MoonClass_sjImpl_sq.a(this.panelX, this.panelY, this.panelWidth, this.panelHeight, 13.0F, -15066598));
        outlineRenderer.a(MoonClass_sjImpl_so.a(this.panelX - 0.5F, this.panelY - 0.5F, this.panelWidth + 1.0F, this.panelHeight + 1.0F, 13.0F, 0.25F, -12763843));
        rectRenderer.a(MoonClass_sjImpl_sp.b(this.panelX + 8.0F, this.panelY + 42.0F + 30.0F, this.panelWidth - 16.0F, 0.5F, 419430399));
        String sessionUsername = this.mc.getSession().getUsername();
        float headerCenterY = this.panelY + 21.0F + 2.0F;
        float headerTextX = this.panelX + 12.0F + 26.0F + 8.0F;
        titleFont.c(titleTextRenderer, "Account Manager", 11.0F, headerTextX, MoonClass_aah.a(titleFont, 11.0F, headerCenterY - 5.0F), -1);
        String loggedInPrefix = "Logged in as ";
        subtitleFont.c(subtitleTextRenderer, loggedInPrefix, 6.75F, headerTextX, MoonClass_aah.a(subtitleFont, 6.75F, headerCenterY + 7.0F), -9539986);
        subtitleFont.c(subtitleTextRenderer, sessionUsername, 6.75F, headerTextX + subtitleFont.a(loggedInPrefix, 6.75F), MoonClass_aah.a(subtitleFont, 6.75F, headerCenterY + 7.0F), -6052957);
        int accountCount = bj().getAccounts().size();
        String countLabel = accountCount + (accountCount == 1 ? " account" : " accounts");
        float countTextWidth = subtitleFont.a(countLabel, 6.5F);
        float badgeWidth = countTextWidth + 10.0F;
        float badgeX = this.panelX + this.panelWidth - 10.0F - badgeWidth;
        roundedRenderer.a(MoonClass_sjImpl_sq.a(badgeX, headerCenterY - 6.0F, badgeWidth, 12.0F, 4.0F, 486539263));
        subtitleFont.c(subtitleTextRenderer, countLabel, 6.5F, badgeX + 5.0F, MoonClass_aah.a(subtitleFont, 6.5F, headerCenterY), -6052957);
        roundedRenderer.render();
        rectRenderer.render();
        outlineRenderer.render();
        titleTextRenderer.render();
        subtitleTextRenderer.render();
        this.a(sessionUsername, this.panelX + 12.0F, headerCenterY - 13.0F, 26.0F, null);
    }

    private void d(int mouseX, int mouseY, int accentColor) {
        this.searchField.a(mouseX, mouseY, accentColor);
        this.addButton.a(mouseX, mouseY, accentColor);
        this.directButton.a(mouseX, mouseY, accentColor);
        this.randomButton.a(mouseX, mouseY, accentColor);
        this.clearButton.a(mouseX, mouseY, accentColor);
        if (this.randomButton.L(mouseX, mouseY)) {
            this.a(this.randomButton, "Log in to a random account");
        } else if (this.clearButton.L(mouseX, mouseY) && this.clearButton.enabled()) {
            this.a(this.clearButton, this.clearButton.YP() == null ? "Remove all accounts" : "Click again to remove every account");
        }
    }

    private void e(int mouseX, int mouseY, int accentColor) {
        MoonClass_un mediumFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        float viewportHeight = this.listBottom - this.listTop;
        float contentHeight = this.visibleAccounts.size() * 30.0F;
        float maxScroll = Math.max(0.0F, contentHeight - viewportHeight);
        this.scrollTarget = Math.max(0.0F, Math.min(this.scrollTarget, maxScroll));
        this.scrollAnimation.d(this.scrollTarget, 0.4F);
        float scrollOffset = Math.max(0.0F, Math.min(this.scrollAnimation.getAaj(), maxScroll));
        boolean inListBounds = mouseX >= this.panelX && mouseX <= this.panelX + this.panelWidth && mouseY >= this.listTop && mouseY <= this.listBottom;
        MoonClass_vf_vh scissorBox = MoonClass_vf_vh.d(this.panelX, this.listTop, this.panelWidth, viewportHeight);
        this.hovered = null;
        if (this.visibleAccounts.isEmpty()) {
            this.a(mediumFont);
        }

        MoonClass_qg rectRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.RECTANGLE).tm();
        MoonClass_qg gradientRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.GRADIENT).tm();
        MoonClass_qg roundedRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg textRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(mediumFont).tm();
        rectRenderer.a(scissorBox);
        gradientRenderer.a(scissorBox);
        roundedRenderer.a(scissorBox);
        textRenderer.a(scissorBox);
        MoonClass_aj activeAccount = MoonClass_ah.aJ().bd();
        float rowX = this.panelX;
        float rowWidth = this.panelWidth;
        ArrayList avatarPositions = new ArrayList();
        ArrayList avatarAccounts = new ArrayList();

        for (int i = 0; i < this.visibleAccounts.size(); i++) {
            MoonClass_aj account = this.visibleAccounts.get(i);
            float rowY = this.listTop + i * 30.0F - scrollOffset;
            if (!(rowY + 30.0F < this.listTop) && !(rowY > this.listBottom)) {
                boolean rowHovered = inListBounds && mouseY >= rowY && mouseY < rowY + 30.0F;
                if (rowHovered) {
                    this.hovered = account;
                    rectRenderer.a(MoonClass_sjImpl_sp.b(rowX, rowY, rowWidth, 30.0F, MoonClass_aai.a(-1, 0.05F)));
                }

                if (account == this.selected) {
                    gradientRenderer.a(MoonClass_sjImpl_sn.a(rowX, rowY, rowWidth, 30.0F, MoonClass_aai.a(accentColor, 0.42F), MoonClass_aai.a(accentColor, 0.08F), false));
                }

                float rowCenterY = rowY + 15.0F;
                float avatarX = rowX + 12.0F;
                avatarPositions.add(new float[]{avatarX, rowCenterY - 10.0F});
                avatarAccounts.add(account);
                float textX = avatarX + 20.0F + 8.0F;
                String accountName = account.data().name();
                mediumFont.c(textRenderer, accountName, 8.0F, textX, MoonClass_aah.a(mediumFont, 8.0F, rowCenterY - 4.5F), -1);
                mediumFont.c(textRenderer, b(account.type()), 6.25F, textX, MoonClass_aah.a(mediumFont, 6.25F, rowCenterY + 6.0F), -9539986);
                float rightCursorX = rowX + rowWidth - 12.0F;
                if (rowHovered) {
                    this.rowDeleteButton.f(rightCursorX - 18.0F, rowCenterY - 9.0F, 18.0F, 18.0F);
                    this.rowLoginButton.f(rightCursorX - 18.0F - 22.0F, rowCenterY - 9.0F, 18.0F, 18.0F);
                    rightCursorX -= 46.0F;
                }

                if (account == activeAccount) {
                    String activeLabel = "Active";
                    float badgeWidth = mediumFont.a(activeLabel, 6.25F) + 10.0F;
                    roundedRenderer.a(MoonClass_sjImpl_sq.a(rightCursorX - badgeWidth, rowCenterY - 6.0F, badgeWidth, 12.0F, 4.0F, MoonClass_aai.a(accentColor, 0.3F)));
                    mediumFont.c(textRenderer, activeLabel, 6.25F, rightCursorX - badgeWidth + 5.0F, MoonClass_aah.a(mediumFont, 6.25F, rowCenterY), -1);
                }
            }
        }

        rectRenderer.render();
        gradientRenderer.render();
        roundedRenderer.render();
        textRenderer.render();

        for (int avatarIndex = 0; avatarIndex < avatarPositions.size(); avatarIndex++) {
            float[] coords = (float[])avatarPositions.get(avatarIndex);
            this.a(((MoonClass_aj)avatarAccounts.get(avatarIndex)).data().name(), coords[0], coords[1], 20.0F, scissorBox);
        }

        if (this.hovered != null) {
            this.rowLoginButton.YQ(MoonClass_acb.PrimaryType.GHOST);
            this.rowLoginButton.a(mouseX, mouseY, accentColor);
            this.rowDeleteButton.YQ(this.rowDeleteButton.L(mouseX, mouseY) ? MoonClass_acb.PrimaryType.DANGER : MoonClass_acb.PrimaryType.GHOST);
            this.rowDeleteButton.a(mouseX, mouseY, accentColor);
            if (this.rowLoginButton.L(mouseX, mouseY)) {
                this.a(this.rowLoginButton, "Log in");
            } else if (this.rowDeleteButton.L(mouseX, mouseY)) {
                this.a(this.rowDeleteButton, "Remove account");
            }
        }

        this.scrollbarAlpha.d(maxScroll > 0.0F ? (inListBounds ? 1.0F : 0.45F) : 0.0F, 0.3F);
        if (this.scrollbarAlpha.getAaj() > 0.01F && maxScroll > 0.0F) {
            float trackTop = this.listTop + 2.0F;
            float trackHeight = viewportHeight - 4.0F;
            float thumbHeight = Math.max(16.0F, trackHeight * (viewportHeight / contentHeight));
            float thumbY = trackTop + (trackHeight - thumbHeight) * (scrollOffset / maxScroll);
            MoonClass_qg scrollbarRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
            scrollbarRenderer.a(
                MoonClass_sjImpl_sq.a(this.panelX + this.panelWidth - 5.0F, thumbY, 2.0F, thumbHeight, 1.0F, MoonClass_aai.a(-1, 0.35F * this.scrollbarAlpha.getAaj()))
            );
            scrollbarRenderer.render();
        }
    }

    private void a(MoonClass_un textFont) {
        MoonClass_un iconFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.MATERIAL_ICONS);
        boolean hasSearchQuery = !this.searchField.text().isEmpty();
        float centerX = this.panelX + this.panelWidth / 2.0F;
        float centerY = this.listTop + (this.listBottom - this.listTop) / 2.0F - 10.0F;
        String iconGlyph = hasSearchQuery ? "\ue8b6" : "\ue7fe";
        String headingText = hasSearchQuery ? "No matching accounts" : "No accounts yet";
        String subtext = hasSearchQuery ? "Try a different name" : "Click Add to save your first account";
        MoonClass_qg iconRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(iconFont).tm();
        MoonClass_qg textRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(textFont).tm();
        iconFont.c(iconRenderer, iconGlyph, 22.0F, centerX - iconFont.a(iconGlyph, 22.0F) / 2.0F, MoonClass_aah.a(iconFont, iconGlyph, 22.0F, centerY - 14.0F), -9539986);
        textFont.c(textRenderer, headingText, 8.0F, centerX - textFont.a(headingText, 8.0F) / 2.0F, MoonClass_aah.a(textFont, 8.0F, centerY + 6.0F), -6052957);
        textFont.c(textRenderer, subtext, 6.5F, centerX - textFont.a(subtext, 6.5F) / 2.0F, MoonClass_aah.a(textFont, 6.5F, centerY + 17.0F), -9539986);
        iconRenderer.render();
        textRenderer.render();
    }

    private void a(String username, float x, float y, float size, MoonClass_vf_vh scissorBox) {
        try {
            ResourceLocation skinLocation = AbstractClientPlayer.getLocationSkin(username);
            AbstractClientPlayer.a(skinLocation, username);
            Minecraft.getMinecraft().getTextureManager().bindTexture(skinLocation);
            GlStateManager.enableBlend();
            MoonClass_qg textureRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.TEXTURE_ROUND).tm();
            if (scissorBox != null) {
                textureRenderer.a(scissorBox);
            }

            float faceMinUv = 0.125F;
            float faceMaxUv = 0.25F;
            float hatMinU = 0.625F;
            float hatMaxU = 0.75F;
            float cornerRadius = size / 5.0F;
            textureRenderer.a(MoonClass_sjImpl_sv.a(x, y, x + size, y + size, faceMinUv, faceMinUv, faceMaxUv, faceMaxUv, cornerRadius, -1));
            textureRenderer.a(MoonClass_sjImpl_sv.a(x, y, x + size, y + size, hatMinU, faceMinUv, hatMaxU, faceMaxUv, cornerRadius, -1));
            textureRenderer.render();
        } catch (Exception ignored) {
        }
    }

    private void b(int mouseX, int mouseY) {
        if (this.tooltipOwner != null && System.currentTimeMillis() - this.tooltipSince >= 400L) {
            GlStateManager.enableBlend();
            MoonClass_abx.a(this.tooltipText, null, mouseX, mouseY, this.width);
        }

        if (this.pendingTooltipOwner != this.tooltipOwner) {
            this.tooltipOwner = this.pendingTooltipOwner;
            this.tooltipSince = System.currentTimeMillis();
        }

        this.tooltipText = this.pendingTooltipText;
        this.pendingTooltipOwner = null;
        this.pendingTooltipText = null;
    }

    private void a(Object owner, String text) {
        this.pendingTooltipOwner = owner;
        this.pendingTooltipText = text;
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        if (this.dialog != null) {
            this.dialog.b(mouseX, mouseY, mouseButton);
        } else {
            this.searchField.q(mouseX, mouseY, mouseButton);
            MoonClass_al accountStorage = bj();
            if (this.addButton.p(mouseX, mouseY, mouseButton)) {
                this.a(MoonClass_av.AddType.ADD);
            } else if (this.directButton.p(mouseX, mouseY, mouseButton)) {
                this.a(MoonClass_av.AddType.DIRECT);
            } else if (this.randomButton.p(mouseX, mouseY, mouseButton)) {
                List accounts = accountStorage.getAccounts();
                MoonClass_aj randomAccount = (MoonClass_aj)accounts.get(MoonClass_acl.P(0, accounts.size() - 1));
                this.d(randomAccount);
                this.e(randomAccount);
            } else if (this.clearButton.p(mouseX, mouseY, mouseButton)) {
                if (System.currentTimeMillis() < this.clearArmedUntil) {
                    accountStorage.getAccounts().clear();
                    MoonClass_ah.aJ().bd((MoonClass_aj)null);
                    this.selected = null;
                    this.clearArmedUntil = 0L;
                } else {
                    this.clearArmedUntil = System.currentTimeMillis() + 3000L;
                }
            } else {
                this.clearArmedUntil = 0L;
                if (this.hovered != null) {
                    if (mouseButton == 0 && this.rowDeleteButton.L(mouseX, mouseY)) {
                        this.f(this.hovered);
                        return;
                    }

                    if (mouseButton == 0 && this.rowLoginButton.L(mouseX, mouseY)) {
                        this.d(this.hovered);
                        this.e(this.hovered);
                        return;
                    }

                    if (mouseButton == 0) {
                        long currentTime = Minecraft.getSystemTime();
                        boolean doubleClick = this.hovered == this.lastClicked && currentTime - this.lastClickTime < 250L;
                        this.d(this.hovered);
                        if (doubleClick) {
                            this.e(this.hovered);
                        }

                        this.lastClicked = this.hovered;
                        this.lastClickTime = currentTime;
                    }
                }

                super.mouseClicked(mouseX, mouseY, mouseButton);
            }
        }
    }

    @Override
    public void keyTyped(char typedChar, int keyCode) throws IOException {
        if (this.dialog != null) {
            this.dialog.a(typedChar, keyCode);
        } else {
            if (this.searchField.YY()) {
                if (keyCode == 1) {
                    if (this.searchField.text().isEmpty()) {
                        this.searchField.aw(false);
                    } else {
                        this.searchField.text("");
                    }

                    return;
                }

                if (keyCode == 28 || keyCode == 156) {
                    this.searchField.aw(false);
                    if (this.selected == null && !this.visibleAccounts.isEmpty()) {
                        this.d(this.visibleAccounts.get(0));
                    }

                    return;
                }

                if (keyCode != 200 && keyCode != 208) {
                    this.searchField.e(typedChar, keyCode);
                    return;
                }
            }

            switch (keyCode) {
                case 1:
                    if (!this.searchField.text().isEmpty()) {
                        this.searchField.text("");
                    } else {
                        super.keyTyped(typedChar, keyCode);
                    }
                    break;
                case 28:
                case 156:
                    if (this.selected != null) {
                        this.e(this.selected);
                    }
                    break;
                case 200:
                    this.g(-1);
                    break;
                case 208:
                    this.g(1);
                    break;
                case 211:
                    if (this.selected != null) {
                        this.f(this.selected);
                    }
                    break;
                default:
                    if (isCtrlKeyDown() && keyCode == 33) {
                        this.searchField.aw(true);
                    } else if (!isCtrlKeyDown() && ChatAllowedCharacters.isAllowedCharacter(typedChar) && typedChar != ' ') {
                        this.searchField.aw(true);
                        this.searchField.e(typedChar, keyCode);
                    }
            }
        }
    }

    @Override
    public void handleMouseInput() throws IOException {
        super.handleMouseInput();
        int mouseX = Mouse.getX();
        if (mouseX != 0 && this.dialog == null) {
            this.scrollTarget += mouseX > 0 ? -30.0F : 30.0F;
        }
    }

    private void bi() {
        List accounts = bj().getAccounts();
        if (this.lastAccountCount != -1 && accounts.size() > this.lastAccountCount) {
            this.d((MoonClass_aj)accounts.get(accounts.size() - 1));
        }

        this.lastAccountCount = accounts.size();
        if (this.selected != null && !accounts.contains(this.selected)) {
            this.selected = null;
        }

        String query = this.searchField.text().trim().toLowerCase();
        this.visibleAccounts.clear();

        for (MoonClass_aj account : (Iterable<MoonClass_aj>)(Object)accounts) {
            String accountName = account.data().name();
            if (query.isEmpty() || accountName != null && accountName.toLowerCase().contains(query)) {
                this.visibleAccounts.add(account);
            }
        }
    }

    private void g(int delta) {
        if (!this.visibleAccounts.isEmpty()) {
            int currentIndex = this.selected == null ? -1 : this.visibleAccounts.indexOf(this.selected);
            int nextIndex = currentIndex == -1 ? (delta > 0 ? 0 : this.visibleAccounts.size() - 1) : Math.max(0, Math.min(this.visibleAccounts.size() - 1, currentIndex + delta));
            this.d(this.visibleAccounts.get(nextIndex));
        }
    }

    private void d(MoonClass_aj account) {
        this.selected = account;
        int index = this.visibleAccounts.indexOf(account);
        if (index != -1) {
            float rowTop = index * 30.0F;
            float viewportHeight = this.listBottom - this.listTop;
            if (rowTop < this.scrollTarget) {
                this.scrollTarget = rowTop;
            } else if (rowTop + 30.0F > this.scrollTarget + viewportHeight) {
                this.scrollTarget = rowTop + 30.0F - viewportHeight;
            }
        }
    }

    private void e(MoonClass_aj account) {
        account.aN();
        MoonClass_ah.aJ().bd(account);
    }

    private void f(MoonClass_aj account) {
        if (MoonClass_ah.aJ().bd() == account) {
            MoonClass_ah.aJ().bd((MoonClass_aj)null);
        }

        if (this.selected == account) {
            int removedIndex = this.visibleAccounts.indexOf(account);
            this.visibleAccounts.remove(account);
            this.selected = this.visibleAccounts.isEmpty() ? null : this.visibleAccounts.get(Math.min(removedIndex, this.visibleAccounts.size() - 1));
        }

        bj().getAccounts().remove(account);
        this.lastAccountCount = bj().getAccounts().size();
    }

    private void a(MoonClass_av.AddType addType) {
        this.searchField.aw(false);
        this.dialog = new MoonClass_av(addType);
        this.dialog.a((float)this.width, (float)this.height);
    }

    private static String b(MicrosoftEnum_as accountType) {
        return accountType == MicrosoftEnum_as.MICROSOFT ? "Microsoft" : "Cracked";
    }

    private static MoonClass_al bj() {
        return MoonClass_ah.aJ().aX();
    }

    private static int bk() {
        return MoonClass_zc.zm().zK();
    }
}
