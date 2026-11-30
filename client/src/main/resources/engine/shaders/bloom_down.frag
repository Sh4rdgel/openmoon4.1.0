#version 330 core
#include <prelude/o_bloom.glsl>

out vec4 fragColor;

uniform Bloom bloom;

const float TENT[4] = float[](1.0, 3.0, 3.0, 1.0);

vec4 fetchTexel(ivec2 position, ivec2 size) {
    if (position.x < 0 || position.y < 0 || position.x >= size.x || position.y >= size.y) {
        return vec4(0.0);
    }
    vec4 color = texelFetch(bloom.texture, position, 0);
    color.rgb *= color.a;
    return color;
}

vec4 sourceDownsample() {
    ivec2 size = textureSize(bloom.texture, 0);
    ivec2 base = ivec2(gl_FragCoord.xy) * 2 - 1;
    vec4 sum = vec4(0.0);
    for (int y = 0; y < 4; y++) {
        for (int x = 0; x < 4; x++) {
            sum += fetchTexel(base + ivec2(x, y), size) * (TENT[x] * TENT[y]);
        }
    }
    return sum / 64.0;
}

vec4 fetch(vec2 offset) {
    return texture(bloom.texture, oTexCoord + offset * bloom.texelSize);
}

vec4 levelDownsample() {
    vec4 a = fetch(vec2(-2.0, 2.0));
    vec4 b = fetch(vec2(0.0, 2.0));
    vec4 c = fetch(vec2(2.0, 2.0));
    vec4 d = fetch(vec2(-2.0, 0.0));
    vec4 e = fetch(vec2(0.0, 0.0));
    vec4 f = fetch(vec2(2.0, 0.0));
    vec4 g = fetch(vec2(-2.0, -2.0));
    vec4 h = fetch(vec2(0.0, -2.0));
    vec4 i = fetch(vec2(2.0, -2.0));
    vec4 j = fetch(vec2(-1.0, 1.0));
    vec4 k = fetch(vec2(1.0, 1.0));
    vec4 l = fetch(vec2(-1.0, -1.0));
    vec4 m = fetch(vec2(1.0, -1.0));
    return e * 0.125
        + (a + c + g + i) * 0.03125
        + (b + d + f + h) * 0.0625
        + (j + k + l + m) * 0.125;
}

void main() {
    fragColor = bloom.premultiply ? sourceDownsample() : levelDownsample();
}
