package learning;

import dsa11.trie.PrefixProblems;
import dsa11.trie.TrieInsertSearch;
import dsa11.trie.WordBreak;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TrieTest {
    @Test
    void insertionDistinguishesCompleteWordsFromPrefixes() {
        TrieInsertSearch trie = new TrieInsertSearch();
        assertFalse(trie.contains(""));
        trie.insert("apple");
        trie.insert("apple");
        assertTrue(trie.contains("apple"));
        assertFalse(trie.contains("app"));
        trie.insert("");
        assertTrue(trie.contains(""));
        assertThrows(IllegalArgumentException.class, () -> trie.insert("abc!"));
        assertFalse(trie.contains("abc"));
        assertThrows(IllegalArgumentException.class, () -> trie.contains("Apple"));
    }

    @Test
    void autocompleteIsSortedAndHandlesEmptyAndMissingPrefixes() {
        TrieInsertSearch trie = new TrieInsertSearch();
        for (String word : List.of("apple", "app", "bat", "app")) {
            trie.insert(word);
        }
        assertEquals(List.of("app", "apple"), PrefixProblems.autocomplete(trie, "ap"));
        assertEquals(List.of("app", "apple", "bat"), PrefixProblems.autocomplete(trie, ""));
        assertEquals(List.of(), PrefixProblems.autocomplete(trie, "z"));
        assertThrows(IllegalArgumentException.class, () -> PrefixProblems.autocomplete(trie, "A"));
    }

    @Test
    void wordBreakCanReuseWordsAndRejectImpossibleSuffixes() {
        assertTrue(WordBreak.canSegment("leetcode", List.of("leet", "code")));
        assertTrue(WordBreak.canSegment("aaaa", List.of("a", "aa")));
        assertFalse(WordBreak.canSegment("catsandog", List.of("cats", "dog", "sand", "and", "cat")));
        assertTrue(WordBreak.canSegment("", List.of()));
        assertFalse(WordBreak.canSegment("a", List.of()));
        assertThrows(IllegalArgumentException.class, () -> WordBreak.canSegment("a", List.of("")));
        assertThrows(IllegalArgumentException.class, () -> WordBreak.canSegment("A", List.of("a")));
    }
}
