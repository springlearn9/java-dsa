package dsa02.strings;

public class KmpSearch {
    public static int indexOf(String text, String pattern) {
        java.util.Objects.requireNonNull(text);
        if (pattern.isEmpty()) {
            return 0;
        }
        int[] longestPrefix = prefixTable(pattern);
        int matched = 0;
        for (int i = 0; i < text.length(); i++) {
            while (matched > 0 && text.charAt(i) != pattern.charAt(matched)) {
                matched = longestPrefix[matched - 1];
            }
            if (text.charAt(i) == pattern.charAt(matched)) {
                matched++;
            }
            if (matched == pattern.length()) {
                return i - matched + 1;
            }
        }
        return -1;
    }

    private static int[] prefixTable(String pattern) {
        int[] table = new int[pattern.length()];
        int matched = 0;
        for (int i = 1; i < pattern.length(); i++) {
            while (matched > 0 && pattern.charAt(i) != pattern.charAt(matched)) {
                matched = table[matched - 1];
            }
            if (pattern.charAt(i) == pattern.charAt(matched)) {
                table[i] = ++matched;
            }
        }
        return table;
    }

    public static void main(String[] args) {
        System.out.println(indexOf("ababcabcabababd", "ababd")); // 10
    }
}
