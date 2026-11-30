package org.lwjgl.util;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

abstract class IntHashMap<K, V> {
    IntHashMap<K, V>.ShimB bAR;
    IntHashMap<K, V>.ShimC bAS;
    IntHashMap<K, V>.ShimE bAT;

    public static <K, V> boolean a(Map<K, V> map, Collection<?> collection) {
        for (Object item : collection) {
            if (!map.containsKey(item)) {
                return false;
            }
        }

        return true;
    }

    public static <K, V> boolean b(Map<K, V> map, Collection<?> collection) {
        int oldSize = map.size();

        for (Object item : collection) {
            map.remove(item);
        }

        return oldSize != map.size();
    }

    public static <K, V> boolean c(Map<K, V> map, Collection<?> collection) {
        int oldSize = map.size();
        map.keySet().removeIf(key -> !collection.contains(key));
        return oldSize != map.size();
    }

    public Object[] lx(int offset) {
        int count = this.aTA();
        Object[] result = new Object[count];

        for (int i = 0; i < count; i++) {
            result[i] = this.cM(i, offset);
        }

        return result;
    }

    public <T> T[] c(T[] array, int offset) {
        int count = this.aTA();
        if (array.length < count) {
            T[] allocatedArray = (T[])Array.newInstance(array.getClass().getComponentType(), count);
            array = allocatedArray;
        }

        for (int i = 0; i < count; i++) {
            array[i] = (T)this.cM(i, offset);
        }

        if (array.length > count) {
            array[count] = null;
        }

        return array;
    }

    public static <T> boolean a(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }

        if (obj instanceof Set otherSet) {
            try {
                return set.size() == otherSet.size() && set.containsAll(otherSet);
            } catch (NullPointerException | ClassCastException ignored) {
                return false;
            }
        } else {
            return false;
        }
    }

    public Set<Entry<K, V>> aTD() {
        if (this.bAR == null) {
            this.bAR = new IntHashMap.ShimB();
        }

        return this.bAR;
    }

    public Set<K> amk() {
        if (this.bAS == null) {
            this.bAS = new IntHashMap.ShimC();
        }

        return this.bAS;
    }

    public Collection<V> aTE() {
        if (this.bAT == null) {
            this.bAT = new IntHashMap.ShimE();
        }

        return this.bAT;
    }

    protected abstract int aTA();

    protected abstract Object cM(int index, int offset);

    protected abstract int M(Object key);

    protected abstract int N(Object value);

    protected abstract Map<K, V> aTB();

    protected abstract void f(K key, V value);

    protected abstract V g(int index, V value);

    protected abstract void lw(int index);

    protected abstract void aTC();

    final class ShimA<T> implements Iterator<T> {
        final int bAU;
        int bAw;
        int bAV;
        boolean bAW = false;

        ShimA(int offset) {
            this.bAU = offset;
            this.bAw = IntHashMap.this.aTA();
        }

        @Override
        public boolean hasNext() {
            return this.bAV < this.bAw;
        }

        @Override
        public T next() {
            Object res = IntHashMap.this.cM(this.bAV, this.bAU);
            this.bAV++;
            this.bAW = true;
            return (T)res;
        }

        @Override
        public void remove() {
            if (!this.bAW) {
                throw new IllegalStateException();
            }

            this.bAV--;
            this.bAw--;
            this.bAW = false;
            IntHashMap.this.lw(this.bAV);
        }
    }

    final class ShimB implements Set<Entry<K, V>> {
        public boolean add(Entry<K, V> entry) {
            throw new UnsupportedOperationException();
        }

        @Override
        public boolean addAll(Collection<? extends Entry<K, V>> collection) {
            int oldSize = IntHashMap.this.aTA();

            for (Entry entry : collection) {
                IntHashMap.this.f((K)entry.getKey(), (V)entry.getValue());
            }

            return oldSize != IntHashMap.this.aTA();
        }

        @Override
        public void clear() {
            IntHashMap.this.aTC();
        }

        @Override
        public boolean contains(Object obj) {
            if (obj instanceof Entry entry) {
                int index = IntHashMap.this.M(entry.getKey());
                if (index < 0) {
                    return false;
                }

                Object foundVal = IntHashMap.this.cM(index, 1);
                return DisplayUtil.g(foundVal, entry.getValue());
            } else {
                return false;
            }
        }

        @Override
        public boolean containsAll(Collection<?> collection) {
            for (Object item : collection) {
                if (!this.contains(item)) {
                    return false;
                }
            }

            return true;
        }

        @Override
        public boolean isEmpty() {
            return IntHashMap.this.aTA() == 0;
        }

        @Override
        public Iterator<Entry<K, V>> iterator() {
            return IntHashMap.this.new ShimD();
        }

        @Override
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override
        public boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override
        public boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override
        public int size() {
            return IntHashMap.this.aTA();
        }

        @Override
        public Object[] toArray() {
            throw new UnsupportedOperationException();
        }

        @Override
        public <T> T[] toArray(T[] array) {
            throw new UnsupportedOperationException();
        }

        @Override
        public boolean equals(Object obj) {
            return IntHashMap.a(this, obj);
        }

        @Override
        public int hashCode() {
            int result = 0;

            for (int i = IntHashMap.this.aTA() - 1; i >= 0; i--) {
                Object key = IntHashMap.this.cM(i, 0);
                Object value = IntHashMap.this.cM(i, 1);
                result += (key == null ? 0 : key.hashCode()) ^ (value == null ? 0 : value.hashCode());
            }

            return result;
        }
    }

    final class ShimC implements Set<K> {
        @Override
        public boolean add(K key) {
            throw new UnsupportedOperationException();
        }

        @Override
        public boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override
        public void clear() {
            IntHashMap.this.aTC();
        }

        @Override
        public boolean contains(Object obj) {
            return IntHashMap.this.M(obj) >= 0;
        }

        @Override
        public boolean containsAll(Collection<?> collection) {
            return IntHashMap.a(IntHashMap.this.aTB(), collection);
        }

        @Override
        public boolean isEmpty() {
            return IntHashMap.this.aTA() == 0;
        }

        @Override
        public Iterator<K> iterator() {
            return IntHashMap.this.new ShimA<>(0);
        }

        @Override
        public boolean remove(Object obj) {
            int index = IntHashMap.this.M(obj);
            if (index >= 0) {
                IntHashMap.this.lw(index);
                return true;
            } else {
                return false;
            }
        }

        @Override
        public boolean removeAll(Collection<?> collection) {
            return IntHashMap.b(IntHashMap.this.aTB(), collection);
        }

        @Override
        public boolean retainAll(Collection<?> collection) {
            return IntHashMap.c(IntHashMap.this.aTB(), collection);
        }

        @Override
        public int size() {
            return IntHashMap.this.aTA();
        }

        @Override
        public Object[] toArray() {
            return IntHashMap.this.lx(0);
        }

        @Override
        public <T> T[] toArray(T[] array) {
            return (T[])IntHashMap.this.c(array, 0);
        }

        @Override
        public boolean equals(Object obj) {
            return IntHashMap.a(this, obj);
        }

        @Override
        public int hashCode() {
            byte result = 0;

            for (int i = IntHashMap.this.aTA() - 1; i >= 0; i--) {
                Object key = IntHashMap.this.cM(i, 0);
                result += key == null ? 0 : key.hashCode();
            }

            return result;
        }
    }

    final class ShimD implements Iterator<Entry<K, V>>, Entry<K, V> {
        int bBa;
        int bAV;
        boolean bBb = false;

        ShimD() {
            this.bBa = IntHashMap.this.aTA() - 1;
            this.bAV = -1;
        }

        @Override
        public boolean hasNext() {
            return this.bAV < this.bBa;
        }

        public Entry<K, V> next() {
            this.bAV++;
            this.bBb = true;
            return this;
        }

        @Override
        public void remove() {
            if (!this.bBb) {
                throw new IllegalStateException();
            }

            IntHashMap.this.lw(this.bAV);
            this.bAV--;
            this.bBa--;
            this.bBb = false;
        }

        @Override
        public K getKey() {
            if (!this.bBb) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            } else {
                return (K)IntHashMap.this.cM(this.bAV, 0);
            }
        }

        @Override
        public V getValue() {
            if (!this.bBb) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            } else {
                return (V)IntHashMap.this.cM(this.bAV, 1);
            }
        }

        @Override
        public V setValue(V value) {
            if (!this.bBb) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            } else {
                return IntHashMap.this.g(this.bAV, (V)value);
            }
        }

        @Override
        public boolean equals(Object obj) {
            if (!this.bBb) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            } else {
                return !(obj instanceof Entry entry)
                    ? false
                    : DisplayUtil.g(entry.getKey(), IntHashMap.this.cM(this.bAV, 0)) && DisplayUtil.g(entry.getValue(), IntHashMap.this.cM(this.bAV, 1));
            }
        }

        @Override
        public int hashCode() {
            if (!this.bBb) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }

            Object result = IntHashMap.this.cM(this.bAV, 0);
            Object i = IntHashMap.this.cM(this.bAV, 1);
            return (result == null ? 0 : result.hashCode()) ^ (i == null ? 0 : i.hashCode());
        }

        @Override
        public String toString() {
            return this.getKey() + "=" + this.getValue();
        }
    }

    final class ShimE implements Collection<V> {
        @Override
        public boolean add(V key) {
            throw new UnsupportedOperationException();
        }

        @Override
        public boolean addAll(Collection<? extends V> collection) {
            throw new UnsupportedOperationException();
        }

        @Override
        public void clear() {
            IntHashMap.this.aTC();
        }

        @Override
        public boolean contains(Object obj) {
            return IntHashMap.this.N(obj) >= 0;
        }

        @Override
        public boolean containsAll(Collection<?> collection) {
            for (Object item : collection) {
                if (!this.contains(item)) {
                    return false;
                }
            }

            return true;
        }

        @Override
        public boolean isEmpty() {
            return IntHashMap.this.aTA() == 0;
        }

        @Override
        public Iterator<V> iterator() {
            return IntHashMap.this.new ShimA<>(1);
        }

        @Override
        public boolean remove(Object obj) {
            int index = IntHashMap.this.N(obj);
            if (index >= 0) {
                IntHashMap.this.lw(index);
                return true;
            } else {
                return false;
            }
        }

        @Override
        public boolean removeAll(Collection<?> collection) {
            int count = IntHashMap.this.aTA();
            boolean changed = false;

            for (int i = 0; i < count; i++) {
                Object cur = IntHashMap.this.cM(i, 1);
                if (collection.contains(cur)) {
                    IntHashMap.this.lw(i);
                    i--;
                    count--;
                    changed = true;
                }
            }

            return changed;
        }

        @Override
        public boolean retainAll(Collection<?> collection) {
            int count = IntHashMap.this.aTA();
            boolean changed = false;

            for (int i = 0; i < count; i++) {
                Object cur = IntHashMap.this.cM(i, 1);
                if (!collection.contains(cur)) {
                    IntHashMap.this.lw(i);
                    i--;
                    count--;
                    changed = true;
                }
            }

            return changed;
        }

        @Override
        public int size() {
            return IntHashMap.this.aTA();
        }

        @Override
        public Object[] toArray() {
            return IntHashMap.this.lx(1);
        }

        @Override
        public <T> T[] toArray(T[] array) {
            return (T[])IntHashMap.this.c(array, 1);
        }
    }
}
