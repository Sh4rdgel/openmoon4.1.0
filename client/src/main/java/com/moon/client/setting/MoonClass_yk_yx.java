package com.moon.client.setting;

import com.google.gson.JsonObject;
import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.Module;
import com.moon.events.EventBus;
import java.util.function.Supplier;

public class MoonClass_yk_yx<T extends Enum<T> & MoonClass_ym & MoonClass_yj<?>> extends MoonClass_yk<T> {
    private BiConsumerImpl_yi<T> Pp = null;
    Class<T> Pb;

    protected MoonClass_yk_yx(String name, Class<T> enumClass, Module module) {
        super(name, BooleanEnum_yn.MODE);
        this.Pb = enumClass;
        this.OO((oldMode, newMode) -> {
            if (module.cT()) {
                EventBus eventBus = MoonClass_ah.aJ().aj();
                eventBus.unsubscribe(((MoonClass_yj)oldMode).mode());
                eventBus.subscribe(((MoonClass_yj)newMode).mode());
            }

            if (this.Pp != null) {
                this.Pp.accept((T)oldMode, (T)newMode);
            }
        });
    }

    public static <T extends Enum<T> & MoonClass_ym & MoonClass_yj<?>> MoonClass_yk_yx.Inner_a<T> a(String name, Class<T> enumClass, Module module) {
        return new MoonClass_yk_yx.Inner_a<>(name, enumClass, module);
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

    public static class Inner_a<U extends Enum<U> & MoonClass_ym & MoonClass_yj<?>> {
        private final MoonClass_yk_yx<U> Pq;

        public Inner_a(String name, Class<U> enumClass, Module module) {
            this.Pq = new MoonClass_yk_yx<>(name, enumClass, module);
        }

        public MoonClass_yk_yx.Inner_a<U> b(String displayName, U defaultValue) {
            this.Pq.displayName(displayName);
            this.Pq.d((U)defaultValue);
            return this;
        }

        public MoonClass_yk_yx.Inner_a<U> j(BiConsumerImpl_yi<U> changeListener) {
            this.Pq.Pp = changeListener;
            return this;
        }

        public MoonClass_yk_yx.Inner_a<U> m(Supplier<Boolean> visibility) {
            this.Pq.OP(visibility);
            return this;
        }

        public MoonClass_yk_yx.Inner_a bz(String description) {
            this.Pq.OQ(description);
            return this;
        }

        public MoonClass_yk_yx<U> zd() {
            return this.Pq;
        }
    }
}
