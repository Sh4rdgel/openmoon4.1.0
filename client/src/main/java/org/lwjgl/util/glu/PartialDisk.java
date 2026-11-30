package org.lwjgl.util.glu;

import org.lwjgl.opengl.GL11;

public class PartialDisk extends Quadric {
    private static final int CACHE_SIZE = 240;

    public void draw(float innerRadius, float outerRadius, int slices, int loops, float startAngle, float sweepAngle) {
        float[] sinCache = new float[240];
        float[] cosCache = new float[240];
        float texLow = 0.0F;
        float texHigh = 0.0F;
        if (slices >= 240) {
            slices = 239;
        }

        if (slices >= 2 && loops >= 1 && !(outerRadius <= 0.0F) && !(innerRadius < 0.0F) && !(innerRadius > outerRadius)) {
            if (sweepAngle < -360.0F) {
                sweepAngle = 360.0F;
            }

            if (sweepAngle > 360.0F) {
                sweepAngle = 360.0F;
            }

            if (sweepAngle < 0.0F) {
                startAngle += sweepAngle;
                sweepAngle = -sweepAngle;
            }

            int slices2;
            if (sweepAngle == 360.0F) {
                slices2 = slices;
            } else {
                slices2 = slices + 1;
            }

            float deltaRadius = outerRadius - innerRadius;
            float angleOffset = startAngle / 180.0F * (float) Math.PI;

            for (int i = 0; i <= slices; i++) {
                float angle = angleOffset + (float) Math.PI * sweepAngle / 180.0F * i / slices;
                sinCache[i] = this.sin(angle);
                cosCache[i] = this.cos(angle);
            }

            if (sweepAngle == 360.0F) {
                sinCache[slices] = sinCache[0];
                cosCache[slices] = cosCache[0];
            }

            switch (super.normals) {
                case 100000:
                case 100001:
                    if (super.orientation == 100020) {
                        GL11.glNormal3f(0.0F, 0.0F, 1.0F);
                    } else {
                        GL11.glNormal3f(0.0F, 0.0F, -1.0F);
                    }
                case 100002:
            }

            switch (super.drawStyle) {
                case 100010:
                    GL11.glBegin(0);

                    for (int pointSlice = 0; pointSlice < slices2; pointSlice++) {
                        float pointX = sinCache[pointSlice];
                        float pointY = cosCache[pointSlice];

                        for (int pointLoop = 0; pointLoop <= loops; pointLoop++) {
                            float pointRadius = outerRadius - deltaRadius * ((float)pointLoop / loops);
                            if (super.textureFlag) {
                                texLow = pointRadius / outerRadius / 2.0F;
                                GL11.glTexCoord2f(texLow * sinCache[pointSlice] + 0.5F, texLow * cosCache[pointSlice] + 0.5F);
                            }

                            GL11.glVertex3f(pointRadius * pointX, pointRadius * pointY, 0.0F);
                        }
                    }

                    GL11.glEnd();
                    break;
                case 100011:
                    if (innerRadius == outerRadius) {
                        GL11.glBegin(3);

                        for (int ringIdx = 0; ringIdx <= slices; ringIdx++) {
                            if (super.textureFlag) {
                                GL11.glTexCoord2f(sinCache[ringIdx] / 2.0F + 0.5F, cosCache[ringIdx] / 2.0F + 0.5F);
                            }

                            GL11.glVertex3f(innerRadius * sinCache[ringIdx], innerRadius * cosCache[ringIdx], 0.0F);
                        }

                        GL11.glEnd();
                    } else {
                        for (int lineLoop = 0; lineLoop <= loops; lineLoop++) {
                            float lineRadius = outerRadius - deltaRadius * ((float)lineLoop / loops);
                            if (super.textureFlag) {
                                texLow = lineRadius / outerRadius / 2.0F;
                            }

                            GL11.glBegin(3);

                            for (int lineSlice = 0; lineSlice <= slices; lineSlice++) {
                                if (super.textureFlag) {
                                    GL11.glTexCoord2f(texLow * sinCache[lineSlice] + 0.5F, texLow * cosCache[lineSlice] + 0.5F);
                                }

                                GL11.glVertex3f(lineRadius * sinCache[lineSlice], lineRadius * cosCache[lineSlice], 0.0F);
                            }

                            GL11.glEnd();
                        }

                        for (int spokeSlice = 0; spokeSlice < slices2; spokeSlice++) {
                            float spokeX = sinCache[spokeSlice];
                            float spokeY = cosCache[spokeSlice];
                            GL11.glBegin(3);

                            for (int spokeLoop = 0; spokeLoop <= loops; spokeLoop++) {
                                float spokeRadius = outerRadius - deltaRadius * ((float)spokeLoop / loops);
                                if (super.textureFlag) {
                                    texLow = spokeRadius / outerRadius / 2.0F;
                                }

                                if (super.textureFlag) {
                                    GL11.glTexCoord2f(texLow * sinCache[spokeSlice] + 0.5F, texLow * cosCache[spokeSlice] + 0.5F);
                                }

                                GL11.glVertex3f(spokeRadius * spokeX, spokeRadius * spokeY, 0.0F);
                            }

                            GL11.glEnd();
                        }
                    }
                    break;
                case 100012:
                    int finish;
                    if (innerRadius != 0.0F) {
                        finish = loops;
                    } else {
                        finish = loops - 1;
                        GL11.glBegin(6);
                        if (super.textureFlag) {
                            GL11.glTexCoord2f(0.5F, 0.5F);
                        }

                        GL11.glVertex3f(0.0F, 0.0F, 0.0F);
                        float fanRadius = outerRadius - deltaRadius * ((float)(loops - 1) / loops);
                        if (super.textureFlag) {
                            texLow = fanRadius / outerRadius / 2.0F;
                        }

                        if (super.orientation == 100020) {
                            for (int fanOutSlice = slices; fanOutSlice >= 0; fanOutSlice--) {
                                if (super.textureFlag) {
                                    GL11.glTexCoord2f(texLow * sinCache[fanOutSlice] + 0.5F, texLow * cosCache[fanOutSlice] + 0.5F);
                                }

                                GL11.glVertex3f(fanRadius * sinCache[fanOutSlice], fanRadius * cosCache[fanOutSlice], 0.0F);
                            }
                        } else {
                            for (int fanInSlice = 0; fanInSlice <= slices; fanInSlice++) {
                                if (super.textureFlag) {
                                    GL11.glTexCoord2f(texLow * sinCache[fanInSlice] + 0.5F, texLow * cosCache[fanInSlice] + 0.5F);
                                }

                                GL11.glVertex3f(fanRadius * sinCache[fanInSlice], fanRadius * cosCache[fanInSlice], 0.0F);
                            }
                        }

                        GL11.glEnd();
                    }

                    for (int fillLoop = 0; fillLoop < finish; fillLoop++) {
                        float radiusLow = outerRadius - deltaRadius * ((float)fillLoop / loops);
                        float radiusHigh = outerRadius - deltaRadius * ((float)(fillLoop + 1) / loops);
                        if (super.textureFlag) {
                            texLow = radiusLow / outerRadius / 2.0F;
                            texHigh = radiusHigh / outerRadius / 2.0F;
                        }

                        GL11.glBegin(8);

                        for (int fillSlice = 0; fillSlice <= slices; fillSlice++) {
                            if (super.orientation == 100020) {
                                if (super.textureFlag) {
                                    GL11.glTexCoord2f(texLow * sinCache[fillSlice] + 0.5F, texLow * cosCache[fillSlice] + 0.5F);
                                }

                                GL11.glVertex3f(radiusLow * sinCache[fillSlice], radiusLow * cosCache[fillSlice], 0.0F);
                                if (super.textureFlag) {
                                    GL11.glTexCoord2f(texHigh * sinCache[fillSlice] + 0.5F, texHigh * cosCache[fillSlice] + 0.5F);
                                }

                                GL11.glVertex3f(radiusHigh * sinCache[fillSlice], radiusHigh * cosCache[fillSlice], 0.0F);
                            } else {
                                if (super.textureFlag) {
                                    GL11.glTexCoord2f(texHigh * sinCache[fillSlice] + 0.5F, texHigh * cosCache[fillSlice] + 0.5F);
                                }

                                GL11.glVertex3f(radiusHigh * sinCache[fillSlice], radiusHigh * cosCache[fillSlice], 0.0F);
                                if (super.textureFlag) {
                                    GL11.glTexCoord2f(texLow * sinCache[fillSlice] + 0.5F, texLow * cosCache[fillSlice] + 0.5F);
                                }

                                GL11.glVertex3f(radiusLow * sinCache[fillSlice], radiusLow * cosCache[fillSlice], 0.0F);
                            }
                        }

                        GL11.glEnd();
                    }
                    break;
                case 100013:
                    if (sweepAngle < 360.0F) {
                        for (int edgeIdx = 0; edgeIdx <= slices; edgeIdx += slices) {
                            float edgeX = sinCache[edgeIdx];
                            float edgeY = cosCache[edgeIdx];
                            GL11.glBegin(3);

                            for (int edgeLoop = 0; edgeLoop <= loops; edgeLoop++) {
                                float edgeRadius = outerRadius - deltaRadius * ((float)edgeLoop / loops);
                                if (super.textureFlag) {
                                    texLow = edgeRadius / outerRadius / 2.0F;
                                    GL11.glTexCoord2f(texLow * sinCache[edgeIdx] + 0.5F, texLow * cosCache[edgeIdx] + 0.5F);
                                }

                                GL11.glVertex3f(edgeRadius * edgeX, edgeRadius * edgeY, 0.0F);
                            }

                            GL11.glEnd();
                        }
                    }

                    for (int arcLoop = 0; arcLoop <= loops; arcLoop += loops) {
                        float arcRadius = outerRadius - deltaRadius * ((float)arcLoop / loops);
                        if (super.textureFlag) {
                            texLow = arcRadius / outerRadius / 2.0F;
                        }

                        GL11.glBegin(3);

                        for (int arcSlice = 0; arcSlice <= slices; arcSlice++) {
                            if (super.textureFlag) {
                                GL11.glTexCoord2f(texLow * sinCache[arcSlice] + 0.5F, texLow * cosCache[arcSlice] + 0.5F);
                            }

                            GL11.glVertex3f(arcRadius * sinCache[arcSlice], arcRadius * cosCache[arcSlice], 0.0F);
                        }

                        GL11.glEnd();
                        if (innerRadius == outerRadius) {
                            break;
                        }
                    }
            }
        } else {
            System.err.println("PartialDisk: GLU_INVALID_VALUE");
        }
    }
}
