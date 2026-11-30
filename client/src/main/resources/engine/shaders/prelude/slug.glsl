// Slug glyph coverage: casts horizontal rays from four sub samples and accumulates the winding of every quadratic
// curve they cross, the crossing distance is turned into a soft ramp which provides the anti aliasing.
uniform sampler2D slugCurves;
uniform sampler2D slugBands;

const int SLUG_DATA_SHIFT = 12;
// Widens the anti aliasing filter beyond one pixel for a softer look
const float SLUG_SOFTNESS = 1.0;
const float SLUG_BAND_MARGIN = 1.0;

vec4 slugFetch(sampler2D data, int index) {
    return texelFetch(data, ivec2(index & ((1 << SLUG_DATA_SHIFT) - 1), index >> SLUG_DATA_SHIFT), 0);
}

vec4 slugUnitIntervalMask(vec4 value) {
    return step(vec4(0.0), value) * (vec4(1.0) - step(vec4(1.0), value));
}

vec4 slugWinding(vec4 sampleX, vec4 sampleY, vec4 xCurve, vec3 yCurve, vec2 bbox, float invPxSizeX, float shift) {
    float a = yCurve.y;
    float b = yCurve.z;
    vec4 c = vec4(yCurve.x) - sampleY;
    vec4 sampleMask = step(vec4(bbox.x), sampleY) * step(sampleY, vec4(bbox.y)) * step(sampleX, vec4(xCurve.w));
    if (!any(greaterThan(sampleMask, vec4(0.0)))) {
        return vec4(0.0);
    }

    // Each crossing is moved by the dilation along the direction of the outline normal
    if (abs(a) < 1e-6) {
        if (abs(b) <= 1e-6) {
            return vec4(0.0);
        }
        vec4 t = -c / b;
        float direction = sign(b);
        vec4 xt = (xCurve.z * t + xCurve.y) * t + xCurve.x + direction * shift;
        vec4 coverage = clamp((xt - sampleX) * invPxSizeX + 0.5, 0.0, 1.0);
        return coverage * direction * sampleMask * slugUnitIntervalMask(t);
    }

    vec4 disc = b * b - 4.0 * a * c;
    vec4 sqrtD = sqrt(max(disc, vec4(0.0)));
    float sgn = b >= 0.0 ? 1.0 : -1.0;
    float inverseA = 1.0 / a;
    float twoA = 2.0 * a;
    vec4 q = -0.5 * (b + sgn * sqrtD);
    vec4 nonZeroQ = vec4(greaterThan(abs(q), vec4(1e-7)));
    vec4 safeQ = mix(vec4(1.0), q, nonZeroQ);
    vec4 t1 = q * inverseA;
    vec4 t2 = c / safeQ;
    vec4 direction1 = sign(twoA * t1 + b);
    vec4 direction2 = sign(twoA * t2 + b);
    vec4 xt1 = (xCurve.z * t1 + xCurve.y) * t1 + xCurve.x + direction1 * shift;
    vec4 xt2 = (xCurve.z * t2 + xCurve.y) * t2 + xCurve.x + direction2 * shift;
    vec4 root1 = clamp((xt1 - sampleX) * invPxSizeX + 0.5, 0.0, 1.0) * direction1 * slugUnitIntervalMask(t1);
    vec4 root2 = clamp((xt2 - sampleX) * invPxSizeX + 0.5, 0.0, 1.0) * direction2 * slugUnitIntervalMask(t2)
        * nonZeroQ;
    return (root1 + root2) * sampleMask * step(vec4(0.0), disc);
}

float slugSampleCoverage(vec4 winding) {
    return dot(clamp(abs(winding), 0.0, 1.0), vec4(0.25));
}

// Vertical dilation widens or thins horizontal strokes by also sampling above and below the pixel, all three rows of
// samples share a single pass over the curves
float slugCoverage(vec2 p, int header, vec2 pxSize, vec2 dilation) {
    vec4 info = slugFetch(slugBands, header);
    int bandCount = int(info.x + 0.5);
    float orientation = info.y;
    bool dilated = dilation.y != 0.0;
    float spreadY = abs(dilation.y);
    float centerY = p.y + pxSize.y * 1e-4;

    // Four rook samples, each owns a quarter pixel column so the four ramps tile a one pixel box filter
    vec4 sampleX = vec4(p.x) + vec4(-0.375, 0.125, 0.375, -0.125) * pxSize.x;
    vec4 sampleY = vec4(centerY) + vec4(-0.125, -0.375, 0.125, 0.375) * pxSize.y;
    float minY = centerY - 0.375 * pxSize.y - spreadY;
    float maxY = centerY + 0.375 * pxSize.y + spreadY;

    float bandScale = float(bandCount);
    int band = int(clamp(floor(centerY * bandScale), 0.0, bandScale - 1.0));
    float bandLow = band == 0 ? minY : (float(band) - SLUG_BAND_MARGIN) / bandScale;
    float bandHigh = band == bandCount - 1 ? maxY : (float(band) + 1.0 + SLUG_BAND_MARGIN) / bandScale;
    int list = minY >= bandLow && maxY <= bandHigh ? band : bandCount;
    vec4 entry = slugFetch(slugBands, header + 1 + list);
    int listOffset = int(entry.x + 0.5);
    int listCount = int(entry.y + 0.5);

    // Rays left of the split are cast to the left by mirroring the glyph horizontally
    bool right = p.x > entry.z;
    float direction = right ? 1.0 : -1.0;
    vec4 rayX = sampleX * direction;
    float rayMinX = min(min(rayX.x, rayX.y), min(rayX.z, rayX.w));
    float shift = orientation * direction * dilation.x;
    float reach = pxSize.x + abs(shift);
    float invPxSizeX = 4.0 / pxSize.x;
    int first = right ? listOffset : listOffset + listCount;

    vec4 winding = vec4(0.0);
    vec4 windingUp = vec4(0.0);
    vec4 windingDown = vec4(0.0);
    for (int i = 0; i < listCount; i++) {
        vec4 curveA = slugFetch(slugCurves, (first + i) * 2);
        vec4 curveB = slugFetch(slugCurves, (first + i) * 2 + 1);
        vec2 bbox = curveB.zw;
        if (maxY < bbox.x || minY > bbox.y) {
            continue;
        }
        vec3 cx = vec3(curveA.x, curveA.z, curveB.x) * direction;

        // The lists are sorted, once a curve is fully behind the samples all following curves are as well
        float maxCurveX = max(cx.x, max(cx.y, cx.z)) + reach;
        if (rayMinX > maxCurveX) {
            break;
        }

        vec4 xCurve = vec4(cx.x, 2.0 * (cx.y - cx.x), cx.x - 2.0 * cx.y + cx.z, maxCurveX);
        vec3 yCurve = vec3(curveA.y, curveA.y - 2.0 * curveA.w + curveB.y, 2.0 * (curveA.w - curveA.y));
        winding += slugWinding(rayX, sampleY, xCurve, yCurve, bbox, invPxSizeX, shift);
        if (dilated) {
            windingUp += slugWinding(rayX, sampleY + spreadY, xCurve, yCurve, bbox, invPxSizeX, shift);
            windingDown += slugWinding(rayX, sampleY - spreadY, xCurve, yCurve, bbox, invPxSizeX, shift);
        }
    }

    float coverage = slugSampleCoverage(winding);
    if (!dilated) {
        return coverage;
    }
    float up = slugSampleCoverage(windingUp);
    float down = slugSampleCoverage(windingDown);
    return dilation.y > 0.0 ? max(coverage, max(up, down)) : min(coverage, min(up, down));
}
