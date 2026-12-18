# 09. Heap - Heapify / Heap Sort

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa09/heap/HeapSort.java)

## Problem
Sort an integer array in ascending order in place.
Example: `[4,10,3,5,1]` becomes `[1,3,4,5,10]`.

## Approach
Bottom-up heapify creates a max-heap. Swap its root with the last active
element, shrink the heap, and sift the new root downward. The inactive suffix
is sorted; the active prefix remains a heap.
For index i, children are `2*i+1` and `2*i+2`.

**Complexity:** O(n) heap construction, O(n log n) total time, O(1) extra space.
This method **mutates** its argument and is not stable. Empty input,
duplicates, negative values, and integer extremes are supported.

**Run:** `java -cp target\classes dsa09.heap.HeapSort`

**Try next:** Explain why bottom-up heapify is O(n), not O(n log n).
