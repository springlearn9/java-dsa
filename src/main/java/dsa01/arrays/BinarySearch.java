package dsa01.arrays;

public class BinarySearch {
    public static int indexOf(int[] sorted, int target) {
        int left = 0;
        int right = sorted.length - 1;
        while (left <= right) {
            int middle = left + (right - left) / 2;
            if (sorted[middle] == target) {
                return middle;
            }
            if (sorted[middle] < target) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(indexOf(new int[]{1, 3, 5, 7}, 5)); // 2
    }
}
