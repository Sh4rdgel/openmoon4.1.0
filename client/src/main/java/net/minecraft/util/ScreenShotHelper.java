package net.minecraft.util;

import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.IntBuffer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.event.ClickEvent;
import net.minecraft.src.Config;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class ScreenShotHelper {
    private static final Logger logger = LogManager.getLogger();
    private static final DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss");
    private static IntBuffer pixelBuffer;
    private static int[] pixelValues;

    public static IChatComponent saveScreenshot(File gameDirectory, int width, int height, Framebuffer buffer) {
        return saveScreenshot(gameDirectory, null, width, height, buffer);
    }

    public static IChatComponent saveScreenshot(File gameDirectory, String screenshotName, int width, int height, Framebuffer buffer) {
        try {
            File file1 = new File(gameDirectory, "screenshots");
            file1.mkdir();
            Minecraft mc = Minecraft.getMinecraft();
            int i = Config.getGameSettings().guiScale;
            ScaledResolution scaledResolution = new ScaledResolution(mc);
            int j = scaledResolution.getScaleFactor();
            int updatesPerFrame = Config.getUpdatesPerFrame();
            boolean useHighRes = OpenGlHelper.useVbo() && updatesPerFrame > 1;
            if (useHighRes) {
                Config.getGameSettings().guiScale = j * updatesPerFrame;
                resize(width * updatesPerFrame, height * updatesPerFrame);
                GlStateManager.pushMatrix();
                GlStateManager.matrixMode(16640);
                mc.getFramebuffer().bindFramebuffer(true);
                mc.entityRenderer.updateCameraAndRender(Config.renderPartialTicks, System.nanoTime());
            }

            if (OpenGlHelper.useVbo()) {
                width = buffer.framebufferTextureWidth;
                height = buffer.framebufferTextureHeight;
            }

            int pixelCount = width * height;
            if (pixelBuffer == null || pixelBuffer.capacity() < pixelCount) {
                pixelBuffer = BufferUtils.createIntBuffer(pixelCount);
                pixelValues = new int[pixelCount];
            }

            GL11.glPixelStorei(3333, 1);
            GL11.glPixelStorei(3317, 1);
            pixelBuffer.clear();
            if (OpenGlHelper.useVbo()) {
                GlStateManager.bindTexture(buffer.framebufferTexture);
                GL11.glGetTexImage(3553, 0, 32993, 33639, pixelBuffer);
            } else {
                GL11.glReadPixels(0, 0, width, height, 32993, 33639, pixelBuffer);
            }

            pixelBuffer.get(pixelValues);
            TextureUtil.processPixelValues(pixelValues, width, height);
            BufferedImage bufferedimage = null;
            if (OpenGlHelper.useVbo()) {
                bufferedimage = new BufferedImage(buffer.framebufferWidth, buffer.framebufferHeight, 1);
                int heightDiff = buffer.framebufferTextureHeight - buffer.framebufferHeight;

                for (int k = heightDiff; k < buffer.framebufferTextureHeight; k++) {
                    for (int l = 0; l < buffer.framebufferWidth; l++) {
                        bufferedimage.setRGB(l, k - heightDiff, pixelValues[k * buffer.framebufferTextureWidth + l]);
                    }
                }
            } else {
                bufferedimage = new BufferedImage(width, height, 1);
                bufferedimage.setRGB(0, 0, width, height, pixelValues, 0, width);
            }

            if (useHighRes) {
                mc.getFramebuffer().unbindFramebuffer();
                GlStateManager.popMatrix();
                Config.getGameSettings().guiScale = i;
                resize(width, height);
            }

            File file2;
            if (screenshotName == null) {
                file2 = getTimestampedPNGFileForDirectory(file1);
            } else {
                file2 = new File(file1, screenshotName);
            }

            file2 = file2.getCanonicalFile();
            ImageIO.write(bufferedimage, "png", file2);
            ChatComponentText linkComponent = new ChatComponentText(file2.getName());
            linkComponent.getChatStyle().setChatClickEvent(new ClickEvent(ClickEvent.Action.OPEN_FILE, file2.getAbsolutePath()));
            linkComponent.getChatStyle().setUnderlined(Boolean.TRUE);
            return new ChatComponentTranslation("screenshot.success", linkComponent);
        } catch (Exception exception) {
            logger.warn("Couldn't save screenshot", exception);
            return new ChatComponentTranslation("screenshot.failure", exception.getMessage());
        }
    }

    private static File getTimestampedPNGFileForDirectory(File gameDirectory) {
        String s = dateFormat.format(new Date());
        int i = 1;

        while (true) {
            File file1 = new File(gameDirectory, s + (i == 1 ? "" : "_" + i) + ".png");
            if (!file1.exists()) {
                return file1;
            }

            i++;
        }
    }

    private static void resize(int newWidth, int width) {
        Minecraft mc = Minecraft.getMinecraft();
        mc.displayWidth = Math.max(1, newWidth);
        mc.displayHeight = Math.max(1, width);
        if (mc.currentScreen != null) {
            ScaledResolution scaledResolution = new ScaledResolution(mc);
            mc.currentScreen.onResize(mc, scaledResolution.getScaledWidth(), scaledResolution.getScaledHeight());
        }

        updateFramebufferSize();
    }

    private static void updateFramebufferSize() {
        Minecraft mc = Minecraft.getMinecraft();
        mc.getFramebuffer().createBindFramebuffer(mc.displayWidth, mc.displayHeight);
        if (mc.entityRenderer != null) {
            mc.entityRenderer.updateShaderGroupSize(mc.displayWidth, mc.displayHeight);
        }
    }
}
