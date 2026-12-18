# 11. Trie - Insert / Search

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa11/trie/TrieInsertSearch.java)

## Problem
Store a dictionary and check whether a complete word was inserted.
Example: insert `"apple"`; contains `"apple"` -> true, contains `"app"` -> false.

## Approach
Each edge represents one letter, using a fixed 26-child array per node.
Insertion follows or creates the letter path and marks its last node terminal.
Search requires both an existing path and a terminal marker.
Prefix and word existence are deliberately different.

**Complexity:** O(L) time per insertion/search. O(total inserted characters)
nodes in the worst case, each with a constant-size child array.
Only lowercase ASCII a-z is accepted; unsupported characters throw.
Empty words are supported at the root; duplicate insertion is idempotent.

**Run:** `java -cp target\classes dsa11.trie.TrieInsertSearch`

**Try next:** Explain what extra state is needed to delete words without losing shared prefixes.
