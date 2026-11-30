package org.lwjgl.util.glu;

import org.lwjgl.opengl.GL11;

public class Cylinder extends Quadric {
    public void draw(float baseRadius, float topRadius, float height, int slices, int stacks) {
        float nsign;
        if (super.orientation == 100021) {
            nsign = -1.0F;
        } else {
            nsign = 1.0F;
        }

        float da = (float) (Math.PI * 2) / slices;
        float dr = (topRadius - baseRadius) / stacks;
        float dz = height / stacks;
        float nz = (baseRadius - topRadius) / height;
        if (super.drawStyle == 100010) {
            GL11.glBegin(0);

            for (int i = 0; i < slices; i++) {
                float x = this.cos(i * da);
                float y = this.sin(i * da);
                this.normal3f(x * nsign, y * nsign, nz * nsign);
                float z = 0.0F;
                float r = baseRadius;

                for (int j = 0; j <= stacks; j++) {
                    GL11.glVertex3f(x * r, y * r, z);
                    z += dz;
                    r += dr;
                }
            }

            GL11.glEnd();
        } else if (super.drawStyle != 100011 && super.drawStyle != 100013) {
            if (super.drawStyle == 100012) {
                float ds = 1.0F / slices;
                float dt = 1.0F / stacks;
                float t = 0.0F;
                float fillZ = 0.0F;
                float fillR = baseRadius;

                for (int stackIdx = 0; stackIdx < stacks; stackIdx++) {
                    float s = 0.0F;
                    GL11.glBegin(8);

                    for (int sliceIdx = 0; sliceIdx <= slices; sliceIdx++) {
                        float fillX;
                        float fillY;
                        if (sliceIdx == slices) {
                            fillX = this.sin(0.0F);
                            fillY = this.cos(0.0F);
                        } else {
                            fillX = this.sin(sliceIdx * da);
                            fillY = this.cos(sliceIdx * da);
                        }

                        this.normal3f(fillX * nsign, fillY * nsign, nz * nsign);
                        this.TXTR_COORD(s, t);
                        GL11.glVertex3f(fillX * fillR, fillY * fillR, fillZ);
                        this.normal3f(fillX * nsign, fillY * nsign, nz * nsign);
                        this.TXTR_COORD(s, t + dt);
                        GL11.glVertex3f(fillX * (fillR + dr), fillY * (fillR + dr), fillZ + dz);
                        s += ds;
                    }

                    GL11.glEnd();
                    fillR += dr;
                    t += dt;
                    fillZ += dz;
                }
            }
        } else {
            if (super.drawStyle == 100011) {
                float lineZ = 0.0F;
                float lineR = baseRadius;

                for (int lineStackIdx = 0; lineStackIdx <= stacks; lineStackIdx++) {
                    GL11.glBegin(2);

                    for (int lineSliceIdx = 0; lineSliceIdx < slices; lineSliceIdx++) {
                        float lineX = this.cos(lineSliceIdx * da);
                        float lineY = this.sin(lineSliceIdx * da);
                        this.normal3f(lineX * nsign, lineY * nsign, nz * nsign);
                        GL11.glVertex3f(lineX * lineR, lineY * lineR, lineZ);
                    }

                    GL11.glEnd();
                    lineZ += dz;
                    lineR += dr;
                }
            } else if (baseRadius != 0.0) {
                GL11.glBegin(2);

                for (int baseSliceIdx = 0; baseSliceIdx < slices; baseSliceIdx++) {
                    float baseX = this.cos(baseSliceIdx * da);
                    float baseY = this.sin(baseSliceIdx * da);
                    this.normal3f(baseX * nsign, baseY * nsign, nz * nsign);
                    GL11.glVertex3f(baseX * baseRadius, baseY * baseRadius, 0.0F);
                }

                GL11.glEnd();
                GL11.glBegin(2);

                for (int topSliceIdx = 0; topSliceIdx < slices; topSliceIdx++) {
                    float topX = this.cos(topSliceIdx * da);
                    float topY = this.sin(topSliceIdx * da);
                    this.normal3f(topX * nsign, topY * nsign, nz * nsign);
                    GL11.glVertex3f(topX * topRadius, topY * topRadius, height);
                }

                GL11.glEnd();
            }

            GL11.glBegin(1);

            for (int edgeSliceIdx = 0; edgeSliceIdx < slices; edgeSliceIdx++) {
                float edgeX = this.cos(edgeSliceIdx * da);
                float edgeY = this.sin(edgeSliceIdx * da);
                this.normal3f(edgeX * nsign, edgeY * nsign, nz * nsign);
                GL11.glVertex3f(edgeX * baseRadius, edgeY * baseRadius, 0.0F);
                GL11.glVertex3f(edgeX * topRadius, edgeY * topRadius, height);
            }

            GL11.glEnd();
        }
    }
}
