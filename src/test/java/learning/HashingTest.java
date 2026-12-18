package learning;

import dsa03.hashing.DistinctElements;
import dsa03.hashing.FrequencyMap;
import dsa03.hashing.GroupAnagrams;
import dsa03.hashing.HashMapLookup;
import dsa03.hashing.TwoSum;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class HashingTest {
    @Test
    void lookupDistinguishesZeroFromMissingAndSupportsUpdates() {
        HashMapLookup scores = new HashMapLookup();
        assertTrue(scores.findScore("Ada").isEmpty());
        scores.putScore("Ada", 0);
        assertEquals(0, scores.findScore("Ada").orElseThrow());
        scores.putScore("Ada", 95);
        assertEquals(95, scores.findScore("Ada").orElseThrow());
        assertThrows(NullPointerException.class, () -> scores.putScore(null, 1));
    }

    @Test
    void frequencyCountsAndOrderAreStable() {
        Map<Integer, Integer> counts = FrequencyMap.count(new int[]{4, 2, 4, 4, 2, 7});
        assertEquals(Map.of(4, 3, 2, 2, 7, 1), counts);
        assertEquals(List.of(4, 2, 7), List.copyOf(counts.keySet()));
        assertTrue(FrequencyMap.count(new int[0]).isEmpty());
    }

    @Test
    void distinctCountsIncludeZeroAndNegatives() {
        assertEquals(3, DistinctElements.count(new int[]{1, 2, 1, 3, 2}));
        assertEquals(2, DistinctElements.count(new int[]{0, -1, -1}));
        assertEquals(0, DistinctElements.count(new int[0]));
    }

    @Test
    void groupingPreservesGroupAndWordOrder() {
        assertEquals(List.of(List.of("eat", "tea", "ate"), List.of("tan", "nat")),
                GroupAnagrams.group(new String[]{"eat", "tea", "tan", "ate", "nat"}));
        assertEquals(List.of(List.of("", "")), GroupAnagrams.group(new String[]{"", ""}));
        assertTrue(GroupAnagrams.group(new String[0]).isEmpty());
    }

    @Test
    void twoSumRequiresDifferentIndicesAndDoesNotOverflow() {
        assertArrayEquals(new int[]{0, 1}, TwoSum.findIndices(new int[]{2, 7, 11, 15}, 9));
        assertArrayEquals(new int[]{0, 1}, TwoSum.findIndices(new int[]{3, 3}, 6));
        assertArrayEquals(new int[0], TwoSum.findIndices(new int[]{3}, 6));
        assertArrayEquals(new int[0], TwoSum.findIndices(new int[]{Integer.MAX_VALUE, 1}, Integer.MIN_VALUE));
        assertArrayEquals(new int[]{0, 1}, TwoSum.findIndices(new int[]{-2, 1}, -1));
    }
}
