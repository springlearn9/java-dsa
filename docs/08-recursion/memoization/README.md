# 08. Recursion - Memoization

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa08/recursion/Memoization.java)

## Problem
Compute Fibonacci numbers with `F(0)=0`, `F(1)=1`, and
`F(n)=F(n-1)+F(n-2)`. Example: `F(10)` -> `55`.

## Approach
The naive recursion recomputes overlapping states exponentially many times.
Cache each computed value in a local memo array initialized to `-1`.
On a repeated request, return the cached result immediately.

**Complexity:** O(n) time and O(n) memo/call-stack space.
Require `0 <= n <= 92`; F(93) does not fit in a signed Java `long`.
The cache belongs to one call, avoiding hidden cross-call state.

**Run:** `java -cp target\classes dsa08.recursion.Memoization`

**Try next:** Write a bottom-up version using just two previous values.
