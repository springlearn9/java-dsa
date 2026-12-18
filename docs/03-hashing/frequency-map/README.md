# 03. Hashing - Frequency Map

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa03/hashing/FrequencyMap.java)

## Problem
Count how often each integer occurs.
Example: `[4,2,4,4,2,7]` -> `{4=3, 2=2, 7=1}`.

## Approach
For each value, increment its stored count with `merge(value, 1, Integer::sum)`.
After processing any prefix, the map describes exactly that prefix's frequencies.
A `LinkedHashMap` preserves first-appearance order for reproducible examples.

**Complexity:** expected O(n) time, O(u) space for u distinct integers.
Negative integers and zero are ordinary keys. Empty input produces an empty map.

**Run:** `java -cp target\classes dsa03.hashing.FrequencyMap`

**Try next:** Find the most frequent value and explicitly define how ties are broken.
