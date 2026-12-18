package dsa08.recursion;

import java.util.Arrays;

public class DivideAndConquer {
    public static int[] mergeSort(int[] values) {
        int[] sorted = values.clone();
        sort(sorted, new int[values.length], 0, values.length);
        return sorted;
    }

    private static void sort(int[] values, int[] buffer, int from, int to) {
        if (to - from < 2) {
            return;
        }
        int middle = from + (to - from) / 2;
        sort(values, buffer, from, middle);
        sort(values, buffer, middle, to);
        int left = from;
        int right = middle;
        for (int write = from; write < to; write++) {
            if (left < middle && (right == to || values[left] <= values[right])) {
                buffer[write] = values[left++];
            } else {
                buffer[write] = values[right++];
            }
        }
        System.arraycopy(buffer, from, values, from, to - from);
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(mergeSort(new int[]{4, 1, 3, 2}))); // [1, 2, 3, 4]
    }
}
