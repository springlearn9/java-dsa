package dsa03.hashing;

import java.util.HashMap;
import java.util.Map;
import java.util.OptionalInt;

public class HashMapLookup {
    private final Map<String, Integer> scores = new HashMap<>();

    public void putScore(String name, int score) {
        scores.put(java.util.Objects.requireNonNull(name), score);
    }

    public OptionalInt findScore(String name) {
        Integer score = scores.get(java.util.Objects.requireNonNull(name));
        return score == null ? OptionalInt.empty() : OptionalInt.of(score);
    }

    public static void main(String[] args) {
        HashMapLookup book = new HashMapLookup();
        book.putScore("Ada", 95);
        System.out.println(book.findScore("Ada").orElseThrow()); // 95
    }
}
