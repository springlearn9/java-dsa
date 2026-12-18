package dsa02.strings;

import java.util.HashMap;
import java.util.Map;

public class AnagramCheck {
    public static boolean areAnagrams(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }
        Map<Character, Integer> counts = new HashMap<>();
        for (int i = 0; i < first.length(); i++) {
            counts.merge(first.charAt(i), 1, Integer::sum);
            counts.merge(second.charAt(i), -1, Integer::sum);
        }
        return counts.values().stream().allMatch(count -> count == 0);
    }

    public static void main(String[] args) {
        System.out.println(areAnagrams("listen", "silent")); // true
    }
}
