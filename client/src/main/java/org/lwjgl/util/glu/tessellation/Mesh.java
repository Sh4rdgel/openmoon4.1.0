package org.lwjgl.util.glu.tessellation;

class Mesh {
    private Mesh() {
    }

    static GLUhalfEdge MakeEdge(GLUhalfEdge eNext) {
        GLUhalfEdge edge = new GLUhalfEdge(true);
        GLUhalfEdge edgeSym = new GLUhalfEdge(false);
        if (!eNext.first) {
            eNext = eNext.Sym;
        }

        GLUhalfEdge ePrev = eNext.Sym.next;
        edgeSym.next = ePrev;
        ePrev.Sym.next = edge;
        edge.next = eNext;
        eNext.Sym.next = edgeSym;
        edge.Sym = edgeSym;
        edge.Onext = edge;
        edge.Lnext = edgeSym;
        edge.Org = null;
        edge.Lface = null;
        edge.winding = 0;
        edge.activeRegion = null;
        edgeSym.Sym = edge;
        edgeSym.Onext = edgeSym;
        edgeSym.Lnext = edge;
        edgeSym.Org = null;
        edgeSym.Lface = null;
        edgeSym.winding = 0;
        edgeSym.activeRegion = null;
        return edge;
    }

    static void Splice(GLUhalfEdge a, GLUhalfEdge b) {
        GLUhalfEdge aOnext = a.Onext;
        GLUhalfEdge bOnext = b.Onext;
        aOnext.Sym.Lnext = b;
        bOnext.Sym.Lnext = a;
        a.Onext = bOnext;
        b.Onext = aOnext;
    }

    static void MakeVertex(GLUvertex newVertex, GLUhalfEdge eOrig, GLUvertex vNext) {
        assert newVertex != null;
        GLUvertex vPrev = vNext.prev;
        newVertex.prev = vPrev;
        vPrev.next = newVertex;
        newVertex.next = vNext;
        vNext.prev = newVertex;
        newVertex.anEdge = eOrig;
        newVertex.data = null;
        GLUhalfEdge edge = eOrig;

        do {
            edge.Org = newVertex;
            edge = edge.Onext;
        } while (edge != eOrig);
    }

    static void MakeFace(GLUface newFace, GLUhalfEdge eOrig, GLUface fNext) {
        assert newFace != null;
        GLUface fPrev = fNext.prev;
        newFace.prev = fPrev;
        fPrev.next = newFace;
        newFace.next = fNext;
        fNext.prev = newFace;
        newFace.anEdge = eOrig;
        newFace.data = null;
        newFace.trail = null;
        newFace.marked = false;
        newFace.inside = fNext.inside;
        GLUhalfEdge edge = eOrig;

        do {
            edge.Lface = newFace;
            edge = edge.Lnext;
        } while (edge != eOrig);
    }

    static void KillEdge(GLUhalfEdge eDel) {
        if (!eDel.first) {
            eDel = eDel.Sym;
        }

        GLUhalfEdge eNext = eDel.next;
        GLUhalfEdge ePrev = eDel.Sym.next;
        eNext.Sym.next = ePrev;
        ePrev.Sym.next = eNext;
    }

    static void KillVertex(GLUvertex vDel, GLUvertex newOrg) {
        GLUhalfEdge eStart = vDel.anEdge;
        GLUhalfEdge edge = eStart;

        do {
            edge.Org = newOrg;
            edge = edge.Onext;
        } while (edge != eStart);

        GLUvertex vPrev = vDel.prev;
        GLUvertex vNext = vDel.next;
        vNext.prev = vPrev;
        vPrev.next = vNext;
    }

    static void KillFace(GLUface fDel, GLUface newLface) {
        GLUhalfEdge eStart = fDel.anEdge;
        GLUhalfEdge edge = eStart;

        do {
            edge.Lface = newLface;
            edge = edge.Lnext;
        } while (edge != eStart);

        GLUface fPrev = fDel.prev;
        GLUface fNext = fDel.next;
        fNext.prev = fPrev;
        fPrev.next = fNext;
    }

    public static GLUhalfEdge __gl_meshMakeEdge(GLUmesh mesh) {
        GLUvertex newVertex1 = new GLUvertex();
        GLUvertex newVertex2 = new GLUvertex();
        GLUface newFace = new GLUface();
        GLUhalfEdge edge = MakeEdge(mesh.eHead);
        if (edge == null) {
            return null;
        }

        MakeVertex(newVertex1, edge, mesh.vHead);
        MakeVertex(newVertex2, edge.Sym, mesh.vHead);
        MakeFace(newFace, edge, mesh.fHead);
        return edge;
    }

    public static boolean __gl_meshSplice(GLUhalfEdge eOrg, GLUhalfEdge eDst) {
        boolean joiningLoops = false;
        boolean joiningVertices = false;
        if (eOrg == eDst) {
            return true;
        }

        if (eDst.Org != eOrg.Org) {
            joiningVertices = true;
            KillVertex(eDst.Org, eOrg.Org);
        }

        if (eDst.Lface != eOrg.Lface) {
            joiningLoops = true;
            KillFace(eDst.Lface, eOrg.Lface);
        }

        Splice(eDst, eOrg);
        if (!joiningVertices) {
            GLUvertex newVertex = new GLUvertex();
            MakeVertex(newVertex, eDst, eOrg.Org);
            eOrg.Org.anEdge = eOrg;
        }

        if (!joiningLoops) {
            GLUface newFace = new GLUface();
            MakeFace(newFace, eDst, eOrg.Lface);
            eOrg.Lface.anEdge = eOrg;
        }

        return true;
    }

    static boolean __gl_meshDelete(GLUhalfEdge eDel) {
        GLUhalfEdge eDelSym = eDel.Sym;
        boolean joiningLoops = false;
        if (eDel.Lface != eDel.Sym.Lface) {
            joiningLoops = true;
            KillFace(eDel.Lface, eDel.Sym.Lface);
        }

        if (eDel.Onext == eDel) {
            KillVertex(eDel.Org, null);
        } else {
            eDel.Sym.Lface.anEdge = eDel.Sym.Lnext;
            eDel.Org.anEdge = eDel.Onext;
            Splice(eDel, eDel.Sym.Lnext);
            if (!joiningLoops) {
                GLUface newFace = new GLUface();
                MakeFace(newFace, eDel, eDel.Lface);
            }
        }

        if (eDelSym.Onext == eDelSym) {
            KillVertex(eDelSym.Org, null);
            KillFace(eDelSym.Lface, null);
        } else {
            eDel.Lface.anEdge = eDelSym.Sym.Lnext;
            eDelSym.Org.anEdge = eDelSym.Onext;
            Splice(eDelSym, eDelSym.Sym.Lnext);
        }

        KillEdge(eDel);
        return true;
    }

    static GLUhalfEdge __gl_meshAddEdgeVertex(GLUhalfEdge eOrg) {
        GLUhalfEdge eNew = MakeEdge(eOrg);
        GLUhalfEdge eNewSym = eNew.Sym;
        Splice(eNew, eOrg.Lnext);
        eNew.Org = eOrg.Sym.Org;
        GLUvertex newVertex = new GLUvertex();
        MakeVertex(newVertex, eNewSym, eNew.Org);
        eNew.Lface = eNewSym.Lface = eOrg.Lface;
        return eNew;
    }

    public static GLUhalfEdge __gl_meshSplitEdge(GLUhalfEdge eOrg) {
        GLUhalfEdge tempHalfEdge = __gl_meshAddEdgeVertex(eOrg);
        GLUhalfEdge eNew = tempHalfEdge.Sym;
        Splice(eOrg.Sym, eOrg.Sym.Sym.Lnext);
        Splice(eOrg.Sym, eNew);
        eOrg.Sym.Org = eNew.Org;
        eNew.Sym.Org.anEdge = eNew.Sym;
        eNew.Sym.Lface = eOrg.Sym.Lface;
        eNew.winding = eOrg.winding;
        eNew.Sym.winding = eOrg.Sym.winding;
        return eNew;
    }

    static GLUhalfEdge __gl_meshConnect(GLUhalfEdge eOrg, GLUhalfEdge eDst) {
        boolean joiningLoops = false;
        GLUhalfEdge eNew = MakeEdge(eOrg);
        GLUhalfEdge eNewSym = eNew.Sym;
        if (eDst.Lface != eOrg.Lface) {
            joiningLoops = true;
            KillFace(eDst.Lface, eOrg.Lface);
        }

        Splice(eNew, eOrg.Lnext);
        Splice(eNewSym, eDst);
        eNew.Org = eOrg.Sym.Org;
        eNewSym.Org = eDst.Org;
        eNew.Lface = eNewSym.Lface = eOrg.Lface;
        eOrg.Lface.anEdge = eNewSym;
        if (!joiningLoops) {
            GLUface newFace = new GLUface();
            MakeFace(newFace, eNew, eOrg.Lface);
        }

        return eNew;
    }

    static void __gl_meshZapFace(GLUface fZap) {
        GLUhalfEdge eStart = fZap.anEdge;
        GLUhalfEdge eNext = eStart.Lnext;

        GLUhalfEdge edge;
        do {
            edge = eNext;
            eNext = edge.Lnext;
            edge.Lface = null;
            if (edge.Sym.Lface == null) {
                if (edge.Onext == edge) {
                    KillVertex(edge.Org, null);
                } else {
                    edge.Org.anEdge = edge.Onext;
                    Splice(edge, edge.Sym.Lnext);
                }

                GLUhalfEdge eSym = edge.Sym;
                if (eSym.Onext == eSym) {
                    KillVertex(eSym.Org, null);
                } else {
                    eSym.Org.anEdge = eSym.Onext;
                    Splice(eSym, eSym.Sym.Lnext);
                }

                KillEdge(edge);
            }
        } while (edge != eStart);

        GLUface fPrev = fZap.prev;
        GLUface fNext = fZap.next;
        fNext.prev = fPrev;
        fPrev.next = fNext;
    }

    public static GLUmesh __gl_meshNewMesh() {
        GLUmesh mesh = new GLUmesh();
        GLUvertex vHead = mesh.vHead;
        GLUface fHead = mesh.fHead;
        GLUhalfEdge eHead = mesh.eHead;
        GLUhalfEdge eHeadSym = mesh.eHeadSym;
        vHead.next = vHead.prev = vHead;
        vHead.anEdge = null;
        vHead.data = null;
        fHead.next = fHead.prev = fHead;
        fHead.anEdge = null;
        fHead.data = null;
        fHead.trail = null;
        fHead.marked = false;
        fHead.inside = false;
        eHead.next = eHead;
        eHead.Sym = eHeadSym;
        eHead.Onext = null;
        eHead.Lnext = null;
        eHead.Org = null;
        eHead.Lface = null;
        eHead.winding = 0;
        eHead.activeRegion = null;
        eHeadSym.next = eHeadSym;
        eHeadSym.Sym = eHead;
        eHeadSym.Onext = null;
        eHeadSym.Lnext = null;
        eHeadSym.Org = null;
        eHeadSym.Lface = null;
        eHeadSym.winding = 0;
        eHeadSym.activeRegion = null;
        return mesh;
    }

    static GLUmesh __gl_meshUnion(GLUmesh mesh1, GLUmesh mesh2) {
        GLUface f1 = mesh1.fHead;
        GLUvertex v1 = mesh1.vHead;
        GLUhalfEdge e1 = mesh1.eHead;
        GLUface f2 = mesh2.fHead;
        GLUvertex v2 = mesh2.vHead;
        GLUhalfEdge e2 = mesh2.eHead;
        if (f2.next != f2) {
            f1.prev.next = f2.next;
            f2.next.prev = f1.prev;
            f2.prev.next = f1;
            f1.prev = f2.prev;
        }

        if (v2.next != v2) {
            v1.prev.next = v2.next;
            v2.next.prev = v1.prev;
            v2.prev.next = v1;
            v1.prev = v2.prev;
        }

        if (e2.next != e2) {
            e1.Sym.next.Sym.next = e2.next;
            e2.next.Sym.next = e1.Sym.next;
            e2.Sym.next.Sym.next = e1;
            e1.Sym.next = e2.Sym.next;
        }

        return mesh1;
    }

    static void __gl_meshDeleteMeshZap(GLUmesh mesh) {
        GLUface fHead = mesh.fHead;

        while (fHead.next != fHead) {
            __gl_meshZapFace(fHead.next);
        }

        assert mesh.vHead.next == mesh.vHead;
    }

    public static void __gl_meshDeleteMesh(GLUmesh mesh) {
        GLUface face = mesh.fHead.next;

        while (face != mesh.fHead) {
            GLUface fNext = face.next;
            face = fNext;
        }

        GLUvertex vertex = mesh.vHead.next;

        while (vertex != mesh.vHead) {
            GLUvertex vNext = vertex.next;
            vertex = vNext;
        }

        GLUhalfEdge edge = mesh.eHead.next;

        while (edge != mesh.eHead) {
            GLUhalfEdge eNext = edge.next;
            edge = eNext;
        }
    }

    public static void __gl_meshCheckMesh(GLUmesh mesh) {
        GLUface fHead = mesh.fHead;
        GLUvertex vHead = mesh.vHead;
        GLUhalfEdge eHead = mesh.eHead;
        GLUface face;
        GLUface fPrev;

        for (fPrev = fHead; (face = fPrev.next) != fHead; fPrev = face) {
            assert face.prev == fPrev;
            GLUhalfEdge faceEdge = face.anEdge;

            do {
                assert faceEdge.Sym != faceEdge;
                assert faceEdge.Sym.Sym == faceEdge;
                assert faceEdge.Lnext.Onext.Sym == faceEdge;
                assert faceEdge.Onext.Sym.Lnext == faceEdge;
                assert faceEdge.Lface == face;
                faceEdge = faceEdge.Lnext;
            } while (faceEdge != face.anEdge);
        }

        assert face.prev == fPrev && face.anEdge == null && face.data == null;

        GLUvertex vertex;
        GLUvertex vPrev;

        for (vPrev = vHead; (vertex = vPrev.next) != vHead; vPrev = vertex) {
            assert vertex.prev == vPrev;
            GLUhalfEdge vertexEdge = vertex.anEdge;

            do {
                assert vertexEdge.Sym != vertexEdge;
                assert vertexEdge.Sym.Sym == vertexEdge;
                assert vertexEdge.Lnext.Onext.Sym == vertexEdge;
                assert vertexEdge.Onext.Sym.Lnext == vertexEdge;
                assert vertexEdge.Org == vertex;
                vertexEdge = vertexEdge.Onext;
            } while (vertexEdge != vertex.anEdge);
        }

        assert vertex.prev == vPrev && vertex.anEdge == null && vertex.data == null;

        GLUhalfEdge edge;
        GLUhalfEdge ePrev;

        for (ePrev = eHead; (edge = ePrev.next) != eHead; ePrev = edge) {
            assert edge.Sym.next == ePrev.Sym;
            assert edge.Sym != edge;
            assert edge.Sym.Sym == edge;
            assert edge.Org != null;
            assert edge.Sym.Org != null;
            assert edge.Lnext.Onext.Sym == edge;
            assert edge.Onext.Sym.Lnext == edge;
        }

        assert edge.Sym.next == ePrev.Sym
            && edge.Sym == mesh.eHeadSym
            && edge.Sym.Sym == edge
            && edge.Org == null
            && edge.Sym.Org == null
            && edge.Lface == null
            && edge.Sym.Lface == null;
    }
}
