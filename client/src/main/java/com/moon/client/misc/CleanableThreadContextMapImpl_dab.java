package com.moon.client.misc;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.logging.log4j.spi.CleanableThreadContextMap;
import org.apache.logging.log4j.util.SortedArrayStringMap;
import org.apache.logging.log4j.util.StringMap;
import org.tinylog.provider.ContextProvider;
import org.tinylog.provider.ProviderRegistry;

public class CleanableThreadContextMapImpl_dab implements CleanableThreadContextMap {
    private static final ContextProvider bGj = ProviderRegistry.getLoggingProvider().getContextProvider();
    private static final StringMap bGk = new SortedArrayStringMap(1);

    @Override
    public void removeAll(Iterable<String> keys) {
        for (String key : keys) {
            bGj.remove(key);
        }
    }

    @Override
    public void putAll(Map<String, String> map) {
        for (Entry entry : map.entrySet()) {
            bGj.put((String)entry.getKey(), entry.getValue());
        }
    }

    @Override
    public StringMap getReadOnlyContextData() {
        Map copy = this.getCopy();
        if (copy.isEmpty()) {
            return bGk;
        }

        SortedArrayStringMap stringMap = new SortedArrayStringMap();

        for (Entry entry : (Iterable<Entry>)(Object)copy.entrySet()) {
            stringMap.putValue((String)entry.getKey(), entry.getValue());
        }

        return stringMap;
    }

    @Override
    public void clear() {
        bGj.clear();
    }

    @Override
    public boolean containsKey(String key) {
        return bGj.get(key) != null;
    }

    @Override
    public String get(String key) {
        return bGj.get(key);
    }

    @Override
    public Map<String, String> getCopy() {
        Map mapping = bGj.getMapping();
        return mapping == null ? new HashMap<>() : new HashMap<>(mapping);
    }

    @Override
    public Map<String, String> getImmutableMapOrNull() {
        Map mapping = bGj.getMapping();
        return mapping == null ? null : new HashMap<>(mapping);
    }

    @Override
    public boolean isEmpty() {
        return bGj.getMapping().isEmpty();
    }

    @Override
    public void put(String key, String value) {
        bGj.put(key, value);
    }

    @Override
    public void remove(String key) {
        bGj.remove(key);
    }

    static {
        bGk.freeze();
    }
}
