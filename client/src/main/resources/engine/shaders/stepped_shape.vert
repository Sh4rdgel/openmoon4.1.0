#version 330 core
#include <prelude/matrix.glsl>

in vec2 position;
in vec2 screenSize;
in vec4 bounds;
in vec4 neighbours;
in vec4 radii;
in vec4 style;
in vec4 color;

out vec2 oPixel;
out vec4 oBounds;
out vec4 oNeighbours;
out vec4 oRadii;
out vec4 oStyle;
out vec4 oColor;

uniform Matrix matrix;

void main(void)
{
    mat4 mvp = matrix.projection * matrix.modelview;
    gl_Position = mvp * vec4(position, 0.0, 1.0);
    oPixel = position * screenSize;
    oBounds = bounds;
    oNeighbours = neighbours;
    oRadii = radii;
    oStyle = style;
    oColor = color;
}
