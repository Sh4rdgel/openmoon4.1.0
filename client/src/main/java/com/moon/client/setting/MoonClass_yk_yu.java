package com.moon.client.setting;

import com.google.gson.JsonObject;
import java.util.List;
import java.util.function.Supplier;

public class MoonClass_yk_yu extends MoonClass_yk<List<MoonClass_yk>> {
    protected MoonClass_yk_yu() {
        super("", BooleanEnum_yn.GROUP);
    }

    public static MoonClass_yk_yu.Inner_a yT() {
        return new MoonClass_yk_yu.Inner_a();
    }

    @Override
    public JsonObject yt() {
        return null;
    }

    @Override
    public void b(JsonObject json) {
    }

    public static class Inner_a {
        private final MoonClass_yk_yu Ph = new MoonClass_yk_yu();

        public MoonClass_yk_yu.Inner_a a(String displayName, MoonClass_yk<?>... settings) {
            this.Ph.displayName(displayName);
            this.Ph.d(List.of(settings));

            for (MoonClass_yk setting : settings) {
                setting.OS(true);
                setting.OT(this.Ph);
            }

            return this;
        }

        public MoonClass_yk_yu.Inner_a j(Supplier<Boolean> visibility) {
            this.Ph.OP(visibility);
            return this;
        }

        public MoonClass_yk_yu.Inner_a bt(String description) {
            this.Ph.OQ(description);
            return this;
        }

        public MoonClass_yk_yu yU() {
            return this.Ph;
        }
    }
}
