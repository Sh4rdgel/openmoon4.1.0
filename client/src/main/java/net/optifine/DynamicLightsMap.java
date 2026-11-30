package net.optifine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DynamicLightsMap {
    private final Map<Integer, DynamicLight> map = new HashMap<>();
    private final List<DynamicLight> list = new ArrayList<>();
    private boolean dirty = false;

    public DynamicLight put(int key, DynamicLight value) {
        DynamicLight var3 = this.map.put(key, value);
        this.setDirty();
        return var3;
    }

    public DynamicLight get(int var1) {
        return this.map.get(var1);
    }

    public int size() {
        return this.map.size();
    }

    public DynamicLight remove(int var1) {
        DynamicLight var2 = this.map.remove(var1);
        if (var2 != null) {
            this.setDirty();
        }

        return var2;
    }

    public void clear() {
        this.map.clear();
        this.list.clear();
        this.setDirty();
    }

    private void setDirty() {
        this.dirty = true;
    }

    public List<DynamicLight> valueList() {
        if (this.dirty) {
            this.list.clear();
            this.list.addAll(this.map.values());
            this.dirty = false;
        }

        return this.list;
    }
}
