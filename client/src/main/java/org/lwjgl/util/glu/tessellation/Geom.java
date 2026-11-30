package org.lwjgl.util.glu.tessellation;

class Geom {
    private Geom() {
    }

    static double EdgeEval(GLUvertex u, GLUvertex v, GLUvertex w) {
        assert VertLeq(u, v) && VertLeq(v, w);
        double gapL = v.s - u.s;
        double gapR = w.s - v.s;
        if (!(gapL + gapR > 0.0)) {
            return 0.0;
        } else {
            return gapL < gapR ? v.t - u.t + (u.t - w.t) * (gapL / (gapL + gapR)) : v.t - w.t + (w.t - u.t) * (gapR / (gapL + gapR));
        }
    }

    static double EdgeSign(GLUvertex u, GLUvertex v, GLUvertex w) {
        assert VertLeq(u, v) && VertLeq(v, w);
        double gapL = v.s - u.s;
        double gapR = w.s - v.s;
        return gapL + gapR > 0.0 ? (v.t - w.t) * gapL + (v.t - u.t) * gapR : 0.0;
    }

    static double TransEval(GLUvertex u, GLUvertex v, GLUvertex w) {
        assert TransLeq(u, v) && TransLeq(v, w);
        double gapL = v.t - u.t;
        double gapR = w.t - v.t;
        if (!(gapL + gapR > 0.0)) {
            return 0.0;
        } else {
            return gapL < gapR ? v.s - u.s + (u.s - w.s) * (gapL / (gapL + gapR)) : v.s - w.s + (w.s - u.s) * (gapR / (gapL + gapR));
        }
    }

    static double TransSign(GLUvertex u, GLUvertex v, GLUvertex w) {
        assert TransLeq(u, v) && TransLeq(v, w);
        double gapL = v.t - u.t;
        double gapR = w.t - v.t;
        return gapL + gapR > 0.0 ? (v.s - w.s) * gapL + (v.s - u.s) * gapR : 0.0;
    }

    static boolean VertCCW(GLUvertex u, GLUvertex v, GLUvertex w) {
        return u.s * (v.t - w.t) + v.s * (w.t - u.t) + w.s * (u.t - v.t) >= 0.0;
    }

    static double Interpolate(double a, double x, double b, double y) {
        a = a < 0.0 ? 0.0 : a;
        b = b < 0.0 ? 0.0 : b;
        if (a <= b) {
            return b == 0.0 ? (x + y) / 2.0 : x + (y - x) * (a / (a + b));
        } else {
            return y + (x - y) * (b / (a + b));
        }
    }

    static void EdgeIntersect(GLUvertex o1, GLUvertex d1, GLUvertex o2, GLUvertex d2, GLUvertex v) {
        if (!VertLeq(o1, d1)) {
            GLUvertex temp1 = o1;
            o1 = d1;
            d1 = temp1;
        }

        if (!VertLeq(o2, d2)) {
            GLUvertex temp2 = o2;
            o2 = d2;
            d2 = temp2;
        }

        if (!VertLeq(o1, o2)) {
            GLUvertex temp3 = o1;
            o1 = o2;
            o2 = temp3;
            temp3 = d1;
            d1 = d2;
            d2 = temp3;
        }

        if (!VertLeq(o2, d1)) {
            v.s = (o2.s + d1.s) / 2.0;
        } else if (VertLeq(d1, d2)) {
            double z1Eval = EdgeEval(o1, o2, d1);
            double z2Eval = EdgeEval(o2, d1, d2);
            if (z1Eval + z2Eval < 0.0) {
                z1Eval = -z1Eval;
                z2Eval = -z2Eval;
            }

            v.s = Interpolate(z1Eval, o2.s, z2Eval, d1.s);
        } else {
            double z1Sign = EdgeSign(o1, o2, d1);
            double z2Sign = -EdgeSign(o1, d2, d1);
            if (z1Sign + z2Sign < 0.0) {
                z1Sign = -z1Sign;
                z2Sign = -z2Sign;
            }

            v.s = Interpolate(z1Sign, o2.s, z2Sign, d2.s);
        }

        if (!TransLeq(o1, d1)) {
            GLUvertex transTemp1 = o1;
            o1 = d1;
            d1 = transTemp1;
        }

        if (!TransLeq(o2, d2)) {
            GLUvertex transTemp2 = o2;
            o2 = d2;
            d2 = transTemp2;
        }

        if (!TransLeq(o1, o2)) {
            GLUvertex transTemp3 = o2;
            o2 = o1;
            o1 = transTemp3;
            transTemp3 = d2;
            d2 = d1;
            d1 = transTemp3;
        }

        if (!TransLeq(o2, d1)) {
            v.t = (o2.t + d1.t) / 2.0;
        } else if (TransLeq(d1, d2)) {
            double t1Eval = TransEval(o1, o2, d1);
            double t2Eval = TransEval(o2, d1, d2);
            if (t1Eval + t2Eval < 0.0) {
                t1Eval = -t1Eval;
                t2Eval = -t2Eval;
            }

            v.t = Interpolate(t1Eval, o2.t, t2Eval, d1.t);
        } else {
            double t1Sign = TransSign(o1, o2, d1);
            double t2Sign = -TransSign(o1, d2, d1);
            if (t1Sign + t2Sign < 0.0) {
                t1Sign = -t1Sign;
                t2Sign = -t2Sign;
            }

            v.t = Interpolate(t1Sign, o2.t, t2Sign, d2.t);
        }
    }

    static boolean VertEq(GLUvertex u, GLUvertex v) {
        return u.s == v.s && u.t == v.t;
    }

    static boolean VertLeq(GLUvertex u, GLUvertex v) {
        return u.s < v.s || u.s == v.s && u.t <= v.t;
    }

    static boolean TransLeq(GLUvertex u, GLUvertex v) {
        return u.t < v.t || u.t == v.t && u.s <= v.s;
    }

    static boolean EdgeGoesLeft(GLUhalfEdge edge) {
        return VertLeq(edge.Sym.Org, edge.Org);
    }

    static boolean EdgeGoesRight(GLUhalfEdge edge) {
        return VertLeq(edge.Org, edge.Sym.Org);
    }

    static double VertL1dist(GLUvertex u, GLUvertex v) {
        return Math.abs(u.s - v.s) + Math.abs(u.t - v.t);
    }
}
