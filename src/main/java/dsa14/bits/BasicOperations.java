package dsa14.bits;

public class BasicOperations {
    private static int mask(int bit) {
        if (bit < 0 || bit > 31) {
            throw new IllegalArgumentException("Bit index must be in [0, 31]");
        }
        return 1 << bit;
    }

    public static int set(int value, int bit) {
        return value | mask(bit);
    }

    public static int clear(int value, int bit) {
        return value & ~mask(bit);
    }

    public static int toggle(int value, int bit) {
        return value ^ mask(bit);
    }

    public static boolean isSet(int value, int bit) {
        return (value & mask(bit)) != 0;
    }

    public static void main(String[] args) {
        System.out.println(set(8, 1)); // 10
        System.out.println(clear(10, 3)); // 2
        System.out.println(toggle(10, 1)); // 8
        System.out.println(isSet(10, 3)); // true
    }
}
