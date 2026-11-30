package org.lwjgl.util.glu.tessellation;

class TessMono {
    static boolean __gl_meshTessellateMonoRegion(GLUface face) {
        GLUhalfEdge up = face.anEdge;
        assert up.Lnext != up && up.Lnext.Lnext != up;

        while (Geom.VertLeq(up.Sym.Org, up.Org)) {
            up = up.Onext.Sym;
        }

        while (Geom.VertLeq(up.Org, up.Sym.Org)) {
            up = up.Lnext;
        }

        GLUhalfEdge lo = up.Onext.Sym;

        while (up.Lnext != lo) {
            if (Geom.VertLeq(up.Sym.Org, lo.Org)) {
                while (lo.Lnext != up && (Geom.EdgeGoesLeft(lo.Lnext) || Geom.EdgeSign(lo.Org, lo.Sym.Org, lo.Lnext.Sym.Org) <= 0.0)) {
                    GLUhalfEdge loTempEdge = Mesh.__gl_meshConnect(lo.Lnext, lo);
                    if (loTempEdge == null) {
                        return false;
                    }

                    lo = loTempEdge.Sym;
                }

                lo = lo.Onext.Sym;
            } else {
                while (lo.Lnext != up && (Geom.EdgeGoesRight(up.Onext.Sym) || Geom.EdgeSign(up.Sym.Org, up.Org, up.Onext.Sym.Org) >= 0.0)) {
                    GLUhalfEdge upTempEdge = Mesh.__gl_meshConnect(up, up.Onext.Sym);
                    if (upTempEdge == null) {
                        return false;
                    }

                    up = upTempEdge.Sym;
                }

                up = up.Lnext;
            }
        }

        assert lo.Lnext != up;

        while (lo.Lnext.Lnext != up) {
            GLUhalfEdge tailEdge = Mesh.__gl_meshConnect(lo.Lnext, lo);
            if (tailEdge == null) {
                return false;
            }

            lo = tailEdge.Sym;
        }

        return true;
    }

    public static boolean __gl_meshTessellateInterior(GLUmesh mesh) {
        GLUface face = mesh.fHead.next;

        while (face != mesh.fHead) {
            GLUface next = face.next;
            if (face.inside && !__gl_meshTessellateMonoRegion(face)) {
                return false;
            }

            face = next;
        }

        return true;
    }

    public static void __gl_meshDiscardExterior(GLUmesh mesh) {
        GLUface face = mesh.fHead.next;

        while (face != mesh.fHead) {
            GLUface next = face.next;
            if (!face.inside) {
                Mesh.__gl_meshZapFace(face);
            }

            face = next;
        }
    }

    public static boolean __gl_meshSetWindingNumber(GLUmesh mesh, int value, boolean keepOnlyBoundary) {
        GLUhalfEdge edge = mesh.eHead.next;

        while (edge != mesh.eHead) {
            GLUhalfEdge next = edge.next;
            if (edge.Sym.Lface.inside != edge.Lface.inside) {
                edge.winding = edge.Lface.inside ? value : -value;
            } else if (!keepOnlyBoundary) {
                edge.winding = 0;
            } else if (!Mesh.__gl_meshDelete(edge)) {
                return false;
            }

            edge = next;
        }

        return true;
    }
}
