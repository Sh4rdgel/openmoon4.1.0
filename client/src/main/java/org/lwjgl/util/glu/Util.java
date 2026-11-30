package org.lwjgl.util.glu;

public class Util {
    protected static int ceil(int numerator, int denominator) {
        return numerator % denominator == 0 ? numerator / denominator : numerator / denominator + 1;
    }

    protected static float[] normalize(float[] vec) {
        float length = (float)Math.sqrt(vec[0] * vec[0] + vec[1] * vec[1] + vec[2] * vec[2]);
        if (length == 0.0) {
            return vec;
        }

        length = 1.0F / length;
        vec[0] *= length;
        vec[1] *= length;
        vec[2] *= length;
        return vec;
    }

    protected static void cross(float[] v1, float[] v2, float[] result) {
        result[0] = v1[1] * v2[2] - v1[2] * v2[1];
        result[1] = v1[2] * v2[0] - v1[0] * v2[2];
        result[2] = v1[0] * v2[1] - v1[1] * v2[0];
    }

    protected static int compPerPix(int format) {
        switch (format) {
            case 6400:
            case 6401:
            case 6402:
            case 6403:
            case 6404:
            case 6405:
            case 6406:
            case 6409:
                return 1;
            case 6407:
            case 32992:
                return 3;
            case 6408:
            case 32993:
                return 4;
            case 6410:
                return 2;
            default:
                return -1;
        }
    }

    protected static int nearestPower(int value) {
        byte power = 1;
        if (value == 0) {
            return -1;
        }

        while (value != 1) {
            if (value == 3) {
                return power << 2;
            }

            value >>= 1;
            power <<= 1;
        }

        return power;
    }

    protected static int bytesPerPixel(int format, int type) {
        byte components = switch (format) {
            case 6400, 6401, 6402, 6403, 6404, 6405, 6406, 6409 -> 1;
            case 6407, 32992 -> 3;
            case 6408, 32993 -> 4;
            case 6410 -> 2;
            default -> 0;
        };

        return components * switch (type) {
            case 5120, 5121, 6656 -> 1;
            case 5122, 5123 -> 2;
            case 5124, 5125, 5126 -> 4;
            default -> 0;
        };
    }
}
