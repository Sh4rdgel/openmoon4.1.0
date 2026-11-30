package com.moon.client.ui;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.hud.SuccessEnum_pc;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.MoonClass_vf_vh;
import com.moon.client.render.MoonClass_vo;
import com.moon.client.render.MoonClass_vq;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.util.MoonClass_acb;
import com.moon.client.via.MoonClass_qg;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class MoonClass_abf_abh_abi extends MoonClass_abf_abh<MoonClass_vo> {
    private static final float VW = 9.0F;
    private static final int VX = 6;
    private final MoonClass_acb VY = new MoonClass_acb("Reload all", null, MoonClass_acb.PrimaryType.GHOST);
    private final Map<String, MoonClass_acb[]> VZ = new HashMap<>();

    public MoonClass_abf_abh_abi(MoonClass_abb parent) {
        super(parent, "Scripts", "\ue86f", "Load, unload and reload Lua scripts");
    }

    @Override
    public void BB() {
        Ce().cz();
    }

    @Override
    public TitleRecord_abd bR(String query) {
        for (String keyword : List.of("scripts", "lua")) {
            if (keyword.startsWith(query) || query.startsWith(keyword)) {
                return new TitleRecord_abd("Scripts", this.icon(), this, false);
            }
        }

        for (MoonClass_vo script : Ce().yj()) {
            if (script.KM().toLowerCase(Locale.ROOT).contains(query)) {
                return new TitleRecord_abd("Scripts", this.icon(), this, true);
            }
        }

        return null;
    }

    @Override
    protected MoonClass_abv.IconData_a BH() {
        int totalScripts = Ce().getKQ().size();
        long loadedCount = this.Cd();
        return new MoonClass_abv.IconData_a(null, loadedCount + "/" + totalScripts, 486539263, loadedCount > 0L ? -4934472 : -7566190, false);
    }

    @Override
    protected List<MoonClass_vo> BI() {
        return Ce().yj();
    }

    protected String m(MoonClass_vo script) {
        return script.KM();
    }

    protected MoonClass_abf_abh.NoneType l(MoonClass_vo script) {
        if (script.error() != null) {
            return MoonClass_abf_abh.NoneType.DANGER;
        } else {
            return script.enabled() ? MoonClass_abf_abh.NoneType.ON : MoonClass_abf_abh.NoneType.NONE;
        }
    }

    protected MoonClass_abf_abh.TextData_a k(MoonClass_vo script) {
        if (script.error() != null) {
            return new MoonClass_abf_abh.TextData_a("Error", MoonClass_aai.a(-1750963, 0.25F), -27246);
        } else if (script.enabled()) {
            int moduleCount = script.KL().size();
            return new MoonClass_abf_abh.TextData_a(moduleCount + (moduleCount == 1 ? " module" : " modules"), 1073741824, -4934472);
        } else {
            return null;
        }
    }

    protected String f(MoonClass_vo script) {
        return script.enabled() ? "Click to unload" : "Click to load";
    }

    protected String e(MoonClass_vo script) {
        return "Right-click for more";
    }

    protected float j(MoonClass_vo script) {
        float height = 40.0F;
        List errorLines = this.u(script);
        if (!errorLines.isEmpty()) {
            height += errorLines.size() * 9.0F + 8.0F + 4.0F;
        }

        return height;
    }

    protected void a(MoonClass_vo script, float x, float y, float expandedHeight, int mouseX, int mouseY, int accentColor, MoonClass_vf_vh scissor) {
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_qg boxRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg textRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
        boxRenderer.a(scissor);
        textRenderer.a(scissor);
        String statusText = script.error() != null ? "Failed" : (script.enabled() ? "Loaded" : "Not loaded");
        String headerText = font.a(script.KM() + ".lua  ·  " + statusText, 124, 6.75F, false);
        MoonClass_abe.c(font, textRenderer, headerText, 6.75F, x, y + 10.0F, -7566190);
        float errorY = y + 19.0F;
        List errorLines = this.u(script);
        if (!errorLines.isEmpty()) {
            float errorBoxHeight = errorLines.size() * 9.0F + 8.0F;
            boxRenderer.a(MoonClass_sjImpl_sq.a(x, errorY, 124.0F, errorBoxHeight, 5.0F, 652560461));

            for (int i = 0; i < errorLines.size(); i++) {
                MoonClass_abe.c(font, textRenderer, (String)errorLines.get(i), 6.75F, x + 4.0F, errorY + 4.0F + 9.0F * i + 4.5F, -27246);
            }

            if (this.a(mouseX, mouseY, x, errorY, 124.0F, errorBoxHeight)) {
                List wrappedTooltipError = MoonClass_abe.a(font, script.error(), 6.75F, 240.0F, 3);
                this.a(script.error(), String.join(" ", wrappedTooltipError), "Fix the script and reload it");
            }
        }

        boxRenderer.render();
        textRenderer.render();
        this.a(script, x, y);
        MoonClass_acb reloadButton = this.v(script)[0];
        MoonClass_acb openButton = this.v(script)[1];

        for (MoonClass_acb button : new MoonClass_acb[]{reloadButton, openButton}) {
            if (this.a(button, y, expandedHeight)) {
                button.a(mouseX, mouseY, accentColor);
            }
        }

        if (reloadButton.L(mouseX, mouseY) && reloadButton.enabled()) {
            this.a(reloadButton, "Reload from disk", null);
        } else if (openButton.L(mouseX, mouseY)) {
            this.a(openButton, "Open " + script.KM() + ".lua", null);
        }
    }

    protected void a(MoonClass_vo script, float x, float y) {
        float buttonY = y + 19.0F;
        List errorLines = this.u(script);
        if (!errorLines.isEmpty()) {
            buttonY += errorLines.size() * 9.0F + 8.0F + 4.0F;
        }

        MoonClass_acb[] buttons = this.v(script);
        buttons[0].enabled(script.enabled() || script.error() != null);
        buttons[0].f(x, buttonY, 60.0F, 16.0F);
        buttons[1].f(x + 64.0F, buttonY, 60.0F, 16.0F);
    }

    protected void a(MoonClass_vo script, int mouseX, int mouseY, int mouseButton) {
        MoonClass_acb[] buttons = this.v(script);
        if (buttons[0].p(mouseX, mouseY, mouseButton)) {
            this.t(script);
        } else if (buttons[1].p(mouseX, mouseY, mouseButton)) {
            MoonClass_abe.k(Ce().d(script));
        }
    }

    protected void i(MoonClass_vo script) {
        this.s(script);
    }

    protected void h(MoonClass_vo script) {
        this.s(script);
    }

    @Override
    protected String BJ() {
        return "No scripts found";
    }

    @Override
    protected String BK() {
        return "Drop .lua files into the folder";
    }

    @Override
    protected void BL() {
        MoonClass_abe.k(Ce().getDirectory());
    }

    @Override
    protected void BM() {
        Ce().cz();
    }

    @Override
    protected MoonClass_acb BT() {
        this.VY.enabled(this.Cd() > 0L);
        return this.VY;
    }

    @Override
    protected void BU() {
        int reloadedCount = 0;
        int failedCount = 0;

        for (MoonClass_vo script : Ce().yj()) {
            if (script.enabled()) {
                Ce().g(script);
                if (script.error() != null) {
                    failedCount++;
                } else {
                    reloadedCount++;
                }
            }
        }

        if (failedCount > 0) {
            MoonClass_abe.a("Scripts", failedCount + (failedCount == 1 ? " script" : " scripts") + " failed to reload", SuccessEnum_pc.ERROR);
        } else {
            MoonClass_abe.a("Scripts", "Reloaded " + reloadedCount + (reloadedCount == 1 ? " script" : " scripts"), SuccessEnum_pc.SUCCESS);
        }
    }

    @Override
    protected String BV() {
        return "Reload every loaded script from disk";
    }

    private void s(MoonClass_vo script) {
        if (script.enabled()) {
            Ce().f(script);
            MoonClass_abe.a("Scripts", "Unloaded " + script.KM(), SuccessEnum_pc.SUCCESS);
        } else {
            Ce().e(script);
            if (script.error() != null) {
                MoonClass_abe.a("Scripts", script.KM() + " failed to load", SuccessEnum_pc.ERROR);
            } else {
                MoonClass_abe.a("Scripts", "Loaded " + script.KM(), SuccessEnum_pc.SUCCESS);
            }
        }
    }

    private void t(MoonClass_vo script) {
        if (script.enabled()) {
            Ce().g(script);
        } else {
            Ce().e(script);
        }

        if (script.error() != null) {
            MoonClass_abe.a("Scripts", script.KM() + " failed to reload", SuccessEnum_pc.ERROR);
        } else {
            MoonClass_abe.a("Scripts", "Reloaded " + script.KM(), SuccessEnum_pc.SUCCESS);
        }
    }

    private List<String> u(MoonClass_vo script) {
        if (script.error() == null) {
            return List.of();
        }

        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        return MoonClass_abe.a(font, script.error(), 6.75F, 116.0F, 6);
    }

    private MoonClass_acb[] v(MoonClass_vo script) {
        return this.VZ
            .computeIfAbsent(
                script.KM(),
                scriptName -> new MoonClass_acb[]{
                    new MoonClass_acb("Reload", "\ue042", MoonClass_acb.PrimaryType.SECONDARY),
                    new MoonClass_acb("Open", "\ue89e", MoonClass_acb.PrimaryType.SECONDARY)
                }
            );
    }

    private long Cd() {
        return Ce().getKQ().values().stream().filter(MoonClass_vo::enabled).count();
    }

    private static MoonClass_vq Ce() {
        return MoonClass_ah.aJ().aZ();
    }
}
