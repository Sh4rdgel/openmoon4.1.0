package com.moon.client.setting;

import com.google.gson.JsonObject;
import java.util.function.Supplier;

public class MoonClass_yk_yq extends MoonClass_yk<Void> {
    private MoonClass_yk_yq(String id) {
        super(id, BooleanEnum_yn.BUTTON);
    }

    public static MoonClass_yk_yq.Inner_a bl(String id) {
        return new MoonClass_yk_yq.Inner_a(id);
    }

    @Override
    public JsonObject yt() {
        return null;
    }

    @Override
    public void b(JsonObject json) {
    }

    public static class Inner_a {
        private final MoonClass_yk_yq OZ;

        public Inner_a(String id) {
            this.OZ = new MoonClass_yk_yq(id);
        }

        public MoonClass_yk_yq.Inner_a bm(String displayName) {
            this.OZ.displayName(displayName);
            return this;
        }

        public MoonClass_yk_yq.Inner_a d(BiConsumerImpl_yi<Void> onChange) {
            this.OZ.OO(onChange);
            return this;
        }

        public MoonClass_yk_yq.Inner_a f(Supplier<Boolean> visibility) {
            this.OZ.OP(visibility);
            return this;
        }

        public MoonClass_yk_yq.Inner_a bn(String tooltip) {
            this.OZ.OQ(tooltip);
            return this;
        }

        public MoonClass_yk_yq yL() {
            return this.OZ;
        }
    }
}
