# 02. Strings - Pattern Matching / KMP

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa02/strings/KmpSearch.java)

## Problem
Return the first starting index of a pattern in text, or `-1`.
Example: text `"ababcabcabababd"`, pattern `"ababd"` -> `10`.

## Approach
Build the longest-proper-prefix-that-is-also-a-suffix (LPS) table.
For `"ababd"` it is `[0,0,1,2,0]`. On a mismatch after a partial match,
fall back through LPS rather than restarting the text scan.
The `matched` variable always describes a prefix matching the text suffix so far.

**Complexity:** O(n + m) time, O(m) extra space for text length n and pattern length m.
An empty pattern matches at zero, even in empty text. Matching is case-sensitive
and compares UTF-16 `char` units.

**Run:** `java -cp target\classes dsa02.strings.KmpSearch`

**Try next:** Return every match, including overlapping matches such as `"aaa"` in `"aaaaa"`.
