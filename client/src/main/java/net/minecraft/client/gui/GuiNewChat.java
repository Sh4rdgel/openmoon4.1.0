package net.minecraft.client.gui;
import lombok.Getter;

import com.google.common.collect.Lists;
import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.impl.visual.CustomMinecraftModule;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RobotoMediumEnum_uq;
import java.util.Iterator;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GuiNewChat extends Gui {
    private static final Logger logger = LogManager.getLogger();
    @Getter
    private final Minecraft mc;
    private final List<String> sentMessages = Lists.newArrayList();
    @Getter
    private final List<ChatLine> chatLines = Lists.newArrayList();
    @Getter
    private final List<ChatLine> drawnChatLines = Lists.newArrayList();
    @Getter
    private int scrollPos;
    @Getter
    private boolean isScrolled;
    @Getter
    private CustomMinecraftModule customMinecraft;

    public GuiNewChat(Minecraft mcIn) {
        this.mc = mcIn;
    }

    public void drawChat(int updateCounter) {
        if (this.mc.gameSettings.chatVisibility != EntityPlayer.EnumChatVisibility.HIDDEN) {
            int i = this.getLineCount();
            boolean flag = false;
            int j = 0;
            int k = this.drawnChatLines.size();
            float f = this.mc.gameSettings.chatOpacity * 0.9F + 0.1F;
            if (k > 0) {
                if (this.getChatOpen()) {
                    flag = true;
                }

                float f1 = this.getChatScale();
                int l = MathHelper.ceiling_float_int(this.getChatWidth() / f1);
                GlStateManager.pushMatrix();
                GlStateManager.translate(2.0F, 20.0F, 0.0F);
                GlStateManager.scale(f1, f1, 1.0F);

                for (int i1 = 0; i1 + this.scrollPos < this.drawnChatLines.size() && i1 < i; i1++) {
                    ChatLine chatline = this.drawnChatLines.get(i1 + this.scrollPos);
                    if (chatline != null) {
                        int j1 = updateCounter - chatline.getUpdatedCounter();
                        if (j1 < 200 || flag) {
                            double d0 = j1 / 200.0;
                            d0 = 1.0 - d0;
                            d0 *= 10.0;
                            d0 = MathHelper.func_181160_c(d0, 0.0, 1.0);
                            d0 *= d0;
                            int l1 = (int)(255.0 * d0);
                            if (flag) {
                                l1 = 255;
                            }

                            l1 = (int)(l1 * f);
                            j++;
                            if (l1 > 3) {
                                byte xOffset = 0;
                                int i2 = -i1 * 9;
                                drawRect(xOffset, i2 - 9, xOffset + l + 4, i2, l1 / 2 << 24);
                                String s = chatline.getChatComponent().getFormattedText();
                                GlStateManager.enableBlend();
                                this.mc.fontRendererObj.drawStringWithShadow(s, xOffset, i2 - 8, 16777215 + (l1 << 24));
                                GlStateManager.disableAlpha();
                                GlStateManager.disableBlend();
                            }
                        }
                    }
                }

                if (flag) {
                    int k2 = this.mc.fontRendererObj.FONT_HEIGHT;
                    GlStateManager.translate(-3.0F, 0.0F, 0.0F);
                    int j2 = k * k2 + k;
                    int l2 = j * k2 + j;
                    int i3 = this.scrollPos * l2 / k;
                    int j3 = l2 * l2 / j2;
                    if (j2 != l2) {
                        int k1 = i3 > 0 ? 170 : 96;
                        int k3 = this.isScrolled ? 13382451 : 3355562;
                        drawRect(0, -i3, 2, -i3 - j3, k3 + (k1 << 24));
                        drawRect(2, -i3, 1, -i3 - j3, 13421772 + (k1 << 24));
                    }
                }

                GlStateManager.popMatrix();
            }
        }
    }

    public void clearChatMessages() {
        this.drawnChatLines.clear();
        this.chatLines.clear();
        this.sentMessages.clear();
    }

    public void printChatMessage(IChatComponent chatComponent) {
        this.printChatMessageWithOptionalDeletion(chatComponent, 0);
    }

    public void printChatMessageWithOptionalDeletion(IChatComponent chatComponent, int chatLineId) {
        this.setChatLine(chatComponent, chatLineId, this.mc.ingameGUI.getUpdateCounter(), false);
        logger.info("[CHAT] " + chatComponent.getUnformattedText());
    }

    private void setChatLine(IChatComponent chatComponent, int chatLineId, int updateCounter, boolean displayOnly) {
        if (this.customMinecraft == null) {
            this.customMinecraft = MoonClass_ah.aJ().ak().f(CustomMinecraftModule.class);
        }

        if (chatLineId != 0) {
            this.deleteChatLine(chatLineId);
        }

        int i = MathHelper.floor_float(this.getChatWidth() / this.getChatScale());
        List list = GuiUtilRenderComponents.a(
            chatComponent,
            i,
            this.mc.fontRendererObj,
            false,
            false,
            this.customMinecraft.cT() && this.customMinecraft.qy.value(),
            MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM)
        );
        boolean flag = this.getChatOpen();

        for (IChatComponent ichatcomponent : (Iterable<IChatComponent>)(Object)list) {
            if (flag && this.scrollPos > 0) {
                this.isScrolled = true;
                this.scroll(1);
            }

            this.drawnChatLines.add(0, new ChatLine(updateCounter, ichatcomponent, chatLineId));
        }

        while (this.drawnChatLines.size() > 100) {
            this.drawnChatLines.remove(this.drawnChatLines.size() - 1);
        }

        if (!displayOnly) {
            this.chatLines.add(0, new ChatLine(updateCounter, chatComponent, chatLineId));

            while (this.chatLines.size() > 100) {
                this.chatLines.remove(this.chatLines.size() - 1);
            }
        }
    }

    public void refreshChat() {
        this.drawnChatLines.clear();
        this.resetScroll();

        for (int i = this.chatLines.size() - 1; i >= 0; i--) {
            ChatLine chatline = this.chatLines.get(i);
            this.setChatLine(chatline.getChatComponent(), chatline.getChatLineID(), chatline.getUpdatedCounter(), true);
        }
    }

    public List<String> getSentMessages() {
        return this.sentMessages;
    }

    public void addToSentMessages(String message) {
        if (this.sentMessages.isEmpty() || !this.sentMessages.get(this.sentMessages.size() - 1).equals(message)) {
            this.sentMessages.add(message);
        }
    }

    public void resetScroll() {
        this.scrollPos = 0;
        this.isScrolled = false;
    }

    public void scroll(int amount) {
        this.scrollPos += amount;
        int i = this.drawnChatLines.size();
        if (this.scrollPos > i - this.getLineCount()) {
            this.scrollPos = i - this.getLineCount();
        }

        if (this.scrollPos <= 0) {
            this.scrollPos = 0;
            this.isScrolled = false;
        }
    }

    public IChatComponent getChatComponent(int mouseX, int mouseY) {
        if (!this.getChatOpen()) {
            return null;
        }

        if (this.customMinecraft == null) {
            this.customMinecraft = MoonClass_ah.aJ().ak().f(CustomMinecraftModule.class);
        }

        float fontSize = 8.0F;
        boolean useCustomFont = this.customMinecraft.qy.value() && this.customMinecraft.cT();
        MoonClass_un customFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        ScaledResolution scaledresolution = new ScaledResolution(this.mc);
        int i = scaledresolution.getScaleFactor();
        float f = this.getChatScale();
        int j = mouseX / i - (useCustomFont ? 7 : 3);
        int k = mouseY / i - 27 - (useCustomFont ? 4 : 0);
        j = MathHelper.floor_float(j / f);
        k = MathHelper.floor_float(k / f);
        if (j >= 0 && k >= 0) {
            int l = Math.min(this.getLineCount(), this.drawnChatLines.size());
            float lineHeight = useCustomFont ? Math.round(customFont.M(fontSize)) : this.mc.fontRendererObj.FONT_HEIGHT;
            if (j <= MathHelper.floor_float(this.getChatWidth() / this.getChatScale()) && k < lineHeight * l + l) {
                int i1 = (int)(k / lineHeight + this.scrollPos);
                if (i1 >= 0 && i1 < this.drawnChatLines.size()) {
                    ChatLine chatline = this.drawnChatLines.get(i1);
                    int j1 = 0;

                    for (IChatComponent ichatcomponent : chatline.getChatComponent()) {
                        if (ichatcomponent instanceof ChatComponentText) {
                            j1 = (int)(
                                j1
                                    + (
                                        useCustomFont
                                            ? customFont.a(
                                                GuiUtilRenderComponents.func_178909_a(((ChatComponentText)ichatcomponent).getChatComponentText_TextValue(), false), fontSize
                                            )
                                            : this.mc
                                                .fontRendererObj
                                                .getStringWidth(
                                                    GuiUtilRenderComponents.func_178909_a(((ChatComponentText)ichatcomponent).getChatComponentText_TextValue(), false)
                                                )
                                    )
                            );
                            if (j1 > j) {
                                return ichatcomponent;
                            }
                        }
                    }
                }
            }

            return null;
        } else {
            return null;
        }
    }

    public boolean getChatOpen() {
        return this.mc.currentScreen instanceof GuiChat;
    }

    public void deleteChatLine(int id) {
        Iterator iterator = this.drawnChatLines.iterator();

        while (iterator.hasNext()) {
            ChatLine chatline = (ChatLine)iterator.next();
            if (chatline.getChatLineID() == id) {
                iterator.remove();
            }
        }

        iterator = this.chatLines.iterator();

        while (iterator.hasNext()) {
            ChatLine chatline1 = (ChatLine)iterator.next();
            if (chatline1.getChatLineID() == id) {
                iterator.remove();
                break;
            }
        }
    }

    public int getChatWidth() {
        return calculateChatboxWidth(this.mc.gameSettings.chatWidth);
    }

    public int getChatHeight() {
        return calculateChatboxHeight(this.getChatOpen() ? this.mc.gameSettings.chatHeightFocused : this.mc.gameSettings.chatHeightUnfocused);
    }

    public float getChatScale() {
        return this.mc.gameSettings.chatScale;
    }

    public static int calculateChatboxWidth(float scale) {
        short maxWidth = 320;
        byte minWidth = 40;
        return MathHelper.floor_float(scale * (maxWidth - minWidth) + minWidth);
    }

    public static int calculateChatboxHeight(float scale) {
        short maxHeight = 180;
        byte minHeight = 20;
        return MathHelper.floor_float(scale * (maxHeight - minHeight) + minHeight);
    }

    public int getLineCount() {
        return this.getChatHeight() / 9;
    }

    @Generated
    public List<String> ML() {
        return this.sentMessages;
    }
}
