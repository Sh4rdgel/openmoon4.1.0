package org.lwjgl.util.glu.tessellation;

class Normal {
    static boolean SLANTED_SWEEP;
    static double S_UNIT_X;
    static double S_UNIT_Y;
    private static final boolean TRUE_PROJECT = false;

    private Normal() {
    }

    private static double Dot(double[] u, double[] v) {
        return u[0] * v[0] + u[1] * v[1] + u[2] * v[2];
    }

    static void Normalize(double[] v) {
        double len = v[0] * v[0] + v[1] * v[1] + v[2] * v[2];
        assert len > 0.0;
        len = Math.sqrt(len);
        v[0] /= len;
        v[1] /= len;
        v[2] /= len;
    }

    static int LongAxis(double[] v) {
        byte i = 0;
        if (Math.abs(v[1]) > Math.abs(v[0])) {
            i = 1;
        }

        if (Math.abs(v[2]) > Math.abs(v[i])) {
            i = 2;
        }

        return i;
    }

    static void ComputeNormal(GLUtessellatorImpl tess, double[] norm) {
        GLUvertex vHead = tess.mesh.vHead;
        double[] maxVal = new double[3];
        double[] minVal = new double[3];
        GLUvertex[] minVert = new GLUvertex[3];
        GLUvertex[] maxVert = new GLUvertex[3];
        double[] d1 = new double[3];
        double[] d2 = new double[3];
        double[] tNorm = new double[3];
        maxVal[0] = maxVal[1] = maxVal[2] = -2.0E150;
        minVal[0] = minVal[1] = minVal[2] = 2.0E150;

        for (GLUvertex v = vHead.next; v != vHead; v = v.next) {
            for (int i = 0; i < 3; i++) {
                double coord = v.coords[i];
                if (coord < minVal[i]) {
                    minVal[i] = coord;
                    minVert[i] = v;
                }

                if (coord > maxVal[i]) {
                    maxVal[i] = coord;
                    maxVert[i] = v;
                }
            }
        }

        byte axis = 0;
        if (maxVal[1] - minVal[1] > maxVal[0] - minVal[0]) {
            axis = 1;
        }

        if (maxVal[2] - minVal[2] > maxVal[axis] - minVal[axis]) {
            axis = 2;
        }

        if (minVal[axis] >= maxVal[axis]) {
            norm[0] = 0.0;
            norm[1] = 0.0;
            norm[2] = 1.0;
        } else {
            double maxLen2 = 0.0;
            GLUvertex v1 = minVert[axis];
            GLUvertex v2 = maxVert[axis];
            d1[0] = v1.coords[0] - v2.coords[0];
            d1[1] = v1.coords[1] - v2.coords[1];
            d1[2] = v1.coords[2] - v2.coords[2];

            for (GLUvertex vert = vHead.next; vert != vHead; vert = vert.next) {
                d2[0] = vert.coords[0] - v2.coords[0];
                d2[1] = vert.coords[1] - v2.coords[1];
                d2[2] = vert.coords[2] - v2.coords[2];
                tNorm[0] = d1[1] * d2[2] - d1[2] * d2[1];
                tNorm[1] = d1[2] * d2[0] - d1[0] * d2[2];
                tNorm[2] = d1[0] * d2[1] - d1[1] * d2[0];
                double tLen2 = tNorm[0] * tNorm[0] + tNorm[1] * tNorm[1] + tNorm[2] * tNorm[2];
                if (tLen2 > maxLen2) {
                    maxLen2 = tLen2;
                    norm[0] = tNorm[0];
                    norm[1] = tNorm[1];
                    norm[2] = tNorm[2];
                }
            }

            if (maxLen2 <= 0.0) {
                norm[0] = norm[1] = norm[2] = 0.0;
                norm[LongAxis(d1)] = 1.0;
            }
        }
    }

    static void CheckOrientation(GLUtessellatorImpl tess) {
        GLUface fHead = tess.mesh.fHead;
        GLUvertex vHead = tess.mesh.vHead;
        double area = 0.0;

        for (GLUface face = fHead.next; face != fHead; face = face.next) {
            GLUhalfEdge edge = face.anEdge;
            if (edge.winding > 0) {
                while (true) {
                    area += (edge.Org.s - edge.Sym.Org.s) * (edge.Org.t + edge.Sym.Org.t);
                    edge = edge.Lnext;
                    if (edge == face.anEdge) {
                        break;
                    }
                }
            }
        }

        if (area < 0.0) {
            for (GLUvertex vertex = vHead.next; vertex != vHead; vertex = vertex.next) {
                vertex.t = -vertex.t;
            }

            tess.tUnit[0] = -tess.tUnit[0];
            tess.tUnit[1] = -tess.tUnit[1];
            tess.tUnit[2] = -tess.tUnit[2];
        }
    }

    public static void __gl_projectPolygon(GLUtessellatorImpl tess) {
        GLUvertex vHead = tess.mesh.vHead;
        double[] norm = new double[3];
        boolean computedNormal = false;
        norm[0] = tess.normal[0];
        norm[1] = tess.normal[1];
        norm[2] = tess.normal[2];
        if (norm[0] == 0.0 && norm[1] == 0.0 && norm[2] == 0.0) {
            ComputeNormal(tess, norm);
            computedNormal = true;
        }

        double[] sUnit = tess.sUnit;
        double[] tUnit = tess.tUnit;
        int axis = LongAxis(norm);
        sUnit[axis] = 0.0;
        sUnit[(axis + 1) % 3] = S_UNIT_X;
        sUnit[(axis + 2) % 3] = S_UNIT_Y;
        tUnit[axis] = 0.0;
        tUnit[(axis + 1) % 3] = norm[axis] > 0.0 ? -S_UNIT_Y : S_UNIT_Y;
        tUnit[(axis + 2) % 3] = norm[axis] > 0.0 ? S_UNIT_X : -S_UNIT_X;

        for (GLUvertex vertex = vHead.next; vertex != vHead; vertex = vertex.next) {
            vertex.s = Dot(vertex.coords, sUnit);
            vertex.t = Dot(vertex.coords, tUnit);
        }

        if (computedNormal) {
            CheckOrientation(tess);
        }
    }

    static {
        if (SLANTED_SWEEP) {
            S_UNIT_X = 0.5094153956495538;
            S_UNIT_Y = 0.8605207462201063;
        } else {
            S_UNIT_X = 1.0;
            S_UNIT_Y = 0.0;
        }
    }
}
