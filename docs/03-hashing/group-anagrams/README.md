# 03. Hashing - Group Anagrams

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa03/hashing/GroupAnagrams.java)

## Problem
Group words that differ only by a permutation of their characters.
Example: `["eat","tea","tan","ate","nat"]` ->
`[[eat, tea, ate], [tan, nat]]`.

## Approach
Sort each word's characters to form a signature: `"eat"` and `"tea"` both
become `"aet"`. Use that signature as a map key. Linked insertion order makes
groups appear in first-seen order; words inside a group retain input order.

**Complexity:** O(n * m log(m + 1)) time for n words of maximum length m.
O(n*m) worst-case stored keys/results plus O(m) temporary sorting space.
Empty strings group together. Matching is case-sensitive over UTF-16 `char` units.

**Run:** `java -cp target\classes dsa03.hashing.GroupAnagrams`

**Try next:** Replace sorted keys with frequency signatures for lowercase English words.
