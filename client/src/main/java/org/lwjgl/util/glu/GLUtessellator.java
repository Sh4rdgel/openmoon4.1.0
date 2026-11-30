package org.lwjgl.util.glu;

public interface GLUtessellator {
    void gluDeleteTess();

    void gluTessProperty(int which, double value);

    void gluGetTessProperty(int which, double[] value, int valueOffset);

    void gluTessNormal(double x, double y, double z);

    void gluTessCallback(int which, GLUtessellatorCallback callback);

    void gluTessVertex(double[] coords, int coordsOffset, Object vertexData);

    void gluTessBeginPolygon(Object data);

    void gluTessBeginContour();

    void gluTessEndContour();

    void gluTessEndPolygon();

    void gluBeginPolygon();

    void gluNextContour(int type);

    void gluEndPolygon();
}
