package com.moon.client.render;

import java.util.ArrayList;

public class MoonClass_qu {
    public static int[] a(ArrayList<Integer> values) {
        int[] array = new int[values.size()];

        for (int i = 0; i < values.size(); i++) {
            int value = (Integer)values.get(i);
            array[i] = value;
        }

        return array;
    }

    public static float[] b(ArrayList<Float> values) {
        float[] array = new float[values.size()];

        for (int i = 0; i < values.size(); i++) {
            float value = (Float)values.get(i);
            array[i] = value;
        }

        return array;
    }

    public static double[] c(ArrayList<Double> values) {
        double[] array = new double[values.size()];

        for (int i = 0; i < values.size(); i++) {
            double value = (Double)values.get(i);
            array[i] = value;
        }

        return array;
    }

    public static byte[] d(ArrayList<Byte> values) {
        byte[] array = new byte[values.size()];

        for (int i = 0; i < values.size(); i++) {
            byte value = (Byte)values.get(i);
            array[i] = value;
        }

        return array;
    }

    public static long[] e(ArrayList<Long> values) {
        long[] array = new long[values.size()];

        for (int i = 0; i < values.size(); i++) {
            long value = (Long)values.get(i);
            array[i] = value;
        }

        return array;
    }

    public static short[] f(ArrayList<Short> values) {
        short[] array = new short[values.size()];

        for (int i = 0; i < values.size(); i++) {
            short value = (Short)values.get(i);
            array[i] = value;
        }

        return array;
    }
}
