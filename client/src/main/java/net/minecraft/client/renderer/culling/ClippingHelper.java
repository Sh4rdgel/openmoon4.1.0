package net.minecraft.client.renderer.culling;

public class ClippingHelper {
    public float[][] frustum = new float[6][4];
    public float[] projectionMatrix = new float[16];
    public float[] modelviewMatrix = new float[16];
    public float[] clippingMatrix = new float[16];
    public boolean disabled = false;

    private float dot(float[] plane, float x, float y, float z) {
        return plane[0] * x + plane[1] * y + plane[2] * z + plane[3];
    }

    public boolean isBoxInFrustum(double p_78553_1_, double p_78553_3_, double p_78553_5_, double p_78553_7_, double p_78553_9_, double p_78553_11_) {
        if (!this.disabled) {
            float minX = (float)p_78553_1_;
            float minY = (float)p_78553_3_;
            float minZ = (float)p_78553_5_;
            float maxX = (float)p_78553_7_;
            float maxY = (float)p_78553_9_;
            float maxZ = (float)p_78553_11_;

            for (int i = 0; i < 6; i++) {
                float[] afloat = this.frustum[i];
                float planeA = afloat[0];
                float planeB = afloat[1];
                float planeC = afloat[2];
                float planeD = afloat[3];
                if (planeA * minX + planeB * minY + planeC * minZ + planeD <= 0.0F
                    && planeA * maxX + planeB * minY + planeC * minZ + planeD <= 0.0F
                    && planeA * minX + planeB * maxY + planeC * minZ + planeD <= 0.0F
                    && planeA * maxX + planeB * maxY + planeC * minZ + planeD <= 0.0F
                    && planeA * minX + planeB * minY + planeC * maxZ + planeD <= 0.0F
                    && planeA * maxX + planeB * minY + planeC * maxZ + planeD <= 0.0F
                    && planeA * minX + planeB * maxY + planeC * maxZ + planeD <= 0.0F
                    && planeA * maxX + planeB * maxY + planeC * maxZ + planeD <= 0.0F) {
                    return false;
                }
            }
        }

        return true;
    }

    public boolean isBoxInFrustumFully(double minXIn, double minYIn, double minZIn, double maxXIn, double maxYIn, double maxZIn) {
        if (!this.disabled) {
            float minX = (float)minXIn;
            float minY = (float)minYIn;
            float minZ = (float)minZIn;
            float maxX = (float)maxXIn;
            float maxY = (float)maxYIn;
            float maxZ = (float)maxZIn;

            for (int i = 0; i < 6; i++) {
                float[] plane = this.frustum[i];
                float planeA = plane[0];
                float planeB = plane[1];
                float planeC = plane[2];
                float planeD = plane[3];
                if (i < 4) {
                    if (planeA * minX + planeB * minY + planeC * minZ + planeD <= 0.0F
                        || planeA * maxX + planeB * minY + planeC * minZ + planeD <= 0.0F
                        || planeA * minX + planeB * maxY + planeC * minZ + planeD <= 0.0F
                        || planeA * maxX + planeB * maxY + planeC * minZ + planeD <= 0.0F
                        || planeA * minX + planeB * minY + planeC * maxZ + planeD <= 0.0F
                        || planeA * maxX + planeB * minY + planeC * maxZ + planeD <= 0.0F
                        || planeA * minX + planeB * maxY + planeC * maxZ + planeD <= 0.0F
                        || planeA * maxX + planeB * maxY + planeC * maxZ + planeD <= 0.0F) {
                        return false;
                    }
                } else if (planeA * minX + planeB * minY + planeC * minZ + planeD <= 0.0F
                    && planeA * maxX + planeB * minY + planeC * minZ + planeD <= 0.0F
                    && planeA * minX + planeB * maxY + planeC * minZ + planeD <= 0.0F
                    && planeA * maxX + planeB * maxY + planeC * minZ + planeD <= 0.0F
                    && planeA * minX + planeB * minY + planeC * maxZ + planeD <= 0.0F
                    && planeA * maxX + planeB * minY + planeC * maxZ + planeD <= 0.0F
                    && planeA * minX + planeB * maxY + planeC * maxZ + planeD <= 0.0F
                    && planeA * maxX + planeB * maxY + planeC * maxZ + planeD <= 0.0F) {
                    return false;
                }
            }
        }

        return true;
    }
}
