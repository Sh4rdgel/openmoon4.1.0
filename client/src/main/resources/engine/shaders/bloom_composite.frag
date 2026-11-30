#version 330 core
#include <prelude/o_bloom.glsl>

out vec4 fragColor;

uniform Bloom bloom;

vec4 tent() {
    vec2 r = bloom.texelSize * bloom.radius;
    vec4 sum = texture(bloom.texture, oTexCoord) * 4.0;
    sum += texture(bloom.texture, oTexCoord + vec2(-r.x, 0.0)) * 2.0;
    sum += texture(bloom.texture, oTexCoord + vec2(r.x, 0.0)) * 2.0;
    sum += texture(bloom.texture, oTexCoord + vec2(0.0, -r.y)) * 2.0;
    sum += texture(bloom.texture, oTexCoord + vec2(0.0, r.y)) * 2.0;
    sum += texture(bloom.texture, oTexCoord + vec2(-r.x, -r.y));
    sum += texture(bloom.texture, oTexCoord + vec2(r.x, -r.y));
    sum += texture(bloom.texture, oTexCoord + vec2(-r.x, r.y));
    sum += texture(bloom.texture, oTexCoord + vec2(r.x, r.y));
    return sum / 16.0;
}

const float CORE_EXPOSURE = 3.0;
const float CORE_WHITENESS = 0.9;

void main() {
    if (bloom.doStencil && texture(bloom.stencil, oTexCoord).a > 0.0) {
        discard;
    }
    vec4 core = texture(bloom.base, oTexCoord);
    float line = core.a * core.a;
    vec3 lineColor = mix(core.rgb, vec3(1.0), CORE_WHITENESS);
    vec4 glow = tent() * bloom.intensity;
    vec3 color = vec3(1.0) - exp(-(lineColor * line * CORE_EXPOSURE + glow.rgb));
    float coverage = max(line, (1.0 - exp(-glow.a)) * bloom.opacity);
    fragColor = vec4(color, coverage);
}
