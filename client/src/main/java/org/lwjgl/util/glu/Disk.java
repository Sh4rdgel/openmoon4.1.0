package org.lwjgl.util.glu;

import org.lwjgl.opengl.GL11;

public class Disk extends Quadric {
    public void draw(float innerRadius, float outerRadius, int slices, int loops) {
        if (super.normals != 100002) {
            if (super.orientation == 100020) {
                GL11.glNormal3f(0.0F, 0.0F, 1.0F);
            } else {
                GL11.glNormal3f(0.0F, 0.0F, -1.0F);
            }
        }

        float da = (float) (Math.PI * 2) / slices;
        float dr = (outerRadius - innerRadius) / loops;
        switch (super.drawStyle) {
            case 100010:
                GL11.glBegin(0);

                for (int pointSliceIdx = 0; pointSliceIdx < slices; pointSliceIdx++) {
                    float pointAngle = pointSliceIdx * da;
                    float pointX = this.sin(pointAngle);
                    float pointY = this.cos(pointAngle);

                    for (int pointLoopIdx = 0; pointLoopIdx <= loops; pointLoopIdx++) {
                        float pointRadius = innerRadius * pointLoopIdx * dr;
                        GL11.glVertex2f(pointRadius * pointX, pointRadius * pointY);
                    }
                }

                GL11.glEnd();
                break;
            case 100011:
                for (int ringLoopIdx = 0; ringLoopIdx <= loops; ringLoopIdx++) {
                    float ringRadius = innerRadius + ringLoopIdx * dr;
                    GL11.glBegin(2);

                    for (int ringSliceIdx = 0; ringSliceIdx < slices; ringSliceIdx++) {
                        float ringAngle = ringSliceIdx * da;
                        GL11.glVertex2f(ringRadius * this.sin(ringAngle), ringRadius * this.cos(ringAngle));
                    }

                    GL11.glEnd();
                }

                for (int spokeSliceIdx = 0; spokeSliceIdx < slices; spokeSliceIdx++) {
                    float spokeAngle = spokeSliceIdx * da;
                    float spokeX = this.sin(spokeAngle);
                    float spokeY = this.cos(spokeAngle);
                    GL11.glBegin(3);

                    for (int spokeLoopIdx = 0; spokeLoopIdx <= loops; spokeLoopIdx++) {
                        float spokeRadius = innerRadius + spokeLoopIdx * dr;
                        GL11.glVertex2f(spokeRadius * spokeX, spokeRadius * spokeY);
                    }

                    GL11.glEnd();
                }
                break;
            case 100012:
                float dt = 2.0F * outerRadius;
                float r1 = innerRadius;

                for (int fillLoopIdx = 0; fillLoopIdx < loops; fillLoopIdx++) {
                    float r2 = r1 + dr;
                    if (super.orientation == 100020) {
                        GL11.glBegin(8);

                        for (int outSliceIdx = 0; outSliceIdx <= slices; outSliceIdx++) {
                            float outAngle;
                            if (outSliceIdx == slices) {
                                outAngle = 0.0F;
                            } else {
                                outAngle = outSliceIdx * da;
                            }

                            float outSin = this.sin(outAngle);
                            float outCos = this.cos(outAngle);
                            this.TXTR_COORD(0.5F + outSin * r2 / dt, 0.5F + outCos * r2 / dt);
                            GL11.glVertex2f(r2 * outSin, r2 * outCos);
                            this.TXTR_COORD(0.5F + outSin * r1 / dt, 0.5F + outCos * r1 / dt);
                            GL11.glVertex2f(r1 * outSin, r1 * outCos);
                        }

                        GL11.glEnd();
                    } else {
                        GL11.glBegin(8);

                        for (int inSliceIdx = slices; inSliceIdx >= 0; inSliceIdx--) {
                            float inAngle;
                            if (inSliceIdx == slices) {
                                inAngle = 0.0F;
                            } else {
                                inAngle = inSliceIdx * da;
                            }

                            float inSin = this.sin(inAngle);
                            float inCos = this.cos(inAngle);
                            this.TXTR_COORD(0.5F - inSin * r2 / dt, 0.5F + inCos * r2 / dt);
                            GL11.glVertex2f(r2 * inSin, r2 * inCos);
                            this.TXTR_COORD(0.5F - inSin * r1 / dt, 0.5F + inCos * r1 / dt);
                            GL11.glVertex2f(r1 * inSin, r1 * inCos);
                        }

                        GL11.glEnd();
                    }

                    r1 = r2;
                }
                break;
            case 100013:
                if (innerRadius != 0.0) {
                    GL11.glBegin(2);

                    for (float innerAngle = 0.0F; innerAngle < (float) (Math.PI * 2); innerAngle += da) {
                        float innerX = innerRadius * this.sin(innerAngle);
                        float innerY = innerRadius * this.cos(innerAngle);
                        GL11.glVertex2f(innerX, innerY);
                    }

                    GL11.glEnd();
                }

                GL11.glBegin(2);

                for (float outerAngle = 0.0F; outerAngle < (float) (Math.PI * 2); outerAngle += da) {
                    float outerX = outerRadius * this.sin(outerAngle);
                    float outerY = outerRadius * this.cos(outerAngle);
                    GL11.glVertex2f(outerX, outerY);
                }

                GL11.glEnd();
        }
    }
}
