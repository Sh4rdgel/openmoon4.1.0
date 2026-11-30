package org.lwjgl.util;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public final class FastIntMap<K, V> implements Map<K, V> {
    private static final boolean bAk = false;
    private static final String bAl = "ArrayMap";
    private static final int bAm = 4;
    private static final int bAn = 10;
    static final int[] bAo = new int[0];
    public static final FastIntMap bAp = new FastIntMap(true);
    static Object[] bAq;
    static int bAr;
    static Object[] bAs;
    static int bAt;
    int[] bAu;
    Object[] bAv;
    int bAw;
    IntHashMap<K, V> bAx;

    int c(Object key, int hash) {
        int count = this.bAw;
        if (count == 0) {
            return -1;
        }

        int index = EventQueue.d(this.bAu, count, hash);
        if (index < 0) {
            return index;
        }

        if (key.equals(this.bAv[index << 1])) {
            return index;
        }

        int end;
        for (end = index + 1; end < count && this.bAu[end] == hash; end++) {
            if (key.equals(this.bAv[end << 1])) {
                return end;
            }
        }

        for (int prevIndex = index - 1; prevIndex >= 0 && this.bAu[prevIndex] == hash; prevIndex--) {
            if (key.equals(this.bAv[prevIndex << 1])) {
                return prevIndex;
            }
        }

        return ~end;
    }

    int aTx() {
        int count = this.bAw;
        if (count == 0) {
            return -1;
        }

        int index = EventQueue.d(this.bAu, count, 0);
        if (index < 0) {
            return index;
        }

        if (null == this.bAv[index << 1]) {
            return index;
        }

        int end;
        for (end = index + 1; end < count && this.bAu[end] == 0; end++) {
            if (null == this.bAv[end << 1]) {
                return end;
            }
        }

        for (int prevIndex = index - 1; prevIndex >= 0 && this.bAu[prevIndex] == 0; prevIndex--) {
            if (null == this.bAv[prevIndex << 1]) {
                return prevIndex;
            }
        }

        return ~end;
    }

    private void lr(int size) {
        if (this.bAu == bAo) {
            throw new UnsupportedOperationException("ArrayMap is immutable");
        }

        if (size == 8) {
            synchronized (FastIntMap.class) {
                if (bAs != null) {
                    Object[] cachedArray8 = bAs;
                    this.bAv = cachedArray8;
                    bAs = (Object[])cachedArray8[0];
                    this.bAu = (int[])cachedArray8[1];
                    cachedArray8[0] = cachedArray8[1] = null;
                    bAt--;
                    return;
                }
            }
        } else if (size == 4) {
            synchronized (FastIntMap.class) {
                if (bAq != null) {
                    Object[] cachedArray4 = bAq;
                    this.bAv = cachedArray4;
                    bAq = (Object[])cachedArray4[0];
                    this.bAu = (int[])cachedArray4[1];
                    cachedArray4[0] = cachedArray4[1] = null;
                    bAr--;
                    return;
                }
            }
        }

        this.bAu = new int[size];
        this.bAv = new Object[size << 1];
    }

    private static void a(int[] hashes, Object[] array, int size) {
        if (hashes.length == 8) {
            synchronized (FastIntMap.class) {
                if (bAt < 10) {
                    array[0] = bAs;
                    array[1] = hashes;

                    for (int i = (size << 1) - 1; i >= 2; i--) {
                        array[i] = null;
                    }

                    bAs = array;
                    bAt++;
                }
            }
        } else if (hashes.length == 4) {
            synchronized (FastIntMap.class) {
                if (bAr < 10) {
                    array[0] = bAq;
                    array[1] = hashes;

                    for (int index = (size << 1) - 1; index >= 2; index--) {
                        array[index] = null;
                    }

                    bAq = array;
                    bAr++;
                }
            }
        }
    }

    public FastIntMap() {
        this.bAu = MappedObject.bAL;
        this.bAv = MappedObject.bAN;
        this.bAw = 0;
    }

    public FastIntMap(int capacity) {
        if (capacity == 0) {
            this.bAu = MappedObject.bAL;
            this.bAv = MappedObject.bAN;
        } else {
            this.lr(capacity);
        }

        this.bAw = 0;
    }

    private FastIntMap(boolean immutable) {
        this.bAu = immutable ? bAo : MappedObject.bAL;
        this.bAv = MappedObject.bAN;
        this.bAw = 0;
    }

    public FastIntMap(FastIntMap<K, V> map) {
        this();
        if (map != null) {
            this.a(map);
        }
    }

    @Override
    public void clear() {
        if (this.bAw > 0) {
            a(this.bAu, this.bAv, this.bAw);
            this.bAu = MappedObject.bAL;
            this.bAv = MappedObject.bAN;
            this.bAw = 0;
        }
    }

    public void aTy() {
        if (this.bAw > 0) {
            int len = this.bAw << 1;
            Object[] array = this.bAv;

            for (int i = 0; i < len; i++) {
                array[i] = null;
            }

            this.bAw = 0;
        }
    }

    public void ls(int minimumCapacity) {
        if (this.bAu.length < minimumCapacity) {
            int[] oldHashes = this.bAu;
            Object[] oldArray = this.bAv;
            this.lr(minimumCapacity);
            if (this.bAw > 0) {
                System.arraycopy(oldHashes, 0, this.bAu, 0, this.bAw);
                System.arraycopy(oldArray, 0, this.bAv, 0, this.bAw << 1);
            }

            a(oldHashes, oldArray, this.bAw);
        }
    }

    @Override
    public boolean containsKey(Object key) {
        return this.K(key) >= 0;
    }

    public int K(Object key) {
        return key == null ? this.aTx() : this.c(key, key.hashCode());
    }

    int L(Object value) {
        int limit = this.bAw * 2;
        Object[] array = this.bAv;
        if (value == null) {
            for (int nullScanIndex = 1; nullScanIndex < limit; nullScanIndex += 2) {
                if (array[nullScanIndex] == null) {
                    return nullScanIndex >> 1;
                }
            }
        } else {
            for (int valueScanIndex = 1; valueScanIndex < limit; valueScanIndex += 2) {
                if (value.equals(array[valueScanIndex])) {
                    return valueScanIndex >> 1;
                }
            }
        }

        return -1;
    }

    @Override
    public boolean containsValue(Object value) {
        return this.L(value) >= 0;
    }

    @Override
    public V get(Object key) {
        int index = this.K(key);
        return (V)(index >= 0 ? this.bAv[(index << 1) + 1] : null);
    }

    public K lt(int index) {
        return (K)this.bAv[index << 1];
    }

    public V lu(int index) {
        return (V)this.bAv[(index << 1) + 1];
    }

    public V f(int index, V value) {
        index = (index << 1) + 1;
        Object old = this.bAv[index];
        this.bAv[index] = value;
        return (V)old;
    }

    @Override
    public boolean isEmpty() {
        return this.bAw <= 0;
    }

    @Override
    public V put(K key, V value) {
        int hash;
        int index;
        if (key == null) {
            hash = 0;
            index = this.aTx();
        } else {
            hash = key.hashCode();
            index = this.c(key, hash);
        }

        if (index >= 0) {
            index = (index << 1) + 1;
            Object oldValue = this.bAv[index];
            this.bAv[index] = value;
            return (V)oldValue;
        }

        index = ~index;
        if (this.bAw >= this.bAu.length) {
            int newSize = this.bAw >= 8 ? this.bAw + (this.bAw >> 1) : (this.bAw >= 4 ? 8 : 4);
            int[] oldHashes = this.bAu;
            Object[] oldArray = this.bAv;
            this.lr(newSize);
            if (this.bAu.length > 0) {
                System.arraycopy(oldHashes, 0, this.bAu, 0, oldHashes.length);
                System.arraycopy(oldArray, 0, this.bAv, 0, oldArray.length);
            }

            a(oldHashes, oldArray, this.bAw);
        }

        if (index < this.bAw) {
            System.arraycopy(this.bAu, index, this.bAu, index + 1, this.bAw - index);
            System.arraycopy(this.bAv, index << 1, this.bAv, index + 1 << 1, this.bAw - index << 1);
        }

        this.bAu[index] = hash;
        this.bAv[index << 1] = key;
        this.bAv[(index << 1) + 1] = value;
        this.bAw++;
        return null;
    }

    public void e(K key, V value) {
        int index = this.bAw;
        int hash = key == null ? 0 : key.hashCode();
        if (index >= this.bAu.length) {
            throw new IllegalStateException("Array is full");
        }

        if (index > 0 && this.bAu[index - 1] > hash) {
            RuntimeException trace = new RuntimeException("here");
            trace.fillInStackTrace();
            System.out.println("New hash " + hash + " is before end of array hash " + this.bAu[index - 1] + " at index " + index + " key " + key);
            trace.printStackTrace();
            this.put((K)key, (V)value);
        } else {
            this.bAw = index + 1;
            this.bAu[index] = hash;
            index <<= 1;
            this.bAv[index] = key;
            this.bAv[index + 1] = value;
        }
    }

    public void ayz() {
        int count = this.bAw;
        if (count > 1) {
            int prevHash = this.bAu[0];
            int prevStart = 0;

            for (int i = 1; i < count; i++) {
                int curHash = this.bAu[i];
                if (curHash != prevHash) {
                    prevHash = curHash;
                    prevStart = i;
                } else {
                    Object key = this.bAv[i << 1];

                    for (int j = i - 1; j >= prevStart; j--) {
                        Object otherKey = this.bAv[j << 1];
                        if (key == otherKey) {
                            throw new IllegalArgumentException("Duplicate key in ArrayMap: " + key);
                        }

                        if (key != null && key.equals(otherKey)) {
                            throw new IllegalArgumentException("Duplicate key in ArrayMap: " + key);
                        }
                    }
                }
            }
        }
    }

    public void a(FastIntMap<? extends K, ? extends V> array) {
        int count = array.bAw;
        this.ls(this.bAw + count);
        if (this.bAw == 0) {
            if (count > 0) {
                System.arraycopy(array.bAu, 0, this.bAu, 0, count);
                System.arraycopy(array.bAv, 0, this.bAv, 0, count << 1);
                this.bAw = count;
            }
        } else {
            for (int i = 0; i < count; i++) {
                this.put((K)array.lt(i), (V)array.lu(i));
            }
        }
    }

    @Override
    public V remove(Object key) {
        int index = this.K(key);
        return index >= 0 ? this.lv(index) : null;
    }

    public V lv(int index) {
        Object old = this.bAv[(index << 1) + 1];
        if (this.bAw <= 1) {
            a(this.bAu, this.bAv, this.bAw);
            this.bAu = MappedObject.bAL;
            this.bAv = MappedObject.bAN;
            this.bAw = 0;
        } else if (this.bAu.length > 8 && this.bAw < this.bAu.length / 3) {
            int newSize = this.bAw > 8 ? this.bAw + (this.bAw >> 1) : 8;
            int[] oldHashes = this.bAu;
            Object[] oldArray = this.bAv;
            this.lr(newSize);
            this.bAw--;
            if (index > 0) {
                System.arraycopy(oldHashes, 0, this.bAu, 0, index);
                System.arraycopy(oldArray, 0, this.bAv, 0, index << 1);
            }

            if (index < this.bAw) {
                System.arraycopy(oldHashes, index + 1, this.bAu, index, this.bAw - index);
                System.arraycopy(oldArray, index + 1 << 1, this.bAv, index << 1, this.bAw - index << 1);
            }
        } else {
            this.bAw--;
            if (index < this.bAw) {
                System.arraycopy(this.bAu, index + 1, this.bAu, index, this.bAw - index);
                System.arraycopy(this.bAv, index + 1 << 1, this.bAv, index << 1, this.bAw - index << 1);
            }

            this.bAv[this.bAw << 1] = null;
            this.bAv[(this.bAw << 1) + 1] = null;
        }

        return (V)old;
    }

    @Override
    public int size() {
        return this.bAw;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        } else if (!(obj instanceof Map map)) {
            return false;
        } else {
            if (this.size() != map.size()) {
                return false;
            }

            try {
                for (int i = 0; i < this.bAw; i++) {
                    Object key = this.lt(i);
                    Object mine = this.lu(i);
                    Object theirs = map.get(key);
                    if (mine == null) {
                        if (theirs != null || !map.containsKey(key)) {
                            return false;
                        }
                    } else if (!mine.equals(theirs)) {
                        return false;
                    }
                }

                return true;
            } catch (NullPointerException | ClassCastException ignored) {
                return false;
            }
        }
    }

    @Override
    public int hashCode() {
        int[] hashes = this.bAu;
        Object[] array = this.bAv;
        int result = 0;
        int i = 0;
        byte valueIndex = 1;

        for (int count = this.bAw; i < count; valueIndex += 2) {
            Object value = array[valueIndex];
            result += hashes[i] ^ (value == null ? 0 : value.hashCode());
            i++;
        }

        return result;
    }

    @Override
    public String toString() {
        if (this.isEmpty()) {
            return "{}";
        }

        StringBuilder buffer = new StringBuilder(this.bAw * 28);
        buffer.append('{');

        for (int i = 0; i < this.bAw; i++) {
            if (i > 0) {
                buffer.append(", ");
            }

            Object key = this.lt(i);
            if (key != this) {
                buffer.append(key);
            } else {
                buffer.append("(this Map)");
            }

            buffer.append('=');
            Object value = this.lu(i);
            if (value != this) {
                buffer.append(value);
            } else {
                buffer.append("(this Map)");
            }
        }

        buffer.append('}');
        return buffer.toString();
    }

    private IntHashMap<K, V> aTz() {
        if (this.bAx == null) {
            this.bAx = new IntHashMap<K, V>() {
                @Override
                protected int aTA() {
                    return FastIntMap.this.bAw;
                }

                @Override
                protected Object cM(int index, int offset) {
                    return FastIntMap.this.bAv[(index << 1) + offset];
                }

                @Override
                protected int M(Object key) {
                    return FastIntMap.this.K(key);
                }

                @Override
                protected int N(Object value) {
                    return FastIntMap.this.L(value);
                }

                @Override
                protected Map<K, V> aTB() {
                    return FastIntMap.this;
                }

                @Override
                protected void f(K key, V value) {
                    FastIntMap.this.put(key, value);
                }

                @Override
                protected V g(int index, V value) {
                    return (V)FastIntMap.this.f(index, value);
                }

                @Override
                protected void lw(int index) {
                    FastIntMap.this.lv(index);
                }

                @Override
                protected void aTC() {
                    FastIntMap.this.clear();
                }
            };
        }

        return this.bAx;
    }

    public boolean containsAll(Collection<?> collection) {
        return IntHashMap.a(this, collection);
    }

    @Override
    public void putAll(Map<? extends K, ? extends V> map) {
        this.ls(this.bAw + map.size());

        for (Entry entry : map.entrySet()) {
            this.put((K)entry.getKey(), (V)entry.getValue());
        }
    }

    public boolean removeAll(Collection<?> collection) {
        return IntHashMap.b(this, collection);
    }

    public boolean retainAll(Collection<?> collection) {
        return IntHashMap.c(this, collection);
    }

    @Override
    public Set<Entry<K, V>> entrySet() {
        return this.aTz().aTD();
    }

    @Override
    public Set<K> keySet() {
        return this.aTz().amk();
    }

    @Override
    public Collection<V> values() {
        return this.aTz().aTE();
    }
}
