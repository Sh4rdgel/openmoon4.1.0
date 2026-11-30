package com.moon.client.setting;

import com.google.gson.JsonObject;
import com.moon.client.util.MoonClass_acl;
import java.util.function.Supplier;
import net.minecraft.util.MathHelper;

public class MoonClass_yk_yv extends MoonClass_yk<Integer> {
    private float Pd;
    private int cj;
    private int ck;
    private int Pi;

    private MoonClass_yk_yv(String name) {
        super(name, BooleanEnum_yn.INTEGER);
    }

    public static MoonClass_yk_yv.Inner_a bu(String name) {
        return new MoonClass_yk_yv.Inner_a(name);
    }

    public float yP() {
        return this.Pd;
    }

    public void bs(float visualValue) {
        this.Pd = visualValue;
    }

    public int yV() {
        return this.cj;
    }

    public void ay(int min) {
        this.cj = min;
    }

    public int yW() {
        return this.ck;
    }

    public void az(int max) {
        this.ck = max;
    }

    public int yX() {
        return this.Pi;
    }

    public void aA(int step) {
        this.Pi = step;
    }

    public void d(Integer value) {
        value = MathHelper.clamp_int(value, this.cj, this.ck);
        int snappedValue = (int)MoonClass_acl.a(MathHelper.func_181160_c(this.Pi * Math.ceil(value.floatValue() / this.Pi), this.cj, this.ck), 2);
        this.bs(value.intValue());
        super.d(snappedValue);
    }

    public void bv(float value) {
        value = MathHelper.clamp_float(value, this.cj, this.ck);
        int snappedValue = (int)MoonClass_acl.a(MathHelper.func_181160_c(this.Pi * Math.ceil(value / this.Pi), this.cj, this.ck), 2);
        this.bs(value);
        super.d(snappedValue);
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
            this.bv(json.get("value").getAsInt());
            this.bs(json.get("value").getAsInt());
        }
    }

    public static class Inner_a {
        private final MoonClass_yk_yv Pj;

        public Inner_a(String name) {
            this.Pj = new MoonClass_yk_yv(name);
        }

        public MoonClass_yk_yv.Inner_a a(String displayName, int defaultValue, int min, int max, int step) {
            this.Pj.displayName(displayName);
            this.Pj.ay(min);
            this.Pj.az(max);
            this.Pj.aA(step);
            this.Pj.bv(defaultValue);
            this.Pj.bs(defaultValue);
            return this;
        }

        public MoonClass_yk_yv.Inner_a h(BiConsumerImpl_yi<Integer> changeListener) {
            this.Pj.OO(changeListener);
            return this;
        }

        public MoonClass_yk_yv.Inner_a k(Supplier<Boolean> visibility) {
            this.Pj.OP(visibility);
            return this;
        }

        public MoonClass_yk_yv.Inner_a bv(String description) {
            this.Pj.OQ(description);
            return this;
        }

        public MoonClass_yk_yv yY() {
            return this.Pj;
        }
    }
}
