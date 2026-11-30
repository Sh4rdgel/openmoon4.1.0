package net.minecraft.client.gui;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.GuiVideoSettingsActionPerformedEvent;
import java.io.IOException;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.src.Config;
import net.optifine.Lang;
import net.optifine.gui.GuiAnimationSettingsOF;
import net.optifine.gui.GuiDetailSettingsOF;
import net.optifine.gui.GuiOptionButtonOF;
import net.optifine.gui.GuiOptionSliderOF;
import net.optifine.gui.GuiOtherSettingsOF;
import net.optifine.gui.GuiPerformanceSettingsOF;
import net.optifine.gui.GuiQualitySettingsOF;
import net.optifine.gui.GuiScreenOF;
import net.optifine.gui.TooltipManager;
import net.optifine.gui.TooltipProviderOptions;
import net.optifine.shaders.gui.GuiShaders;

public class GuiVideoSettings extends GuiScreenOF {
    private final GuiScreen parentGuiScreen;
    protected String screenTitle = "Video Settings";
    private final GameSettings guiGameSettings;
    private static final GameSettings.Options[] videoOptions = new GameSettings.Options[]{
        GameSettings.Options.GRAPHICS,
        GameSettings.Options.RENDER_DISTANCE,
        GameSettings.Options.AMBIENT_OCCLUSION,
        GameSettings.Options.FRAMERATE_LIMIT,
        GameSettings.Options.AO_LEVEL,
        GameSettings.Options.VIEW_BOBBING,
        GameSettings.Options.GUI_SCALE,
        GameSettings.Options.USE_VBO,
        GameSettings.Options.GAMMA,
        GameSettings.Options.BLOCK_ALTERNATIVES,
        GameSettings.Options.DYNAMIC_LIGHTS,
        GameSettings.Options.DYNAMIC_FOV
    };
    private final TooltipManager tooltipManager = new TooltipManager(this, new TooltipProviderOptions());

    public GuiVideoSettings(GuiScreen parentScreenIn, GameSettings gameSettingsIn) {
        this.parentGuiScreen = parentScreenIn;
        this.guiGameSettings = gameSettingsIn;
    }

    @Override
    public void updateScreen() {
        this.screenTitle = I18n.format("options.videoTitle");
        this.buttonList.clear();

        for (int i = 0; i < videoOptions.length; i++) {
            GameSettings.Options option = videoOptions[i];
            if (option != null) {
                int j = this.width / 2 - 155 + i % 2 * 160;
                int k = this.height / 6 + 21 * (i / 2) - 12;
                if (option.getEnumFloat()) {
                    this.buttonList.add(new GuiOptionSliderOF(option.returnEnumOrdinal(), j, k, option));
                } else {
                    this.buttonList.add(new GuiOptionButtonOF(option.returnEnumOrdinal(), j, k, option, this.guiGameSettings.getKeyBinding(option)));
                }
            }
        }

        int l = this.height / 6 + 21 * (videoOptions.length / 2) - 12;
        int i1 = 0;
        i1 = this.width / 2 - 155;
        this.buttonList.add(new GuiOptionButton(231, i1, l, Lang.get("of.options.shaders")));
        i1 = this.width / 2 - 155 + 160;
        this.buttonList.add(new GuiOptionButton(202, i1, l, Lang.get("of.options.quality")));
        l += 21;
        i1 = this.width / 2 - 155;
        this.buttonList.add(new GuiOptionButton(201, i1, l, Lang.get("of.options.details")));
        i1 = this.width / 2 - 155 + 160;
        this.buttonList.add(new GuiOptionButton(212, i1, l, Lang.get("of.options.performance")));
        l += 21;
        i1 = this.width / 2 - 155;
        this.buttonList.add(new GuiOptionButton(211, i1, l, Lang.get("of.options.animations")));
        i1 = this.width / 2 - 155 + 160;
        this.buttonList.add(new GuiOptionButton(222, i1, l, Lang.get("of.options.other")));
        l += 21;
        this.buttonList.add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 168 + 11, I18n.format("gui.done")));
    }

    @Override
    public void actionPerformed(GuiButton button) throws IOException {
        this.actionPerformed(button, 1);
    }

    @Override
    public void actionPerformedRightClick(GuiButton button) {
        if (button.id == GameSettings.Options.GUI_SCALE.ordinal()) {
            this.actionPerformed(button, -1);
        }
    }

    private void actionPerformed(GuiButton button, int mouseButton) {
        if (button.enabled) {
            int prevGuiScale = this.guiGameSettings.guiScale;
            if (button.id < 200 && button instanceof GuiOptionButton) {
                this.guiGameSettings.setOptionValue(((GuiOptionButton)button).returnEnumOptions(), mouseButton);
                button.displayString = this.guiGameSettings.getKeyBinding(GameSettings.Options.getEnumOptions(button.id));
            }

            if (button.id == 200) {
                this.mc.gameSettings.saveOptions();
                this.mc.displayGuiScreen(this.parentGuiScreen);
            }

            if (this.guiGameSettings.guiScale != prevGuiScale) {
                ScaledResolution scaledresolution = new ScaledResolution(this.mc);
                int scaledWidth = scaledresolution.getScaledWidth();
                int scaledHeight = scaledresolution.getScaledHeight();
                MoonClass_ah.aJ().aj().publish(new GuiVideoSettingsActionPerformedEvent());
                this.setWorldAndResolution(this.mc, scaledWidth, scaledHeight);
            }

            if (button.id == 201) {
                this.mc.gameSettings.saveOptions();
                GuiDetailSettingsOF detailSettingsGui = new GuiDetailSettingsOF(this, this.guiGameSettings);
                this.mc.displayGuiScreen(detailSettingsGui);
            }

            if (button.id == 202) {
                this.mc.gameSettings.saveOptions();
                GuiQualitySettingsOF qualitySettingsGui = new GuiQualitySettingsOF(this, this.guiGameSettings);
                this.mc.displayGuiScreen(qualitySettingsGui);
            }

            if (button.id == 211) {
                this.mc.gameSettings.saveOptions();
                GuiAnimationSettingsOF animationSettingsGui = new GuiAnimationSettingsOF(this, this.guiGameSettings);
                this.mc.displayGuiScreen(animationSettingsGui);
            }

            if (button.id == 212) {
                this.mc.gameSettings.saveOptions();
                GuiPerformanceSettingsOF performanceSettingsGui = new GuiPerformanceSettingsOF(this, this.guiGameSettings);
                this.mc.displayGuiScreen(performanceSettingsGui);
            }

            if (button.id == 222) {
                this.mc.gameSettings.saveOptions();
                GuiOtherSettingsOF otherSettingsGui = new GuiOtherSettingsOF(this, this.guiGameSettings);
                this.mc.displayGuiScreen(otherSettingsGui);
            }

            if (button.id == 231) {
                if (Config.isCustomItems() || Config.isVignetteEnabled()) {
                    Config.showGuiMessage(Lang.get("of.message.shaders.aa1"), Lang.get("of.message.shaders.aa2"));
                    return;
                }

                if (Config.isSingleProcessor()) {
                    Config.showGuiMessage(Lang.get("of.message.shaders.af1"), Lang.get("of.message.shaders.af2"));
                    return;
                }

                if (Config.getGameSettings().anaglyph) {
                    Config.showGuiMessage(Lang.get("of.message.shaders.an1"), Lang.get("of.message.shaders.an2"));
                    return;
                }

                this.mc.gameSettings.saveOptions();
                GuiShaders shadersGui = new GuiShaders(this, this.guiGameSettings);
                this.mc.displayGuiScreen(shadersGui);
            }
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.initGui();
        this.drawString(this.fontRendererObj, this.screenTitle, this.width / 2, 15, 16777215);
        String versionText = Config.getVersion();
        String edition = "HD_U";
        if (edition.equals("HD")) {
            versionText = "OptiFine HD M5";
        }

        if (edition.equals("HD_U")) {
            versionText = "OptiFine HD M5 Ultra";
        }

        if (edition.equals("L")) {
            versionText = "OptiFine M5 Light";
        }

        this.drawCenteredString(this.fontRendererObj, versionText, 2, this.height - 10, 8421504);
        String clientTitle = "Moon Client";
        int titleWidth = this.fontRendererObj.getStringWidth(clientTitle);
        this.drawCenteredString(this.fontRendererObj, clientTitle, this.width - titleWidth - 2, this.height - 10, 8421504);
        super.drawScreen(mouseX, mouseY, partialTicks);
        this.tooltipManager.drawTooltips(mouseX, mouseY, this.buttonList);
    }

    public static int getButtonWidth(GuiButton button) {
        return button.width;
    }

    public static int getButtonHeight(GuiButton button) {
        return button.height;
    }

    public static void drawGradientRect(GuiScreen guiScreen, int left, int top, int right, int bottom, int startColor, int endColor) {
        guiScreen.drawGradientRect(left, top, right, bottom, startColor, endColor);
    }

    public static String getGuiChatText(GuiChat guiChat) {
        return guiChat.inputField.getText();
    }
}
