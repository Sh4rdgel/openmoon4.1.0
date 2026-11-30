#version 330 core
#include <prelude/o_kawase.glsl>

out vec4 fragColor;

uniform Kawase kawase;

void main()
{
    vec3 color = texture2D(kawase.texture, oTexCoord).rgb;
    float luminance = dot(color, vec3(0.2126, 0.7152, 0.0722));
    fragColor = vec4(mix(color, vec3(luminance), kawase.alpha), 1.0);
}
