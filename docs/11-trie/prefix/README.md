# 11. Trie - Prefix Problems

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa11/trie/PrefixProblems.java)

## Problem
Return dictionary words beginning with a given prefix in lexicographic order.
Example: dictionary `apple, app, bat`, prefix `"ap"` -> `[app, apple]`.

## Approach
Reuse [the trie](../insert-search/README.md) to locate the prefix's node.
Depth-first traversal from that node appends letters in a-z order.
Record a word at every terminal node; undo each appended letter when returning.

**Complexity:** O(P + S + C) time, where P is prefix length, S is the number of
visited subtree nodes, and C is the total number of returned characters.
O(P+H) auxiliary path/call-stack space plus O(C) output, with H the suffix depth.
Empty prefix lists the whole dictionary; an absent prefix returns an empty list.
Only lowercase ASCII a-z is accepted. Duplicate insertions do not duplicate results.

**Run:** `java -cp target\classes dsa11.trie.PrefixProblems`

**Try next:** Add a maximum number of suggestions and stop traversing when reached.
