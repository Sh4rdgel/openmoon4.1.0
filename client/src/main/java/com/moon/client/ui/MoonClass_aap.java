package com.moon.client.ui;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.render.MoonClass_sjImpl_so;
import com.moon.client.render.MoonClass_sjImpl_sp;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_sjImpl_sv;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.MoonClass_vf_vh;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.setting.MoonClass_yk;
import com.moon.client.setting.MoonClass_yk_yr;
import com.moon.client.util.Easing;
import com.moon.client.util.MoonClass_ada;
import com.moon.client.util.MoonClass_adc;
import com.moon.client.via.MoonClass_qg;
import java.awt.Color;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public class MoonClass_aap extends MoonClass_aaj_aas {
    private static final float SI = 17.0F;
    private static final float SJ = 22.0F;
    private static final float SK = 20.5F;
    private static final float SL = 5.0F;
    private static final float SM = 25.5F;
    private static final float SN = 58.0F;
    private static final float SO = 89.0F;
    private static final float SP = 6.0F;
    private static final float SQ = 100.5F;
    private static final float SR = 14.0F;
    private static final float SS = 99.0F;
    private static final float ST = 103.0F;
    private static final float SU = 10.0F;
    private static final float SV = 9.0F;
    private static final long SW = 1200L;
    private static final String SX = "\ue14d";
    private static final String SY = "\ue14f";
    private static final String SZ = "\ue5ca";
    private static final float Ta = 1.0F;
    private static DynamicTexture Tb;
    private final MoonClass_yk_yr Tc;
    private final MoonClass_adc Td = new MoonClass_adc(150L, Easing.EASE_IN_OUT_CUBIC);
    private final MoonClass_ada Te = new MoonClass_ada();
    private final MoonClass_ada Tf = new MoonClass_ada();
    private boolean St;
    private boolean Tg;
    private boolean Th;
    private float Ti;
    private float saturation;
    private int Tj;
    private float Tk;
    private long Tl;

    public MoonClass_aap(MoonClass_aak parent, MoonClass_yk_yr setting, float x, float y, float width, float height) {
        super(parent, x, y, width, height);
        this.Tc = setting;
        this.Td.EH();
        this.Bb();
    }

    @Override
    public void t(int mouseX, int mouseY) {
        float contentX = this.x() + 8.0F;
        float contentY = this.y() + 4.5F;
        float contentWidth = this.width() - 16.0F;
        MoonClass_vf_vh scissorBox = MoonClass_vf_vh.d(contentX - 1.0F, contentY, contentWidth + 2.0F, this.height() - 4.5F);
        MoonClass_qg renderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        renderer.a(MoonClass_sjImpl_sq.a(this.l(contentX, contentWidth) - 0.5F, this.bE(contentY) - 0.5F, 11.0F, 11.0F, 3.5F, -1442840576));
        if (this.Td.EE() > 0.0F) {
            float indicatorSize = 11.0F;
            this.a(renderer, this.m(contentX, contentWidth), this.bF(contentY), indicatorSize, -872415232);
            this.a(renderer, this.n(contentX, contentWidth), this.bG(contentY), indicatorSize, -872415232);
        }

        renderer.a(scissorBox);
        renderer.render();
        super.t(mouseX, mouseY);
    }

    @Override
    public void u(int mouseX, int mouseY) {
        float contentX = this.x() + 8.0F;
        float contentY = this.y() + 4.5F;
        float contentWidth = this.width() - 16.0F;
        MoonClass_vf_vh scissorBox = MoonClass_vf_vh.d(contentX - 1.0F, contentY, contentWidth + 2.0F, this.height() - 4.5F);
        MoonClass_qg roundedRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg outlineRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.OUTLINE_ROUNDED_RECTANGLE).tm();
        float swatchX = this.l(contentX, contentWidth);
        float swatchY = this.bE(contentY);
        roundedRenderer.a(MoonClass_sjImpl_sq.a(swatchX, swatchY, 10.0F, 10.0F, 3.0F, this.Tc.value() | 0xFF000000));
        outlineRenderer.a(MoonClass_sjImpl_so.a(swatchX - 0.25F, swatchY - 0.25F, 10.5F, 10.5F, 3.25F, 0.5F, 1090519039));
        if (this.Td.EE() > 0.0F) {
            this.a(roundedRenderer, this.m(contentX, contentWidth), this.bF(contentY), this.Tc.value() | 0xFF000000);
            this.a(roundedRenderer, this.n(contentX, contentWidth), this.bG(contentY), Color.HSBtoRGB(this.Tk, 1.0F, 1.0F));
        }

        roundedRenderer.a(scissorBox);
        outlineRenderer.a(scissorBox);
        roundedRenderer.render();
        outlineRenderer.render();
        this.TW = 22.0F + 103.0F * this.Td.EE();
        super.u(mouseX, mouseY);
    }

    @Override
    public void v(int mouseX, int mouseY) {
        float contentX = this.x() + 8.0F;
        float contentY = this.y() + 4.5F;
        float contentWidth = this.width() - 16.0F;
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_qg roundedRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg textRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
        if (this.Tj != this.Tc.value()) {
            this.Bb();
        }

        float expandProgress = this.Td.EE();
        float hoverProgress = this.b(mouseX, mouseY, contentX - 0.5F, contentY, contentWidth + 1.0F, 17.0F);
        this.a(roundedRenderer, contentX - 0.5F, contentY, contentWidth + 1.0F, 17.0F, expandProgress, hoverProgress);
        font.c(textRenderer, this.Tc.displayName(), 7.0F, contentX + 7.0F, contentY + 8.5F - font.b(this.Tc.displayName(), 7.0F) / 2.0F + 0.5F, this.a(-1644826, expandProgress, hoverProgress));
        String hexLabel = "#" + this.Bd();
        float hexWidth = font.a(hexLabel, 6.5F);
        float hexX = this.l(contentX, contentWidth) - 4.5F - hexWidth;
        font.c(textRenderer, hexLabel, 6.5F, hexX, contentY + 8.5F - font.b(hexLabel, 6.5F) / 2.0F + 0.5F, MoonClass_aai.d(-7566190, -4934472, Math.max(expandProgress, hoverProgress)));
        roundedRenderer.render();
        textRenderer.render();
        this.a(hexX - 12.0F, contentY + 5.5F, mouseX, mouseY);
        this.Td.a(0.0F, 1.0F, this.St);
        if (this.St || this.Td.EE() > 0.0F) {
            this.w(mouseX, mouseY);
        }

        super.v(mouseX, mouseY);
    }

    private void w(int mouseX, int mouseY) {
        float contentX = this.x() + 8.0F;
        float contentY = this.y() + 4.5F;
        float contentWidth = this.width() - 16.0F;
        float pickerX = contentX + 5.0F;
        float pickerWidth = contentWidth - 10.0F;
        MoonClass_un mediumFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_un iconFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.MATERIAL_ICONS);
        MoonClass_vf_vh scissorBox = MoonClass_vf_vh.d(contentX - 1.0F, contentY, contentWidth + 2.0F, this.TW);
        MoonClass_qg roundedRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg textureRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.TEXTURE_ROUND).tm();
        MoonClass_qg rectRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.RECTANGLE).tm();
        MoonClass_qg outlineRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.OUTLINE_ROUNDED_RECTANGLE).tm();
        MoonClass_qg textRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(mediumFont).tm();
        MoonClass_qg iconRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(iconFont).tm();
        if (!Mouse.isButtonDown(0)) {
            this.Tg = false;
            this.Th = false;
        }

        if (this.Tg) {
            this.saturation = bH((mouseX - pickerX) / pickerWidth);
            this.Ti = 1.0F - bH((mouseY - (contentY + 25.5F)) / 58.0F);
            this.Bc();
        } else if (this.Th) {
            float hueBarStartX = pickerX + 3.0F;
            this.Tk = bH((mouseX - hueBarStartX) / (pickerWidth - 6.0F));
            this.Bc();
        }

        roundedRenderer.a(MoonClass_sjImpl_sq.a(contentX - 0.5F, contentY + 20.5F, contentWidth + 1.0F, 99.0F * this.Td.EE(), 3.0F, 1342177280));
        float sbBoxY = contentY + 25.5F;
        float uvPadX = 0.5F / pickerWidth;
        float uvPadY = 0.00862069F;
        textureRenderer.a(
            MoonClass_sjImpl_sv.a(
                pickerX - 1.0F, sbBoxY - 1.0F, pickerX + pickerWidth + 1.0F, sbBoxY + 58.0F + 1.0F, 0.25F - uvPadX, 0.25F - uvPadY, 0.75F + uvPadX, 0.75F + uvPadY, 3.0F, -1
            )
        );
        float hueBarY = contentY + 89.0F;
        float hueCapRadius = 3.0F;
        float hueInnerWidth = pickerWidth - 6.0F;
        this.a(roundedRenderer, pickerX + hueCapRadius, hueBarY + hueCapRadius, 5.0F, Color.HSBtoRGB(0.0F, 1.0F, 1.0F));
        this.a(roundedRenderer, pickerX + pickerWidth - hueCapRadius, hueBarY + hueCapRadius, 5.0F, Color.HSBtoRGB(0.0F, 1.0F, 1.0F));
        byte hueSegments = 100;

        for (int i = 0; i < hueSegments; i++) {
            rectRenderer.a(
                MoonClass_sjImpl_sp.b(
                    pickerX + hueCapRadius + i * hueInnerWidth / hueSegments, hueBarY, hueInnerWidth / hueSegments + 0.25F, 6.0F, Color.HSBtoRGB((float)i / hueSegments, 1.0F, 1.0F)
                )
            );
        }

        float hexRowY = contentY + 100.5F;
        float buttonSize = 14.0F;
        float pasteButtonX = pickerX + pickerWidth - buttonSize;
        float copyButtonX = pasteButtonX - 2.0F - buttonSize;
        float hexBoxWidth = copyButtonX - 3.0F - pickerX;
        roundedRenderer.a(MoonClass_sjImpl_sq.a(pickerX, hexRowY, hexBoxWidth, 14.0F, 3.0F, 939524096));
        outlineRenderer.a(MoonClass_sjImpl_so.a(pickerX, hexRowY, hexBoxWidth, 14.0F, 3.0F, 0.25F, 419430399));
        float hexTextY = hexRowY + 7.0F - mediumFont.b("#", 6.5F) / 2.0F + 0.5F;
        mediumFont.c(textRenderer, "#", 6.5F, pickerX + 5.0F, hexTextY, -7566190);
        mediumFont.c(textRenderer, this.Bd(), 6.5F, pickerX + 5.0F + mediumFont.a("#", 6.5F) + 1.5F, hexTextY, -1644826);
        boolean copiedRecently = System.currentTimeMillis() - this.Tl < 1200L;
        this.a(roundedRenderer, iconFont, iconRenderer, copiedRecently ? "\ue5ca" : "\ue14d", copyButtonX, hexRowY, buttonSize, this.Te, mouseX, mouseY, copiedRecently);
        this.a(roundedRenderer, iconFont, iconRenderer, "\ue14f", pasteButtonX, hexRowY, buttonSize, this.Tf, mouseX, mouseY, false);
        roundedRenderer.a(scissorBox);
        textureRenderer.a(scissorBox);
        rectRenderer.a(scissorBox);
        outlineRenderer.a(scissorBox);
        textRenderer.a(scissorBox);
        iconRenderer.a(scissorBox);
        roundedRenderer.render();
        this.AX();
        textureRenderer.render();
        rectRenderer.render();
        outlineRenderer.render();
        textRenderer.render();
        iconRenderer.render();
    }

    private void a(
        MoonClass_qg roundedRenderer,
        MoonClass_un iconFont,
        MoonClass_qg iconRenderer,
        String iconGlyph,
        float x,
        float y,
        float size,
        MoonClass_ada hoverAnim,
        int mouseX,
        int mouseY,
        boolean highlighted
    ) {
        hoverAnim.d(this.a(mouseX, mouseY, x, y, size, size) ? 1.0F : 0.0F, 0.4F);
        float hoverProgress = hoverAnim.getAaj();
        roundedRenderer.a(MoonClass_sjImpl_sq.a(x, y, size, size, 3.0F, MoonClass_aai.d(939524096, MoonClass_aai.a(this.bk(), 0.3F), hoverProgress)));
        float fontSize = 7.5F;
        int iconColor = highlighted ? MoonClass_aai.aE(this.bk()) : MoonClass_aai.d(-6052957, -1, hoverProgress);
        iconFont.c(iconRenderer, iconGlyph, fontSize, x + size / 2.0F - iconFont.a(iconGlyph, fontSize) / 2.0F, y + size / 2.0F - 2.5F, iconColor);
    }

    private void a(MoonClass_qg renderer, float centerX, float centerY, int color) {
        this.a(renderer, centerX, centerY, 9.0F, -1);
        this.a(renderer, centerX, centerY, 6.0F, color);
    }

    private void a(MoonClass_qg renderer, float centerX, float centerY, float diameter, int color) {
        float paddedSize = diameter + 2.0F;
        renderer.a(MoonClass_sjImpl_sq.a(centerX - paddedSize / 2.0F, centerY - paddedSize / 2.0F, paddedSize, paddedSize, diameter / 2.0F, color));
    }

    private void AX() {
        if (Tb == null) {
            Tb = new DynamicTexture(2, 2);
        }

        int[] pixels = Tb.getTextureData();
        pixels[0] = -1;
        pixels[1] = Color.HSBtoRGB(this.Tk, 1.0F, 1.0F);
        pixels[2] = -16777216;
        pixels[3] = -16777216;
        Tb.updateDynamicTexture();
        GlStateManager.bindTexture(Tb.getGlTextureId());
        GL11.glTexParameteri(3553, 10241, 9729);
        GL11.glTexParameteri(3553, 10240, 9729);
        GL11.glTexParameteri(3553, 10242, 33071);
        GL11.glTexParameteri(3553, 10243, 33071);
        GlStateManager.enableBlend();
    }

    @Override
    public void b(int mouseX, int mouseY, int mouseButton) {
        float contentX = this.x() + 8.0F;
        float contentY = this.y() + 4.5F;
        float contentWidth = this.width() - 16.0F;
        float pickerX = contentX + 5.0F;
        float pickerWidth = contentWidth - 10.0F;
        if (this.a(mouseX, mouseY, contentX - 0.5F, contentY, contentWidth + 1.0F, 17.0F)) {
            this.Td.cw(this.St ? 1.0F : 0.0F);
            this.St = !this.St;
            super.b(mouseX, mouseY, mouseButton);
        } else {
            if (this.St && mouseButton == 0) {
                float hexRowY = contentY + 100.5F;
                float pasteButtonX = pickerX + pickerWidth - 14.0F;
                float copyButtonX = pasteButtonX - 2.0F - 14.0F;
                if (this.a(mouseX, mouseY, pickerX, contentY + 25.5F, pickerWidth, 58.0F)) {
                    this.Tg = true;
                } else if (this.a(mouseX, mouseY, pickerX, contentY + 89.0F - 3.0F, pickerWidth, 12.0F)) {
                    this.Th = true;
                } else if (this.a(mouseX, mouseY, copyButtonX, hexRowY, 14.0F, 14.0F)) {
                    GuiScreen.setClipboardString("#" + this.Bd());
                    this.Tl = System.currentTimeMillis();
                } else if (this.a(mouseX, mouseY, pasteButtonX, hexRowY, 14.0F, 14.0F)) {
                    this.Ba();
                }
            }

            super.b(mouseX, mouseY, mouseButton);
        }
    }

    @Override
    public void l(int mouseX, int mouseY, int mouseButton) {
        this.Tg = false;
        this.Th = false;
        super.l(mouseX, mouseY, mouseButton);
    }

    public boolean AF() {
        return this.St;
    }

    public void AY() {
        this.St = false;
        this.Tg = false;
        this.Th = false;
        this.Td.cw(0.0F);
        this.Td.EH();
        this.TW = 22.0F;
    }

    public void AZ() {
        if (this.St) {
            this.Td.cw(1.0F);
            this.St = false;
        }
    }

    @Override
    public boolean qL() {
        return this.Tc.qL();
    }

    @Override
    public MoonClass_yk AU() {
        return this.Tc;
    }

    private void Ba() {
        try {
            String hexString = GuiScreen.getClipboardString().trim();
            if (hexString.startsWith("#")) {
                hexString = hexString.substring(1);
            }

            if (hexString.length() == 6) {
                this.Tc.d(0xFF000000 | Integer.parseInt(hexString, 16));
            } else if (hexString.length() == 8) {
                this.Tc.d((int)Long.parseLong(hexString, 16));
            }
        } catch (Exception ignored) {
        }
    }

    private void Bb() {
        Color color = new Color(this.Tc.value());
        float[] hsb = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);
        this.Tk = hsb[0];
        this.saturation = hsb[1];
        this.Ti = hsb[2];
        this.Tj = this.Tc.value();
    }

    private void Bc() {
        int alphaBits = this.Tc.value() & 0xFF000000;
        if (alphaBits == 0) {
            alphaBits = -16777216;
        }

        this.Tc.d(alphaBits | Color.HSBtoRGB(this.Tk, this.saturation, this.Ti) & 16777215);
        this.Tj = this.Tc.value();
    }

    private String Bd() {
        int argb = this.Tc.value();
        String rgbHex = String.format("%06X", argb & 16777215);
        int alpha = argb >>> 24;
        return alpha == 255 ? rgbHex : String.format("%02X", alpha) + rgbHex;
    }

    private float l(float contentX, float contentWidth) {
        return contentX + contentWidth - 3.0F - 10.0F;
    }

    private float bE(float contentY) {
        return contentY + 8.5F - 5.0F;
    }

    private float m(float contentX, float contentWidth) {
        return contentX + 5.0F + this.saturation * (contentWidth - 10.0F);
    }

    private float bF(float contentY) {
        return contentY + 25.5F + (1.0F - this.Ti) * 58.0F;
    }

    private float n(float contentX, float contentWidth) {
        float pickerWidth = contentWidth - 10.0F;
        return contentX + 5.0F + 3.0F + this.Tk * (pickerWidth - 6.0F);
    }

    private float bG(float contentY) {
        return contentY + 89.0F + 3.0F;
    }

    private static float bH(float value) {
        return Math.max(0.0F, Math.min(1.0F, value));
    }
}
