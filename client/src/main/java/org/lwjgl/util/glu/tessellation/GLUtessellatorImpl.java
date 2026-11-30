package org.lwjgl.util.glu.tessellation;

import org.lwjgl.util.glu.GLUtessellator;
import org.lwjgl.util.glu.GLUtessellatorCallback;
import org.lwjgl.util.glu.GLUtessellatorCallbackAdapter;

public class GLUtessellatorImpl implements GLUtessellator {
    public static final int TESS_MAX_CACHE = 100;
    private int state;
    private GLUhalfEdge lastEdge;
    GLUmesh mesh;
    double[] normal = new double[3];
    double[] sUnit = new double[3];
    double[] tUnit = new double[3];
    private double relTolerance;
    int windingRule;
    boolean fatalError;
    Dict dict;
    PriorityQ pq;
    GLUvertex event;
    boolean flagBoundary;
    boolean boundaryOnly;
    GLUface lonelyTriList;
    private boolean flushCacheOnNextVertex;
    int cacheCount;
    CachedVertex[] cache = new CachedVertex[100];
    private Object polygonData;
    private GLUtessellatorCallback callBegin;
    private GLUtessellatorCallback callEdgeFlag;
    private GLUtessellatorCallback callVertex;
    private GLUtessellatorCallback callEnd;
    private GLUtessellatorCallback callError;
    private GLUtessellatorCallback callCombine;
    private GLUtessellatorCallback callBeginData;
    private GLUtessellatorCallback callEdgeFlagData;
    private GLUtessellatorCallback callVertexData;
    private GLUtessellatorCallback callEndData;
    private GLUtessellatorCallback callErrorData;
    private GLUtessellatorCallback callCombineData;
    private static final double GLU_TESS_DEFAULT_TOLERANCE = 0.0;
    private static final GLUtessellatorCallback NULL_CB = new GLUtessellatorCallbackAdapter();

    public GLUtessellatorImpl() {
        this.state = 0;
        this.normal[0] = 0.0;
        this.normal[1] = 0.0;
        this.normal[2] = 0.0;
        this.relTolerance = 0.0;
        this.windingRule = 100130;
        this.flagBoundary = false;
        this.boundaryOnly = false;
        this.callBegin = NULL_CB;
        this.callEdgeFlag = NULL_CB;
        this.callVertex = NULL_CB;
        this.callEnd = NULL_CB;
        this.callError = NULL_CB;
        this.callCombine = NULL_CB;
        this.callBeginData = NULL_CB;
        this.callEdgeFlagData = NULL_CB;
        this.callVertexData = NULL_CB;
        this.callEndData = NULL_CB;
        this.callErrorData = NULL_CB;
        this.callCombineData = NULL_CB;
        this.polygonData = null;

        for (int i = 0; i < this.cache.length; i++) {
            this.cache[i] = new CachedVertex();
        }
    }

    public static GLUtessellator gluNewTess() {
        return new GLUtessellatorImpl();
    }

    private void makeDormant() {
        if (this.mesh != null) {
            Mesh.__gl_meshDeleteMesh(this.mesh);
        }

        this.state = 0;
        this.lastEdge = null;
        this.mesh = null;
    }

    public void requireState(int newState) {
        if (this.state != newState) {
            this.gotoState(newState);
        }
    }

    private void gotoState(int newState) {
        while (this.state != newState) {
            if (this.state < newState) {
                if (this.state == 0) {
                    this.callErrorOrErrorData(100151);
                    this.gluTessBeginPolygon(null);
                } else if (this.state == 1) {
                    this.callErrorOrErrorData(100152);
                    this.gluTessBeginContour();
                }
            } else if (this.state == 2) {
                this.callErrorOrErrorData(100154);
                this.gluTessEndContour();
            } else if (this.state == 1) {
                this.callErrorOrErrorData(100153);
                this.makeDormant();
            }
        }
    }

    @Override
    public void gluDeleteTess() {
        this.requireState(0);
    }

    @Override
    public void gluTessProperty(int which, double data) {
        switch (which) {
            case 100140:
                int intValue = (int)data;
                if (intValue != data) {
                    break;
                }

                switch (intValue) {
                    case 100130:
                    case 100131:
                    case 100132:
                    case 100133:
                    case 100134:
                        this.windingRule = intValue;
                        return;
                }
            case 100141:
                this.boundaryOnly = data != 0.0;
                return;
            case 100142:
                if (!(data < 0.0) && !(data > 1.0)) {
                    this.relTolerance = data;
                    return;
                }
                break;
            default:
                this.callErrorOrErrorData(100900);
                return;
        }

        this.callErrorOrErrorData(100901);
    }

    @Override
    public void gluGetTessProperty(int which, double[] data, int offset) {
        switch (which) {
            case 100140:
                assert this.windingRule == 100130
                    || this.windingRule == 100131
                    || this.windingRule == 100132
                    || this.windingRule == 100133
                    || this.windingRule == 100134;
                data[offset] = this.windingRule;
                break;
            case 100141:
                assert this.boundaryOnly || !this.boundaryOnly;
                data[offset] = this.boundaryOnly ? 1.0 : 0.0;
                break;
            case 100142:
                assert 0.0 <= this.relTolerance && this.relTolerance <= 1.0;
                data[offset] = this.relTolerance;
                break;
            default:
                data[offset] = 0.0;
                this.callErrorOrErrorData(100900);
        }
    }

    @Override
    public void gluTessNormal(double x, double y, double z) {
        this.normal[0] = x;
        this.normal[1] = y;
        this.normal[2] = z;
    }

    @Override
    public void gluTessCallback(int which, GLUtessellatorCallback callback) {
        switch (which) {
            case 100100:
                this.callBegin = callback == null ? NULL_CB : callback;
                return;
            case 100101:
                this.callVertex = callback == null ? NULL_CB : callback;
                return;
            case 100102:
                this.callEnd = callback == null ? NULL_CB : callback;
                return;
            case 100103:
                this.callError = callback == null ? NULL_CB : callback;
                return;
            case 100104:
                this.callEdgeFlag = callback == null ? NULL_CB : callback;
                this.flagBoundary = callback != null;
                return;
            case 100105:
                this.callCombine = callback == null ? NULL_CB : callback;
                return;
            case 100106:
                this.callBeginData = callback == null ? NULL_CB : callback;
                return;
            case 100107:
                this.callVertexData = callback == null ? NULL_CB : callback;
                return;
            case 100108:
                this.callEndData = callback == null ? NULL_CB : callback;
                return;
            case 100109:
                this.callErrorData = callback == null ? NULL_CB : callback;
                return;
            case 100110:
                this.callEdgeFlagData = this.callBegin = callback == null ? NULL_CB : callback;
                this.flagBoundary = callback != null;
                return;
            case 100111:
                this.callCombineData = callback == null ? NULL_CB : callback;
                return;
            default:
                this.callErrorOrErrorData(100900);
        }
    }

    private boolean addVertex(double[] coords, Object data) {
        GLUhalfEdge edge = this.lastEdge;
        if (edge == null) {
            edge = Mesh.__gl_meshMakeEdge(this.mesh);
            if (edge == null) {
                return false;
            }

            if (!Mesh.__gl_meshSplice(edge, edge.Sym)) {
                return false;
            }
        } else {
            if (Mesh.__gl_meshSplitEdge(edge) == null) {
                return false;
            }

            edge = edge.Lnext;
        }

        edge.Org.data = data;
        edge.Org.coords[0] = coords[0];
        edge.Org.coords[1] = coords[1];
        edge.Org.coords[2] = coords[2];
        edge.winding = 1;
        edge.Sym.winding = -1;
        this.lastEdge = edge;
        return true;
    }

    private void cacheVertex(double[] coords, Object data) {
        if (this.cache[this.cacheCount] == null) {
            this.cache[this.cacheCount] = new CachedVertex();
        }

        CachedVertex vertex = this.cache[this.cacheCount];
        vertex.data = data;
        vertex.coords[0] = coords[0];
        vertex.coords[1] = coords[1];
        vertex.coords[2] = coords[2];
        this.cacheCount++;
    }

    private boolean flushCache() {
        CachedVertex[] cachedVertices = this.cache;
        this.mesh = Mesh.__gl_meshNewMesh();
        if (this.mesh == null) {
            return false;
        }

        for (int i = 0; i < this.cacheCount; i++) {
            CachedVertex vertex = cachedVertices[i];
            if (!this.addVertex(vertex.coords, vertex.data)) {
                return false;
            }
        }

        this.cacheCount = 0;
        this.flushCacheOnNextVertex = false;
        return true;
    }

    @Override
    public void gluTessVertex(double[] coords, int coordsOffset, Object data) {
        boolean tooLarge = false;
        double[] clampedCoords = new double[3];
        this.requireState(2);
        if (this.flushCacheOnNextVertex) {
            if (!this.flushCache()) {
                this.callErrorOrErrorData(100902);
                return;
            }

            this.lastEdge = null;
        }

        for (int i = 0; i < 3; i++) {
            double coord = coords[i + coordsOffset];
            if (coord < -1.0E150) {
                coord = -1.0E150;
                tooLarge = true;
            }

            if (coord > 1.0E150) {
                coord = 1.0E150;
                tooLarge = true;
            }

            clampedCoords[i] = coord;
        }

        if (tooLarge) {
            this.callErrorOrErrorData(100155);
        }

        if (this.mesh == null) {
            if (this.cacheCount < 100) {
                this.cacheVertex(clampedCoords, data);
                return;
            }

            if (!this.flushCache()) {
                this.callErrorOrErrorData(100902);
                return;
            }
        }

        if (!this.addVertex(clampedCoords, data)) {
            this.callErrorOrErrorData(100902);
        }
    }

    @Override
    public void gluTessBeginPolygon(Object data) {
        this.requireState(0);
        this.state = 1;
        this.cacheCount = 0;
        this.flushCacheOnNextVertex = false;
        this.mesh = null;
        this.polygonData = data;
    }

    @Override
    public void gluTessBeginContour() {
        this.requireState(1);
        this.state = 2;
        this.lastEdge = null;
        if (this.cacheCount > 0) {
            this.flushCacheOnNextVertex = true;
        }
    }

    @Override
    public void gluTessEndContour() {
        this.requireState(2);
        this.state = 1;
    }

    @Override
    public void gluTessEndPolygon() {
        try {
            this.requireState(1);
            this.state = 0;
            if (this.mesh == null) {
                if (!this.flagBoundary && Render.__gl_renderCache(this)) {
                    this.polygonData = null;
                    return;
                }

                if (!this.flushCache()) {
                    throw new RuntimeException();
                }
            }

            Normal.__gl_projectPolygon(this);
            if (!Sweep.__gl_computeInterior(this)) {
                throw new RuntimeException();
            }

            GLUmesh tessMesh = this.mesh;
            if (!this.fatalError) {
                boolean success = true;
                if (this.boundaryOnly) {
                    success = TessMono.__gl_meshSetWindingNumber(tessMesh, 1, true);
                } else {
                    success = TessMono.__gl_meshTessellateInterior(tessMesh);
                }

                if (!success) {
                    throw new RuntimeException();
                }

                Mesh.__gl_meshCheckMesh(tessMesh);
                if (this.callBegin != NULL_CB
                    || this.callEnd != NULL_CB
                    || this.callVertex != NULL_CB
                    || this.callEdgeFlag != NULL_CB
                    || this.callBeginData != NULL_CB
                    || this.callEndData != NULL_CB
                    || this.callVertexData != NULL_CB
                    || this.callEdgeFlagData != NULL_CB) {
                    if (this.boundaryOnly) {
                        Render.__gl_renderBoundary(this, tessMesh);
                    } else {
                        Render.__gl_renderMesh(this, tessMesh);
                    }
                }
            }

            Mesh.__gl_meshDeleteMesh(tessMesh);
            this.polygonData = null;
            Object unused = null;
        } catch (Exception exception) {
            exception.printStackTrace();
            this.callErrorOrErrorData(100902);
        }
    }

    @Override
    public void gluBeginPolygon() {
        this.gluTessBeginPolygon(null);
        this.gluTessBeginContour();
    }

    public void gluNextContour(int type) {
        this.gluTessEndContour();
        this.gluTessBeginContour();
    }

    @Override
    public void gluEndPolygon() {
        this.gluTessEndContour();
        this.gluTessEndPolygon();
    }

    void callBeginOrBeginData(int type) {
        if (this.callBeginData != NULL_CB) {
            this.callBeginData.beginData(type, this.polygonData);
        } else {
            this.callBegin.begin(type);
        }
    }

    void callVertexOrVertexData(Object vertexData) {
        if (this.callVertexData != NULL_CB) {
            this.callVertexData.vertexData(vertexData, this.polygonData);
        } else {
            this.callVertex.vertex(vertexData);
        }
    }

    void callEdgeFlagOrEdgeFlagData(boolean boundaryEdge) {
        if (this.callEdgeFlagData != NULL_CB) {
            this.callEdgeFlagData.edgeFlagData(boundaryEdge, this.polygonData);
        } else {
            this.callEdgeFlag.edgeFlag(boundaryEdge);
        }
    }

    void callEndOrEndData() {
        if (this.callEndData != NULL_CB) {
            this.callEndData.endData(this.polygonData);
        } else {
            this.callEnd.end();
        }
    }

    void callCombineOrCombineData(double[] coords, Object[] data, float[] weight, Object[] outData) {
        if (this.callCombineData != NULL_CB) {
            this.callCombineData.combineData(coords, data, weight, outData, this.polygonData);
        } else {
            this.callCombine.combine(coords, data, weight, outData);
        }
    }

    void callErrorOrErrorData(int errorCode) {
        if (this.callErrorData != NULL_CB) {
            this.callErrorData.errorData(errorCode, this.polygonData);
        } else {
            this.callError.error(errorCode);
        }
    }
}
