package org.lwjgl.util.glu;

import org.lwjgl.opengl.GL11;

public class Sphere extends Quadric {
    public void draw(float radius, int slices, int stacks) {
        boolean normalsEnabled = super.normals != 100002;
        float nsign;
        if (super.orientation == 100021) {
            nsign = -1.0F;
        } else {
            nsign = 1.0F;
        }

        float drho = (float) Math.PI / stacks;
        float dtheta = (float) (Math.PI * 2) / slices;
        if (super.drawStyle == 100012) {
            if (!super.textureFlag) {
                GL11.glBegin(6);
                GL11.glNormal3f(0.0F, 0.0F, 1.0F);
                GL11.glVertex3f(0.0F, 0.0F, nsign * radius);

                for (int topSliceIdx = 0; topSliceIdx <= slices; topSliceIdx++) {
                    float topTheta = topSliceIdx == slices ? 0.0F : topSliceIdx * dtheta;
                    float topX = -this.sin(topTheta) * this.sin(drho);
                    float topY = this.cos(topTheta) * this.sin(drho);
                    float topZ = nsign * this.cos(drho);
                    if (normalsEnabled) {
                        GL11.glNormal3f(topX * nsign, topY * nsign, topZ * nsign);
                    }

                    GL11.glVertex3f(topX * radius, topY * radius, topZ * radius);
                }

                GL11.glEnd();
            }

            float ds = 1.0F / slices;
            float dt = 1.0F / stacks;
            float tCoord = 1.0F;
            byte imin;
            int imax;
            if (super.textureFlag) {
                imin = 0;
                imax = stacks;
            } else {
                imin = 1;
                imax = stacks - 1;
            }

            for (int stackIdx = imin; stackIdx < imax; stackIdx++) {
                float rho = stackIdx * drho;
                GL11.glBegin(8);
                float sCoord = 0.0F;

                for (int sliceIdx = 0; sliceIdx <= slices; sliceIdx++) {
                    float theta = sliceIdx == slices ? 0.0F : sliceIdx * dtheta;
                    float nx = -this.sin(theta) * this.sin(rho);
                    float ny = this.cos(theta) * this.sin(rho);
                    float nz = nsign * this.cos(rho);
                    if (normalsEnabled) {
                        GL11.glNormal3f(nx * nsign, ny * nsign, nz * nsign);
                    }

                    this.TXTR_COORD(sCoord, tCoord);
                    GL11.glVertex3f(nx * radius, ny * radius, nz * radius);
                    nx = -this.sin(theta) * this.sin(rho + drho);
                    ny = this.cos(theta) * this.sin(rho + drho);
                    nz = nsign * this.cos(rho + drho);
                    if (normalsEnabled) {
                        GL11.glNormal3f(nx * nsign, ny * nsign, nz * nsign);
                    }

                    this.TXTR_COORD(sCoord, tCoord - dt);
                    sCoord += ds;
                    GL11.glVertex3f(nx * radius, ny * radius, nz * radius);
                }

                GL11.glEnd();
                tCoord -= dt;
            }

            if (!super.textureFlag) {
                GL11.glBegin(6);
                GL11.glNormal3f(0.0F, 0.0F, -1.0F);
                GL11.glVertex3f(0.0F, 0.0F, -radius * nsign);
                float bottomRho = (float) Math.PI - drho;
                float capS = 1.0F;

                for (int bottomSliceIdx = slices; bottomSliceIdx >= 0; bottomSliceIdx--) {
                    float bottomTheta = bottomSliceIdx == slices ? 0.0F : bottomSliceIdx * dtheta;
                    float bottomX = -this.sin(bottomTheta) * this.sin(bottomRho);
                    float bottomY = this.cos(bottomTheta) * this.sin(bottomRho);
                    float bottomZ = nsign * this.cos(bottomRho);
                    if (normalsEnabled) {
                        GL11.glNormal3f(bottomX * nsign, bottomY * nsign, bottomZ * nsign);
                    }

                    capS -= ds;
                    GL11.glVertex3f(bottomX * radius, bottomY * radius, bottomZ * radius);
                }

                GL11.glEnd();
            }
        } else if (super.drawStyle != 100011 && super.drawStyle != 100013) {
            if (super.drawStyle == 100010) {
                GL11.glBegin(0);
                if (normalsEnabled) {
                    GL11.glNormal3f(0.0F, 0.0F, nsign);
                }

                GL11.glVertex3f(0.0F, 0.0F, radius);
                if (normalsEnabled) {
                    GL11.glNormal3f(0.0F, 0.0F, -nsign);
                }

                GL11.glVertex3f(0.0F, 0.0F, -radius);

                for (int pointStackIdx = 1; pointStackIdx < stacks - 1; pointStackIdx++) {
                    float pointRho = pointStackIdx * drho;

                    for (int pointSliceIdx = 0; pointSliceIdx < slices; pointSliceIdx++) {
                        float pointTheta = pointSliceIdx * dtheta;
                        float pointX = this.cos(pointTheta) * this.sin(pointRho);
                        float pointY = this.sin(pointTheta) * this.sin(pointRho);
                        float pointZ = this.cos(pointRho);
                        if (normalsEnabled) {
                            GL11.glNormal3f(pointX * nsign, pointY * nsign, pointZ * nsign);
                        }

                        GL11.glVertex3f(pointX * radius, pointY * radius, pointZ * radius);
                    }
                }

                GL11.glEnd();
            }
        } else {
            for (int latStackIdx = 1; latStackIdx < stacks; latStackIdx++) {
                float latRho = latStackIdx * drho;
                GL11.glBegin(2);

                for (int latSliceIdx = 0; latSliceIdx < slices; latSliceIdx++) {
                    float latTheta = latSliceIdx * dtheta;
                    float latX = this.cos(latTheta) * this.sin(latRho);
                    float latY = this.sin(latTheta) * this.sin(latRho);
                    float latZ = this.cos(latRho);
                    if (normalsEnabled) {
                        GL11.glNormal3f(latX * nsign, latY * nsign, latZ * nsign);
                    }

                    GL11.glVertex3f(latX * radius, latY * radius, latZ * radius);
                }

                GL11.glEnd();
            }

            for (int lonSliceIdx = 0; lonSliceIdx < slices; lonSliceIdx++) {
                float lonTheta = lonSliceIdx * dtheta;
                GL11.glBegin(3);

                for (int lonStackIdx = 0; lonStackIdx <= stacks; lonStackIdx++) {
                    float lonRho = lonStackIdx * drho;
                    float lonX = this.cos(lonTheta) * this.sin(lonRho);
                    float lonY = this.sin(lonTheta) * this.sin(lonRho);
                    float lonZ = this.cos(lonRho);
                    if (normalsEnabled) {
                        GL11.glNormal3f(lonX * nsign, lonY * nsign, lonZ * nsign);
                    }

                    GL11.glVertex3f(lonX * radius, lonY * radius, lonZ * radius);
                }

                GL11.glEnd();
            }
        }
    }
}
