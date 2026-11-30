package org.lwjgl.util;

class EventQueue {
    static int d(int[] array, int length, int key) {
        int low = 0;
        int high = length - 1;

        while (low <= high) {
            int mid = low + high >>> 1;
            int midVal = array[mid];
            if (midVal < key) {
                low = mid + 1;
            } else {
                if (midVal <= key) {
                    return mid;
                }

                high = mid - 1;
            }
        }

        return ~low;
    }

    static int a(long[] array, int length, long key) {
        int low = 0;
        int high = length - 1;

        while (low <= high) {
            int mid = low + high >>> 1;
            long midVal = array[mid];
            if (midVal < key) {
                low = mid + 1;
            } else {
                if (midVal <= key) {
                    return mid;
                }

                high = mid - 1;
            }
        }

        return ~low;
    }
}
