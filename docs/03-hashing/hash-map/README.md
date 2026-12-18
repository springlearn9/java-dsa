# 03. Hashing - Hash Map

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa03/hashing/HashMapLookup.java)

## Problem
Build a score book supporting name-to-score insertion and lookup.
Example: store `Ada -> 95`, then look up `"Ada"` -> `OptionalInt[95]`.

## Approach
Use a `HashMap<String,Integer>`. Hashing selects a bucket; key equality
distinguishes entries even when hashes collide. Inserting an existing name
updates its score. `OptionalInt` distinguishes missing entries from a real zero.

**Complexity:** expected O(1) map operations, O(n) total storage; hashing a new
string also costs O(name length). Hash operations are not worst-case constant.
Names must be nonnull. A missing name returns an empty optional, not a fake score.

**Run:** `java -cp target\classes dsa03.hashing.HashMapLookup`

**Try next:** Add removal and test the difference between absent and zero-valued scores.
