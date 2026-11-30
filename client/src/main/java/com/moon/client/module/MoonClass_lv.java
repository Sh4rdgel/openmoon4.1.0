package com.moon.client.module;

import com.moon.client.util.MoonClass_acw;
import com.moon.client.util.MoonClass_adg;
import net.minecraft.util.MathHelper;

public class MoonClass_lv {
    private final MoonClass_adg oP = new MoonClass_adg(0.0F, 0.0F);
    private final MoonClass_adg oQ = new MoonClass_adg(0.0F, 0.0F);
    private final MoonClass_adg oR = new MoonClass_adg(0.0F, 0.0F);

    public MoonClass_adg ju() {
        return this.oQ;
    }

    public MoonClass_adg jv() {
        return this.oQ;
    }

    public MoonClass_adg jw() {
        return this.oR;
    }

    public void a(float maxStep, boolean applyFix) {
        this.oP.g(this.oQ);
        this.oQ.cz(this.d(this.oQ.x(), this.oR.x(), maxStep));
        this.oQ.cA(this.d(this.oQ.y(), this.oR.y(), maxStep));
        if (applyFix) {
            this.jx();
        }
    }

    public void d(float yaw, float pitch) {
        this.oQ.w(yaw, pitch);
    }

    public void v(float pitch) {
        this.e(this.oR.x(), pitch);
    }

    public void w(float yaw) {
        this.e(yaw, this.oR.y());
    }

    public void e(float yaw, float pitch) {
        this.oR.w(yaw, pitch);
    }

    public void f(float yaw, float pitch) {
        this.oR.w(yaw, pitch);
        this.oP.w(yaw, pitch);
        this.oQ.w(yaw, pitch);
    }

    private void jx() {
        MoonClass_adg fixedRotation = MoonClass_acw.a(this.oP, this.oQ);
        this.oQ.g(fixedRotation);
    }

    private float d(float currentAngle, float targetAngle, float maxStep) {
        float delta = MathHelper.wrapAngleTo180_float(targetAngle - currentAngle);
        if (delta > maxStep) {
            delta = maxStep;
        }

        if (delta < -maxStep) {
            delta = -maxStep;
        }

        return currentAngle + delta;
    }
}
