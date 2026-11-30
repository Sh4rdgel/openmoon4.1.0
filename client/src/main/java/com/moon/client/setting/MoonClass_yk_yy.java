package com.moon.client.setting;
import lombok.Getter;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class MoonClass_yk_yy extends MoonClass_yk<String> {
    @Getter
    private final List<String> Pr = new CopyOnWriteArrayList<>();
    @Getter
    private Consumer<String> Ps;
    @Getter
    private Consumer<String> Pt;

    protected MoonClass_yk_yy(String name) {
        super(name, BooleanEnum_yn.MODULAR_LIST);
    }

    public boolean bA(String item) {
        return this.Pr.contains(item);
    }

    public void bB(String item) {
        if (this.Pr.remove(item) && this.Pt != null) {
            this.Pt.accept(item);
        }
    }

    public void bC(String item) {
        if (!this.Pr.contains(item)) {
            this.Pr.add(item);
            if (this.Pt != null) {
                this.Pt.accept(item);
            }
        }
    }

    @Override
    public JsonObject yt() {
        JsonObject json = new JsonObject();
        json.addProperty("name", this.OL());
        JsonArray availableArray = new JsonArray();

        for (String item : this.Pr) {
            availableArray.add(item);
        }

        json.add("available", availableArray);
        json.addProperty("value", this.value());
        return json;
    }

    @Override
    public void b(JsonObject json) {
        JsonArray availableArray = json.getAsJsonArray("available");

        for (int i = 0; i < availableArray.size(); i++) {
            String item = availableArray.get(i).getAsString();
            this.bC(item);
        }

        this.d(json.get("value").getAsString());
    }

    public static MoonClass_yk_yy.Inner_a bD(String name) {
        return new MoonClass_yk_yy.Inner_a(name);
    }

    public static class Inner_a {
        private final MoonClass_yk_yy Pu;

        public Inner_a(String name) {
            this.Pu = new MoonClass_yk_yy(name);
        }

        public MoonClass_yk_yy.Inner_a k(String displayName, String defaultValue) {
            this.Pu.displayName(displayName);
            if (!this.Pu.Pr.contains(defaultValue)) {
                this.Pu.Pr.add(defaultValue);
            }

            this.Pu.d(defaultValue);
            return this;
        }

        public MoonClass_yk_yy.Inner_a h(List<String> options) {
            for (String item : this.Pu.Pr) {
                if (!this.Pu.Pr.contains(item)) {
                    this.Pu.Pr.add(item);
                }
            }

            return this;
        }

        public MoonClass_yk_yy.Inner_a k(BiConsumerImpl_yi<String> changeListener) {
            this.Pu.OO(changeListener);
            return this;
        }

        public MoonClass_yk_yy.Inner_a d(Consumer<String> listChangeListener) {
            this.Pu.Pt = listChangeListener;
            return this;
        }

        public MoonClass_yk_yy.Inner_a e(Consumer<String> actionListener) {
            this.Pu.Ps = actionListener;
            return this;
        }

        public MoonClass_yk_yy.Inner_a n(Supplier<Boolean> visibility) {
            this.Pu.OP(visibility);
            return this;
        }

        public MoonClass_yk_yy.Inner_a bE(String description) {
            this.Pu.OQ(description);
            return this;
        }

        public MoonClass_yk_yy zh() {
            return this.Pu;
        }
    }
}
