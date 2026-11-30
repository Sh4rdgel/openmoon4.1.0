in vec2 oPosition;
in vec2 oTexCoord;

struct Bloom
{
    sampler2D texture;
    sampler2D base;
    sampler2D stencil;
    vec2 texelSize;
    float radius;
    float opacity;
    float spread;
    float intensity;
    bool premultiply;
    bool doStencil;
};
