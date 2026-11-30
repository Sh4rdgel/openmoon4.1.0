package net.minecraft.util;

public class RegistryDefaulted<K, V> extends RegistrySimple<K, V> {
    private final V defaultObject;

    public RegistryDefaulted(V defaultObjectIn) {
        this.defaultObject = (V)defaultObjectIn;
    }

    @Override
    public V getObject(K name) {
        Object value = super.getObject((K)name);
        return (V)(value == null ? this.defaultObject : value);
    }
}
