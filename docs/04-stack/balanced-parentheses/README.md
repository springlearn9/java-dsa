# 04. Stack - Balanced Parentheses

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa04/stack/BalancedParentheses.java)

## Problem
Determine whether brackets are properly nested and closed.
Example: `"{[()]}"` -> `true`; `"([)]"` -> `false`.
Inputs consist only of the six bracket characters `()[]{}`.

## Approach
Push every opening bracket. Each closing bracket must match the most recent
unmatched opening bracket. Finally the stack must be empty.
Counting bracket totals alone is insufficient because nesting order matters.

**Complexity:** O(n) time, O(n) worst-case space.
Empty input is balanced. Unsupported characters are outside the contract and
throw if encountered; this is not a parser for Java code or quoted strings.

**Run:** `java -cp target\classes dsa04.stack.BalancedParentheses`

**Try next:** Return the position of the first mismatched bracket.
