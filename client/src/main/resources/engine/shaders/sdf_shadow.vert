#version 330 core
#include <prelude/matrix.glsl>
#include <prelude/roundedrect.glsl>

uniform Matrix matrix;
uniform float shadowExtent;

void main(void)
{
    vec2 pixel = position * screenSize;
    vec2 center = origin + size / 2.0;
    vec2 expanded = (pixel + sign(pixel - center) * shadowExtent) / screenSize;
    mat4 mvp = matrix.projection * matrix.modelview;
    gl_Position = mvp * vec4(expanded, 0.0, 1.0);
    oPosition = expanded;
    oSize = size;
    oScreenSize = screenSize;
    oOrigin = origin;
    oRadius = radius;
    oColor = color;
    oFlags = flags;
    oSmooth = smoothing;
}
