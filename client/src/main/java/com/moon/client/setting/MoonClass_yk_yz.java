package com.moon.client.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class MoonClass_yk_yz<T extends Enum<T> & MoonClass_ym> extends MoonClass_yk<Map<T, Boolean>> {
    Class<T> Pb;

    protected MoonClass_yk_yz(String name, Class<T> enumClass) {
        super(name, BooleanEnum_yn.MULTIPLE_CHOICE);
        this.Pb = enumClass;
        HashMap initialValues = new HashMap();

        for (Enum constant : (Enum[])enumClass.getEnumConstants()) {
            initialValues.put(constant, false);
        }

        this.d(initialValues);
    }

    public static <T extends Enum<T> & MoonClass_ym> MoonClass_yk_yz.Inner_a<T> c(String name, Class<T> enumClass) {
        return new MoonClass_yk_yz.Inner_a<>(name, enumClass);
    }

    public void a(T option) {
        HashMap previousMap = new HashMap<>(this.value());
        Map currentMap = this.value();
        Boolean currentState = (Boolean)currentMap.get(option);
        currentMap.put(option, !currentState);
        if (this.OO() != null) {
            this.OO().accept(previousMap, currentMap);
        }
    }

    public void a(T option, boolean enabled) {
        HashMap previousMap = new HashMap<>(this.value());
        Map currentMap = this.value();
        currentMap.put(option, enabled);
        if (this.OO() != null) {
            this.OO().accept(previousMap, currentMap);
        }
    }

    public boolean b(T option) {
        return this.value().get(option);
    }

    @Override
    public JsonObject yt() {
        JsonObject json = new JsonObject();
        JsonArray selectedArray = new JsonArray();
        json.addProperty("name", this.OL());
        this.value().forEach((option, enabled) -> {
            if (enabled) {
                selectedArray.add(option.name());
            }
        });
        json.add("value", selectedArray);
        return json;
    }

    @Override
    public void b(JsonObject json) {
        if (json.has("value")) {
            this.value().forEach((resetOption, option) -> this.a((T)resetOption, false));

            for (JsonElement element : json.get("value").getAsJsonArray()) {
                String optionName = element.getAsString();
                this.value().forEach((option2, ignoredState) -> {
                    if (option2.name().equals(optionName)) {
                        this.a((T)option2, true);
                    }
                });
            }
        }
    }

    public T[] yN() {
        return this.Pb.getEnumConstants();
    }

    public static class Inner_a<U extends Enum<U> & MoonClass_ym> {
        private final MoonClass_yk_yz<U> Pv;

        public Inner_a(String name, Class<U> enumClass) {
            this.Pv = new MoonClass_yk_yz<>(name, enumClass);
        }

        public MoonClass_yk_yz.Inner_a<U> a(String displayName, U... defaults) {
            this.Pv.displayName(displayName);

            for (Enum option : defaults) {
                this.Pv.a((U)option, true);
            }

            return this;
        }

        public MoonClass_yk_yz.Inner_a<U> l(BiConsumerImpl_yi<Map<U, Boolean>> changeListener) {
            this.Pv.OO(changeListener);
            return this;
        }

        public MoonClass_yk_yz.Inner_a<U> o(Supplier<Boolean> visibility) {
            this.Pv.OP(visibility);
            return this;
        }

        public MoonClass_yk_yz.Inner_a bF(String description) {
            this.Pv.OQ(description);
            return this;
        }

        public MoonClass_yk_yz<U> zi() {
            return this.Pv;
        }
    }
}
