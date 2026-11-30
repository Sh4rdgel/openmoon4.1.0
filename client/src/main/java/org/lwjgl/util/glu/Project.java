package org.lwjgl.util.glu;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class Project extends Util {
    private static final float[] IDENTITY_MATRIX = new float[]{1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F};
    private static final FloatBuffer matrix = BufferUtils.createFloatBuffer(16);
    private static final FloatBuffer finalMatrix = BufferUtils.createFloatBuffer(16);
    private static final FloatBuffer tempMatrix = BufferUtils.createFloatBuffer(16);
    private static final float[] in = new float[4];
    private static final float[] out = new float[4];
    private static final float[] forward = new float[3];
    private static final float[] side = new float[3];
    private static final float[] up = new float[3];

    private static void __gluMakeIdentityf(FloatBuffer mat) {
        int oldPos = mat.position();
        mat.put(IDENTITY_MATRIX);
        mat.position(oldPos);
    }

    private static void __gluMultMatrixVecf(FloatBuffer mat, float[] inputVec, float[] outputVec) {
        for (int i = 0; i < 4; i++) {
            outputVec[i] = inputVec[0] * mat.get(mat.position() + i)
                + inputVec[1] * mat.get(mat.position() + 4 + i)
                + inputVec[2] * mat.get(mat.position() + 8 + i)
                + inputVec[3] * mat.get(mat.position() + 12 + i);
        }
    }

    private static boolean __gluInvertMatrixf(FloatBuffer src, FloatBuffer invOut) {
        FloatBuffer work = tempMatrix;

        for (int copyIdx = 0; copyIdx < 16; copyIdx++) {
            work.put(copyIdx, src.get(copyIdx + src.position()));
        }

        __gluMakeIdentityf(invOut);

        for (int i = 0; i < 4; i++) {
            int swap = i;

            for (int j = i + 1; j < 4; j++) {
                if (Math.abs(work.get(j * 4 + i)) > Math.abs(work.get(i * 4 + i))) {
                    swap = j;
                }
            }

            if (swap != i) {
                for (int k = 0; k < 4; k++) {
                    float temp = work.get(i * 4 + k);
                    work.put(i * 4 + k, work.get(swap * 4 + k));
                    work.put(swap * 4 + k, temp);
                    temp = invOut.get(i * 4 + k);
                    invOut.put(i * 4 + k, invOut.get(swap * 4 + k));
                    invOut.put(swap * 4 + k, temp);
                }
            }

            if (work.get(i * 4 + i) == 0.0F) {
                return false;
            }

            float pivot = work.get(i * 4 + i);

            for (int col = 0; col < 4; col++) {
                work.put(i * 4 + col, work.get(i * 4 + col) / pivot);
                invOut.put(i * 4 + col, invOut.get(i * 4 + col) / pivot);
            }

            for (int row = 0; row < 4; row++) {
                if (row != i) {
                    pivot = work.get(row * 4 + i);

                    for (int elimCol = 0; elimCol < 4; elimCol++) {
                        work.put(row * 4 + elimCol, work.get(row * 4 + elimCol) - work.get(i * 4 + elimCol) * pivot);
                        invOut.put(row * 4 + elimCol, invOut.get(row * 4 + elimCol) - invOut.get(i * 4 + elimCol) * pivot);
                    }
                }
            }
        }

        return true;
    }

    private static void __gluMultMatricesf(FloatBuffer a, FloatBuffer b, FloatBuffer result) {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                result.put(
                    result.position() + i * 4 + j,
                    a.get(a.position() + i * 4) * b.get(b.position() + j)
                        + a.get(a.position() + i * 4 + 1) * b.get(b.position() + 4 + j)
                        + a.get(a.position() + i * 4 + 2) * b.get(b.position() + 8 + j)
                        + a.get(a.position() + i * 4 + 3) * b.get(b.position() + 12 + j)
                );
            }
        }
    }

    public static void gluPerspective(float fovy, float aspect, float zNear, float zFar) {
        float radians = fovy / 2.0F * (float) Math.PI / 180.0F;
        float deltaZ = zFar - zNear;
        float sine = (float)Math.sin(radians);
        if (deltaZ != 0.0F && sine != 0.0F && aspect != 0.0F) {
            float cotangent = (float)Math.cos(radians) / sine;
            __gluMakeIdentityf(matrix);
            matrix.put(0, cotangent / aspect);
            matrix.put(5, cotangent);
            matrix.put(10, -(zFar + zNear) / deltaZ);
            matrix.put(11, -1.0F);
            matrix.put(14, -2.0F * zNear * zFar / deltaZ);
            matrix.put(15, 0.0F);
            GL11.glMultMatrixf(matrix);
        }
    }

    public static void gluLookAt(float eyeX, float eyeY, float eyeZ, float centerX, float centerY, float centerZ, float upX, float upY, float upZ) {
        float[] forwardVec = forward;
        float[] sideVec = side;
        float[] upVec = up;
        forwardVec[0] = centerX - eyeX;
        forwardVec[1] = centerY - eyeY;
        forwardVec[2] = centerZ - eyeZ;
        upVec[0] = upX;
        upVec[1] = upY;
        upVec[2] = upZ;
        normalize(forwardVec);
        cross(forwardVec, upVec, sideVec);
        normalize(sideVec);
        cross(sideVec, forwardVec, upVec);
        __gluMakeIdentityf(matrix);
        matrix.put(0, sideVec[0]);
        matrix.put(4, sideVec[1]);
        matrix.put(8, sideVec[2]);
        matrix.put(1, upVec[0]);
        matrix.put(5, upVec[1]);
        matrix.put(9, upVec[2]);
        matrix.put(2, -forwardVec[0]);
        matrix.put(6, -forwardVec[1]);
        matrix.put(10, -forwardVec[2]);
        GL11.glMultMatrixf(matrix);
        GL11.glTranslatef(-eyeX, -eyeY, -eyeZ);
    }

    public static boolean gluProject(float objX, float objY, float objZ, FloatBuffer modelMatrix, FloatBuffer projMatrix, IntBuffer viewport, FloatBuffer winPos) {
        float[] inVec = in;
        float[] outVec = out;
        inVec[0] = objX;
        inVec[1] = objY;
        inVec[2] = objZ;
        inVec[3] = 1.0F;
        __gluMultMatrixVecf(modelMatrix, inVec, outVec);
        __gluMultMatrixVecf(projMatrix, outVec, inVec);
        if (inVec[3] == 0.0) {
            return false;
        }

        inVec[3] = 1.0F / inVec[3] * 0.5F;
        inVec[0] = inVec[0] * inVec[3] + 0.5F;
        inVec[1] = inVec[1] * inVec[3] + 0.5F;
        inVec[2] = inVec[2] * inVec[3] + 0.5F;
        winPos.put(0, inVec[0] * viewport.get(viewport.position() + 2) + viewport.get(viewport.position()));
        winPos.put(1, inVec[1] * viewport.get(viewport.position() + 3) + viewport.get(viewport.position() + 1));
        winPos.put(2, inVec[2]);
        return true;
    }

    public static boolean gluUnProject(float winX, float winY, float winZ, FloatBuffer modelMatrix, FloatBuffer projMatrix, IntBuffer viewport, FloatBuffer objPos) {
        float[] inVec = in;
        float[] outVec = out;
        __gluMultMatricesf(modelMatrix, projMatrix, finalMatrix);
        if (!__gluInvertMatrixf(finalMatrix, finalMatrix)) {
            return false;
        }

        inVec[0] = winX;
        inVec[1] = winY;
        inVec[2] = winZ;
        inVec[3] = 1.0F;
        inVec[0] = (inVec[0] - viewport.get(viewport.position())) / viewport.get(viewport.position() + 2);
        inVec[1] = (inVec[1] - viewport.get(viewport.position() + 1)) / viewport.get(viewport.position() + 3);
        inVec[0] = inVec[0] * 2.0F - 1.0F;
        inVec[1] = inVec[1] * 2.0F - 1.0F;
        inVec[2] = inVec[2] * 2.0F - 1.0F;
        __gluMultMatrixVecf(finalMatrix, inVec, outVec);
        if (outVec[3] == 0.0) {
            return false;
        }

        outVec[3] = 1.0F / outVec[3];
        objPos.put(objPos.position(), outVec[0] * outVec[3]);
        objPos.put(objPos.position() + 1, outVec[1] * outVec[3]);
        objPos.put(objPos.position() + 2, outVec[2] * outVec[3]);
        return true;
    }

    public static void gluPickMatrix(float x, float y, float deltaX, float deltaY, IntBuffer viewport) {
        if (!(deltaX <= 0.0F) && !(deltaY <= 0.0F)) {
            GL11.glTranslatef(
                (viewport.get(viewport.position() + 2) - 2.0F * (x - viewport.get(viewport.position()))) / deltaX,
                (viewport.get(viewport.position() + 3) - 2.0F * (y - viewport.get(viewport.position() + 1))) / deltaY,
                0.0F
            );
            GL11.glScalef(viewport.get(viewport.position() + 2) / deltaX, viewport.get(viewport.position() + 3) / deltaY, 1.0F);
        }
    }
}
