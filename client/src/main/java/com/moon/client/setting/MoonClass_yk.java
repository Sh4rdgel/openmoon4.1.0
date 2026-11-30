package com.moon.client.setting;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.gson.JsonObject;
import java.util.function.Supplier;
import org.jetbrains.annotations.Nullable;

public abstract class MoonClass_yk<T> {
    @Accessors(fluent = true)
    @Getter
    private final String OL;
    @Accessors(fluent = true)
    @Getter
    private T value;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private String displayName;
    @Accessors(fluent = true)
    @Getter
    private final BooleanEnum_yn OM;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private BiConsumerImpl_yi<T> OO;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private Supplier<Boolean> OP;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @Nullable
    private String OQ;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean OS;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_yk_yu OT;

    protected MoonClass_yk(String id, BooleanEnum_yn type) {
        this.OL = id;
        this.OM = type;
        this.OP = () -> true;
    }

    public void d(T newValue) {
        Object oldValue = this.value;
        this.value = (T)newValue;
        if (this.OO != null) {
            this.OO.accept((T)oldValue, (T)newValue);
        }
    }

    public boolean qL() {
        return this.OS && !this.OT.qL() ? false : this.OP.get();
    }

    public abstract JsonObject yt();

    public abstract void b(JsonObject json);
}
