package org.lwjgl.util.glu.tessellation;

abstract class PriorityQ {
    public static final int INIT_SIZE = 32;

    public static boolean LEQ(PriorityQ.Leq leq, Object key1, Object key2) {
        return Geom.VertLeq((GLUvertex)key1, (GLUvertex)key2);
    }

    static PriorityQ pqNewPriorityQ(PriorityQ.Leq leq) {
        return new PriorityQSort(leq);
    }

    abstract void pqDeletePriorityQ();

    abstract boolean pqInit();

    abstract int pqInsert(Object keyNew);

    abstract Object pqExtractMin();

    abstract void pqDelete(int handle);

    abstract Object pqMinimum();

    abstract boolean pqIsEmpty();

    public interface Leq {
        boolean leq(Object key1, Object key2);
    }

    public static class PQhandleElem {
        Object key;
        int node;
    }

    public static class PQnode {
        int handle;
    }
}
