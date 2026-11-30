package net.minecraft.util;

import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.AbstractSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ClassInheritanceMultiMap<T> extends AbstractSet<T> {
    private static final Set<Class<?>> field_181158_a = Sets.newHashSet();
    private final Map<Class<?>, List<T>> map = Maps.newHashMap();
    private final Set<Class<?>> knownKeys = Sets.newIdentityHashSet();
    private final Class<T> baseClass;
    private final List<T> values = Lists.newArrayList();

    public ClassInheritanceMultiMap(Class<T> baseClassIn) {
        this.baseClass = baseClassIn;
        this.knownKeys.add(baseClassIn);
        this.map.put(baseClassIn, this.values);

        for (Class oclass : field_181158_a) {
            this.createLookup(oclass);
        }
    }

    protected void createLookup(Class<?> clazz) {
        field_181158_a.add(clazz);

        for (Object object : this.values) {
            if (clazz.isAssignableFrom(object.getClass())) {
                this.addForClass((T)object, clazz);
            }
        }

        this.knownKeys.add(clazz);
    }

    protected Class<?> initializeClassLookup(Class<?> clazz) {
        if (this.baseClass.isAssignableFrom(clazz)) {
            if (!this.knownKeys.contains(clazz)) {
                this.createLookup(clazz);
            }

            return clazz;
        } else {
            throw new IllegalArgumentException("Don't know how to search for " + clazz);
        }
    }

    @Override
    public boolean add(T p_add_1_) {
        for (Class oclass : this.knownKeys) {
            if (oclass.isAssignableFrom(p_add_1_.getClass())) {
                this.addForClass((T)p_add_1_, oclass);
            }
        }

        return true;
    }

    private void addForClass(T value, Class<?> parentClass) {
        List list = this.map.get(parentClass);
        if (list == null) {
            this.map.put(parentClass, Lists.newArrayList((T[])(new Object[]{value})));
        } else {
            list.add(value);
        }
    }

    @Override
    public boolean remove(Object p_remove_1_) {
        Object object = p_remove_1_;
        boolean flag = false;

        for (Class oclass : this.knownKeys) {
            if (oclass.isAssignableFrom(object.getClass())) {
                List list = this.map.get(oclass);
                if (list != null && list.remove(object)) {
                    flag = true;
                }
            }
        }

        return flag;
    }

    @Override
    public boolean contains(Object p_contains_1_) {
        return Iterators.contains(this.getByClass(p_contains_1_.getClass()).iterator(), p_contains_1_);
    }

    public <S> Iterable<S> getByClass(Class<S> clazz) {
        return () -> {
            List list = this.map.get(this.initializeClassLookup(clazz));
            if (list == null) {
                return Collections.emptyIterator();
            }

            Iterator iterator = list.iterator();
            return Iterators.filter(iterator, clazz);
        };
    }

    @Override
    public Iterator<T> iterator() {
        return this.values.isEmpty() ? Collections.emptyIterator() : Iterators.unmodifiableIterator(this.values.iterator());
    }

    @Override
    public int size() {
        return this.values.size();
    }
}
