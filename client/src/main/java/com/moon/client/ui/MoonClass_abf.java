package com.moon.client.ui;
import lombok.Getter;

public abstract class MoonClass_abf extends MoonClass_abv {
    public static final float Vk = 140.0F;
    @Getter
    protected final MoonClass_abb Vl;
    @Getter
    private final String Vm;
    @Getter
    private final String Vn;
    @Getter
    private final String Vo;
    @Getter
    protected String Va = "";

    protected MoonClass_abf(MoonClass_abb manager, String panelTitle, String panelIcon, String panelDescription) {
        super(0.0F, 0.0F, 140.0F, 28.0F);
        this.Vl = manager;
        this.Vm = panelTitle;
        this.Vn = panelIcon;
        this.Vo = panelDescription;
    }

    public abstract TitleRecord_abd bR(String query);

    public abstract boolean BA();

    public void bQ(String query) {
        if (!query.equals(this.Va)) {
            this.Va = query;
            this.CO();
        }
    }

    public void BB() {
    }

    public void Bn() {
        this.n(-1073741824, -1073741824, 0);
        this.o(-1073741824, -1073741824, 0);
        this.CQ();
        this.Yq(false);
    }

    public boolean aG(int keyCode) {
        return false;
    }

    public void Bo() {
    }

    @Override
    protected String icon() {
        return this.Vn;
    }

    @Override
    protected String title() {
        return this.Vm;
    }

    @Override
    protected String BC() {
        return this.Vo;
    }

    protected boolean bL(String text) {
        return this.Va.isEmpty() || text != null && text.toLowerCase().contains(this.Va);
    }
}
