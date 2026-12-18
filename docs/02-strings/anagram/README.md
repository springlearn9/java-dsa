# 02. Strings - Anagram / Frequency Count

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa02/strings/AnagramCheck.java)

## Problem
Decide whether two strings contain the same characters with the same multiplicities.
Example: `"listen"` and `"silent"` -> `true`; `"aab"` and `"abb"` -> `false`.

## Approach
Reject unequal lengths. Add one for each character of the first string and
subtract one for each character of the second. Every final count must be zero.
Unlike sorting, a frequency table records exactly how many copies remain.

**Complexity:** expected O(n) time, O(u) space for u distinct `char` values.
Empty strings are anagrams. Case, spaces, and punctuation are significant.
No Unicode normalization is performed.

**Run:** `java -cp target\classes dsa02.strings.AnagramCheck`

**Try next:** Define a separate normalization step for case-insensitive phrase anagrams.
