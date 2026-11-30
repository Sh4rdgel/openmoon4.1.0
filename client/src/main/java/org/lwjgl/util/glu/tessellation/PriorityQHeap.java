package org.lwjgl.util.glu.tessellation;

class PriorityQHeap extends PriorityQ {
    PriorityQ.PQnode[] nodes;
    PriorityQ.PQhandleElem[] handles;
    int size = 0;
    int max = 32;
    int freeList;
    boolean initialized;
    PriorityQ.Leq leq;

    PriorityQHeap(PriorityQ.Leq comparator) {
        this.nodes = new PriorityQ.PQnode[33];

        for (int i = 0; i < this.nodes.length; i++) {
            this.nodes[i] = new PriorityQ.PQnode();
        }

        this.handles = new PriorityQ.PQhandleElem[33];

        for (int j = 0; j < this.handles.length; j++) {
            this.handles[j] = new PriorityQ.PQhandleElem();
        }

        this.initialized = false;
        this.freeList = 0;
        this.leq = comparator;
        this.nodes[1].handle = 1;
        this.handles[1].key = null;
    }

    @Override
    void pqDeletePriorityQ() {
        this.handles = null;
        this.nodes = null;
    }

    void FloatDown(int curr) {
        PriorityQ.PQnode[] heapNodes = this.nodes;
        PriorityQ.PQhandleElem[] heapHandles = this.handles;
        int hCurr = heapNodes[curr].handle;

        while (true) {
            int child = curr << 1;
            if (child < this.size && LEQ(this.leq, heapHandles[heapNodes[child + 1].handle].key, heapHandles[heapNodes[child].handle].key)) {
                child++;
            }

            assert child <= this.max;
            int hChild = heapNodes[child].handle;
            if (child > this.size || LEQ(this.leq, heapHandles[hCurr].key, heapHandles[hChild].key)) {
                heapNodes[curr].handle = hCurr;
                heapHandles[hCurr].node = curr;
                return;
            }

            heapNodes[curr].handle = hChild;
            heapHandles[hChild].node = curr;
            curr = child;
        }
    }

    void FloatUp(int curr) {
        PriorityQ.PQnode[] heapNodes = this.nodes;
        PriorityQ.PQhandleElem[] heapHandles = this.handles;
        int hCurr = heapNodes[curr].handle;

        while (true) {
            int parent = curr >> 1;
            int hParent = heapNodes[parent].handle;
            if (parent == 0 || LEQ(this.leq, heapHandles[hParent].key, heapHandles[hCurr].key)) {
                heapNodes[curr].handle = hCurr;
                heapHandles[hCurr].node = curr;
                return;
            }

            heapNodes[curr].handle = hParent;
            heapHandles[hParent].node = curr;
            curr = parent;
        }
    }

    @Override
    boolean pqInit() {
        for (int i = this.size; i >= 1; i--) {
            this.FloatDown(i);
        }

        this.initialized = true;
        return true;
    }

    @Override
    int pqInsert(Object keyNew) {
        int curr = ++this.size;
        if (curr * 2 > this.max) {
            PriorityQ.PQnode[] saveNodes = this.nodes;
            PriorityQ.PQhandleElem[] saveHandles = this.handles;
            this.max <<= 1;
            PriorityQ.PQnode[] newNodes = new PriorityQ.PQnode[this.max + 1];
            System.arraycopy(this.nodes, 0, newNodes, 0, this.nodes.length);

            for (int i = this.nodes.length; i < newNodes.length; i++) {
                newNodes[i] = new PriorityQ.PQnode();
            }

            this.nodes = newNodes;
            if (this.nodes == null) {
                this.nodes = saveNodes;
                return Integer.MAX_VALUE;
            }

            PriorityQ.PQhandleElem[] newHandles = new PriorityQ.PQhandleElem[this.max + 1];
            System.arraycopy(this.handles, 0, newHandles, 0, this.handles.length);

            for (int j = this.handles.length; j < newHandles.length; j++) {
                newHandles[j] = new PriorityQ.PQhandleElem();
            }

            this.handles = newHandles;
            if (this.handles == null) {
                this.handles = saveHandles;
                return Integer.MAX_VALUE;
            }
        }

        int free;
        if (this.freeList == 0) {
            free = curr;
        } else {
            free = this.freeList;
            this.freeList = this.handles[free].node;
        }

        this.nodes[curr].handle = free;
        this.handles[free].node = curr;
        this.handles[free].key = keyNew;
        if (this.initialized) {
            this.FloatUp(curr);
        }

        assert free != Integer.MAX_VALUE;
        return free;
    }

    @Override
    Object pqExtractMin() {
        PriorityQ.PQnode[] heapNodes = this.nodes;
        PriorityQ.PQhandleElem[] heapHandles = this.handles;
        int hMin = heapNodes[1].handle;
        Object min = heapHandles[hMin].key;
        if (this.size > 0) {
            heapNodes[1].handle = heapNodes[this.size].handle;
            heapHandles[heapNodes[1].handle].node = 1;
            heapHandles[hMin].key = null;
            heapHandles[hMin].node = this.freeList;
            this.freeList = hMin;
            if (--this.size > 0) {
                this.FloatDown(1);
            }
        }

        return min;
    }

    void pqDelete(int hCurr) {
        PriorityQ.PQnode[] heapNodes = this.nodes;
        PriorityQ.PQhandleElem[] heapHandles = this.handles;
        assert hCurr >= 1 && hCurr <= this.max && heapHandles[hCurr].key != null;
        int curr = heapHandles[hCurr].node;
        heapNodes[curr].handle = heapNodes[this.size].handle;
        heapHandles[heapNodes[curr].handle].node = curr;
        if (curr <= --this.size) {
            if (curr > 1 && !LEQ(this.leq, heapHandles[heapNodes[curr >> 1].handle].key, heapHandles[heapNodes[curr].handle].key)) {
                this.FloatUp(curr);
            } else {
                this.FloatDown(curr);
            }
        }

        heapHandles[hCurr].key = null;
        heapHandles[hCurr].node = this.freeList;
        this.freeList = hCurr;
    }

    @Override
    Object pqMinimum() {
        return this.handles[this.nodes[1].handle].key;
    }

    @Override
    boolean pqIsEmpty() {
        return this.size == 0;
    }
}
