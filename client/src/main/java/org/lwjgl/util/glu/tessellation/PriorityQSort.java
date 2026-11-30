package org.lwjgl.util.glu.tessellation;

class PriorityQSort extends PriorityQ {
    PriorityQHeap heap;
    Object[] keys;
    int[] order;
    int size;
    int max;
    boolean initialized;
    PriorityQ.Leq leq;

    PriorityQSort(PriorityQ.Leq comparator) {
        this.heap = new PriorityQHeap(comparator);
        this.keys = new Object[32];
        this.size = 0;
        this.max = 32;
        this.initialized = false;
        this.leq = comparator;
    }

    @Override
    void pqDeletePriorityQ() {
        if (this.heap != null) {
            this.heap.pqDeletePriorityQ();
        }

        this.order = null;
        this.keys = null;
    }

    private static boolean LT(PriorityQ.Leq comparator, Object x, Object y) {
        return !PriorityQHeap.LEQ(comparator, y, x);
    }

    private static boolean GT(PriorityQ.Leq comparator, Object x, Object y) {
        return !PriorityQHeap.LEQ(comparator, x, y);
    }

    private static void Swap(int[] array, int a, int b) {
        int tmp = array[a];
        array[a] = array[b];
        array[b] = tmp;
    }

    @Override
    boolean pqInit() {
        PriorityQSort.Stack[] stack = new PriorityQSort.Stack[50];

        for (int k = 0; k < stack.length; k++) {
            stack[k] = new PriorityQSort.Stack();
        }

        int top = 0;
        int seed = 2016473283;
        this.order = new int[this.size + 1];
        int p = 0;
        int r = this.size - 1;
        int piv = 0;

        for (int index = p; index <= r; index++) {
            this.order[index] = piv++;
        }

        stack[top].p = p;
        stack[top].r = r;
        top++;

        while (--top >= 0) {
            p = stack[top].p;
            r = stack[top].r;

            label46:
            while (r > p + 10) {
                seed = Math.abs(seed * 1539415821 + 1);
                int i = p + seed % (r - p + 1);
                piv = this.order[i];
                this.order[i] = this.order[p];
                this.order[p] = piv;
                i = p - 1;
                int j = r + 1;

                while (!GT(this.leq, this.keys[this.order[++i]], this.keys[piv])) {
                    while (LT(this.leq, this.keys[this.order[--j]], this.keys[piv])) {
                    }

                    Swap(this.order, i, j);
                    if (i >= j) {
                        Swap(this.order, i, j);
                        if (i - p < r - j) {
                            stack[top].p = j + 1;
                            stack[top].r = r;
                            top++;
                            r = i - 1;
                        } else {
                            stack[top].p = p;
                            stack[top].r = i - 1;
                            top++;
                            p = j + 1;
                        }
                        continue label46;
                    }
                }
                break;
            }

            for (int sortIdx = p + 1; sortIdx <= r; sortIdx++) {
                piv = this.order[sortIdx];

                int insertIdx;
                for (insertIdx = sortIdx; insertIdx > p && LT(this.leq, this.keys[this.order[insertIdx - 1]], this.keys[piv]); insertIdx--) {
                    this.order[insertIdx] = this.order[insertIdx - 1];
                }

                this.order[insertIdx] = piv;
            }
        }

        this.max = this.size;
        this.initialized = true;
        this.heap.pqInit();
        return true;
    }

    @Override
    int pqInsert(Object keyNew) {
        if (this.initialized) {
            return this.heap.pqInsert(keyNew);
        }

        int curr = this.size;
        if (++this.size >= this.max) {
            Object[] saveKeys = this.keys;
            this.max <<= 1;
            Object[] newKeys = new Object[this.max];
            System.arraycopy(this.keys, 0, newKeys, 0, this.keys.length);
            this.keys = newKeys;
            if (this.keys == null) {
                this.keys = saveKeys;
                return Integer.MAX_VALUE;
            }
        }

        assert curr != Integer.MAX_VALUE;
        this.keys[curr] = keyNew;
        return -(curr + 1);
    }

    @Override
    Object pqExtractMin() {
        if (this.size == 0) {
            return this.heap.pqExtractMin();
        }

        Object sortMin = this.keys[this.order[this.size - 1]];
        if (!this.heap.pqIsEmpty()) {
            Object heapMin = this.heap.pqMinimum();
            if (LEQ(this.leq, heapMin, sortMin)) {
                return this.heap.pqExtractMin();
            }
        }

        do {
            this.size--;
        } while (this.size > 0 && this.keys[this.order[this.size - 1]] == null);

        return sortMin;
    }

    @Override
    Object pqMinimum() {
        if (this.size == 0) {
            return this.heap.pqMinimum();
        }

        Object sortMin = this.keys[this.order[this.size - 1]];
        if (!this.heap.pqIsEmpty()) {
            Object heapMin = this.heap.pqMinimum();
            if (PriorityQHeap.LEQ(this.leq, heapMin, sortMin)) {
                return heapMin;
            }
        }

        return sortMin;
    }

    @Override
    boolean pqIsEmpty() {
        return this.size == 0 && this.heap.pqIsEmpty();
    }

    @Override
    void pqDelete(int hCurr) {
        if (hCurr >= 0) {
            this.heap.pqDelete(hCurr);
        } else {
            hCurr = -(hCurr + 1);
            assert hCurr < this.max && this.keys[hCurr] != null;
            this.keys[hCurr] = null;

            while (this.size > 0 && this.keys[this.order[this.size - 1]] == null) {
                this.size--;
            }
        }
    }

    private static class Stack {
        int p;
        int r;
    }
}
