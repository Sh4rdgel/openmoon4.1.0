#version 330 core
#include <prelude/o_entity_outline.glsl>
#include <mask/scissor.glsl>

out vec4 fragColor;

uniform sampler2D tex;
uniform vec2 texelSize;
uniform vec4 u_jumpDistance;
uniform int fuck;

void main(void)
{
    ivec2 size = ivec2(texelSize);
    ivec2 pixel = ivec2(oTexCoord * texelSize);
    int jumpDist = int(round(u_jumpDistance.x));

    vec2 bestSeed = vec2(0.0);
    float bestDist = 3.4e38;
    for (int y = -1; y <= 1; y++) {
        for (int x = -1; x <= 1; x++) {
            ivec2 samplePos = pixel + ivec2(x, y) * jumpDist;
            if (any(lessThan(samplePos, ivec2(0))) || any(greaterThanEqual(samplePos, size))) {
                continue;
            }
            vec2 seed = texelFetch(tex, samplePos, 0).xy;
            if (seed.x <= 0.0 || seed.y <= 0.0) {
                continue;
            }
            vec2 delta = floor(seed * texelSize) - vec2(pixel);
            float dist = dot(delta, delta);
            if (dist < bestDist) {
                bestDist = dist;
                bestSeed = seed;
            }
        }
    }

    fragColor = vec4(bestSeed, 0.0, 1.0);
}
