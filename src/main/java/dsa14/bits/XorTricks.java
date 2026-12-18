package dsa14.bits;

public class XorTricks {
    public static int singleNumber(int[] values) {
        if (values.length == 0) {
            throw new IllegalArgumentException("A nonempty array is required");
        }
        int unique = 0;
        for (int value : values) {
            unique ^= value;
        }
        return unique;
    }

    public static void main(String[] args) {
        System.out.println(singleNumber(new int[]{4, 1, 2, 1, 2})); // 4
    }
}
