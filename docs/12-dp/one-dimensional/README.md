# 12. Dynamic Programming - 1D DP

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa12/dp/OneDimensionalDp.java)

## Problem
With unlimited copies of each positive coin denomination, find the minimum
number of coins for an exact amount. Return `-1` if impossible.
Example: coins `[1,3,4]`, amount 6 -> `2` (3+3, not greedy 4+1+1).

## Approach
Define `best[s]` as the minimum coin count for sum s. Start `best[0]=0`;
other states are unreachable. For each sum and usable coin, consider
`1 + best[s-coin]`. Smaller sums are already solved.

**Complexity:** O(amount * coinCount) time and O(amount) space.
Coins must be positive; amount must be nonnegative and below `Integer.MAX_VALUE`.
Use practical amounts that fit memory. Amount zero needs zero coins.
An empty denomination list can make only amount zero.

**Run:** `java -cp target\classes dsa12.dp.OneDimensionalDp`

**Try next:** Reconstruct the selected coins, then distinguish this from counting combinations.
