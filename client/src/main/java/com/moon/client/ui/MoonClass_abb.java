package com.moon.client.ui;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.setting.MoonClass_zc;
import com.moon.client.target.MoonClass_yl_zi;
import java.util.ArrayList;
import java.util.List;

public class MoonClass_abb {
    private static final float UH = 145.0F;
    private static final float UI = 5.0F;
    private static final float UJ = 5.0F;
    private static final float UK = 8.0F;
    private static final float UL = 51.0F;
    private static final float UM = 10000.0F;
    private static final long UN = 120L;
    private static final long UO = 100L;
    private static final long UQ = 25L;
    private static final long UR = 160L;
    private static final int[][][] US = new int[][][]{
        {{0, 1, 2, 3, 4, 5}},
        {{0, 1, 2}, {3, 4, 5}},
        {{0, 2}, {1, 3}, {4, 5}},
        {{0, 2}, {1}, {3}, {4, 5}},
        {{0, 2}, {1}, {3}, {4}, {5}},
        {{0}, {1}, {2}, {3}, {4}, {5}}
    };
    private final List<MoonClass_abw> UT;
    @Accessors(fluent = true)
    @Getter
    private final List<MoonClass_abf> UU = new ArrayList<>();
    @Accessors(fluent = true)
    @Getter
    private final List<MoonClass_abf> UW = new ArrayList<>();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_abg UX;
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_abf_abh_abi UY;
    @Accessors(fluent = true)
    @Getter
    private boolean UZ;
    @Accessors(fluent = true)
    @Getter
    private String Va = "";
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_abf Vb;
    private boolean Vc;
    private MoonClass_abf Vd;

    public MoonClass_abb(List<MoonClass_abw> components) {
        this.UT = components;

        for (MoonClass_yl_zi section : MoonClass_zc.zs().sections()) {
            this.UU.add(new MoonClass_abf_abj(this, section));
        }

        this.UX = new MoonClass_abg(this);
        this.UY = new MoonClass_abf_abh_abi(this);
        this.UU.add(this.UX);
        this.UU.add(this.UY);
        this.UW.addAll(this.UU);

        for (MoonClass_abf panel : this.UU) {
            panel.init();
            panel.XW().bK(0.0F);
        }
    }

    public void dX() {
        if (this.UZ) {
            this.Bl();
        } else {
            this.b(null);
        }
    }

    public void b(TitleRecord_abd focusTarget) {
        if (!this.UZ) {
            this.UZ = true;

            for (MoonClass_abw component : this.UT) {
                if (component instanceof MoonClass_abv modulePanel) {
                    modulePanel.XW().a(0.0F, 0L, 120L);
                    modulePanel.CQ();
                    modulePanel.Yq(false);
                }
            }

            for (int i = 0; i < this.UU.size(); i++) {
                MoonClass_abf panel = this.UU.get(i);
                panel.XW().a(1.0F, 100L + 25L * i, 160L);
                panel.BB();
            }

            this.Vc = true;
        }

        if (focusTarget != null) {
            this.Vd = focusTarget.panel();
            this.Vb = focusTarget.panel();
            focusTarget.panel().ap(false);
            focusTarget.panel().CO();
            focusTarget.panel().CP();
            this.UW.remove(focusTarget.panel());
            this.UW.add(focusTarget.panel());
        }
    }

    public void Bl() {
        if (this.UZ) {
            this.UZ = false;

            for (MoonClass_abf panel : this.UU) {
                panel.Bn();
                panel.XW().a(0.0F, 0L, 120L);
            }

            for (int i = 0; i < this.UT.size(); i++) {
                if (this.UT.get(i) instanceof MoonClass_abv modulePanel) {
                    modulePanel.XW().a(1.0F, 100L + 25L * i, 160L);
                }
            }

            this.Vb = null;
        }
    }

    public void si() {
        this.UZ = false;
        this.Vd = null;
        this.Vb = null;

        for (MoonClass_abf panel : this.UU) {
            panel.Bn();
            panel.XW().bK(0.0F);
        }

        for (MoonClass_abw component : this.UT) {
            if (component instanceof MoonClass_abv modulePanel) {
                modulePanel.XW().bK(1.0F);
            }
        }

        this.bQ("");
    }

    public boolean Bm() {
        for (MoonClass_abf panel : this.UU) {
            if (!panel.XW().Bx()) {
                return true;
            }
        }

        for (MoonClass_abw component : this.UT) {
            if (component instanceof MoonClass_abv modulePanel && !modulePanel.XW().Bx()) {
                return true;
            }
        }

        return false;
    }

    public void bQ(String query) {
        this.Va = query;

        for (MoonClass_abf panel : this.UU) {
            panel.bQ(query);
        }
    }

    public TitleRecord_abd bR(String query) {
        TitleRecord_abd fallbackMatch = null;

        for (MoonClass_abf panel : this.UU) {
            TitleRecord_abd match = panel.bR(query);
            if (match != null) {
                if (!match.carryQuery()) {
                    return match;
                }

                if (fallbackMatch == null) {
                    fallbackMatch = match;
                }
            }
        }

        return fallbackMatch;
    }

    public boolean AD() {
        if (!this.UZ) {
            return false;
        }

        for (MoonClass_abf panel : this.UU) {
            if (panel.AD()) {
                return true;
            }
        }

        return false;
    }

    public void Bn() {
        for (MoonClass_abf panel : this.UU) {
            panel.Bn();
        }
    }

    public void zV() {
        this.UW.clear();
        this.UW.addAll(this.UU);

        for (MoonClass_abf panel : this.UU) {
            panel.YB(false);
        }
    }

    public void Bo() {
        if (!this.UZ) {
            for (MoonClass_abf panel : this.UU) {
                if (panel.XW().Bx()) {
                    panel.Bo();
                }
            }
        }
    }

    public void i(float viewportWidth, float viewportHeight, float topY) {
        int columnCount = Math.clamp((int)Math.floor((viewportWidth - 5.0F) / 145.0F), 1, US.length);
        int[][] columnMap = US[columnCount - 1];
        float columnHeight = viewportHeight - topY - 8.0F;

        for (int col = 0; col < columnMap.length; col++) {
            ArrayList columnPanels = new ArrayList();

            for (int panelIndex : columnMap[col]) {
                MoonClass_abf panel = this.UU.get(Math.min(panelIndex, this.UU.size() - 1));
                if (this.Vc && columnCount <= 2 && panel != this.Vd) {
                    panel.ap(panelIndex != columnMap[col][0]);
                }

                if (panel.YB()) {
                    panel.Yp(-1.0F);
                } else {
                    columnPanels.add(panel);
                }
            }

            float[] maxHeights = a(columnPanels, columnHeight);
            float currentY = topY;

            for (int i = 0; i < columnPanels.size(); i++) {
                MoonClass_abf placedPanel = (MoonClass_abf)columnPanels.get(i);
                placedPanel.Yp(maxHeights[i]);
                placedPanel.x(5.0F + 145.0F * col);
                placedPanel.y(currentY);
                currentY += placedPanel.height() + 5.0F;
            }
        }

        this.Vc = false;
        this.Vd = null;
    }

    private static float[] a(List<MoonClass_abf> panels, float totalHeight) {
        int count = panels.size();
        float[] allocatedHeights = new float[count];
        if (count == 0) {
            return allocatedHeights;
        }

        float remainingHeight = totalHeight - 5.0F * (count - 1);
        float[] desiredHeights = new float[count];
        float totalDesired = 0.0F;

        for (int i = 0; i < count; i++) {
            desiredHeights[i] = ((MoonClass_abf)panels.get(i)).CS();
            totalDesired += desiredHeights[i];
        }

        if (totalDesired <= remainingHeight) {
            for (int unconstrainedIndex = 0; unconstrainedIndex < count; unconstrainedIndex++) {
                allocatedHeights[unconstrainedIndex] = 10000.0F;
            }

            return allocatedHeights;
        } else {
            boolean[] settled = new boolean[count];
            int unsettledCount = count;
            boolean changed = true;

            while (changed && unsettledCount > 0) {
                changed = false;
                float fairShare = remainingHeight / unsettledCount;

                for (int j = 0; j < count; j++) {
                    if (!settled[j] && desiredHeights[j] <= fairShare) {
                        allocatedHeights[j] = 10000.0F;
                        remainingHeight -= desiredHeights[j];
                        settled[j] = true;
                        unsettledCount--;
                        changed = true;
                    }
                }
            }

            float sharedHeight = unsettledCount > 0 ? remainingHeight / unsettledCount : 0.0F;

            for (int k = 0; k < count; k++) {
                if (!settled[k]) {
                    allocatedHeights[k] = Math.max(51.0F, sharedHeight);
                }
            }

            return allocatedHeights;
        }
    }
}
