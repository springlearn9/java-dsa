# 14. Bit Manipulation - Basic Operations

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa14/bits/BasicOperations.java)

## Problem
Set, clear, toggle, and test a selected bit of a Java int.
Example: binary 1000 (8), set bit 1 -> 1010 (10);
clear bit 3 of 10 -> 2; toggle bit 1 of 10 -> 8.

## Approach
Create `mask = 1 << bit`. Use OR to set, AND with `~mask` to clear,
XOR to toggle, and `(value & mask) != 0` to test.
Bit positions are counted from the right, starting at zero.

**Complexity:** O(1) time and space for 32-bit integers.
Require bit index 0..31; rejecting other indices avoids Java's shift-distance
wrapping. Bit 31 is the sign bit: setting it can produce a negative int.

**Run:** `java -cp target\classes dsa14.bits.BasicOperations`

**Try next:** Contrast arithmetic right shift `>>` with logical right shift `>>>`.
