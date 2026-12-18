package dsa03.hashing;

import java.util.LinkedHashMap;
import java.util.Map;

public class FrequencyMap {
    public static Map<Integer, Integer> count(int[] values) {
        Map<Integer, Integer> counts = new LinkedHashMap<>();
        for (int value : values) {
            counts.merge(value, 1, Integer::sum);
        }
        return counts;
    }

    public static void main(String[] args) {
        System.out.println(count(new int[]{4, 2, 4, 4, 2, 7})); // {4=3, 2=2, 7=1}
    }
}
