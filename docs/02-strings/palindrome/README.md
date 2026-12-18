# 02. Strings - Palindrome

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa02/strings/Palindrome.java)

## Problem
Check whether a string reads identically forwards and backwards.
Example: `"racecar"` -> `true`; `"java"` -> `false`.

## Approach
Compare the outer pair, then move both indices inward. A single mismatched
pair proves the string is not a palindrome; crossing pointers proves success.
No reversed copy is necessary.

**Complexity:** O(n) time, O(1) extra space.
Empty and one-character strings are palindromes. Case and punctuation matter:
`"Aa"` is false. Comparisons use UTF-16 `char` units.

**Run:** `java -cp target\classes dsa02.strings.Palindrome`

**Try next:** Ignore non-alphanumeric characters and case without building another string.
