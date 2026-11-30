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

void main() {
    vec4 base = texture(bloom.base, oTexCoord);
    fragColor = base + tent() * bloom.spread;
}
