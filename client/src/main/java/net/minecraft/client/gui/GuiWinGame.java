package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import net.minecraft.client.audio.MusicTicker;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GuiWinGame extends GuiScreen {
    private static final Logger logger = LogManager.getLogger();
    private static final ResourceLocation MINECRAFT_LOGO = new ResourceLocation("textures/gui/title/minecraft.png");
    private static final ResourceLocation VIGNETTE_TEXTURE = new ResourceLocation("textures/misc/vignette.png");
    private int field_146581_h;
    private List<String> field_146582_i;
    private int field_146579_r;
    private final float field_146578_s = 0.5F;

    @Override
    public void onGuiClosed() {
        MusicTicker musicticker = this.mc.getMusicTicker();
        SoundHandler soundhandler = this.mc.getSoundHandler();
        if (this.field_146581_h == 0) {
            musicticker.func_181557_a();
            musicticker.func_181558_a(MusicTicker.MusicType.CREDITS);
            soundhandler.resumeSounds();
        }

        soundhandler.update();
        this.field_146581_h++;
        float maxTicks = (this.field_146579_r + this.height + this.height + 24) / 0.5F;
        if (this.field_146581_h > maxTicks) {
            this.sendRespawnPacket();
        }
    }

    @Override
    public void keyTyped(char typedChar, int keyCode) throws IOException {
        if (keyCode == 1) {
            this.sendRespawnPacket();
        }
    }

    private void sendRespawnPacket() {
        this.mc.thePlayer.sendQueue.l(new C16PacketClientStatus(C16PacketClientStatus.EnumState.PERFORM_RESPAWN));
        this.mc.displayGuiScreen(null);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return true;
    }

    @Override
    public void updateScreen() {
        if (this.field_146582_i == null) {
            this.field_146582_i = Lists.newArrayList();

            try {
                String line = "";
                String obfuscatedTag = "" + EnumChatFormatting.WHITE + EnumChatFormatting.OBFUSCATED + EnumChatFormatting.GREEN + EnumChatFormatting.AQUA;
                short maxLineWidth = 274;
                InputStream inputstream = this.mc.getResourceManager().getResource(new ResourceLocation("texts/end.txt")).getInputStream();
                BufferedReader bufferedreader = new BufferedReader(new InputStreamReader(inputstream, StandardCharsets.UTF_8));
                Random random = new Random(8124371L);

                while ((line = bufferedreader.readLine()) != null) {
                    line = line.replaceAll("PLAYERNAME", this.mc.getSession().getUsername());

                    while (line.contains(obfuscatedTag)) {
                        int tagIndex = line.indexOf(obfuscatedTag);
                        String prefix = line.substring(0, tagIndex);
                        String suffix = line.substring(tagIndex + obfuscatedTag.length());
                        line = prefix + EnumChatFormatting.WHITE + EnumChatFormatting.OBFUSCATED + "XXXXXXXX".substring(0, random.nextInt(4) + 3) + suffix;
                    }

                    this.field_146582_i.addAll(this.mc.fontRendererObj.listFormattedStringToWidth(line, maxLineWidth));
                    this.field_146582_i.add("");
                }

                inputstream.close();

                for (int i = 0; i < 8; i++) {
                    this.field_146582_i.add("");
                }

                inputstream = this.mc.getResourceManager().getResource(new ResourceLocation("texts/credits.txt")).getInputStream();
                bufferedreader = new BufferedReader(new InputStreamReader(inputstream, StandardCharsets.UTF_8));

                while ((line = bufferedreader.readLine()) != null) {
                    line = line.replaceAll("PLAYERNAME", this.mc.getSession().getUsername());
                    line = line.replaceAll("\t", "    ");
                    this.field_146582_i.addAll(this.mc.fontRendererObj.listFormattedStringToWidth(line, maxLineWidth));
                    this.field_146582_i.add("");
                }

                inputstream.close();
                this.field_146579_r = this.field_146582_i.size() * 12;
            } catch (Exception exception) {
                logger.error("Couldn't load credits", exception);
            }
        }
    }

    private void drawWinGameScreen(int p_146575_1_, int p_146575_2_, float p_146575_3_) {
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        this.mc.getTextureManager().bindTexture(Gui.optionsBackground);
        worldrenderer.begin(7, DefaultVertexFormats.aqH);
        int i = this.width;
        float f = 0.0F - (this.field_146581_h + p_146575_3_) * 0.5F * 0.5F;
        float f1 = this.height - (this.field_146581_h + p_146575_3_) * 0.5F * 0.5F;
        float f2 = 0.015625F;
        float f3 = (this.field_146581_h + p_146575_3_ - 0.0F) * 0.02F;
        float f4 = (this.field_146579_r + this.height + this.height + 24) / 0.5F;
        float f5 = (f4 - 20.0F - (this.field_146581_h + p_146575_3_)) * 0.005F;
        if (f5 < f3) {
            f3 = f5;
        }

        if (f3 > 1.0F) {
            f3 = 1.0F;
        }

        f3 *= f3;
        f3 = f3 * 96.0F / 255.0F;
        worldrenderer.pos(0.0, this.height, this.zLevel).tex(0.0, f * f2).color(f3, f3, f3, 1.0F).endVertex();
        worldrenderer.pos(i, this.height, this.zLevel).tex(i * f2, f * f2).color(f3, f3, f3, 1.0F).endVertex();
        worldrenderer.pos(i, 0.0, this.zLevel).tex(i * f2, f1 * f2).color(f3, f3, f3, 1.0F).endVertex();
        worldrenderer.pos(0.0, 0.0, this.zLevel).tex(0.0, f1 * f2).color(f3, f3, f3, 1.0F).endVertex();
        tessellator.draw();
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawWinGameScreen(mouseX, mouseY, partialTicks);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        short creditWidth = 274;
        int i = this.width / 2 - creditWidth / 2;
        int j = this.height + 50;
        float f = -(this.field_146581_h + partialTicks) * 0.5F;
        GlStateManager.pushMatrix();
        GlStateManager.translate(0.0F, f, 0.0F);
        this.mc.getTextureManager().bindTexture(MINECRAFT_LOGO);
        GlStateManager.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
        this.drawTexturedModalRect(i, j, 0, 0, 155, 44);
        this.drawTexturedModalRect(i + 155, j, 0, 45, 155, 44);
        int l = j + 200;

        for (int i1 = 0; i1 < this.field_146582_i.size(); i1++) {
            if (i1 == this.field_146582_i.size() - 1) {
                float f1 = l + f - (this.height / 2 - 6);
                if (f1 < 0.0F) {
                    GlStateManager.translate(0.0F, -f1, 0.0F);
                }
            }

            if (l + f + 12.0F + 8.0F > 0.0F && l + f < this.height) {
                String s = this.field_146582_i.get(i1);
                if (s.startsWith("[C]")) {
                    this.fontRendererObj
                        .drawStringWithShadow(s.substring(3), i + (creditWidth - this.fontRendererObj.getStringWidth(s.substring(3))) / 2, l, 16777215);
                } else {
                    this.fontRendererObj.fontRandom.setSeed(i1 * 4238972211L + this.field_146581_h / 4);
                    this.fontRendererObj.drawStringWithShadow(s, i, l, 16777215);
                }
            }

            l += 12;
        }

        GlStateManager.popMatrix();
        this.mc.getTextureManager().bindTexture(VIGNETTE_TEXTURE);
        GlStateManager.enableBlend();
        GlStateManager.blendFunc(0, 769);
        int j1 = this.width;
        int k1 = this.height;
        worldrenderer.begin(7, DefaultVertexFormats.aqH);
        worldrenderer.pos(0.0, k1, this.zLevel).tex(0.0, 1.0).color(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
        worldrenderer.pos(j1, k1, this.zLevel).tex(1.0, 1.0).color(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
        worldrenderer.pos(j1, 0.0, this.zLevel).tex(1.0, 0.0).color(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
        worldrenderer.pos(0.0, 0.0, this.zLevel).tex(0.0, 0.0).color(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
        tessellator.draw();
        GlStateManager.disableBlend();
        super.drawScreen(mouseX, mouseY, partialTicks);
    }
}
