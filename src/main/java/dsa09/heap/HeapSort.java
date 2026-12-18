package dsa09.heap;

import java.util.Arrays;

public class HeapSort {
    public static void sort(int[] values) {
        for (int parent = values.length / 2 - 1; parent >= 0; parent--) {
            siftDown(values, parent, values.length);
        }
        for (int end = values.length - 1; end > 0; end--) {
            swap(values, 0, end);
            siftDown(values, 0, end);
        }
    }

    private static void siftDown(int[] values, int parent, int size) {
        while (parent < size / 2) {
            int child = parent * 2 + 1;
            if (child + 1 < size && values[child + 1] > values[child]) {
                child++;
            }
            if (values[parent] >= values[child]) {
                return;
            }
            swap(values, parent, child);
            parent = child;
        }
    }

    private static void swap(int[] values, int first, int second) {
        int temporary = values[first];
        values[first] = values[second];
        values[second] = temporary;
    }

    public static void main(String[] args) {
        int[] values = {4, 10, 3, 5, 1};
        sort(values);
        System.out.println(Arrays.toString(values)); // [1, 3, 4, 5, 10]
    }
}
