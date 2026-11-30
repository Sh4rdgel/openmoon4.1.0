#version 330 core
#include <prelude/o_slug_text.glsl>
#include <prelude/slug.glsl>
#include <mask/scissor.glsl>
#include <mask/gradient.glsl>

out vec4 fragColor;

uniform sampler2D slugAtlas;
uniform vec2 atlasSize;

uniform Stencil stencil;

// oGlyph = (band header, mode, horizontal dilation, vertical dilation)
const float MODE_CACHED = 0.5;
const float MODE_SOLID = 1.5;

void main() {
    // Process stencil
    vec2 stenPos = oPosition;
    vec4 stenArea = stencil.area;
    bool stenReq = stencil.required == 1;
    bool exceeds = stenPos.x < stenArea.x || stenPos.y < stenArea.y || stenPos.x > stenArea.z || stenPos.y > stenArea.w;
    if (stenReq && exceeds)
    {
        discard;
    }

    vec2 pxSize = max(fwidth(oLocal), vec2(1e-5));
    float coverage;
    if (oGlyph.y > MODE_SOLID) {
        coverage = 1.0;
    } else if (oGlyph.y > MODE_CACHED) {
        // oBounds holds the atlas rect of the slot, keep bilinear sampling inside of it
        vec2 halfTexel = 0.5 / atlasSize;
        vec2 uv = clamp(oAtlasCoord, oBounds.xy + halfTexel, oBounds.zw - halfTexel);
        coverage = texture(slugAtlas, uv).r;
    } else {
        vec2 margin = max(pxSize * 0.5 * SLUG_SOFTNESS, vec2(1e-3)) + abs(oGlyph.zw);
        if (any(lessThan(oLocal, oBounds.xy - margin)) || any(greaterThan(oLocal, oBounds.zw + margin))) {
            discard;
        }
        coverage = slugCoverage(oLocal, int(oGlyph.x + 0.5), pxSize * SLUG_SOFTNESS, oGlyph.zw);
    }
    if (coverage <= 0.0) {
        discard;
    }
    vec4 finalColor = vec4(oColor.rgb, oColor.a * coverage);
    fragColor = applyGradientMaskTo(finalColor);
}
