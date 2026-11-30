#version 330 core

in vec2 oPixel;
in vec4 oBounds;
in vec4 oNeighbours;
in vec4 oRadii;
in vec4 oStyle;
in vec4 oColor;

out vec4 fragColor;

const float FAR = 1e4;
const float EPSILON = 1e-3;

float segmentDistance(vec2 p, vec2 a, vec2 b)
{
    vec2 pa = p - a;
    vec2 ba = b - a;
    float h = clamp(dot(pa, ba) / max(dot(ba, ba), 1e-6), 0.0, 1.0);
    return length(pa - ba * h);
}

float arcDistance(vec2 p, vec2 center, float radius, vec2 quadrant)
{
    vec2 d = p - center;
    if (d.x * quadrant.x < 0.0 || d.y * quadrant.y < 0.0) {
        return FAR;
    }
    return abs(length(d) - radius);
}

float junction(vec2 p, float edge, float other, float radius, float y, bool present, inout float dist,
               inout bool inside)
{
    if (!present) {
        vec2 corner = vec2(edge + radius, y + radius);
        dist = min(dist, arcDistance(p, corner, radius, vec2(-1.0, -1.0)));
        if (p.y < y || (p.x < corner.x && p.y < corner.y && length(p - corner) > radius)) {
            inside = false;
        }
        return radius;
    }
    if (abs(other - edge) < EPSILON) {
        return -FAR;
    }
    dist = min(dist, segmentDistance(p, vec2(other, y - FAR), vec2(other, y - radius)));
    if (other < edge) {
        vec2 convex = vec2(other + radius, y - radius);
        vec2 concave = vec2(edge - radius, y + radius);
        dist = min(dist, arcDistance(p, convex, radius, vec2(-1.0, 1.0)));
        dist = min(dist, segmentDistance(p, vec2(other + radius, y), vec2(edge - radius, y)));
        dist = min(dist, arcDistance(p, concave, radius, vec2(1.0, -1.0)));
        if (p.y >= y && p.y < concave.y && p.x < edge && p.x >= concave.x && length(p - concave) >= radius) {
            inside = true;
        }
    } else {
        vec2 convex = vec2(edge + radius, y + radius);
        vec2 concave = vec2(other - radius, y - radius);
        dist = min(dist, arcDistance(p, convex, radius, vec2(-1.0, -1.0)));
        dist = min(dist, segmentDistance(p, vec2(edge + radius, y), vec2(other - radius, y)));
        dist = min(dist, arcDistance(p, concave, radius, vec2(1.0, 1.0)));
        if (p.x < convex.x && p.y < convex.y && length(p - convex) > radius) {
            inside = false;
        }
    }
    return radius;
}

void side(
    vec2 p,
    float edge,
    float prevEdge,
    float nextEdge,
    float topRadius,
    float bottomRadius,
    bool hasPrev,
    bool hasNext,
    float top,
    float bottom,
    inout float dist,
    inout bool inside
) {
    bool sideInside = p.x >= edge;
    float topExtent = junction(p, edge, prevEdge, topRadius, top, hasPrev, dist, sideInside);
    float bottomExtent = junction(vec2(p.x, -p.y), edge, nextEdge, bottomRadius, -bottom, hasNext, dist, sideInside);
    dist = min(dist, segmentDistance(p, vec2(edge, top + topExtent), vec2(edge, bottom - bottomExtent)));
    inside = inside && sideInside;
}

void main(void)
{
    vec2 p = oPixel;
    float left = oBounds.x;
    float top = oBounds.y;
    float right = oBounds.z;
    float bottom = oBounds.w;
    bool hasPrev = oStyle.x > 0.5;
    bool hasNext = oStyle.y > 0.5;
    float thickness = oStyle.z;

    float dist = FAR;
    bool inside = true;
    side(p, left, oNeighbours.x, oNeighbours.z, oRadii.x, oRadii.z, hasPrev, hasNext, top, bottom, dist, inside);
    side(vec2(-p.x, p.y), -right, -oNeighbours.y, -oNeighbours.w, oRadii.y, oRadii.w, hasPrev, hasNext, top, bottom,
        dist, inside);
    if (!hasPrev) {
        dist = min(dist, segmentDistance(p, vec2(left + oRadii.x, top), vec2(right - oRadii.y, top)));
    }
    if (!hasNext) {
        dist = min(dist, segmentDistance(p, vec2(left + oRadii.z, bottom), vec2(right - oRadii.w, bottom)));
    }

    float signedDistance = inside ? -dist : dist;
    float pixel = max(length(fwidth(p)) * 0.70710678, 1e-4);
    float alpha;
    if (thickness <= 0.0) {
        alpha = clamp(0.5 - (signedDistance - oStyle.w) / pixel, 0.0, 1.0);
    } else {
        alpha = clamp(0.5 + signedDistance / pixel, 0.0, 1.0)
            - clamp(0.5 + (signedDistance - thickness) / pixel, 0.0, 1.0);
    }
    if (alpha <= 0.0) {
        discard;
    }
    fragColor = vec4(oColor.rgb, oColor.a * alpha);
}
