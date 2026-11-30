package com.moon.client.setting;

import com.google.gson.JsonObject;
import com.moon.client.util.MoonClass_acl;
import java.util.function.Supplier;
import net.minecraft.util.MathHelper;

public class MoonClass_yk_yt extends MoonClass_yk<Float> {
    private float Pd;
    private float ch;
    private float ci;
    private float Pe;
    private float Pf;

    public MoonClass_yk_yt(String id) {
        super(id, BooleanEnum_yn.FLOAT);
    }

    public static MoonClass_yk_yt.Inner_a br(String id) {
        return new MoonClass_yk_yt.Inner_a(id);
    }

    public float yP() {
        return this.Pd;
    }

    public void bs(float value) {
        this.Pd = value;
    }

    public float yD() {
        return this.ch;
    }

    public void bn(float min) {
        this.ch = min;
    }

    public float yE() {
        return this.ci;
    }

    public void bo(float max) {
        this.ci = max;
    }

    public float yQ() {
        return this.Pe;
    }

    public void bt(float step) {
        this.Pe = step;
    }

    public float yR() {
        return this.Pf;
    }

    public void bu(float value) {
        this.Pf = value;
    }

    public void d(Float newValue) {
        newValue = MathHelper.clamp_float(newValue, this.ch, this.ci);
        double roundedValue = MoonClass_acl.a(MathHelper.func_181160_c(this.Pe * Math.ceil(newValue / this.Pe), this.ch, this.ci), 3);
        this.bs(newValue);
        super.d((float)roundedValue);
    }

    @Override
    public JsonObject yt() {
        JsonObject json = new JsonObject();
        json.addProperty("name", this.OL());
        json.addProperty("value", this.value());
        return json;
    }

    @Override
    public void b(JsonObject json) {
        if (json.has("value")) {
            this.bs(json.get("value").getAsFloat());
            this.d(json.get("value").getAsFloat());
        }
    }

    public static class Inner_a {
        private final MoonClass_yk_yt Pg;

        public Inner_a(String id) {
            this.Pg = new MoonClass_yk_yt(id);
        }

        public MoonClass_yk_yt.Inner_a a(String displayName, float defaultValue, float min, float max, float step) {
            this.Pg.displayName(displayName);
            this.Pg.bn(min);
            this.Pg.bu(min);
            this.Pg.bo(max);
            this.Pg.bt(step);
            this.Pg.d(defaultValue);
            this.Pg.bs(defaultValue);
            return this;
        }

        public MoonClass_yk_yt.Inner_a g(BiConsumerImpl_yi<Float> onChange) {
            this.Pg.OO(onChange);
            return this;
        }

        public MoonClass_yk_yt.Inner_a i(Supplier<Boolean> visibility) {
            this.Pg.OP(visibility);
            return this;
        }

        public MoonClass_yk_yt.Inner_a bs(String tooltip) {
            this.Pg.OQ(tooltip);
            return this;
        }

        public MoonClass_yk_yt yS() {
            return this.Pg;
        }
    }
}
