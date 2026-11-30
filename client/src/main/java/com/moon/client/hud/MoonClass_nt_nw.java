package com.moon.client.hud;
import lombok.Getter;

import com.moon.client.module.impl.visual.ESPModule;
import com.moon.client.module.impl.visual.StorageEspModule;
import com.moon.client.render.MoonFramebuffer;
import com.moon.client.util.MoonClass_acf;
import com.moon.client.util.MoonClass_aci;
import com.moon.client.util.MoonClass_acj;
import java.awt.Color;
import java.nio.FloatBuffer;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityEnderChest;

public class MoonClass_nt_nw extends MoonClass_nt {
    private static final Minecraft xp = Minecraft.getMinecraft();
    private static final float xq = 0.5F;
    @Getter
    private final MoonFramebuffer xr = new MoonFramebuffer(1, 1, true, 32859, true);
    @Getter
    private final FloatBuffer xs = GLAllocation.createDirectFloatBuffer(16);
    @Getter
    private final Predicate<Entity> xt;
    @Getter
    private final StorageEspModule xu;

    public MoonClass_nt_nw(ESPModule espModule, StorageEspModule storageEspModule, Predicate<Entity> entityFilter) {
        super(espModule);
        this.xu = storageEspModule;
        this.xt = entityFilter;
    }

    @Override
    public void render() {
    }

    @Override
    public void oC() {
    }

    @Override
    public void pV() {
        this.qe();
    }

    @Override
    public boolean pW() {
        return true;
    }

    public void qe() {
        GlStateManager.enableBlend();
        GlStateManager.disableRescaleNormal();
        GlStateManager.clear(519);
        GlStateManager.depthMask(true);
        Minecraft.getMinecraft().entityRenderer.setupCameraTransform(xp.timer.renderPartialTicks, 0);
        this.xs.clear();
        GlStateManager.getFloat(2983, this.xs);
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.defaultTexUnit, 240.0F, 240.0F);
        boolean prevEntityShadows = xp.gameSettings.entityShadows;
        xp.gameSettings.entityShadows = false;
        xp.getRenderManager().colorEntities(true);
        xp.getRenderManager().renderEnchant(false);
        xp.getRenderManager().renderFire(false);
        xp.getRenderManager().renderNameTags(false);
        xp.getRenderManager().ignoreDistance(true);
        if (this.xr.j(xp.displayWidth, xp.displayHeight)) {
            this.xr.X(9728);
        }

        this.xr.S(false);
        this.xr.clear();
        Color activeColor = null;
        MoonClass_aci.DS();
        if (this.xu.cT() && (this.xu.getUL().value() || this.xu.getUP().value())) {
            for (TileEntity tileEntity : xp.theWorld.loadedTileEntityList) {
                if ((tileEntity instanceof TileEntityChest || tileEntity instanceof TileEntityEnderChest) && MoonClass_acj.a(tileEntity.ayB())) {
                    Color tileColor = new Color(this.a(tileEntity));
                    if (!tileColor.equals(activeColor)) {
                        MoonClass_aci.a(tileColor);
                        activeColor = tileColor;
                    }

                    TileEntityRendererDispatcher.instance.renderTileEntity(tileEntity, xp.timer.renderPartialTicks, -1);
                }
            }
        }

        if (this.getXa().cT() && (this.getXa().getRq().value() || this.getXa().getRG_2().value())) {
            for (Entity entity : xp.theWorld.loadedEntityList) {
                if (this.xt.test(entity) && MoonClass_acj.q(entity)) {
                    int entityRgb = this.k(entity) | 0xFF000000;
                    if (activeColor == null || activeColor.getRGB() != entityRgb) {
                        Color entityColor = new Color(entityRgb);
                        MoonClass_aci.a(entityColor);
                        activeColor = entityColor;
                    }

                    xp.getRenderManager().renderEntitySimple(entity, xp.timer.renderPartialTicks);
                }
            }
        }

        MoonClass_aci.DS();
        GlStateManager.clear(515);
        GlStateManager.disableRescaleNormal();
        RenderHelper.disableStandardItemLighting();
        xp.entityRenderer.disableLightmap();
        xp.getRenderManager().colorEntities(false);
        xp.getRenderManager().renderEnchant(true);
        xp.getRenderManager().renderFire(true);
        xp.getRenderManager().renderNameTags(true);
        xp.getRenderManager().ignoreDistance(false);
        xp.gameSettings.entityShadows = prevEntityShadows;
        xp.getFramebuffer().bindFramebuffer(false);
    }

    public int k(Entity entity) {
        int baseColor = this.l(entity);
        if (entity instanceof EntityLivingBase livingEntity && livingEntity.hurtTime > 0) {
            int hurtColor = this.getXa().getRP_2().value();
            if (!this.getXa().getRQ_2().value()) {
                return hurtColor;
            }

            int maxHurtTime = livingEntity.maxHurtTime > 0 ? livingEntity.maxHurtTime : 10;
            float hurtProgress = (livingEntity.hurtTime - xp.timer.renderPartialTicks) / maxHurtTime;
            float blendFactor = Math.clamp(hurtProgress / 0.5F, 0.0F, 1.0F);
            return MoonClass_acf.b(baseColor, hurtColor, blendFactor * blendFactor * (3.0F - 2.0F * blendFactor));
        } else {
            return baseColor;
        }
    }

    private int l(Entity entity) {
        if (entity instanceof EntityMob) {
            return this.getXa().getRO_2().value();
        } else if (entity instanceof EntityAnimal) {
            return this.getXa().getRN_2().value();
        } else {
            return entity instanceof EntityPlayer ? this.getXa().getRM_2().value() : -1;
        }
    }

    public int a(TileEntity tileEntity) {
        if (tileEntity instanceof TileEntityChest chest) {
            return chest.getChestType() == 1 ? this.xu.getUN().value() : this.xu.getUM().value();
        } else {
            return tileEntity instanceof TileEntityEnderChest ? this.xu.getUO().value() : -1;
        }
    }
}
