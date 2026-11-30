package net.minecraft.util;

import org.apache.commons.lang3.Validate;

public class RegistryNamespacedDefaultedByKey<K, V> extends RegistryNamespaced<K, V> {
    private final K defaultValueKey;
    private V defaultValue;

    public RegistryNamespacedDefaultedByKey(K defaultValueKeyIn) {
        this.defaultValueKey = (K)defaultValueKeyIn;
    }

    @Override
    public void register(int id, K key, V value) {
        if (this.defaultValueKey.equals(key)) {
            this.defaultValue = (V)value;
        }

        super.register(id, (K)key, (V)value);
    }

    public void validateKey() {
        Validate.notNull(this.defaultValueKey);
    }

    @Override
    public V getObject(K name) {
        Object value = super.getObject((K)name);
        return (V)(value == null ? this.defaultValue : value);
    }

    @Override
    public V getObjectById(int id) {
        Object value = super.getObjectById(id);
        return (V)(value == null ? this.defaultValue : value);
    }
}
