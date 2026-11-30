package com.moon.client.setting;
import lombok.Getter;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.function.Supplier;

public class MoonClass_yk_yo extends MoonClass_yk<Float> {
    @Getter
    private float ch;
    @Getter
    private float ci;
    @Getter
    private float Ey;
    @Getter
    private float EA;
    @Getter
    private float[][] OV;
    @Getter
    private float[] OW;

    protected MoonClass_yk_yo(String id) {
        super(id, BooleanEnum_yn.BEZIER);
    }

    @Override
    public JsonObject yt() {
        JsonObject json = new JsonObject();
        json.addProperty("name", this.OL());
        json.addProperty("begin", this.Ey);
        json.addProperty("end", this.EA);
        JsonArray pointsArray = new JsonArray();

        for (float[] point : this.OV) {
            JsonObject pointJson = new JsonObject();
            pointJson.addProperty("x", point[0]);
            pointJson.addProperty("y", point[1]);
            pointsArray.add(pointJson);
        }

        json.add("points", pointsArray);
        return json;
    }

    @Override
    public void b(JsonObject json) {
        if (json.has("begin") && json.has("end") && json.has("points")) {
            this.bp(json.get("begin").getAsFloat());
            this.bq(json.get("end").getAsFloat());
            JsonArray pointsArray = json.get("points").getAsJsonArray();
            float[][] points = new float[2][2];

            for (int i = 0; i < pointsArray.size(); i++) {
                JsonObject pointJson = pointsArray.get(i).getAsJsonObject();
                points[i] = new float[]{pointJson.get("x").getAsFloat(), pointJson.get("y").getAsFloat()};
            }

            this.a(points);
        }
    }

    public void bn(float min) {
        this.ch = min;
        this.yC();
    }

    public void bo(float max) {
        this.ci = max;
        this.yC();
    }

    public void bp(float begin) {
        this.Ey = begin;
        this.yC();
    }

    public void bq(float end) {
        this.EA = end;
        this.yC();
    }

    public void a(float[]... points) {
        this.OV = points;
        this.yC();
    }

    private void yC() {
        if (this.OV != null) {
            float[][] samples = new float[200000][2];

            for (int i = 0; i < samples.length; i++) {
                samples[i] = this.br((float)i / samples.length);
            }

            int[] counts = new int[101];
            float[] lookupTable = new float[101];

            for (float[] sample : samples) {
                if (!(sample[0] > 1.0) && !(sample[0] < 0.0)) {
                    float sampleY = sample[1];
                    int bucket = (int)(sample[0] * 100.0F);
                    counts[bucket]++;
                    lookupTable[bucket] += (sampleY - lookupTable[bucket]) / counts[bucket];
                }
            }

            this.OW = lookupTable;
        }
    }

    public float[] br(float t) {
        float invT = 1.0F - t;
        float tSq = t * t;
        float invTSq = invT * invT;
        float invTCube = invTSq * invT;
        float tCube = tSq * t;
        double x = 3.0F * invTSq * t * this.OV[0][0] + 3.0F * invT * tSq * this.OV[1][0] + tCube;
        double y = invTCube * this.Ey + 3.0F * invTSq * t * this.OV[0][1] + 3.0F * invT * tSq * this.OV[1][1] + tCube * this.EA;
        return new float[]{(float)x, (float)y};
    }

    public static MoonClass_yk_yo.Inner_a bh(String id) {
        return new MoonClass_yk_yo.Inner_a(id);
    }

    public static class Inner_a {
        private final MoonClass_yk_yo OX;

        public Inner_a(String id) {
            this.OX = new MoonClass_yk_yo(id);
        }

        public MoonClass_yk_yo.Inner_a b(String displayName, float begin, float end) {
            this.OX.displayName(displayName);
            this.OX.bp(begin);
            this.OX.bq(end);
            return this;
        }

        public MoonClass_yk_yo.Inner_a b(float[]... points) {
            this.OX.a(points);
            return this;
        }

        public MoonClass_yk_yo.Inner_a b(BiConsumerImpl_yi<Float> onChange) {
            this.OX.OO(onChange);
            return this;
        }

        public MoonClass_yk_yo.Inner_a d(Supplier<Boolean> visibility) {
            this.OX.OP(visibility);
            return this;
        }

        public MoonClass_yk_yo.Inner_a bi(String tooltip) {
            this.OX.OQ(tooltip);
            return this;
        }

        public MoonClass_yk_yo yJ() {
            return this.OX;
        }
    }
}
