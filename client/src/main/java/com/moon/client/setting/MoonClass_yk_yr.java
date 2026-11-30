package com.moon.client.setting;

import com.google.gson.JsonObject;
import java.util.function.Supplier;

public class MoonClass_yk_yr extends MoonClass_yk<Integer> {
    private MoonClass_yk_yr(String id) {
        super(id, BooleanEnum_yn.COLOR);
    }

    public static MoonClass_yk_yr.Inner_a bo(String id) {
        return new MoonClass_yk_yr.Inner_a(id);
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
            this.d(json.get("value").getAsInt());
        }
    }

    public static class Inner_a {
        private final MoonClass_yk_yr Pa;

        public Inner_a(String id) {
            this.Pa = new MoonClass_yk_yr(id);
        }

        public MoonClass_yk_yr.Inner_a c(String displayName, int defaultColor) {
            this.Pa.displayName(displayName);
            this.Pa.d(defaultColor);
            return this;
        }

        public MoonClass_yk_yr.Inner_a e(BiConsumerImpl_yi<Integer> onChange) {
            this.Pa.OO(onChange);
            return this;
        }

        public MoonClass_yk_yr.Inner_a g(Supplier<Boolean> visibility) {
            this.Pa.OP(visibility);
            return this;
        }

        public MoonClass_yk_yr.Inner_a bp(String tooltip) {
            this.Pa.OQ(tooltip);
            return this;
        }

        public MoonClass_yk_yr yM() {
            return this.Pa;
        }
    }
}
