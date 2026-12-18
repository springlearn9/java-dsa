# 02. Strings - Two Pointers

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa02/strings/TwoPointers.java)

## Problem
Reverse the characters of a string.
Example: `"pattern"` -> `"nrettap"`.

## Approach
Java strings are immutable, so copy to a character array. Swap the leftmost
and rightmost characters, then move both pointers inward. Once they meet or
cross, every pair has been placed correctly. Convert the array back to a string.

**Complexity:** O(n) time and O(n) space for the copy/result.
The swaps themselves use O(1) temporary space.
Empty and single-character strings are unchanged. This reverses UTF-16
`char` units; it is not a Unicode grapheme-aware reversal.

**Run:** `java -cp target\classes dsa02.strings.TwoPointers`

**Try next:** Reverse only vowels while leaving the other characters in place.
