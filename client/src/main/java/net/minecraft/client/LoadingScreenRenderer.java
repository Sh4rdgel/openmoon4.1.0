package net.minecraft.client;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.util.MinecraftError;
import net.optifine.CustomLoadingScreen;
import net.optifine.CustomLoadingScreens;

public class LoadingScreenRenderer implements IProgressUpdate {
    private String message = "";
    private final Minecraft mc;
    private String currentlyDisplayedText = "";
    private long systemTime = Minecraft.getSystemTime();
    private boolean loadingSuccess;
    private final ScaledResolution scaledResolution;
    private final Framebuffer framebuffer;

    public LoadingScreenRenderer(Minecraft mcIn) {
        this.mc = mcIn;
        this.scaledResolution = new ScaledResolution(mcIn);
        this.framebuffer = new Framebuffer(mcIn.displayWidth, mcIn.displayHeight, false);
        this.framebuffer.setFramebufferFilter(9728);
    }

    @Override
    public void resetProgressAndMessage(String message) {
        this.loadingSuccess = false;
        this.displayString(message);
    }

    @Override
    public void displaySavingString(String message) {
        this.loadingSuccess = true;
        this.displayString(message);
    }

    private void displayString(String message) {
        this.currentlyDisplayedText = message;
        if (!this.mc.running) {
            if (!this.loadingSuccess) {
                throw new MinecraftError();
            }
        } else {
            GlStateManager.matrixMode(256);
            GlStateManager.cullFace(5889);
            GlStateManager.loadIdentity();
            if (OpenGlHelper.useVbo()) {
                int i = this.scaledResolution.getScaleFactor();
                GlStateManager.ortho(0.0, this.scaledResolution.getScaledWidth() * i, this.scaledResolution.getScaledHeight() * i, 0.0, 100.0, 300.0);
            } else {
                ScaledResolution scaledresolution = new ScaledResolution(this.mc);
                GlStateManager.ortho(0.0, scaledresolution.getScaledWidth_double(), scaledresolution.getScaledHeight_double(), 0.0, 100.0, 300.0);
            }

            GlStateManager.cullFace(5888);
            GlStateManager.loadIdentity();
            GlStateManager.translate(0.0F, 0.0F, -200.0F);
        }
    }

    @Override
    public void displayLoadingString(String message) {
        if (!this.mc.running) {
            if (!this.loadingSuccess) {
                throw new MinecraftError();
            }
        } else {
            this.systemTime = 0L;
            this.message = message;
            this.setLoadingProgress(-1);
            this.systemTime = 0L;
        }
    }

    @Override
    public void setLoadingProgress(int progress) {
        if (!this.mc.running) {
            if (!this.loadingSuccess) {
                throw new MinecraftError();
            }
        } else {
            long i = Minecraft.getSystemTime();
            if (i - this.systemTime >= 100L) {
                this.systemTime = i;
                ScaledResolution scaledresolution = new ScaledResolution(this.mc);
                int j = scaledresolution.getScaleFactor();
                int k = scaledresolution.getScaledWidth();
                int l = scaledresolution.getScaledHeight();
                if (OpenGlHelper.useVbo()) {
                    this.framebuffer.framebufferClear();
                } else {
                    GlStateManager.matrixMode(256);
                }

                this.framebuffer.bindFramebuffer(false);
                GlStateManager.cullFace(5889);
                GlStateManager.loadIdentity();
                GlStateManager.ortho(0.0, scaledresolution.getScaledWidth_double(), scaledresolution.getScaledHeight_double(), 0.0, 100.0, 300.0);
                GlStateManager.cullFace(5888);
                GlStateManager.loadIdentity();
                GlStateManager.translate(0.0F, 0.0F, -200.0F);
                if (!OpenGlHelper.useVbo()) {
                    GlStateManager.matrixMode(16640);
                }

                boolean flag = true;
                if (flag) {
                    Tessellator tessellator = Tessellator.getInstance();
                    WorldRenderer worldrenderer = tessellator.getWorldRenderer();
                    CustomLoadingScreen customLoadingScreen = CustomLoadingScreens.getCustomLoadingScreen();
                    if (customLoadingScreen != null) {
                        customLoadingScreen.drawBackground(scaledresolution.getScaledWidth(), scaledresolution.getScaledHeight());
                    } else {
                        this.mc.getTextureManager().bindTexture(Gui.optionsBackground);
                        float f = 32.0F;
                        worldrenderer.begin(7, DefaultVertexFormats.aqH);
                        worldrenderer.pos(0.0, l, 0.0).tex(0.0, l / f).color(64, 64, 64, 255).endVertex();
                        worldrenderer.pos(k, l, 0.0).tex(k / f, l / f).color(64, 64, 64, 255).endVertex();
                        worldrenderer.pos(k, 0.0, 0.0).tex(k / f, 0.0).color(64, 64, 64, 255).endVertex();
                        worldrenderer.pos(0.0, 0.0, 0.0).tex(0.0, 0.0).color(64, 64, 64, 255).endVertex();
                        tessellator.draw();
                    }

                    if (progress >= 0) {
                        byte barWidth = 100;
                        byte barHeight = 2;
                        int i1 = k / 2 - barWidth / 2;
                        int j1 = l / 2 + 16;
                        GlStateManager.disableLighting();
                        worldrenderer.begin(7, DefaultVertexFormats.aqE);
                        worldrenderer.pos(i1, j1, 0.0).color(128, 128, 128, 255).endVertex();
                        worldrenderer.pos(i1, j1 + barHeight, 0.0).color(128, 128, 128, 255).endVertex();
                        worldrenderer.pos(i1 + barWidth, j1 + barHeight, 0.0).color(128, 128, 128, 255).endVertex();
                        worldrenderer.pos(i1 + barWidth, j1, 0.0).color(128, 128, 128, 255).endVertex();
                        worldrenderer.pos(i1, j1, 0.0).color(128, 255, 128, 255).endVertex();
                        worldrenderer.pos(i1, j1 + barHeight, 0.0).color(128, 255, 128, 255).endVertex();
                        worldrenderer.pos(i1 + progress, j1 + barHeight, 0.0).color(128, 255, 128, 255).endVertex();
                        worldrenderer.pos(i1 + progress, j1, 0.0).color(128, 255, 128, 255).endVertex();
                        tessellator.draw();
                        GlStateManager.enableLighting();
                    }

                    GlStateManager.enableBlend();
                    GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                    this.mc
                        .fontRendererObj
                        .drawStringWithShadow(
                            this.currentlyDisplayedText,
                            (k - this.mc.fontRendererObj.getStringWidth(this.currentlyDisplayedText)) / 2,
                            l / 2 - 4 - 16,
                            16777215
                        );
                    this.mc
                        .fontRendererObj
                        .drawStringWithShadow(this.message, (k - this.mc.fontRendererObj.getStringWidth(this.message)) / 2, l / 2 - 4 + 8, 16777215);
                }

                this.framebuffer.unbindFramebuffer();
                if (OpenGlHelper.useVbo()) {
                    this.framebuffer.framebufferRender(k * j, l * j);
                }

                this.mc.updateDisplay();

                try {
                    Thread.yield();
                } catch (Exception ignored) {
                }
            }
        }
    }

    @Override
    public void setDoneWorking() {
    }
}
