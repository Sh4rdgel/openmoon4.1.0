package com.moon.client.setting;

import com.google.gson.JsonObject;
import java.util.function.Supplier;

public class MoonClass_yk_ys<T extends Enum<T> & MoonClass_ym> extends MoonClass_yk<T> {
    Class<T> Pb;

    private MoonClass_yk_ys(String id, Class<T> enumClass) {
        super(id, BooleanEnum_yn.ENUM);
        this.Pb = enumClass;
    }

    public static <T extends Enum<T> & MoonClass_ym> MoonClass_yk_ys.Inner_a<T> b(String id, Class<T> enumClass) {
        return new MoonClass_yk_ys.Inner_a<>(id, enumClass);
    }

    public T[] yN() {
        return this.Pb.getEnumConstants();
    }

    @Override
    public JsonObject yt() {
        JsonObject json = new JsonObject();
        json.addProperty("name", this.OL());
        json.addProperty("value", this.value().ordinal());
        return json;
    }

    @Override
    public void b(JsonObject json) {
        if (json.has("value")) {
            this.d(this.yN()[json.get("value").getAsInt()]);
        }
    }

    public static class Inner_a<U extends Enum<U> & MoonClass_ym> {
        private final MoonClass_yk_ys<U> Pc;

        public Inner_a(String id, Class<U> enumClass) {
            this.Pc = new MoonClass_yk_ys<>(id, enumClass);
        }

        public MoonClass_yk_ys.Inner_a<U> a(String displayName, U defaultValue) {
            this.Pc.displayName(displayName);
            this.Pc.d((U)defaultValue);
            return this;
        }

        public MoonClass_yk_ys.Inner_a<U> f(BiConsumerImpl_yi<U> onChange) {
            this.Pc.OO(onChange);
            return this;
        }

        public MoonClass_yk_ys.Inner_a<U> h(Supplier<Boolean> visibility) {
            this.Pc.OP(visibility);
            return this;
        }

        public MoonClass_yk_ys.Inner_a bq(String tooltip) {
            this.Pc.OQ(tooltip);
            return this;
        }

        public MoonClass_yk_ys<U> yO() {
            return this.Pc;
        }
    }
}
