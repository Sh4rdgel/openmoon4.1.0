package com.moon.client.misc;

import java.util.ArrayList;

public class MoonClass_cyy {
    private ArrayList bsd = null;
    private int bse = 0;
    private float bsf = 1.0F;
    private int bsg = 0;

    public MoonClass_cyy() {
        this(10, 0.75F);
    }

    public MoonClass_cyy(int initialCapacity) {
        this(initialCapacity, 0.75F);
    }

    public MoonClass_cyy(int initialCapacity, float loadFactor) {
        this.bsd = new ArrayList(initialCapacity);
        this.bse = initialCapacity;
        this.bsf = loadFactor;
    }

    public void d(int index, Object element) {
        if (element != null) {
            this.bsg++;
        }

        this.bsd.add(index, element);
    }

    public boolean add(Object element) {
        if (element != null) {
            this.bsg++;
        }

        return this.bsd.add(element);
    }

    public Object e(int index, Object element) {
        Object previous = this.bsd.set(index, element);
        if (element != previous) {
            if (previous == null) {
                this.bsg++;
            }

            if (element == null) {
                this.bsg--;
            }
        }

        return previous;
    }

    public Object kE(int index) {
        Object removed = this.bsd.remove(index);
        if (removed != null) {
            this.bsg--;
        }

        return removed;
    }

    public void clear() {
        this.bsd.clear();
        this.bsg = 0;
    }

    public void aQs() {
        if (this.bsg <= 0 && this.bsd.size() == 0) {
            this.clear();
        } else if (this.bsd.size() > this.bse) {
            float occupancy = (float)this.bsg / this.bsd.size();
            if (occupancy <= this.bsf) {
                int writeIndex = 0;

                for (int readIndex = 0; readIndex < this.bsd.size(); readIndex++) {
                    Object element = this.bsd.get(readIndex);
                    if (element != null) {
                        if (readIndex != writeIndex) {
                            this.bsd.set(writeIndex, element);
                        }

                        writeIndex++;
                    }
                }

                if (this.bsd.size() > writeIndex) {
                    this.bsd.subList(writeIndex, this.bsd.size()).clear();
                }
            }
        }
    }

    public boolean contains(Object element) {
        return this.bsd.contains(element);
    }

    public Object kF(int index) {
        return this.bsd.get(index);
    }

    public boolean isEmpty() {
        return this.bsd.isEmpty();
    }

    public int size() {
        return this.bsd.size();
    }

    public int aQt() {
        return this.bsg;
    }
}
