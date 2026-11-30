package com.moon.client.render;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class SlugBandBuilder {
    private static final int Kd = 16;
    private static final int Ke = 3;
    private static final float Kf = 1.0F;

    public static int a(SlugFloatBuffer bandBuffer, SlugFloatBuffer curveBuffer, List<SlugQuadraticCurve> curves, float windingSign) {
        int bandCount = Math.clamp(curves.size() / 3, 1, 16);
        int headerIndex = bandBuffer.e(bandCount, windingSign, 0.0F, 0.0F);

        for (int band = 0; band <= bandCount; band++) {
            bandBuffer.e(0.0F, 0.0F, 0.0F, 0.0F);
        }

        float bandHeight = 1.0F / bandCount;
        float padding = bandHeight * 1.0F;
        List<SlugQuadraticCurve> bandCurves = new ArrayList<>();

        for (int band = 0; band <= bandCount; band++) {
            boolean isFallbackBand = band == bandCount;
            float bandMinY = band * bandHeight - padding;
            float bandMaxY = (band + 1) * bandHeight + padding;
            bandCurves.clear();

            for (SlugQuadraticCurve curve : curves) {
                if (!(curve.maxY() - curve.minY() <= 1.0E-7F) && (isFallbackBand || curve.maxY() >= bandMinY && curve.minY() <= bandMaxY)) {
                    bandCurves.add(curve);
                }
            }

            float minX = Float.POSITIVE_INFINITY;
            float maxX = Float.NEGATIVE_INFINITY;

            for (SlugQuadraticCurve curve : bandCurves) {
                minX = Math.min(minX, curve.minX());
                maxX = Math.max(maxX, curve.maxX());
            }

            float splitX = bandCurves.isEmpty() ? 0.5F : (minX + maxX) * 0.5F;
            int curveStart = curveBuffer.wE() / 2;
            bandBuffer.a(headerIndex + 1 + band, curveStart, bandCurves.size(), splitX, 0.0F);
            bandCurves.sort(Comparator.comparingDouble(SlugQuadraticCurve::maxX).reversed());

            for (SlugQuadraticCurve curve : bandCurves) {
                a(curveBuffer, curve);
            }

            bandCurves.sort(Comparator.comparingDouble(SlugQuadraticCurve::minX));

            for (SlugQuadraticCurve curve : bandCurves) {
                a(curveBuffer, curve);
            }
        }

        return headerIndex;
    }

    private static void a(SlugFloatBuffer curveBuffer, SlugQuadraticCurve curve) {
        curveBuffer.e(curve.x0(), curve.y0(), curve.x1(), curve.y1());
        curveBuffer.e(curve.x2(), curve.y2(), curve.minY(), curve.maxY());
    }
}
