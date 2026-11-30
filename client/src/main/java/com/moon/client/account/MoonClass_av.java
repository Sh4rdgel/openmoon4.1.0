package com.moon.client.account;
import lombok.Getter;
import lombok.experimental.Accessors;

import com.moon.client.render.MoonClass_sjImpl_so;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.ui.MoonClass_aah;
import com.moon.client.util.MoonClass_acb;
import com.moon.client.util.MoonClass_acc;
import com.moon.client.via.MoonClass_qg;

public class MoonClass_av {
    public static final float bo = 236.0F;
    private static final float bp = 12.0F;
    private static final float bq = 22.0F;
    private static final float br = 22.0F;
    private static final float bs = 5.0F;
    private static final float bt = 10.0F;
    private final MoonClass_av.AddType mode;
    private final MoonClass_acc username = new MoonClass_acc("Username", "\ue7fd");
    private final MoonClass_acb microsoftButton;
    private final MoonClass_acb crackedButton;
    private final MoonClass_acb cookieButton;
    private final MoonClass_acb cancelButton = new MoonClass_acb("Cancel", null, MoonClass_acb.PrimaryType.GHOST);
    @Accessors(fluent = true)
    @Getter
    private float x;
    @Accessors(fluent = true)
    @Getter
    private float y;
    @Accessors(fluent = true)
    @Getter
    private float height;
    private volatile boolean waiting;
    private volatile String waitingText = "";
    private volatile String error;
    @Accessors(fluent = true)
    @Getter
    private volatile boolean closed;

    public MoonClass_av(MoonClass_av.AddType addType) {
        this.mode = addType;
        boolean isAdd = addType == MoonClass_av.AddType.ADD;
        this.microsoftButton = new MoonClass_acb(isAdd ? "Add Microsoft account" : "Login with Microsoft", "\uf088", MoonClass_acb.PrimaryType.PRIMARY);
        this.crackedButton = new MoonClass_acb(isAdd ? "Add cracked account" : "Login cracked", "\ue7fd", MoonClass_acb.PrimaryType.SECONDARY);
        this.cookieButton = new MoonClass_acb(isAdd ? "Add from cookie file" : "Login with cookie file", "\ueaac", MoonClass_acb.PrimaryType.SECONDARY);
        this.username.YX(16);
        this.username.aw(true);
    }

    public void a(float screenWidth, float screenHeight) {
        this.height = 213.0F;
        this.x = screenWidth / 2.0F - 118.0F;
        this.y = screenHeight / 2.0F - this.height / 2.0F;
        float contentX = this.x + 12.0F;
        float contentWidth = 212.0F;
        float inputY = this.y + 12.0F + 14.0F + 11.0F + 12.0F;
        this.username.g(contentX, inputY, contentWidth, 22.0F);
        float buttonsY = inputY + 22.0F + 4.0F + 10.0F + 8.0F;
        this.microsoftButton.f(contentX, buttonsY, contentWidth, 22.0F);
        this.crackedButton.f(contentX, buttonsY + 22.0F + 5.0F, contentWidth, 22.0F);
        this.cookieButton.f(contentX, buttonsY + 54.0F, contentWidth, 22.0F);
        this.cancelButton.f(contentX, this.y + this.height - 12.0F - 22.0F, contentWidth, 22.0F);
        this.cancelButton.YP(this.waiting ? "Close" : "Cancel");
        this.microsoftButton.enabled(!this.waiting);
        this.crackedButton.enabled(!this.waiting);
        this.cookieButton.enabled(!this.waiting);
    }

    public void a(int mouseX, int mouseY, int value) {
        MoonClass_un semiBoldFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_SEMI_BOLD);
        MoonClass_un mediumFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_qg fillRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg outlineRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.OUTLINE_ROUNDED_RECTANGLE).tm();
        MoonClass_qg titleTextRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(semiBoldFont).tm();
        MoonClass_qg bodyTextRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(mediumFont).tm();
        fillRenderer.a(MoonClass_sjImpl_sq.a(this.x, this.y, 236.0F, this.height, 10.0F, -15066598));
        outlineRenderer.a(MoonClass_sjImpl_so.a(this.x - 0.5F, this.y - 0.5F, 237.0F, this.height + 1.0F, 10.0F, 0.25F, -12763843));
        float contentX = this.x + 12.0F;
        String title = this.mode == MoonClass_av.AddType.ADD ? "Add account" : "Direct login";
        String subtitle = this.mode == MoonClass_av.AddType.ADD ? "The account is saved to your list" : "Log in without saving the account";
        semiBoldFont.c(titleTextRenderer, title, 11.0F, contentX, MoonClass_aah.a(semiBoldFont, 11.0F, this.y + 12.0F + 6.0F), -1);
        mediumFont.c(bodyTextRenderer, subtitle, 6.75F, contentX, MoonClass_aah.a(mediumFont, 6.75F, this.y + 12.0F + 20.0F), -6052957);
        String helperText = this.error != null ? this.error : "Required for cracked, optional for Microsoft";
        mediumFont.c(bodyTextRenderer, helperText, 6.25F, contentX, MoonClass_aah.a(mediumFont, 6.25F, this.username.y() + 22.0F + 4.0F + 5.0F), this.error != null ? -27246 : -9539986);
        fillRenderer.render();
        outlineRenderer.render();
        titleTextRenderer.render();
        bodyTextRenderer.render();
        this.username.YZ(this.error != null && !this.waiting);
        this.username.a(mouseX, mouseY, value);
        if (this.waiting) {
            float waitingY = this.microsoftButton.y();
            float waitingHeight = 76.0F;
            MoonClass_qg waitingBoxRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
            waitingBoxRenderer.a(MoonClass_sjImpl_sq.a(contentX, waitingY, 212.0F, waitingHeight, 6.0F, 1073741824));
            waitingBoxRenderer.render();
            MoonClass_qg waitingTextRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(mediumFont).tm();
            int dotCount = (int)(System.currentTimeMillis() / 400L % 4L);
            String animatedWaitingText = this.waitingText + ".".repeat(dotCount);
            mediumFont.c(
                waitingTextRenderer,
                animatedWaitingText,
                7.0F,
                this.x + 118.0F - mediumFont.a(this.waitingText + "...", 7.0F) / 2.0F,
                MoonClass_aah.a(mediumFont, 7.0F, waitingY + waitingHeight / 2.0F),
                -6052957
            );
            waitingTextRenderer.render();
        } else {
            this.microsoftButton.a(mouseX, mouseY, value);
            this.crackedButton.a(mouseX, mouseY, value);
            this.cookieButton.a(mouseX, mouseY, value);
        }

        this.cancelButton.a(mouseX, mouseY, value);
    }

    public void b(int mouseX, int mouseY, int mouseButton) {
        if (!this.a(mouseX, mouseY)) {
            if (!this.waiting) {
                this.closed = true;
            }
        } else {
            this.username.q(mouseX, mouseY, mouseButton);
            if (this.cancelButton.p(mouseX, mouseY, mouseButton)) {
                this.closed = true;
            } else if (!this.waiting) {
                boolean saveAccount = this.mode == MoonClass_av.AddType.ADD;
                String enteredUsername = this.username.text().trim();
                if (this.microsoftButton.p(mouseX, mouseY, mouseButton)) {
                    this.error = null;
                    this.n("Finish signing in in your browser");
                    AccountManager.a(enteredUsername, saveAccount, () -> {
                        this.waiting = false;
                        this.error = "This name is taken or invalid";
                    }, () -> this.closed = true);
                } else if (this.crackedButton.p(mouseX, mouseY, mouseButton)) {
                    this.aY();
                } else if (this.cookieButton.p(mouseX, mouseY, mouseButton)) {
                    this.error = null;
                    this.n("Waiting for a cookie file");
                    AccountManager.a(saveAccount, () -> this.closed = true);
                }
            }
        }
    }

    public void a(char typedChar, int keyCode) {
        if (keyCode == 1) {
            this.closed = true;
        } else if (!this.waiting) {
            if (keyCode != 28 && keyCode != 156) {
                if (this.username.e(typedChar, keyCode)) {
                    this.error = null;
                }
            } else {
                this.aY();
            }
        }
    }

    public boolean a(int mouseX, int mouseY) {
        return mouseX >= this.x && mouseX <= this.x + 236.0F && mouseY >= this.y && mouseY <= this.y + this.height;
    }

    private void aY() {
        String enteredUsername = this.username.text().trim();
        if (enteredUsername.isEmpty()) {
            this.error = "Enter a username first";
            this.username.aw(true);
        } else {
            AccountManager.a(enteredUsername, this.mode == MoonClass_av.AddType.ADD);
            this.closed = true;
        }
    }

    private void n(String statusText) {
        this.waitingText = statusText;
        this.waiting = true;
        this.username.aw(false);
    }

    public enum AddType {
        ADD,
        DIRECT;
    }
}
