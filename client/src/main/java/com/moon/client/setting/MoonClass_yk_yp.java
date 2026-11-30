package com.moon.client.setting;

import com.google.gson.JsonObject;
import java.util.function.Supplier;

public class MoonClass_yk_yp extends MoonClass_yk<Boolean> {
    private MoonClass_yk_yp(String id) {
        super(id, BooleanEnum_yn.BOOLEAN);
    }

    public static MoonClass_yk_yp.Inner_a bj(String id) {
        return new MoonClass_yk_yp.Inner_a(id);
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
            this.d(json.get("value").getAsBoolean());
        }
    }

    public static class Inner_a {
        private final MoonClass_yk_yp OY;

        public Inner_a(String id) {
            this.OY = new MoonClass_yk_yp(id);
        }

        public MoonClass_yk_yp.Inner_a b(String displayName, boolean defaultValue) {
            this.OY.displayName(displayName);
            this.OY.d(defaultValue);
            return this;
        }

        public MoonClass_yk_yp.Inner_a c(BiConsumerImpl_yi<Boolean> onChange) {
            this.OY.OO(onChange);
            return this;
        }

        public MoonClass_yk_yp.Inner_a e(Supplier<Boolean> visibility) {
            this.OY.OP(visibility);
            return this;
        }

        public MoonClass_yk_yp.Inner_a bk(String tooltip) {
            this.OY.OQ(tooltip);
            return this;
        }

        public MoonClass_yk_yp yK() {
            return this.OY;
        }
    }
}
