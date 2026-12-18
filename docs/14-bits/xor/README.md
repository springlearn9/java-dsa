# 14. Bit Manipulation - XOR Tricks

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa14/bits/XorTricks.java)

## Problem
Find the one value appearing once when every other value appears exactly twice.
Example: `[4,1,2,1,2]` -> `4`.

## Approach
XOR all values. Because `x ^ x = 0`, `x ^ 0 = x`, and XOR is associative
and commutative, each pair cancels regardless of order. Only the unique
value remains; no frequency table is needed.

**Complexity:** O(n) time and O(1) extra space.
Empty input throws. The once/twice multiplicity rule is a precondition and
is not revalidated (doing so would change the space tradeoff).
Negative values and zero are supported. This does not solve arbitrary frequencies.

**Run:** `java -cp target\classes dsa14.bits.XorTricks`

**Try next:** Find two unique values by partitioning on a set bit of their combined XOR.
