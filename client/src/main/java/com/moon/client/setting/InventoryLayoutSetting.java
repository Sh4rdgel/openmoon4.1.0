package com.moon.client.setting;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moon.client.target.SwordEnum_ze;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Supplier;
import lombok.Generated;

public class InventoryLayoutSetting extends MoonClass_yk<SwordEnum_ze[]> {
    public static final int Pk = 36;
    public static final int Pl = 9;

    private InventoryLayoutSetting(
        String id, String displayName, Map<Integer, SwordEnum_ze> defaultSlots, BiConsumerImpl_yi<SwordEnum_ze[]> onChange, Supplier<Boolean> visibility, String tooltip
    ) {
        super(id, BooleanEnum_yn.INVENTORY_LAYOUT);
        this.displayName(displayName);
        SwordEnum_ze[] slots = new SwordEnum_ze[36];
        defaultSlots.forEach((slotIndex, itemType) -> slots[slotIndex] = itemType);
        this.d(slots);
        this.OO(onChange);
        if (visibility != null) {
            this.OP(visibility);
        }

        this.OQ(tooltip);
    }

    public SwordEnum_ze aB(int slot) {
        return slot >= 0 && slot < 36 ? this.value()[slot] : null;
    }

    public void a(int slot, SwordEnum_ze itemType) {
        if (slot >= 0 && slot < 36) {
            SwordEnum_ze[] slots = (SwordEnum_ze[])this.value().clone();
            if (itemType != null && itemType.unique()) {
                for (int i = 0; i < 36; i++) {
                    if (slots[i] == itemType) {
                        slots[i] = null;
                    }
                }
            }

            slots[slot] = itemType;
            this.d(slots);
        }
    }

    public void aC(int slot) {
        this.a(slot, null);
    }

    public void swap(int firstSlot, int secondSlot) {
        if (firstSlot >= 0 && firstSlot < 36 && secondSlot >= 0 && secondSlot < 36 && firstSlot != secondSlot) {
            SwordEnum_ze[] slots = (SwordEnum_ze[])this.value().clone();
            SwordEnum_ze temp = slots[firstSlot];
            slots[firstSlot] = slots[secondSlot];
            slots[secondSlot] = temp;
            this.d(slots);
        }
    }

    public boolean a(SwordEnum_ze itemType) {
        return this.b(itemType) != -1;
    }

    public int b(SwordEnum_ze itemType) {
        SwordEnum_ze[] slots = this.value();

        for (int i = 0; i < 36; i++) {
            if (slots[i] == itemType) {
                return i;
            }
        }

        return -1;
    }

    public int c(SwordEnum_ze itemType) {
        SwordEnum_ze[] slots = this.value();

        for (int i = 0; i < 9; i++) {
            if (slots[i] == itemType) {
                return i;
            }
        }

        return -1;
    }

    public int yZ() {
        SwordEnum_ze[] slots = this.value();

        for (int i = 0; i < 9; i++) {
            if (slots[i] == null) {
                return i;
            }
        }

        return -1;
    }

    public List<Integer> d(SwordEnum_ze itemType) {
        ArrayList matchingSlots = new ArrayList();
        SwordEnum_ze[] slots = this.value();

        for (int i = 0; i < 36; i++) {
            if (slots[i] == itemType) {
                matchingSlots.add(i);
            }
        }

        return matchingSlots;
    }

    @Override
    public JsonObject yt() {
        JsonObject json = new JsonObject();
        json.addProperty("name", this.OL());
        JsonArray array = new JsonArray();

        for (SwordEnum_ze itemType : this.value()) {
            array.add(itemType == null ? "" : itemType.name());
        }

        json.add("value", array);
        return json;
    }

    @Override
    public void b(JsonObject json) {
        if (json.has("value") && json.get("value").isJsonArray()) {
            JsonArray array = json.getAsJsonArray("value");
            SwordEnum_ze[] slots = new SwordEnum_ze[36];

            for (int i = 0; i < Math.min(36, array.size()); i++) {
                JsonElement element = array.get(i);
                if (element.isJsonPrimitive()) {
                    String typeName = element.getAsString();

                    for (SwordEnum_ze enumValue : SwordEnum_ze.VALUES) {
                        if (enumValue.name().equals(typeName)) {
                            slots[i] = enumValue;
                            break;
                        }
                    }
                }
            }

            this.d(slots);
        }
    }

    @Generated
    public static InventoryLayoutSetting.InventoryLayoutSettingBuilder builder() {
        return new InventoryLayoutSetting.InventoryLayoutSettingBuilder();
    }

    @NoArgsConstructor(access = AccessLevel.PACKAGE)
    @ToString(doNotUseGetters = true)
    @Generated
    public static class InventoryLayoutSettingBuilder {
        @Accessors(fluent = true)
        @Setter
        @Generated
        private String id;
        @Accessors(fluent = true)
        @Setter
        @Generated
        private String displayName;
        @ToString.Exclude
        @Generated
        private ArrayList<Integer> Pm;
        @ToString.Exclude
        @Generated
        private ArrayList<SwordEnum_ze> Pn;
        @Accessors(fluent = true)
        @Setter
        @Generated
        private BiConsumerImpl_yi<SwordEnum_ze[]> onChange;
        @Accessors(fluent = true)
        @Setter
        @Generated
        private Supplier<Boolean> visibility;
        @Accessors(fluent = true)
        @Setter
        @Generated
        private String tooltip;

        @Generated
        public InventoryLayoutSetting.InventoryLayoutSettingBuilder a(Integer slot, SwordEnum_ze itemType) {
            if (this.Pm == null) {
                this.Pm = new ArrayList<>();
                this.Pn = new ArrayList<>();
            }

            this.Pm.add(slot);
            this.Pn.add(itemType);
            return this;
        }

        @Generated
        public InventoryLayoutSetting.InventoryLayoutSettingBuilder e(Map<? extends Integer, ? extends SwordEnum_ze> slots) {
            if (slots == null) {
                throw new NullPointerException("slots cannot be null");
            }

            if (this.Pm == null) {
                this.Pm = new ArrayList<>();
                this.Pn = new ArrayList<>();
            }

            for (Entry entry : slots.entrySet()) {
                this.Pm.add((Integer)entry.getKey());
                this.Pn.add((SwordEnum_ze)entry.getValue());
            }

            return this;
        }

        @Generated
        public InventoryLayoutSetting.InventoryLayoutSettingBuilder zb() {
            if (this.Pm != null) {
                this.Pm.clear();
                this.Pn.clear();
            }

            return this;
        }

        @Generated
        public InventoryLayoutSetting build() {
            return new InventoryLayoutSetting(this.id, this.displayName, switch (this.Pm == null ? 0 : this.Pm.size()) {
                case 0 -> Collections.emptyMap();
                case 1 -> Collections.singletonMap(this.Pm.get(0), this.Pn.get(0));
                default -> {
                    LinkedHashMap slotsMap = new LinkedHashMap(this.Pm.size() < 1073741824 ? 1 + this.Pm.size() + (this.Pm.size() - 3) / 3 : Integer.MAX_VALUE);

                    for (int i = 0; i < this.Pm.size(); i++) {
                        slotsMap.put(this.Pm.get(i), this.Pn.get(i));
                    }

                    yield Collections.unmodifiableMap(slotsMap);
                }
            }, this.onChange, this.visibility, this.tooltip);
        }

    }
}
