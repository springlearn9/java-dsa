# 13. Greedy - Huffman Coding

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa13/greedy/HuffmanCoding.java)

## Problem
Build a binary prefix code minimizing frequency-weighted encoded length.
Example frequencies: `{a:5,b:9,c:12,d:13,e:16,f:45}`.
The example's deterministic codes include `f=0, c=100, d=101, a=1100, b=1101, e=111`;
weighted length is `224` bits.

## Approach
Repeatedly remove the two least frequent trees from a min-heap and combine
them under a parent with their total frequency. Assign 0 to left edges and
1 to right edges. An optimal code can place the two least frequent symbols
as deepest siblings, reducing the remainder to the same problem.

**Complexity:** O(k log k + C) time, O(k+C) space including code output,
where k is the alphabet size and C the total returned code length.
Frequencies must be positive; keys/values nonnull. Empty input returns an empty map.
A single symbol gets `"0"`. Ties use the subtree's smallest character for determinism.
This builds codes; it is not a file compressor or decoder.

**Run:** `java -cp target\classes dsa13.greedy.HuffmanCoding`

**Try next:** Verify that no returned code is a prefix of another.
