# 14. Bit Manipulation - Counting Set Bits

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa14/bits/CountingSetBits.java)

## Problem
Count one bits in the 32-bit representation of an int.
Example: 13 is binary 1101 -> `3`; zero -> `0`.

## Approach
Brian Kernighan's step `value &= value - 1` clears exactly the lowest set bit.
Repeat until zero, incrementing the count once per removed bit.
For 13, the intermediate values are 12, 8, 0.

**Complexity:** O(b) time for b set bits and O(1) space; at most 32 iterations.
Negative values use Java's two's-complement representation:
`count(-1) = 32`, `count(Integer.MIN_VALUE) = 1`.
The wraparound subtraction for MIN_VALUE is intentional bit arithmetic.

**Run:** `java -cp target\classes dsa14.bits.CountingSetBits`

**Try next:** Compare with `Integer.bitCount` across randomly generated ints.
