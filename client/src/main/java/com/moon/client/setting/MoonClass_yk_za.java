package com.moon.client.setting;

import com.google.gson.JsonObject;
import java.util.function.Supplier;

public class MoonClass_yk_za extends MoonClass_yk<String> {
    private MoonClass_yk_za(String name) {
        super(name, BooleanEnum_yn.STRING);
    }

    public static MoonClass_yk_za.Inner_a bG(String name) {
        return new MoonClass_yk_za.Inner_a(name);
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
            this.d(json.get("value").getAsString());
        }
    }

    public static class Inner_a {
        private final MoonClass_yk_za Pw;

        public Inner_a(String name) {
            this.Pw = new MoonClass_yk_za(name);
        }

        public MoonClass_yk_za.Inner_a l(String displayName, String defaultValue) {
            this.Pw.displayName(displayName);
            this.Pw.d(defaultValue);
            return this;
        }

        public MoonClass_yk_za.Inner_a m(BiConsumerImpl_yi<String> changeListener) {
            this.Pw.OO(changeListener);
            return this;
        }

        public MoonClass_yk_za.Inner_a p(Supplier<Boolean> visibility) {
            this.Pw.OP(visibility);
            return this;
        }

        public MoonClass_yk_za.Inner_a bH(String description) {
            this.Pw.OQ(description);
            return this;
        }

        public MoonClass_yk_za zj() {
            return this.Pw;
        }
    }
}
