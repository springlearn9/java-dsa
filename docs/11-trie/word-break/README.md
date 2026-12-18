# 11. Trie - Word Break

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa11/trie/WordBreak.java)

## Problem
Decide whether a string can be segmented into dictionary words, reusable any
number of times. Example: `"leetcode"`, dictionary `["leet","code"]` -> true.

## Approach
Build a trie. Let `reachable[i]` mean the first i characters can be segmented.
From each reachable index, walk the trie through subsequent characters.
Whenever a terminal node is reached, mark that end position reachable.
This combines shared-prefix lookup with dynamic programming.

**Complexity:** O(D + n*L) time, O(D+n) space, where D is total dictionary
characters and L is the smaller of n and maximum word length.
Only lowercase ASCII a-z is accepted. Dictionary words must be nonempty.
Empty text is segmentable, even with an empty dictionary; nonempty text is not
segmentable with an empty dictionary.

**Run:** `java -cp target\classes dsa11.trie.WordBreak`

**Try next:** Record one predecessor at each reachable index to return a segmentation.
