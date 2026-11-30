#version 330 core
#include <prelude/slug.glsl>

in vec2 oLocal;
in vec2 oPixelSize;
in vec3 oGlyph;

out vec4 fragColor;

void main() {
    // 16 samples per pixel: four quarter pixel columns of four samples each, staggered by 1/16 px vertically
    vec2 pixelSize = oPixelSize * SLUG_SOFTNESS;
    vec2 columnPxSize = vec2(pixelSize.x * 0.25, pixelSize.y);
    int header = int(oGlyph.x + 0.5);
    float coverage = 0.0;
    for (int column = 0; column < 4; column++) {
        float offset = float(column) - 1.5;
        vec2 columnCenter = oLocal + vec2(offset * 0.25, offset / 16.0) * pixelSize;
        coverage += slugCoverage(columnCenter, header, columnPxSize, oGlyph.yz);
    }
    fragColor = vec4(coverage * 0.25);
}
