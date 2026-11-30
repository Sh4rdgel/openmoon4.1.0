package com.moon.client.hud;
import lombok.Getter;
import lombok.experimental.Accessors;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.ModuleEvent;
import com.moon.client.event.impl.ModuleEvent2;
import com.moon.client.event.impl.ModuleEvent3;
import com.moon.client.event.impl.mxEvent;
import com.moon.client.event.impl.mxEvent2;
import com.moon.client.module.Module;
import com.moon.client.module.impl.visual.ClickGUIModule;
import com.moon.client.module.impl.visual.HUDModule;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.SteppedShapeTemplate;
import com.moon.client.util.Color_acm;
import com.moon.client.util.MoonClass_acf;
import com.moon.client.util.MoonClass_acl;
import com.moon.client.util.MoonClass_acv;
import com.moon.client.util.MoonClass_adc;
import com.moon.client.via.MoonClass_qg;
import com.moon.events.subscription.Subscribe;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.gui.ScaledResolution;

public class MoonClass_ooImpl_or implements MoonClass_oo {
    private static final float zB = 3.5F;
    @Accessors(fluent = true)
    @Getter
    private final List<Module> zC = new CopyOnWriteArrayList<>();
    @Accessors(fluent = true)
    @Getter
    private final List<Module> zD = new CopyOnWriteArrayList<>();
    @Accessors(fluent = true)
    @Getter
    private final Map<Module, Integer> zE = new HashMap<>();
    @Accessors(fluent = true)
    @Getter
    private long zF = System.currentTimeMillis();
    @Accessors(fluent = true)
    @Getter
    private float bottom;
    @Accessors(fluent = true)
    @Getter
    private HUDModule pr = null;

    @Subscribe
    public void a(mxEvent2 event) {
        for (Module module : MoonClass_ah.aJ().ak().a(event.getDb())) {
            if (module.cT() && !module.eh()) {
                boolean removing = !event.isDc();
                if (removing) {
                    this.zD.add(module);
                } else {
                    this.zC.add(module);
                    module.eg().cw(0.0F);
                }
            }
        }
    }

    @Subscribe
    public void a(ModuleEvent2 event) {
        this.eo();
        Module module = event.getCX();
        if (!(module instanceof ClickGUIModule)) {
            if (!module.eh()) {
                if (event.isCW() && !this.zC.contains(module)) {
                    if (this.pr.sj().b(module.ef())) {
                        this.zC.add(module);
                        module.eg().cw(0.0F);
                    }
                } else {
                    MoonClass_adc animation = module.eg();
                    float progress = animation.EE();
                    float elapsedFraction = event.isCW() ? progress : 1.0F - progress;
                    animation.cw(progress);
                    animation.aar(animation.aar() - (long)(elapsedFraction * (float)animation.EF()));
                }

                this.rj();
            }
        }
    }

    @Subscribe
    public void a(ModuleEvent event) {
        this.eo();
        Module module = event.getCV();
        if (!(module instanceof ClickGUIModule)) {
            if (!event.isCT() && event.isCU() && !this.zC.contains(module)) {
                if (this.pr.sj().b(module.ef())) {
                    this.zC.add(module);
                    module.eg().cw(0.0F);
                }
            } else if (event.isCT()) {
                this.zD.add(module);
            }

            this.rj();
        }
    }

    @Subscribe
    public void a(mxEvent event) {
        this.eo();
        this.rj();
    }

    @Subscribe
    public void a(ModuleEvent3 event) {
        this.eo();
        this.rj();
    }

    private void rj() {
        this.zC.sort(Comparator.comparingDouble(module -> -this.a(this.f(module) + this.e(module), this.pr.sl().value())));
        this.pr.sf(true);
    }

    @Override
    public void e(MoonClass_qg renderer) {
        this.eo();
    }

    @Override
    public void f(MoonClass_qg renderer) {
        this.eo();
        if (this.pr.si().value()) {
            this.b(renderer, false);
            if (System.currentTimeMillis() - this.zF < 250L) {
                this.pr.sf(true);
            }
        }
    }

    @Override
    public void g(MoonClass_qg renderer) {
        this.eo();
        if (this.pr.si().value()) {
            this.b(renderer, true);
        }
    }

    @Override
    public void h(MoonClass_qg renderer) {
        this.eo();
        if (this.pr.si().value()) {
            if (this.pr.sk().value()) {
                MoonClass_un font = this.pr.sg().value().supplier().get();
                ScaledResolution scaledResolution = MoonClass_acv.getAaf();
                scaledResolution.dd(1.0F / this.pr.sh().value());
                float yOffset = 0.0F;
                int index = 0;
                float sidebarOffset = this.pr.sD_2().value() && this.pr.sE_2().value() == HUDModule.RightType.RIGHT ? 1.0F : 0.0F;

                for (Module module : this.zC) {
                    int margin = this.pr.sL_2().value();
                    float drawX = scaledResolution.getScaledWidth() - module.x() - this.pr.sN_2().value() - sidebarOffset - margin + 0.5F;
                    float drawY = yOffset + margin + this.pr.sM_2().value().intValue() / 2.0F - 0.5F;
                    String suffix = this.e(module);
                    this.zE.computeIfAbsent(module, keyModule -> (Integer)module.bg("individual-module-color").value());
                    int individualColor = this.zE.get(module);
                    int color = MoonClass_op.qX() == HUDModule.StaticType.INDIVIDUAL ? individualColor : this.N(index * MoonClass_op.qY());
                    String moduleName = this.f(module);
                    if (!this.pr.sm().value()) {
                        font.a(renderer, moduleName, this.pr.sl().value(), drawX, drawY + 0.5F, color, true);
                        if (!suffix.isEmpty()) {
                            font.a(this.pr.tt(), suffix, this.pr.sl().value(), drawX + font.a(moduleName, this.pr.sl().value()), drawY + 0.5F, -1, true);
                        }
                    } else {
                        font.a(this.pr.tt(), moduleName, this.pr.sl().value(), drawX + 0.5F, drawY + 1.0F, Integer.MIN_VALUE, false);
                        font.a(renderer, moduleName, this.pr.sl().value(), drawX, drawY + 0.5F, color, false);
                        if (!suffix.isEmpty()) {
                            font.b(this.pr.tt(), suffix, this.pr.sl().value(), drawX + font.a(moduleName, this.pr.sl().value()), drawY + 0.5F, -1);
                        }
                    }

                    yOffset += module.y();
                    index++;
                }

                scaledResolution.si();

                for (Module removedModule : this.zD) {
                    this.zC.remove(removedModule);
                }

                this.zD.clear();
            }
        }
    }

    @Override
    public void qJ() {
        this.eo();
        if (this.pr.si().value()) {
            if (!this.pr.sk().value()) {
                ScaledResolution scaledResolution = MoonClass_acv.getAaf();
                scaledResolution.dd(1.0F / this.pr.sh().value());
                float yOffset = 0.0F;
                int index = 0;
                float sidebarOffset = this.pr.sD_2().value() && this.pr.sE_2().value() == HUDModule.RightType.RIGHT ? 1.0F : 0.0F;

                for (Module module : this.zC) {
                    int margin = this.pr.sL_2().value();
                    float drawX = scaledResolution.getScaledWidth() - module.x() - this.pr.sN_2().value() - sidebarOffset - margin + 0.5F;
                    float drawY = yOffset + margin + this.pr.sM_2().value().intValue() / 2.0F;
                    String suffix = this.e(module);
                    this.zE.computeIfAbsent(module, keyModule -> (Integer)module.bg("individual-module-color").value());
                    int individualColor = this.zE.get(module);
                    int color = MoonClass_op.qX() == HUDModule.StaticType.INDIVIDUAL ? individualColor : this.N(index * MoonClass_op.qY());
                    String moduleName = this.f(module);
                    if (!this.pr.sm().value()) {
                        yM.fontRendererObj.b(moduleName + suffix, drawX, drawY + 0.5F, color);
                    } else {
                        yM.fontRendererObj.drawStringWithShadow(moduleName + suffix, drawX, drawY + 0.5F, color);
                    }

                    yOffset += module.y();
                    index++;
                }

                scaledResolution.si();

                for (Module removedModule : this.zD) {
                    this.zC.remove(removedModule);
                }

                this.zD.clear();
            }
        }
    }

    private void b(MoonClass_qg renderer, boolean effectPass) {
        if (!this.pr.si().value()) {
            this.bottom = 0.0F;
        } else {
            ScaledResolution scaledResolution = MoonClass_acv.getAaf();
            float pixelStep = 1.0F / (scaledResolution.getScaleFactor() * this.pr.sh().value());
            scaledResolution.dd(1.0F / this.pr.sh().value());
            boolean sidebarEnabled = this.pr.sD_2().value();
            HUDModule.RightType sidebarPosition = this.pr.sE_2().value();
            float sidebarOffset = sidebarEnabled && sidebarPosition == HUDModule.RightType.RIGHT ? 1.0F : 0.0F;
            float horizontalPadding = this.pr.sN_2().value();
            int screenMargin = this.pr.sL_2().value();
            float scaledWidth = scaledResolution.getScaledWidth();
            float baseXOffset = -horizontalPadding - sidebarOffset - screenMargin;
            ArrayList entries = new ArrayList(this.zC.size());
            float yCursor = 2.5F;
            float activeHeight = 0.0F;

            for (Module module : this.zC) {
                if (!module.eg().EB()) {
                    this.zF = System.currentTimeMillis();
                }

                if (!module.cT() && module.eg().EB() && !this.zD.contains(module)) {
                    this.zD.add(module);
                }

                if (!effectPass) {
                    module.eg().a(0.0F, 1.0F, module.cT());
                }

                float animProgress = (float)MoonClass_acl.a(module.eg().EE(), 2);
                String displayText = this.f(module) + this.e(module);
                float textWidth = this.a(displayText, this.pr.sl().value());
                float textHeight = this.M(this.pr.sl().value());
                module.t(textWidth * animProgress);
                module.y((textHeight + this.pr.sM_2().value().intValue()) * Math.clamp(animProgress, 0.0F, 1.0F));
                float textX = scaledWidth - module.x() + baseXOffset + 1.0F;
                float textY = yCursor + screenMargin;
                float rectTop = textY - 3.5F + 0.5F;
                entries.add(
                    new MoonClass_ooImpl_or.ModuleData_a(
                        module,
                        textX,
                        textY,
                        textWidth,
                        g(textX - horizontalPadding + 0.5F, pixelStep),
                        g(rectTop, pixelStep),
                        g(textX + textWidth + horizontalPadding - 0.5F, pixelStep),
                        g(rectTop + module.y(), pixelStep)
                    )
                );
                yCursor += module.y();
                if (module.cT()) {
                    activeHeight += textHeight + this.pr.sM_2().value().intValue();
                }
            }

            float cornerRadius = this.pr.sA().value() ? this.pr.sB().value() : 0.0F;
            float leftCornerRadius = sidebarEnabled && sidebarPosition == HUDModule.RightType.LEFT ? 0.0F : cornerRadius;
            float rightCornerRadius = sidebarEnabled && sidebarPosition == HUDModule.RightType.RIGHT ? 0.0F : cornerRadius;
            float outlineThickness = this.pr.sF_2().value();
            float outlineWidth = sidebarEnabled && sidebarPosition == HUDModule.RightType.OUTLINE ? outlineThickness : 0.0F;
            this.bottom = activeHeight <= 0.0F ? 0.0F : (2.5F + screenMargin - 3.5F + 0.5F + activeHeight + outlineWidth) * this.pr.sh().value();

            for (int i = 0; i < entries.size(); i++) {
                MoonClass_ooImpl_or.ModuleData_a current = (MoonClass_ooImpl_or.ModuleData_a)entries.get(i);
                MoonClass_ooImpl_or.ModuleData_a prev = i > 0 ? (MoonClass_ooImpl_or.ModuleData_a)entries.get(i - 1) : null;
                MoonClass_ooImpl_or.ModuleData_a next = i < entries.size() - 1 ? (MoonClass_ooImpl_or.ModuleData_a)entries.get(i + 1) : null;
                float topLeftRadius = a(leftCornerRadius, current, prev, true);
                float topRightRadius = a(rightCornerRadius, current, prev, false);
                float bottomLeftRadius = a(leftCornerRadius, current, next, true);
                float bottomRightRadius = a(rightCornerRadius, current, next, false);
                int arrayColor = this.N(i * MoonClass_op.qY());
                if (this.pr.sw().value()) {
                    if (effectPass) {
                        int effectColor = this.pr.sz().value() ? arrayColor : Color.BLACK.getRGB();
                        this.a(
                            renderer,
                            current,
                            prev != null && !(prev.left() > current.left()) ? 0.0F : topLeftRadius,
                            prev != null && !(prev.right() < current.right()) ? 0.0F : topRightRadius,
                            next != null && !(next.left() > current.left()) ? 0.0F : bottomLeftRadius,
                            next != null && !(next.right() < current.right()) ? 0.0F : bottomRightRadius,
                            effectColor
                        );
                        this.pr.tq().a(this.a(current, prev, next, topLeftRadius, topRightRadius, bottomLeftRadius, bottomRightRadius, 0.0F, outlineWidth, effectColor));
                    } else {
                        int backgroundColor = new Color_acm(this.pr.sx().value()).cs(this.pr.sy().value().intValue() / 255.0F).getRGB();
                        this.pr.ts().a(this.a(current, prev, next, topLeftRadius, topRightRadius, bottomLeftRadius, bottomRightRadius, 0.0F, outlineWidth, backgroundColor));
                    }
                }

                if (sidebarEnabled && !effectPass) {
                    Module entryModule = current.module();
                    this.zE.computeIfAbsent(entryModule, keyModule -> (Integer)entryModule.bg("individual-module-color").value());
                    int individualColor = this.zE.get(entryModule);
                    int baseColor = MoonClass_op.qX() == HUDModule.StaticType.INDIVIDUAL ? individualColor : arrayColor;
                    int sidebarColor = this.pr.sG_2().value() == HUDModule.SyncType2.SYNC ? baseColor : this.O(i * this.pr.sJ_2().value());
                    float sidebarHeight = current.bottom() - current.top() + 1.0F;
                    float sidebarY = current.top() - 0.5F;
                    switch (sidebarPosition) {
                        case RIGHT:
                            MoonClass_sjImpl_sq rightBar = MoonClass_sjImpl_sq.a(
                                current.x() + current.width() + horizontalPadding - 1.5F, sidebarY, 2.0F, sidebarHeight, this.pr.sA().value() ? 1.0F : 0.0F, sidebarColor
                            );
                            rightBar.Fn(false);
                            rightBar.Fo(prev == null || prev.right() < current.right());
                            rightBar.Fp(false);
                            rightBar.Fq(next == null || next.right() < current.right());
                            rightBar.Fr(false);
                            this.pr.tu().a(rightBar);
                            break;
                        case LEFT:
                            MoonClass_sjImpl_sq leftBar = MoonClass_sjImpl_sq.a(
                                current.x() - horizontalPadding - 1.0F, sidebarY, 2.0F, sidebarHeight, this.pr.sA().value() ? 2.0F : 0.0F, sidebarColor
                            );
                            leftBar.Fo(false);
                            leftBar.Fn(prev == null || prev.left() > current.left());
                            leftBar.Fq(false);
                            leftBar.Fp(next == null || next.left() > current.left());
                            leftBar.Fr(false);
                            this.pr.tu().a(leftBar);
                            break;
                        case OUTLINE:
                            this.pr.ts().a(this.a(current, prev, next, topLeftRadius, topRightRadius, bottomLeftRadius, bottomRightRadius, outlineThickness, 0.0F, sidebarColor));
                    }
                }
            }

            scaledResolution.si();
        }
    }

    private SteppedShapeTemplate a(
        MoonClass_ooImpl_or.ModuleData_a current,
        MoonClass_ooImpl_or.ModuleData_a prev,
        MoonClass_ooImpl_or.ModuleData_a next,
        float topLeftRadius,
        float topRightRadius,
        float bottomLeftRadius,
        float bottomRightRadius,
        float thickness,
        float spread,
        int color
    ) {
        return SteppedShapeTemplate.builder()
            .left(current.left())
            .top(current.top())
            .right(current.right())
            .bottom(current.bottom())
            .hasPrev(prev != null)
            .prevLeft(prev != null ? prev.left() : current.left())
            .prevRight(prev != null ? prev.right() : current.right())
            .hasNext(next != null)
            .nextLeft(next != null ? next.left() : current.left())
            .nextRight(next != null ? next.right() : current.right())
            .topLeftRadius(topLeftRadius)
            .topRightRadius(topRightRadius)
            .bottomLeftRadius(bottomLeftRadius)
            .bottomRightRadius(bottomRightRadius)
            .thickness(thickness)
            .spread(spread)
            .color(color)
            .build();
    }

    private void a(MoonClass_qg renderer, MoonClass_ooImpl_or.ModuleData_a entry, float topLeftRadius, float topRightRadius, float bottomLeftRadius, float bottomRightRadius, int color) {
        float midX = (entry.left() + entry.right()) / 2.0F;
        float midY = (entry.top() + entry.bottom()) / 2.0F;
        this.a(renderer, entry.left(), entry.top(), midX, midY, topLeftRadius, 0, color);
        this.a(renderer, midX, entry.top(), entry.right(), midY, topRightRadius, 1, color);
        this.a(renderer, entry.left(), midY, midX, entry.bottom(), bottomLeftRadius, 2, color);
        this.a(renderer, midX, midY, entry.right(), entry.bottom(), bottomRightRadius, 3, color);
    }

    private void a(MoonClass_qg renderer, float leftX, float topY, float rightX, float bottomY, float radius, int quadrant, int color) {
        if (!(rightX - leftX <= 0.0F) && !(bottomY - topY <= 0.0F)) {
            MoonClass_sjImpl_sq quadRect = MoonClass_sjImpl_sq.a(leftX - 0.5F, topY - 0.5F, rightX - leftX + 1.0F, bottomY - topY + 1.0F, radius, color);
            quadRect.Fn(quadrant == 0);
            quadRect.Fo(quadrant == 1);
            quadRect.Fp(quadrant == 2);
            quadRect.Fq(quadrant == 3);
            quadRect.Fr(false);
            renderer.a(quadRect);
        }
    }

    private static float a(float radius, MoonClass_ooImpl_or.ModuleData_a current, MoonClass_ooImpl_or.ModuleData_a adjacent, boolean isLeftSide) {
        if (radius <= 0.0F) {
            return 0.0F;
        }

        float maxSpan = Math.min(current.bottom() - current.top(), current.right() - current.left());
        if (adjacent != null) {
            float edgeDiff = isLeftSide ? Math.abs(current.left() - adjacent.left()) : Math.abs(current.right() - adjacent.right());
            maxSpan = Math.min(Math.min(maxSpan, edgeDiff), Math.min(adjacent.bottom() - adjacent.top(), adjacent.right() - adjacent.left()));
        }

        return Math.clamp(radius, 0.0F, maxSpan / 2.0F);
    }

    private static float g(float value, float step) {
        return Math.round(value / step) * step;
    }

    private float a(String text, float fontSize) {
        if (this.pr.sk().value()) {
            MoonClass_un font = this.pr.sg().value().supplier().get();
            return font.a(text, fontSize);
        } else {
            return yM.fontRendererObj.getStringWidth(text);
        }
    }

    private float M(float fontSize) {
        if (this.pr.sk().value()) {
            MoonClass_un font = this.pr.sg().value().supplier().get();
            return font.M(fontSize);
        } else {
            return yM.fontRendererObj.FONT_HEIGHT;
        }
    }

    public int N(float offset) {
        return this.a(offset, 4500.0);
    }

    public int a(float offset, double durationMs) {
        int resultColor = -1;
        long currentTime = System.currentTimeMillis();
        int primaryColor = MoonClass_op.qV();
        int secondaryColor = MoonClass_op.qW();
        switch (MoonClass_op.qX()) {
            case PULSING:
                long pulsingCycleMs = (long)(1.5 * durationMs);
                int darkerColor = new Color(primaryColor).darker().darker().getRGB();
                int[] pulsingColors = new int[]{primaryColor, darkerColor, primaryColor, darkerColor, primaryColor, darkerColor, primaryColor};
                resultColor = MoonClass_acf.a(pulsingColors, (float)((currentTime + (int)offset * -100L) % pulsingCycleMs) / ((float)pulsingCycleMs / 2.0F));
                break;
            case GRADIENT:
                long gradientCycleMs = (long)(1.5 * durationMs);
                int[] gradientColors = new int[]{primaryColor, secondaryColor, primaryColor, secondaryColor, primaryColor, secondaryColor, primaryColor};
                resultColor = MoonClass_acf.a(gradientColors, (float)((currentTime + (int)offset * -100L) % gradientCycleMs) / ((float)gradientCycleMs / 2.0F));
                break;
            case MOON:
                long moonCycleMs = (long)(1.5 * durationMs);
                int[] moonColors = new int[]{-7196417, -50248, -14423809, -7196417, -50248, -14423809};
                resultColor = MoonClass_acf.a(moonColors, (float)((currentTime + (int)offset * -100L) % moonCycleMs) / ((float)moonCycleMs / 2.0F));
                break;
            case ASTOLFO:
                long astolfoCycleMs = (long)(1.5 * durationMs);
                int[] astolfoColors = new int[]{-295297, -8093701, -8523526, -8523526, -8093701, -295297};
                resultColor = MoonClass_acf.a(astolfoColors, (float)((currentTime + (int)offset * -100L) % astolfoCycleMs) / ((float)astolfoCycleMs / 2.0F));
                break;
            default:
                return MoonClass_op.qV();
        }

        return resultColor;
    }

    public int O(float offset) {
        return this.b(offset, 4500.0);
    }

    public int b(float offset, double durationMs) {
        int resultColor = -1;
        long currentTime = System.currentTimeMillis();
        int primaryColor = this.pr.sH_2().value();
        int secondaryColor = this.pr.sI_2().value();
        switch ((HUDModule.SyncType2)this.pr.sG_2().value()) {
            case PULSING:
                long pulsingCycleMs = (long)(1.5 * durationMs);
                int darkerColor = new Color(primaryColor).darker().darker().getRGB();
                int[] pulsingColors = new int[]{primaryColor, darkerColor, primaryColor, darkerColor, primaryColor, darkerColor, primaryColor};
                resultColor = MoonClass_acf.a(pulsingColors, (float)((currentTime + (int)offset * -100L) % pulsingCycleMs) / ((float)pulsingCycleMs / 2.0F));
                break;
            case GRADIENT:
                long gradientCycleMs = (long)(1.5 * durationMs);
                int[] gradientColors = new int[]{primaryColor, secondaryColor, primaryColor, secondaryColor, primaryColor, secondaryColor, primaryColor};
                resultColor = MoonClass_acf.a(gradientColors, (float)((currentTime + (int)offset * -100L) % gradientCycleMs) / ((float)gradientCycleMs / 2.0F));
                break;
            case STATIC:
                return primaryColor;
            default:
                return MoonClass_op.qV();
        }

        return resultColor;
    }

    private String e(Module module) {
        if (!module.suffix().isEmpty()) {
            String formattedSuffix = switch ((HUDModule.SpaceType)this.pr.so().value()) {
                case DASH -> " §7- " + module.suffix();
                case SPACE -> " §7" + module.suffix();
                case BRACES -> " §7(" + module.suffix() + ")";
                case NONE -> "";
            };
            return this.pr.sn().value().formatter().apply(formattedSuffix);
        } else {
            return "";
        }
    }

    private String f(Module module) {
        return this.pr.sn().value().formatter().apply(module.ed());
    }

    private void eo() {
        if (this.pr == null) {
            this.pr = MoonClass_ah.aJ().ak().f(HUDModule.class);
        }
    }

    private record ModuleData_a(Module module, float x, float y, float width, float left, float top, float right, float bottom) {
    }
}
