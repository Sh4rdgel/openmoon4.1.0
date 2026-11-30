package com.moon.client.hud;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.impl.combat.KillAuraModule;
import com.moon.client.module.impl.visual.TargetHudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

public abstract class MoonClass_ow {
    protected static final Minecraft Ae = Minecraft.getMinecraft();
    @Accessors(fluent = true)
    @Getter
    @Setter
    private TargetHudModule Af;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private KillAuraModule gq;
    @Accessors(fluent = true)
    @Getter
    @Setter
    protected float width;
    @Accessors(fluent = true)
    @Getter
    @Setter
    protected float height;
    @Accessors(fluent = true)
    @Getter
    protected final MoonClass_nq.Inner_a Ag = new MoonClass_nq.Inner_a();

    public abstract void render();

    public abstract void E(boolean flag);

    public abstract void ry();

    protected float x() {
        return this.Af.getVe().value();
    }

    protected float y() {
        return this.Af.getVf().value();
    }

    protected EntityPlayer rz() {
        this.eo();
        if (Ae.currentScreen instanceof GuiChat) {
            return Ae.thePlayer;
        } else {
            return this.gq.getFB_2().getTarget() instanceof EntityPlayer target && this.gq.cT() ? target : null;
        }
    }

    protected boolean rA() {
        return this.Af != null && this.Af.getVd().value();
    }

    public void a(float posX, float posY, int scale, float yaw, float pitch, EntityLivingBase entity) {
        GlStateManager.enableNormalize();
        GlStateManager.pushMatrix();
        GlStateManager.disableRescaleNormal();
        GlStateManager.clearColor(1.0F, 1.0F, 1.0F, 255.0F);
        GlStateManager.translate(posX, posY, 50.0F);
        GlStateManager.scale(-scale, scale, scale);
        GlStateManager.rotate(180.0F, 0.0F, 0.0F, 1.0F);
        float savedRenderYawOffset = entity.renderYawOffset;
        float savedRotationYaw = entity.rotationYaw;
        float savedRotationPitch = entity.rotationPitch;
        float savedPrevRotationYawHead = entity.prevRotationYawHead;
        float savedRotationYawHead = entity.rotationYawHead;
        GlStateManager.rotate(135.0F, 0.0F, 1.0F, 0.0F);
        RenderHelper.enableStandardItemLighting();
        GlStateManager.rotate(-135.0F, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(-((float)Math.atan(pitch / 40.0F)) * 20.0F, 1.0F, 0.0F, 0.0F);
        entity.renderYawOffset = yaw;
        entity.rotationYaw = yaw;
        entity.rotationPitch = -pitch;
        entity.rotationYawHead = yaw;
        entity.prevRotationYawHead = yaw;
        GlStateManager.translate(0.0F, 0.0F, 0.0F);
        RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
        renderManager.setPlayerViewY(180.0F);
        renderManager.setRenderShadow(false);
        renderManager.renderEntityWithPosYaw(entity, 0.0, 0.0, 0.0, 0.0F, 1.0F);
        renderManager.setRenderShadow(true);
        entity.renderYawOffset = savedRenderYawOffset;
        entity.rotationYaw = savedRotationYaw;
        entity.rotationPitch = savedRotationPitch;
        entity.prevRotationYawHead = savedPrevRotationYawHead;
        entity.rotationYawHead = savedRotationYawHead;
        GlStateManager.popMatrix();
        RenderHelper.disableStandardItemLighting();
        GlStateManager.disableTexture2D();
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        GlStateManager.disableLighting();
        GlStateManager.setActiveTexture(OpenGlHelper.GL_FRAGMENT_SHADER);
    }

    private void eo() {
        if (this.gq == null) {
            this.gq = MoonClass_ah.aJ().ak().f(KillAuraModule.class);
        }
    }
}
