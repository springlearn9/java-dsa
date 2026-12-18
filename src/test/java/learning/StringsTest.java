package learning;

import dsa02.strings.AnagramCheck;
import dsa02.strings.KmpSearch;
import dsa02.strings.Palindrome;
import dsa02.strings.TwoPointers;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class StringsTest {
    @Test
    void reversalUsesBothEnds() {
        assertEquals("nrettap", TwoPointers.reverse("pattern"));
        assertEquals("", TwoPointers.reverse(""));
        assertEquals("a", TwoPointers.reverse("a"));
        assertEquals("dcba", TwoPointers.reverse("abcd"));
    }

    @Test
    void kmpHandlesFallbackMissingAndEmptyPatterns() {
        assertEquals(10, KmpSearch.indexOf("ababcabcabababd", "ababd"));
        assertEquals(2, KmpSearch.indexOf("aaaaab", "aaab"));
        assertEquals(-1, KmpSearch.indexOf("abc", "abcd"));
        assertEquals(0, KmpSearch.indexOf("", ""));
        assertEquals(-1, KmpSearch.indexOf("", "a"));
    }

    @Test
    void kmpAgreesWithJdkSearch() {
        Random random = new Random(2);
        for (int trial = 0; trial < 300; trial++) {
            String text = randomText(random, random.nextInt(30));
            String pattern = randomText(random, random.nextInt(8));
            assertEquals(text.indexOf(pattern), KmpSearch.indexOf(text, pattern));
        }
    }

    private String randomText(Random random, int length) {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < length; i++) {
            text.append((char) ('a' + random.nextInt(3)));
        }
        return text.toString();
    }

    @Test
    void anagramsRespectCountsAndCase() {
        assertTrue(AnagramCheck.areAnagrams("listen", "silent"));
        assertTrue(AnagramCheck.areAnagrams("", ""));
        assertFalse(AnagramCheck.areAnagrams("aab", "abb"));
        assertFalse(AnagramCheck.areAnagrams("a", "A"));
        assertFalse(AnagramCheck.areAnagrams("a", "aa"));
    }

    @Test
    void palindromesRespectExactCharacters() {
        assertTrue(Palindrome.isPalindrome("racecar"));
        assertTrue(Palindrome.isPalindrome("abba"));
        assertTrue(Palindrome.isPalindrome(""));
        assertTrue(Palindrome.isPalindrome("a"));
        assertFalse(Palindrome.isPalindrome("Aa"));
        assertFalse(Palindrome.isPalindrome("java"));
    }
}
