package net.minecraft.client.gui.inventory;

import io.netty.buffer.Unpooled;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.ContainerBeacon;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.potion.Potion;
import net.minecraft.tileentity.TileEntityBeacon;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GuiBeacon extends GuiContainer {
    private static final Logger logger = LogManager.getLogger();
    private static final ResourceLocation beaconGuiTextures = new ResourceLocation("textures/gui/container/beacon.png");
    public IInventory tileBeacon;
    private GuiBeacon.ConfirmButton beaconConfirmButton;
    private boolean buttonsNotDrawn;

    public GuiBeacon(InventoryPlayer playerInventory, IInventory tileBeaconIn) {
        super(new ContainerBeacon(playerInventory, tileBeaconIn));
        this.tileBeacon = tileBeaconIn;
        this.xSize = 230;
        this.ySize = 219;
    }

    @Override
    public void updateScreen() {
        super.updateScreen();
        this.buttonList.add(this.beaconConfirmButton = new GuiBeacon.ConfirmButton(-1, this.guiLeft + 164, this.guiTop + 107));
        this.buttonList.add(new GuiBeacon.CancelButton(-2, this.guiLeft + 190, this.guiTop + 107));
        this.buttonsNotDrawn = true;
        this.beaconConfirmButton.enabled = false;
    }

    @Override
    public void onGuiClosed() {
        super.onGuiClosed();
        int levels = this.tileBeacon.getField(0);
        int primaryEffect = this.tileBeacon.getField(1);
        int secondaryEffect = this.tileBeacon.getField(2);
        if (this.buttonsNotDrawn && levels >= 0) {
            this.buttonsNotDrawn = false;

            for (int tier = 0; tier <= 2; tier++) {
                int buttonCount = TileEntityBeacon.effectsList[tier].length;
                int totalWidth = buttonCount * 22 + (buttonCount - 1) * 2;

                for (int effectIndex = 0; effectIndex < buttonCount; effectIndex++) {
                    int effectId = TileEntityBeacon.effectsList[tier][effectIndex].id;
                    GuiBeacon.PowerButton powerButton = new GuiBeacon.PowerButton(
                        tier << 8 | effectId, this.guiLeft + 76 + effectIndex * 24 - totalWidth / 2, this.guiTop + 22 + tier * 25, effectId, tier
                    );
                    this.buttonList.add(powerButton);
                    if (tier >= levels) {
                        powerButton.enabled = false;
                    } else if (effectId == primaryEffect) {
                        powerButton.func_146140_b(true);
                    }
                }
            }

            byte secondaryTier = 3;
            int secondaryCount = TileEntityBeacon.effectsList[secondaryTier].length + 1;
            int secondaryWidth = secondaryCount * 22 + (secondaryCount - 1) * 2;

            for (int secondaryIndex = 0; secondaryIndex < secondaryCount - 1; secondaryIndex++) {
                int secondaryEffectId = TileEntityBeacon.effectsList[secondaryTier][secondaryIndex].id;
                GuiBeacon.PowerButton secondaryButton = new GuiBeacon.PowerButton(
                    secondaryTier << 8 | secondaryEffectId, this.guiLeft + 167 + secondaryIndex * 24 - secondaryWidth / 2, this.guiTop + 47, secondaryEffectId, secondaryTier
                );
                this.buttonList.add(secondaryButton);
                if (secondaryTier >= levels) {
                    secondaryButton.enabled = false;
                } else if (secondaryEffectId == secondaryEffect) {
                    secondaryButton.func_146140_b(true);
                }
            }

            if (primaryEffect > 0) {
                GuiBeacon.PowerButton primaryCopyButton = new GuiBeacon.PowerButton(
                    secondaryTier << 8 | primaryEffect, this.guiLeft + 167 + (secondaryCount - 1) * 24 - secondaryWidth / 2, this.guiTop + 47, primaryEffect, secondaryTier
                );
                this.buttonList.add(primaryCopyButton);
                if (secondaryTier >= levels) {
                    primaryCopyButton.enabled = false;
                } else if (primaryEffect == secondaryEffect) {
                    primaryCopyButton.func_146140_b(true);
                }
            }
        }

        this.beaconConfirmButton.enabled = this.tileBeacon.getStackInSlot(0) != null && primaryEffect > 0;
    }

    @Override
    public void actionPerformed(GuiButton button) throws IOException {
        if (button.id == -2) {
            this.mc.displayGuiScreen(null);
        } else if (button.id == -1) {
            String s = "MC|Beacon";
            PacketBuffer packetbuffer = new PacketBuffer(Unpooled.buffer());
            packetbuffer.writeInt(this.tileBeacon.getField(1));
            packetbuffer.writeInt(this.tileBeacon.getField(2));
            this.mc.getNetHandler().l(new C17PacketCustomPayload(s, packetbuffer));
            this.mc.displayGuiScreen(null);
        } else if (button instanceof GuiBeacon.PowerButton) {
            if (((GuiBeacon.PowerButton)button).func_146141_c()) {
                return;
            }

            int j = button.id;
            int k = j & 0xFF;
            int i = j >> 8;
            if (i < 3) {
                this.tileBeacon.setField(1, k);
            } else {
                this.tileBeacon.setField(2, k);
            }

            this.buttonList.clear();
            this.updateScreen();
            this.onGuiClosed();
        }
    }

    @Override
    public void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
        RenderHelper.disableStandardItemLighting();
        this.drawString(this.fontRendererObj, I18n.format("tile.beacon.primary"), 62, 10, 14737632);
        this.drawString(this.fontRendererObj, I18n.format("tile.beacon.secondary"), 169, 10, 14737632);

        for (GuiButton guibutton : this.buttonList) {
            if (guibutton.isMouseOver()) {
                guibutton.drawButtonForegroundLayer(mouseX - this.guiLeft, mouseY - this.guiTop);
                break;
            }
        }

        RenderHelper.enableGUIStandardItemLighting();
    }

    @Override
    public void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
        GlStateManager.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc.getTextureManager().bindTexture(beaconGuiTextures);
        int i = (this.width - this.xSize) / 2;
        int j = (this.height - this.ySize) / 2;
        this.drawTexturedModalRect(i, j, 0, 0, this.xSize, this.ySize);
        this.itemRender.zLevel = 100.0F;
        this.itemRender.renderItemAndEffectIntoGUI(new ItemStack(Items.emerald), i + 42, j + 109);
        this.itemRender.renderItemAndEffectIntoGUI(new ItemStack(Items.diamond), i + 42 + 22, j + 109);
        this.itemRender.renderItemAndEffectIntoGUI(new ItemStack(Items.gold_ingot), i + 42 + 44, j + 109);
        this.itemRender.renderItemAndEffectIntoGUI(new ItemStack(Items.iron_ingot), i + 42 + 66, j + 109);
        this.itemRender.zLevel = 0.0F;
    }

    static class Button extends GuiButton {
        private final ResourceLocation field_146145_o;
        private final int field_146144_p;
        private final int field_146143_q;
        private boolean field_146142_r;

        protected Button(int p_i1077_1_, int p_i1077_2_, int p_i1077_3_, ResourceLocation p_i1077_4_, int p_i1077_5_, int p_i1077_6_) {
            super(p_i1077_1_, p_i1077_2_, p_i1077_3_, 22, 22, "");
            this.field_146145_o = p_i1077_4_;
            this.field_146144_p = p_i1077_5_;
            this.field_146143_q = p_i1077_6_;
        }

        @Override
        public void drawButton(Minecraft mc, int mouseX, int mouseY) {
            if (this.visible) {
                mc.getTextureManager().bindTexture(GuiBeacon.beaconGuiTextures);
                GlStateManager.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
                this.hovered = mouseX >= this.xPosition && mouseY >= this.yPosition && mouseX < this.xPosition + this.width && mouseY < this.yPosition + this.height;
                short textureY = 219;
                int j = 0;
                if (!this.enabled) {
                    j += this.width * 2;
                } else if (this.field_146142_r) {
                    j += this.width;
                } else if (this.hovered) {
                    j += this.width * 3;
                }

                this.drawTexturedModalRect(this.xPosition, this.yPosition, j, textureY, this.width, this.height);
                if (!GuiBeacon.beaconGuiTextures.equals(this.field_146145_o)) {
                    mc.getTextureManager().bindTexture(this.field_146145_o);
                }

                this.drawTexturedModalRect(this.xPosition + 2, this.yPosition + 2, this.field_146144_p, this.field_146143_q, 18, 18);
            }
        }

        public boolean func_146141_c() {
            return this.field_146142_r;
        }

        public void func_146140_b(boolean p_146140_1_) {
            this.field_146142_r = p_146140_1_;
        }
    }

    class CancelButton extends GuiBeacon.Button {
        public CancelButton(int p_i1074_2_, int p_i1074_3_, int p_i1074_4_) {
            super(p_i1074_2_, p_i1074_3_, p_i1074_4_, GuiBeacon.beaconGuiTextures, 112, 220);
        }

        @Override
        public void drawButtonForegroundLayer(int mouseX, int mouseY) {
            GuiBeacon.this.drawCreativeTabHoveringText(I18n.format("gui.cancel"), mouseX, mouseY);
        }
    }

    class ConfirmButton extends GuiBeacon.Button {
        public ConfirmButton(int p_i1075_2_, int p_i1075_3_, int p_i1075_4_) {
            super(p_i1075_2_, p_i1075_3_, p_i1075_4_, GuiBeacon.beaconGuiTextures, 90, 220);
        }

        @Override
        public void drawButtonForegroundLayer(int mouseX, int mouseY) {
            GuiBeacon.this.drawCreativeTabHoveringText(I18n.format("gui.done"), mouseX, mouseY);
        }
    }

    class PowerButton extends GuiBeacon.Button {
        private final int field_146149_p;
        private final int field_146148_q;

        public PowerButton(int p_i1076_2_, int p_i1076_3_, int p_i1076_4_, int p_i1076_5_, int p_i1076_6_) {
            super(
                p_i1076_2_,
                p_i1076_3_,
                p_i1076_4_,
                GuiContainer.inventoryBackground,
                Potion.potionTypes[p_i1076_5_].getStatusIconIndex() % 8 * 18,
                198 + Potion.potionTypes[p_i1076_5_].getStatusIconIndex() / 8 * 18
            );
            this.field_146149_p = p_i1076_5_;
            this.field_146148_q = p_i1076_6_;
        }

        @Override
        public void drawButtonForegroundLayer(int mouseX, int mouseY) {
            String s = I18n.format(Potion.potionTypes[this.field_146149_p].getName());
            if (this.field_146148_q >= 3 && this.field_146149_p != Potion.regeneration.id) {
                s = s + " II";
            }

            GuiBeacon.this.drawCreativeTabHoveringText(s, mouseX, mouseY);
        }
    }
}
