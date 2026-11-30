package net.optifine.gui;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;

public class GuiQualitySettingsOF extends GuiScreen {
    private final GuiScreen prevScreen;
    protected String title;
    private final GameSettings settings;
    private static final GameSettings.Options[] enumOptions = new GameSettings.Options[]{
        GameSettings.Options.MIPMAP_LEVELS,
        GameSettings.Options.MIPMAP_TYPE,
        GameSettings.Options.AF_LEVEL,
        GameSettings.Options.AA_LEVEL,
        GameSettings.Options.CLEAR_WATER,
        GameSettings.Options.RANDOM_ENTITIES,
        GameSettings.Options.BETTER_GRASS,
        GameSettings.Options.BETTER_SNOW,
        GameSettings.Options.CUSTOM_FONTS,
        GameSettings.Options.CUSTOM_COLORS,
        GameSettings.Options.CONNECTED_TEXTURES,
        GameSettings.Options.NATURAL_TEXTURES,
        GameSettings.Options.CUSTOM_SKY,
        GameSettings.Options.CUSTOM_ITEMS,
        GameSettings.Options.CUSTOM_ENTITY_MODELS,
        GameSettings.Options.CUSTOM_GUIS,
        GameSettings.Options.EMISSIVE_TEXTURES
    };
    private final TooltipManager tooltipManager = new TooltipManager(this, new TooltipProviderOptions());

    public GuiQualitySettingsOF(GuiScreen var1, GameSettings var2) {
        this.prevScreen = var1;
        this.settings = var2;
    }

    @Override
    public void updateScreen() {
        this.title = I18n.format("of.options.qualityTitle");
        this.buttonList.clear();

        for (int var1 = 0; var1 < enumOptions.length; var1++) {
            GameSettings.Options var2 = enumOptions[var1];
            int var3 = this.width / 2 - 155 + var1 % 2 * 160;
            int var4 = this.height / 6 + 21 * (var1 / 2) - 12;
            if (!var2.getEnumFloat()) {
                this.buttonList.add(new GuiOptionButtonOF(var2.returnEnumOrdinal(), var3, var4, var2, this.settings.getKeyBinding(var2)));
            } else {
                this.buttonList.add(new GuiOptionSliderOF(var2.returnEnumOrdinal(), var3, var4, var2));
            }
        }

        this.buttonList.add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 168 + 11, I18n.format("gui.done")));
    }

    @Override
    public void actionPerformed(GuiButton button) {
        if (button.enabled) {
            if (button.id < 200 && button instanceof GuiOptionButton) {
                this.settings.setOptionValue(((GuiOptionButton)button).returnEnumOptions(), 1);
                button.displayString = this.settings.getKeyBinding(GameSettings.Options.getEnumOptions(button.id));
            }

            if (button.id == 200) {
                this.mc.gameSettings.saveOptions();
                this.mc.displayGuiScreen(this.prevScreen);
            }

            if (button.id != GameSettings.Options.AA_LEVEL.ordinal()) {
                ScaledResolution var2 = new ScaledResolution(this.mc);
                this.setWorldAndResolution(this.mc, var2.getScaledWidth(), var2.getScaledHeight());
            }
        }
    }

    @Override
    public void drawScreen(int var1, int var2, float partialTicks) {
        this.initGui();
        this.drawString(this.fontRendererObj, this.title, this.width / 2, 15, 16777215);
        super.drawScreen(var1, var2, partialTicks);
        this.tooltipManager.drawTooltips(var1, var2, this.buttonList);
    }
}
