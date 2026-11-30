package com.moon.client.ui;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.command.MoonClass_db;
import com.moon.client.command.MoonClass_dc;
import com.moon.client.hud.SuccessEnum_pc;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.MoonClass_vf_vh;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.util.MoonClass_acb;
import com.moon.client.util.MoonClass_acc;
import com.moon.client.via.MoonClass_qg;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.lwjgl.input.Keyboard;

public class MoonClass_abg extends MoonClass_abf_abh<MoonClass_db> {
    private static final float Vp = 46.0F;
    private static final float Vq = 60.0F;
    private final MoonClass_acc Vr = new MoonClass_acc("Config name", "");
    private final MoonClass_acb Vs = new MoonClass_acb("Save", "\ue161", MoonClass_acb.PrimaryType.PRIMARY);
    private final Map<String, MoonClass_abg.Inner_a> Vt = new HashMap<>();

    public MoonClass_abg(MoonClass_abb parent) {
        super(parent, "Configs", "\ue2c7", "Save and load your modules, binds and theme");
        this.Vr.Za(true);
        this.Vr.YX(32);
    }

    @Override
    public void BB() {
        BS().cz();
    }

    @Override
    public TitleRecord_abd bR(String query) {
        for (String keyword : List.of("configs", "profiles", "presets")) {
            if (keyword.startsWith(query) || query.startsWith(keyword)) {
                return new TitleRecord_abd("Configs", this.icon(), this, false);
            }
        }

        for (MoonClass_db config : BS().cA()) {
            if (config.name().toLowerCase(Locale.ROOT).contains(query)) {
                return new TitleRecord_abd("Configs", this.icon(), this, true);
            }
        }

        return null;
    }

    public void BF() {
        this.CO();
        this.Vr.aw(true);
    }

    public boolean BG() {
        return this.Vr.YY() && !this.Vr.text().isEmpty();
    }

    @Override
    protected MoonClass_abv.IconData_a BH() {
        int count = BS().getConfigMap().size();
        return new MoonClass_abv.IconData_a(null, String.valueOf(count), 486539263, count == 0 ? -7566190 : -4934472, false);
    }

    @Override
    protected List<MoonClass_db> BI() {
        return BS().cA();
    }

    protected String m(MoonClass_db config) {
        return config.name();
    }

    protected MoonClass_abf_abh.NoneType l(MoonClass_db config) {
        return config.name().equals(BS().cB()) ? MoonClass_abf_abh.NoneType.ON : MoonClass_abf_abh.NoneType.NONE;
    }

    protected MoonClass_abf_abh.TextData_a k(MoonClass_db config) {
        return new MoonClass_abf_abh.TextData_a(MoonClass_abe.s(config.cK()), 1073741824, -4934472);
    }

    protected String f(MoonClass_db config) {
        if (config.name().equals(BS().cB())) {
            return "Active config";
        } else {
            return this.m(config.name(), "load") ? "Click again to load" : "Click twice to load";
        }
    }

    protected String e(MoonClass_db config) {
        return "Right-click for more";
    }

    protected float j(MoonClass_db config) {
        return 60.0F;
    }

    protected void a(MoonClass_db config, float x, float y, float limit, int mouseX, int mouseY, int accentColor, MoonClass_vf_vh modifier) {
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_qg textBatch = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
        textBatch.a(modifier);
        boolean active = config.name().equals(BS().cB());
        MoonClass_abe.c(font, textBatch, "Edited " + MoonClass_abe.r(config.cK()).toLowerCase(Locale.ROOT), 6.75F, x, y + 10.0F, -7566190);
        if (active) {
            MoonClass_abe.c(font, textBatch, "Active", 6.75F, x + 124.0F - font.a("Active", 6.75F), y + 10.0F, MoonClass_aai.aE(accentColor));
        }

        textBatch.render();
        this.a(config, x, y);
        MoonClass_abg.Inner_a buttons = this.k_2(config);
        buttons.Vw.YQ(!this.m(config.name(), "delete") && !buttons.Vw.L(mouseX, mouseY) ? MoonClass_acb.PrimaryType.GHOST : MoonClass_acb.PrimaryType.DANGER);

        for (MoonClass_acb button : new MoonClass_acb[]{buttons.Vu, buttons.Vv, buttons.Vw}) {
            if (this.a(button, y, limit)) {
                button.a(mouseX, mouseY, accentColor);
            }
        }

        boolean confirmOverwrite = this.m(config.name(), "overwrite");
        boolean confirmDelete = this.m(config.name(), "delete");
        MoonClass_acb overwriteButton = buttons.Vv;
        MoonClass_acb deleteButton = buttons.Vw;
        if (overwriteButton.L(mouseX, mouseY)) {
            this.a(overwriteButton, confirmOverwrite ? "Click again to replace it with your current setup" : "Replace with your current setup", null);
        } else if (deleteButton.L(mouseX, mouseY)) {
            this.a(deleteButton, confirmDelete ? "Click again to delete permanently" : "Delete this config", null);
        }
    }

    protected void a(MoonClass_db config, float x, float y) {
        MoonClass_abg.Inner_a buttons = this.k_2(config);
        boolean active = config.name().equals(BS().cB());
        buttons.Vu.YP(active ? "Reload" : "Load");
        buttons.Vu.f(x, y + 19.0F, 124.0F, 16.0F);
        boolean confirmOverwrite = this.m(config.name(), "overwrite");
        buttons.Vv.YP(confirmOverwrite ? "Overwrite?" : "Overwrite");
        buttons.Vv.YQ(confirmOverwrite ? MoonClass_acb.PrimaryType.DANGER : MoonClass_acb.PrimaryType.SECONDARY);
        buttons.Vv.f(x, y + 39.0F, 60.0F, 16.0F);
        buttons.Vw.YP(this.m(config.name(), "delete") ? "Delete?" : "Delete");
        buttons.Vw.f(x + 64.0F, y + 39.0F, 60.0F, 16.0F);
    }

    protected void a(MoonClass_db config, int mouseX, int mouseY, int mouseButton) {
        MoonClass_abg.Inner_a buttons = this.k_2(config);
        if (buttons.Vu.p(mouseX, mouseY, mouseButton)) {
            this.j_2(config);
        } else if (buttons.Vv.p(mouseX, mouseY, mouseButton)) {
            if (this.m(config.name(), "overwrite")) {
                this.X(config.name());
            } else {
                this.n(config.name(), "overwrite");
            }
        } else if (buttons.Vw.p(mouseX, mouseY, mouseButton)) {
            this.g(config);
        }
    }

    protected void i(MoonClass_db config) {
        if (!config.name().equals(BS().cB())) {
            if (this.m(config.name(), "load")) {
                this.j_2(config);
            } else {
                this.n(config.name(), "load");
            }
        }
    }

    protected void h(MoonClass_db config) {
        this.j_2(config);
    }

    protected void g(MoonClass_db config) {
        if (!this.m(config.name(), "delete")) {
            this.n(config.name(), "delete");
        } else {
            this.BZ();
            if (BS().Z(config.name())) {
                MoonClass_abe.a("Configs", "Deleted " + config.name(), SuccessEnum_pc.SUCCESS);
            } else {
                MoonClass_abe.a("Configs", "Unable to delete " + config.name(), SuccessEnum_pc.ERROR);
            }
        }
    }

    @Override
    protected String BJ() {
        return "No configs yet";
    }

    @Override
    protected String BK() {
        return "Name one above and press Save";
    }

    @Override
    protected void BL() {
        MoonClass_abe.k(BS().getDirectory());
    }

    @Override
    protected void BM() {
        BS().cz();
    }

    @Override
    protected String BN() {
        int count = BS().getConfigMap().size();
        return count + (count == 1 ? " config" : " configs");
    }

    @Override
    protected float BO() {
        return 46.0F;
    }

    @Override
    protected void a(float y, int mouseX, int mouseY, int accentColor) {
        String inputName = this.Vr.text().trim();
        String existingName = inputName.isEmpty() ? null : BS().ab(inputName);
        boolean confirmSave = existingName != null && this.m(existingName, "save");
        if (inputName.isEmpty()) {
            this.Vs.YP("Save current setup");
            this.Vs.YQ(MoonClass_acb.PrimaryType.SECONDARY);
        } else if (confirmSave) {
            this.Vs.YP("Overwrite? Click again");
            this.Vs.YQ(MoonClass_acb.PrimaryType.DANGER);
        } else {
            this.Vs.YP(existingName != null ? "Overwrite" : "Save");
            this.Vs.YQ(MoonClass_acb.PrimaryType.PRIMARY);
        }

        this.Vs.enabled(!inputName.isEmpty());
        this.Vr.g(this.x() + 8.0F, y + 1.0F, 124.0F, 20.0F);
        this.Vs.f(this.x() + 8.0F, y + 25.0F, 124.0F, 18.0F);
        this.Vr.a(mouseX, mouseY, accentColor);
        this.Vs.a(mouseX, mouseY, accentColor);
        if (this.Vr.YZ() && this.Vr.L(mouseX, mouseY)) {
            this.a(this.Vr, "Only letters, numbers, spaces, - and _ are allowed", null);
        } else if (this.Vs.L(mouseX, mouseY) && this.Vs.enabled()) {
            this.a(this.Vs, existingName != null ? "Replace " + existingName + " with your current setup" : "Save modules, binds and theme as a new config", "Enter");
        }
    }

    @Override
    protected boolean m(int mouseX, int mouseY, int mouseButton) {
        boolean handled = this.Vr.q(mouseX, mouseY, mouseButton);
        if (this.Vs.p(mouseX, mouseY, mouseButton)) {
            this.BR();
            return true;
        } else {
            return handled;
        }
    }

    @Override
    protected boolean c(char typedChar, int keyCode) {
        if (!this.Vr.YY()) {
            return false;
        }

        switch (keyCode) {
            case 1:
                if (this.Vr.text().isEmpty()) {
                    this.Vr.aw(false);
                } else {
                    this.Vr.text("");
                    this.Vr.YZ(false);
                }
                break;
            case 28:
            case 156:
                if (!Keyboard.next()) {
                    this.BR();
                }
                break;
            default:
                if (this.Vr.e(typedChar, keyCode)) {
                    this.BZ();
                }
        }

        return true;
    }

    @Override
    protected boolean BP() {
        return this.Vr.YY();
    }

    @Override
    protected void BQ() {
        this.Vr.aw(false);
    }

    private void BR() {
        String inputName = this.Vr.text().trim();
        if (inputName.isEmpty()) {
            this.Vr.aw(true);
        } else if (!MoonClass_dc.ac(inputName)) {
            this.Vr.YZ(true);
            this.Vr.aw(true);
            MoonClass_abe.a("Configs", "Only letters, numbers, spaces, - and _ are allowed", SuccessEnum_pc.ERROR);
        } else {
            String existingName = BS().ab(inputName);
            if (existingName != null && !this.m(existingName, "save")) {
                this.n(existingName, "save");
            } else {
                if (this.X(existingName != null ? existingName : inputName)) {
                    this.Vr.text("");
                    this.Vr.aw(false);
                }
            }
        }
    }

    private boolean X(String name) {
        this.BZ();
        if (!BS().X(name)) {
            MoonClass_abe.a("Configs", "Unable to save " + name, SuccessEnum_pc.ERROR);
            return false;
        }

        MoonClass_abe.a("Configs", "Saved " + name, SuccessEnum_pc.SUCCESS);
        MoonClass_db config = BS().getConfigMap().get(name);
        if (config != null) {
            this.Cc();
            this.n(config);
        }

        return true;
    }

    private void j_2(MoonClass_db config) {
        this.BZ();
        if (!BS().Y(config.name())) {
            MoonClass_abe.a("Configs", "Unable to load " + config.name(), SuccessEnum_pc.ERROR);
        } else {
            MoonClass_abe.a("Configs", "Loaded " + config.name(), SuccessEnum_pc.SUCCESS);
            this.n(config);
        }
    }

    private MoonClass_abg.Inner_a k_2(MoonClass_db config) {
        return this.Vt.computeIfAbsent(config.name(), key -> new MoonClass_abg.Inner_a());
    }

    private static MoonClass_dc BS() {
        return MoonClass_ah.aJ().aR();
    }

    private static final class Inner_a {
        private final MoonClass_acb Vu = new MoonClass_acb("Load", "\ue2c4", MoonClass_acb.PrimaryType.PRIMARY);
        private final MoonClass_acb Vv = new MoonClass_acb("Overwrite", null, MoonClass_acb.PrimaryType.SECONDARY);
        private final MoonClass_acb Vw = new MoonClass_acb("Delete", null, MoonClass_acb.PrimaryType.GHOST);
    }
}
