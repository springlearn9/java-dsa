package dsa14.bits;

public class CountingSetBits {
    public static int count(int value) {
        int count = 0;
        while (value != 0) {
            value &= value - 1;
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(count(13)); // 3
    }
}
