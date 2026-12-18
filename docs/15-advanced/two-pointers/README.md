# 15. Advanced Patterns - Two Pointers / Three Sum

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa15/advanced/ThreeSum.java)

## Problem
Return distinct value triplets summing to zero, using three different positions.
Example: `[-1,0,1,2,-1,-4]` -> `[[-1,-1,2], [-1,0,1]]`.
The original array must remain unchanged.

## Approach
Sort a copy. Fix one value, then move left/right pointers through the suffix.
A negative total needs a larger left value; a positive total needs a smaller
right value. Skip repeated anchors and matched endpoint values to avoid
duplicate triplets.

**Complexity:** O(n^2) time, O(n) auxiliary copy/sorting space plus output.
Inputs shorter than three produce no triplets; `[0,0,0,0]` produces one.
Use `long` for addition so integer overflow cannot create a false zero.
This extends the basic string two-pointer idea to sorted multi-value search.

**Run:** `java -cp target\classes dsa15.advanced.ThreeSum`

**Try next:** Generalize to a nonzero target, then to four-sum.
