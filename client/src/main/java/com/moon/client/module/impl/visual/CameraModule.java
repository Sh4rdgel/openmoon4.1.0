package com.moon.client.module.impl.visual;
import lombok.Getter;

import com.moon.client.event.impl.EntityRendererHurtCameraEffectEvent;
import com.moon.client.event.impl.GuiIngameRenderGameOverlayEvent3;
import com.moon.client.event.impl.GuiIngameRenderGameOverlayEvent4;
import com.moon.client.event.impl.GuiIngameRenderGameOverlayEvent6;
import com.moon.client.event.impl.GuiIngameRenderGameOverlayEvent7;
import com.moon.client.event.impl.GuiIngameRenderGameOverlayEvent8;
import com.moon.client.event.impl.GuiIngameRenderGameOverlayEvent9;
import com.moon.client.event.impl.GuiIngameRenderTooltipEvent;
import com.moon.client.event.impl.GuiVideoSettingsActionPerformedEvent;
import com.moon.client.event.impl.MinecraftRunGameLoopEvent;
import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.event.impl.MinecraftToggleFullscreenEvent;
import com.moon.client.event.impl.RenderRenderNameEvent;
import com.moon.client.event.impl.TileEntityRendererDispatcherRenderTileEntiEvent;
import com.moon.client.event.impl.puEvent;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.render.MoonClass_sjImpl_sw;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yu;
import com.moon.client.setting.MoonClass_yk_yv;
import com.moon.client.util.MoonClass_acv;
import com.moon.client.via.MoonClass_qg;
import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;

public class CameraModule extends Module {
    private static final ResourceLocation pJ = new ResourceLocation("textures/gui/widgets.png");
    private static final float pK = 0.00390625F;
    @Getter
    public final MoonClass_yk_yp pL = MoonClass_yk_yp.bj("limit-hud-fps").b("Limit Hud FPS", true).bk("Improves performance but breaks vignette").yK();
    @Getter
    public final MoonClass_yk_yp pM = MoonClass_yk_yp.bj("batch-rendering-entity").b("Entity Batching", false).yK();
    @Getter
    public final MoonClass_yk_yp pN = MoonClass_yk_yp.bj("entity-culling").b("Entity Culling", false).yK();
    @Getter
    public final MoonClass_yk_yp pO = MoonClass_yk_yp.bj("particle-culling").b("Particle Culling", false).yK();
    @Getter
    public final MoonClass_yk_yp pP = MoonClass_yk_yp.bj("disable-armor-stands").b("Disable Armor Stands", true).yK();
    @Getter
    public final MoonClass_yk_yp pQ = MoonClass_yk_yp.bj("disable-particle-lighting").b("Disable Particle Lighting", true).yK();
    @Getter
    public final MoonClass_yk_yp pR = MoonClass_yk_yp.bj("layer-lod")
        .b("Layer LOD", false)
        .bk("Skips held items, stuck arrows, capes and armor glint on far entities")
        .yK();
    @Getter
    public final MoonClass_yk_yu pS = MoonClass_yk_yu.yT().a("Optimizations", this.pN, this.pO, this.pP, this.pQ, this.pR).yU();
    @Getter
    public final MoonClass_yk_yv pT = MoonClass_yk_yv.bu("max-entity-distance").a("Max entity distance", 64, 8, 1024, 1).yY();
    @Getter
    public final MoonClass_yk_yv pU = MoonClass_yk_yv.bu("max-tile-entity-distance").a("Max tile entity distance", 64, 8, 1024, 1).yY();
    @Getter
    public final MoonClass_yk_yv pV = MoonClass_yk_yv.bu("layer-lod-distance")
        .a("Layer LOD distance", 24, 4, 256, 1)
        .bv("Distance beyond which Layer LOD skips entity details")
        .yY();
    @Getter
    public final MoonClass_yk_yu pW = MoonClass_yk_yu.yT().a("Distance Limiting", this.pT, this.pU, this.pV).yU();
    @Getter
    private final MoonClass_yk_yp pX = MoonClass_yk_yp.bj("no-hurt-cam").b("No Hurt Camera", false).yK();
    @Getter
    private final MoonClass_yk_yp pY = MoonClass_yk_yp.bj("hand-only-bobbing").b("Hand Only Bobbing", false).yK();
    @Getter
    private final MoonClass_yk_yp pZ = MoonClass_yk_yp.bj("hide-boss-bar").b("Hide Boss Bar", false).yK();
    @Getter
    private final MoonClass_yk_yp qa = MoonClass_yk_yp.bj("hide-title").b("Hide Title", false).yK();
    @Getter
    private final MoonClass_yk_yp qb = MoonClass_yk_yp.bj("hide-achievements").b("Hide Achievements", false).yK();
    @Getter
    private final MoonClass_yk_yp qc = MoonClass_yk_yp.bj("hide-score-index").b("Hide Score Index", false).yK();
    @Getter
    public final MoonClass_yk_yp qd = MoonClass_yk_yp.bj("remove-speed-effect").b("Remove Speed FoV", false).yK();
    @Getter
    public final MoonClass_yk_yp qe = MoonClass_yk_yp.bj("hide-ground-items").b("Hide Ground Items", false).yK();
    @Getter
    private final MoonClass_yk_yp qf = MoonClass_yk_yp.bj("hide-vanilla-nametags").b("Hide Vanilla Nametags", false).yK();
    @Getter
    public final MoonClass_yk_yu qg = MoonClass_yk_yu.yT().a("Hide", this.pX, this.pY, this.pZ, this.qa, this.qb, this.qc, this.qd, this.qe, this.qf).yU();
    @Getter
    private final Framebuffer qh = new Framebuffer(1, 1, true);
    @Getter
    private boolean qi = true;
    @Getter
    private boolean qj = true;
    @Getter
    private MoonClass_qg qk;
    @Getter
    private MoonClass_qg ql;
    @Getter
    private int qm;

    public CameraModule(String name, String label, String description, CombatEnum_gk category) {
        super(name, label, description, category);
    }

    @Subscribe
    public void a(GuiVideoSettingsActionPerformedEvent event) {
        this.qj = true;
    }

    @Subscribe
    public void a(MinecraftToggleFullscreenEvent event) {
        this.qj = true;
    }

    @Subscribe(priority = Priority.HIGHEST)
    public void a(puEvent event) {
        if (!eb.getRenderManager().ignoreDistance()) {
            if (event.dR().occluded && this.pN.value()) {
                event.cP(true);
            } else {
                Entity entity = event.dR();
                if (entity.getDistanceSqToEntity(eb.thePlayer) > this.pT.value() * this.pT.value()) {
                    event.cP(true);
                }

                if (entity instanceof EntityArmorStand && this.pP.value()) {
                    event.cP(true);
                }
            }
        }
    }

    @Subscribe(priority = Priority.HIGHEST)
    public void a(TileEntityRendererDispatcherRenderTileEntiEvent event) {
        if (!eb.getRenderManager().ignoreDistance()) {
            if (event.getTileEntity().occluded && this.pN.value()) {
                event.cP(true);
            } else {
                TileEntity tileEntity = event.getTileEntity();
                EntityPlayerSP player = eb.thePlayer;
                BlockPos pos = tileEntity.getPos();
                boolean hasNonZeroPos = pos.getX() != 0 && pos.getY() != 0 && pos.getZ() != 0;
                if (tileEntity.getDistanceSq(player.posX, player.posY, player.posZ) > this.pU.value() * this.pU.value() && hasNonZeroPos) {
                    event.cP(true);
                }
            }
        }
    }

    @Subscribe
    public void a(GuiIngameRenderGameOverlayEvent8 event) {
        if (this.qa.value()) {
            event.cP(true);
        }
    }

    @Subscribe(priority = Priority.HIGHEST)
    public void b(RenderRenderNameEvent event) {
        if (this.qf.value()) {
            event.cP(true);
        }
    }

    @Subscribe
    public void a(GuiIngameRenderGameOverlayEvent6 event) {
        if (this.pZ.value()) {
            event.cP(true);
        }
    }

    @Subscribe(priority = Priority.LOW)
    public void a(GuiIngameRenderGameOverlayEvent3 event) {
        if (this.pL.value()) {
            event.cP(true);
        }
    }

    @Subscribe
    public void a(EntityRendererHurtCameraEffectEvent event) {
        if (this.pX.value()) {
            event.cP(true);
        }
    }

    @Subscribe
    public void a(MinecraftRunGameLoopEvent event) {
        if (this.qb.value()) {
            event.cP(true);
        }
    }

    @Subscribe
    public void a(GuiIngameRenderTooltipEvent event) {
        if (this.pL.value()) {
            event.cP(true);
        }
    }

    @Subscribe(priority = Priority.HIGHEST)
    public void b(GuiIngameRenderGameOverlayEvent4 event) {
        if (event.getDH() == GuiIngameRenderGameOverlayEvent4.PreType.POST) {
            this.kh();
        }
    }

    @Subscribe(priority = Priority.HIGHEST)
    public void a(GuiIngameRenderGameOverlayEvent7 event) {
        this.b(event);
    }

    @Subscribe(priority = Priority.HIGHEST)
    public void b(MinecraftRunTickEvent4 event) {
        if (event.dn() == MinecraftRunTickEvent4.PreType.POST) {
            this.qi = true;
        }
    }

    @Subscribe
    public void a(GuiIngameRenderGameOverlayEvent9 event) {
        if (this.pL.value()) {
            event.cP(true);
        }
    }

    private static void a(int x, int y, int textureX, int textureY, int width, int height) {
        float uScale = 0.00390625F;
        float vScale = 0.00390625F;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(7, DefaultVertexFormats.aqF);
        worldRenderer.pos(x, y + height, 100.0).tex(textureX * uScale, (textureY + height) * vScale).endVertex();
        worldRenderer.pos(x + width, y + height, 100.0).tex((textureX + width) * uScale, (textureY + height) * vScale).endVertex();
        worldRenderer.pos(x + width, y, 100.0).tex((textureX + width) * uScale, textureY * vScale).endVertex();
        worldRenderer.pos(x, y, 100.0).tex(textureX * uScale, textureY * vScale).endVertex();
        tessellator.draw();
    }

    private void b(GuiIngameRenderGameOverlayEvent7 event) {
        if (this.pL.value()) {
            int displayWidth = eb.displayWidth;
            int displayHeight = eb.displayHeight;
            if (this.qi) {
                this.qh.useDepth = true;
                if (this.qh.aH(displayWidth, displayHeight)) {
                    this.qh.setFramebufferColor(0.0F, 0.0F, 0.0F, 0.0F);
                    this.qh.setFramebufferFilter(9728);
                }

                this.qh.framebufferClear();
                this.qh.bindFramebuffer(true);
                GlStateManager.disableRescaleNormal();
                GlStateManager.enableAlpha();
            } else {
                event.cP(true);
                GlStateManager.blendFunc(770, 771);
                GlStateManager.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
                GlStateManager.disablePolygonOffset();
                GlStateManager.enableAlpha();
            }
        }
    }

    private void kh() {
        if (this.pL.value()) {
            ScaledResolution scaledResolution = MoonClass_acv.getAaf();
            if (this.qi) {
                eb.getFramebuffer().bindFramebuffer(false);
                this.qi = false;
            }

            GlStateManager.enableBlend();
            GlStateManager.enableAlpha();
            GlStateManager.alphaFunc(516, 0.1F);
            GlStateManager.blendFunc(770, 771);
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            if (this.qj || eb.thePlayer.inventory.currentItem != this.qm) {
                if (this.qk != null) {
                    this.qk.Dq().rV();
                }

                if (this.ql != null) {
                    this.ql.Dq().rV();
                }

                this.qk = MoonClass_qg.tf().b(RectangleEnum_sk.TEXTURE_COL).tj().tl().tm();
                this.ql = MoonClass_qg.tf().b(RectangleEnum_sk.TEXTURE_COL).tj().tl().tm();
                this.qk
                    .a(MoonClass_sjImpl_sw.a(0.0F, 0.0F, (float)scaledResolution.getScaledWidth_double(), (float)scaledResolution.getScaledHeight_double(), 0.0F, 1.0F, 1.0F, 0.0F, -1));
                int centerX = scaledResolution.getScaledWidth() / 2;
                this.ql
                    .a(MoonClass_sjImpl_sw.a(centerX - 91, scaledResolution.getScaledHeight() - 22, centerX + 91, scaledResolution.getScaledHeight(), 0.0F, 0.0F, 0.7109375F, 0.0859375F, -1));
                int slotX = centerX - 91 - 1 + eb.thePlayer.inventory.currentItem * 20;
                this.ql
                    .a(
                        MoonClass_sjImpl_sw.a(
                            slotX, scaledResolution.getScaledHeight() - 22 - 1, slotX + 24, scaledResolution.getScaledHeight() - 1, 0.0F, 0.0859375F, 0.09375F, 0.171875F, -1
                        )
                    );
                this.qj = false;
                this.qm = eb.thePlayer.inventory.currentItem;
            }

            eb.getTextureManager().bindTexture(pJ);
            GlStateManager.disableRescaleNormal();
            this.ql.render();
            GlStateManager.enableRescaleNormal();
            this.qh.unbindFramebufferTexture();
            this.qk.render();
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            ScaledResolution crosshairResolution = MoonClass_acv.getAaf();
            if (eb.ingameGUI.showCrosshair()) {
                int scaledWidth = crosshairResolution.getScaledWidth();
                int scaledHeight = crosshairResolution.getScaledHeight();
                eb.getTextureManager().bindTexture(Gui.icons);
                GlStateManager.tryBlendFuncSeparate(775, 769, 1, 0);
                a(scaledWidth / 2 - 7, scaledHeight / 2 - 7, 0, 0, 16, 16);
                GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            }

            eb.ingameGUI.renderVignette(eb.thePlayer.getBrightness(eb.timer.renderPartialTicks), MoonClass_acv.getAaf());
        }
    }
}
