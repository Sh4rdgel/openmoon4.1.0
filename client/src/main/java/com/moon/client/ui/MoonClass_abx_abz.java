package com.moon.client.ui;

public class MoonClass_abx_abz extends MoonClass_abx {
    private final MoonClass_aaj_aal YI;

    public MoonClass_abx_abz(MoonClass_aaj_aal moduleButton) {
        super(moduleButton.getSr().ee());
        this.YI = moduleButton;
    }

    @Override
    protected String Aw() {
        boolean hasVisibleSettings = this.YI.getSp().stream().anyMatch(setting -> setting.qL());
        return (hasVisibleSettings ? "Right-click: settings   |   " : "") + "Middle-click: bind";
    }

    @Override
    public boolean Ax() {
        return this.YI.isSu();
    }
}
