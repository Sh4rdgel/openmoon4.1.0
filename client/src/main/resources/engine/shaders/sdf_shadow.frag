#version 330 core
#include <prelude/o_roundedrect.glsl>

out vec4 fragColor;

uniform float shadowSigma;
uniform float shadowStrength;

const int FLAG_TOP_LEFT = 1 << 0;
const int FLAG_TOP_RIGHT = 1 << 1;
const int FLAG_BOTTOM_LEFT = 1 << 2;
const int FLAG_BOTTOM_RIGHT = 1 << 3;
const int CORNER_SAMPLES = 6;
const float SQRT_TWO = 1.41421356237;
const float SQRT_TWO_PI = 2.50662827463;

float cornerRadius(vec2 point, vec2 halfSize)
{
    int corner = point.x < 0.0
        ? (point.y < 0.0 ? FLAG_TOP_LEFT : FLAG_BOTTOM_LEFT)
        : (point.y < 0.0 ? FLAG_TOP_RIGHT : FLAG_BOTTOM_RIGHT);
    bool square = (int(oFlags) & corner) == corner;
    return square ? 0.0 : clamp(oRadius, 0.0, min(halfSize.x, halfSize.y));
}

float erfApproximation(float x)
{
    float absoluteX = abs(x);
    float t = 1.0 / (1.0 + 0.3275911 * absoluteX);
    float polynomial = (((((1.061405429 * t - 1.453152027) * t) + 1.421413741) * t - 0.284496736) * t
        + 0.254829592) * t;
    return sign(x) * (1.0 - polynomial * exp(-absoluteX * absoluteX));
}

float gaussianCdf(float x, float sigma)
{
    return 0.5 + 0.5 * erfApproximation(x / (SQRT_TWO * sigma));
}

float gaussianDensity(float x, float sigma)
{
    return exp(-(x * x) / (2.0 * sigma * sigma)) / (SQRT_TWO_PI * sigma);
}

float blurredSpan(float x, float halfWidth, float sigma)
{
    return gaussianCdf(x + halfWidth, sigma) - gaussianCdf(x - halfWidth, sigma);
}

float blurredRoundedRow(float x, float y, vec2 halfSize, float corner, float sigma)
{
    float intoCorner = min(halfSize.y - corner - abs(y), 0.0);
    float halfWidth = halfSize.x - corner + sqrt(max(corner * corner - intoCorner * intoCorner, 0.0));
    return blurredSpan(x, halfWidth, sigma);
}

float gaussianBoxCoverage(vec2 point, vec2 halfSize, float corner, float sigma)
{
    if (corner <= 1e-3) {
        return blurredSpan(point.x, halfSize.x, sigma) * blurredSpan(point.y, halfSize.y, sigma);
    }

    float start = clamp(-3.0 * sigma, point.y - halfSize.y, point.y + halfSize.y);
    float end = clamp(3.0 * sigma, point.y - halfSize.y, point.y + halfSize.y);
    float sampleStep = (end - start) / float(CORNER_SAMPLES);
    float offset = start + sampleStep * 0.5;
    float coverage = 0.0;
    for (int i = 0; i < CORNER_SAMPLES; i++) {
        coverage += blurredRoundedRow(point.x, point.y - offset, halfSize, corner, sigma)
            * gaussianDensity(offset, sigma) * sampleStep;
        offset += sampleStep;
    }
    return clamp(coverage, 0.0, 1.0);
}

void main(void)
{
    vec2 halfSize = oSize / 2.0;
    vec2 point = oPosition * oScreenSize - oOrigin - halfSize;
    float coverage = gaussianBoxCoverage(point, halfSize, cornerRadius(point, halfSize), shadowSigma);
    float alpha = clamp(oColor.a * coverage * shadowStrength, 0.0, 1.0);
    fragColor = vec4(oColor.rgb * alpha, alpha);
}
