# Java DSA Pattern Lab

**16 patterns | 59 focused programs | Java 17+ | Maven | Automated tests**

A standalone, beginner-friendly learning project based on the attached DSA
patterns mind map. It is independent of `prop-app` and `prop-ui`: no Spring,
database, web server, or application credentials are needed.

## Start here

Requirements: a **JDK 17 or newer** and **Maven 3.8+** on your PATH.

```powershell
Set-Location D:\dev\proj\prop\java-dsa
mvn test
java -cp target\classes dsa01.arrays.PrefixSum
java -cp target\classes dsa10.graphs.Dijkstra
```

In VS Code, open this folder (or keep the parent workspace open), install the
Extension Pack for Java if necessary, open a class, and use **Run** above `main`.
Every topic class has its own `main` and a small deterministic example.

Run just one group of tests:

```powershell
mvn "-Dtest=ArraysTest" test
```

Compile without running tests: `mvn -DskipTests package`.
Compiled programs live in `target\classes`; Maven test reports are in
`target\surefire-reports`. No runtime libraries are required.

## How to learn a topic

1. Follow a problem link below. Read the contract and work through the example.
2. Try a simple/brute-force solution on paper before looking at the source.
3. Trace the maintained invariant (window, prefix, stack, recursion state, etc.).
4. Run the linked Java program; change the example and predict its output.
5. Read the matching test class in `src/test/java/learning`, then add a test.
6. Reimplement the algorithm without looking; explain time and space costs.

These are **59 representative problems**, one for each leaf subtopic in the
image, not an exhaustive question bank. The small circled numbers in the image
are not treated as additional named subtopics or promised problem counts.
Linked List's "Pointer Techniques" is represented by its two children,
Fast-Slow and Cycle Detection.

## Learning roadmap

Each problem link opens its own guide, containing examples, reasoning,
complexity, edge cases, and a link to the runnable source.

| # | Pattern / Java package | Problems and subtopics |
|---|---|---|
| 01 | Arrays - `dsa01.arrays` | [Prefix sum](docs/01-arrays/prefix-sum/README.md), [Sliding window](docs/01-arrays/sliding-window/README.md), [Kadane / subarray](docs/01-arrays/kadane/README.md), [Binary search](docs/01-arrays/binary-search/README.md) |
| 02 | String - `dsa02.strings` | [Two pointers](docs/02-strings/two-pointers/README.md), [Pattern matching / KMP](docs/02-strings/kmp/README.md), [Anagram / frequency count](docs/02-strings/anagram/README.md), [Palindrome](docs/02-strings/palindrome/README.md) |
| 03 | Hashing - `dsa03.hashing` | [Hash map](docs/03-hashing/hash-map/README.md), [Frequency map](docs/03-hashing/frequency-map/README.md), [Count distinct elements](docs/03-hashing/distinct-elements/README.md), [Group anagrams](docs/03-hashing/group-anagrams/README.md), [Two sum](docs/03-hashing/two-sum/README.md) |
| 04 | Stack - `dsa04.stack` | [Monotonic stack](docs/04-stack/monotonic-stack/README.md), [Balanced parentheses](docs/04-stack/balanced-parentheses/README.md), [Next greater / smaller](docs/04-stack/next-greater-smaller/README.md), [Min stack](docs/04-stack/min-stack/README.md) |
| 05 | Queue / deque - `dsa05.queues` | [Sliding window maximum](docs/05-queues/sliding-window-maximum/README.md), [First negative in window](docs/05-queues/first-negative/README.md), [Deque optimization](docs/05-queues/deque-optimization/README.md), [Design queue](docs/05-queues/design-queue/README.md) |
| 06 | Linked list - `dsa06.linkedlist` | Pointer techniques: [Fast-slow pointers](docs/06-linkedlist/fast-slow/README.md), [Cycle detection](docs/06-linkedlist/cycle-detection/README.md); [Reversal](docs/06-linkedlist/reversal/README.md), [Merge lists](docs/06-linkedlist/merge-lists/README.md) |
| 07 | Trees - `dsa07.trees` | [Binary tree traversal](docs/07-trees/traversal/README.md), [Binary search tree](docs/07-trees/bst/README.md), [Lowest common ancestor](docs/07-trees/lca/README.md), [Tree construction](docs/07-trees/construction/README.md) |
| 08 | Recursion - `dsa08.recursion` | [Backtracking](docs/08-recursion/backtracking/README.md), [Divide and conquer](docs/08-recursion/divide-conquer/README.md), [Tree / graph recursion](docs/08-recursion/tree-graph/README.md), [Memoization](docs/08-recursion/memoization/README.md) |
| 09 | Heap - `dsa09.heap` | [Priority queue](docs/09-heap/priority-queue/README.md), [Top K elements](docs/09-heap/top-k/README.md), [Heapify / heap sort](docs/09-heap/heap-sort/README.md) |
| 10 | Graphs - `dsa10.graphs` | [BFS](docs/10-graphs/bfs/README.md), [DFS](docs/10-graphs/dfs/README.md), [Shortest path / Dijkstra](docs/10-graphs/dijkstra/README.md), [Topological sort](docs/10-graphs/topological-sort/README.md) |
| 11 | Trie - `dsa11.trie` | [Insert / search](docs/11-trie/insert-search/README.md), [Prefix problems](docs/11-trie/prefix/README.md), [Word break](docs/11-trie/word-break/README.md) |
| 12 | Dynamic programming - `dsa12.dp` | [1D DP](docs/12-dp/one-dimensional/README.md), [2D DP](docs/12-dp/two-dimensional/README.md), [Knapsack DP](docs/12-dp/knapsack/README.md), [DP on trees](docs/12-dp/tree-dp/README.md) |
| 13 | Greedy - `dsa13.greedy` | [Activity selection](docs/13-greedy/activity-selection/README.md), [Interval scheduling](docs/13-greedy/interval-scheduling/README.md), [Huffman coding](docs/13-greedy/huffman/README.md) |
| 14 | Bit manipulation - `dsa14.bits` | [Basic operations](docs/14-bits/basic-operations/README.md), [Counting set bits](docs/14-bits/counting-bits/README.md), [XOR tricks](docs/14-bits/xor/README.md) |
| 15 | Advanced patterns - `dsa15.advanced` | [Two pointers](docs/15-advanced/two-pointers/README.md), [Meet in the middle](docs/15-advanced/meet-in-middle/README.md), [Sweep line](docs/15-advanced/sweep-line/README.md) |
| 16 | Range structures - `dsa16.ranges` | [Prefix sum](docs/16-ranges/prefix-sum/README.md), [Segment tree](docs/16-ranges/segment-tree/README.md), [Fenwick tree / BIT](docs/16-ranges/fenwick-tree/README.md) |

## Project layout

```text
java-dsa
|-- pom.xml
|-- README.md
|-- docs
|   |-- 01-arrays/prefix-sum/README.md
|   `-- ... one problem guide per subtopic
`-- src
    |-- main/java
    |   |-- dsa01/arrays
    |   |-- dsa02/strings
    |   `-- ... through dsa16/ranges
    `-- test/java/learning
        `-- ... tests grouped by pattern
```

## Conventions and contracts

- Package names are valid lowercase Java identifiers; classes use PascalCase.
- Classes focus on one idea; static methods expose algorithms for reuse and tests.
- No shared algorithm framework: examples reuse small node types and trie operations
  where it makes the algorithms easier to compare.
- Indices are zero-based. Range queries use **half-open `[from, to)`** bounds.
- Null arrays/strings/collections are not supported; null nodes represent empty
  trees/lists. Invalid sizes/bounds are rejected; guides state
  additional preconditions (sorted input, acyclic lists, valid trees, and so on).
- Strings use Java UTF-16 `char` units, not normalized Unicode code points.
  Trie examples deliberately accept only lowercase ASCII `a` through `z`.
- Sums use `long` where appropriate. Values must fit the documented primitive
  return type; these examples are not arbitrary-precision arithmetic libraries.
- Unless a guide says otherwise, inputs are not modified. Recursive examples
  favor clarity and can exhaust the call stack on extremely deep inputs.
- Space complexity excludes returned results unless explicitly included.

## Suggested order

Start with arrays, strings, hashing, stacks, and queues. Learn linked nodes and
tree traversal before recursion, heaps, and graphs. Then study tries, DP,
greedy proofs, bit operations, advanced patterns, and range data structures.

When adding a problem, keep its class in the existing pattern package, give it
a `main`, add a guide under `docs`, link it in the roadmap, and add tests.
