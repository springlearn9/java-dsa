package dsa03.hashing;

import java.util.HashSet;
import java.util.Set;

public class DistinctElements {
    public static int count(int[] values) {
        Set<Integer> distinct = new HashSet<>();
        for (int value : values) {
            distinct.add(value);
        }
        return distinct.size();
    }

    public static void main(String[] args) {
        System.out.println(count(new int[]{1, 2, 1, 3, 2})); // 3
    }
}
