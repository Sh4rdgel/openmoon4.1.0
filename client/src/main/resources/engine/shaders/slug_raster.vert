#version 330 core

in vec2 position;
in vec2 local;
in vec2 pixelSize;
in vec3 glyph;

out vec2 oLocal;
out vec2 oPixelSize;
out vec3 oGlyph;

uniform vec2 atlasSize;

void main(void)
{
    gl_Position = vec4(position / atlasSize * 2.0 - 1.0, 0.0, 1.0);
    oLocal = local;
    oPixelSize = pixelSize;
    oGlyph = glyph;
}
