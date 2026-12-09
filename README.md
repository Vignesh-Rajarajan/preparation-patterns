# Preparation Patterns

Interview prep in Java, sorted by **pattern**, not by problem number. Each top-level package is a technique, and each subpackage is a variation of it. Learn the pattern and you can solve the whole family.

## Layout

```
src/main/java/
├── patterns/            # DSA problems grouped by pattern → sub-pattern
├── multithreading/      # Concurrency primitives and classic sync problems
├── internals/           # Data structures built from scratch (HashMap, SkipList, ...)
├── distributedpatterns/ # Distributed-systems building blocks (WAL)
└── machinecoding/       # Low-level design exercises
sql-problems/            # SQL practice queries
```

## DSA Patterns

| Pattern | Sub-patterns | Files |
|---|---|---:|
| **Two Pointers** | converging · fast/slow · fixed separation · in-place modification · string reversal · backspace compare | 24 |
| **Sliding Window** | variable size · char frequency · monotonic queue | 16 |
| **Array & Matrix** | prefix sum · cyclic sort · frequency map · previously seen · product except self · in-place rotation · spiral traversal · set matrix zeroes · plus one | 65 |
| **Binary Search** | sorted array · rotated array · first/last occurrence · search on answer · two sorted arrays | 32 |
| **Strings** | palindrome · anagram · string matching · atoi · roman conversion · multiply strings | 34 |
| **Linked List** | in-place reversal · merge sorted lists · reorder/partition | 24 |
| **Stack** | monotonic stack · histogram · min stack · parentheses · expression evaluation · simulation | 45 |
| **Heap** | top-k · k-way merge · two heaps · scheduling | 30 |
| **Trees** | preorder · inorder · postorder · level order · LCA · serialization | 61 |
| **Graphs** | DFS/BFS components · bidirectional BFS · topological sort · cycle detection · union-find · Dijkstra · Bellman-Ford · MST · bridges · cloning | 123 |
| **Backtracking** | subsets · permutations · combination sum · parentheses · N-Queens · palindrome partition · grid search | 41 |
| **Dynamic Programming** | fibonacci · kadane · 0/1 knapsack · unbounded knapsack · LIS · LCS · edit distance · grid paths · interval DP · catalan · word break · stocks | 94 |
| **Greedy** | intervals · line sweep · jump game · gas station · task scheduling · sorting | 42 |
| **Bit Manipulation** | XOR · hamming weight | 10 |
| **Segment Tree** | segment tree · fenwick (BIT) | 4 |
| **Design** | tries · general (LRU, iterators, ...) | 46 |
| **Misc** | math · recursion · sorting | 21 |

## Beyond DSA

- **[multithreading](src/main/java/multithreading/README.md)**: basics, primitives (locks, semaphores, latches, barriers), producer-consumer, ordering puzzles (FooBar, H2O, ZeroEvenOdd), classic problems (Dining Philosophers, Barber Shop), concurrent design (rate limiter, hit counter), and parallel algorithms.
- **[internals](src/main/java/internals/README.md)**: JDK internals rebuilt with tests. `maps` (HashMap, Java 8 treeification, LinkedHashMap/LRU, lock-striped ConcurrentHashMap), `structures` (ArrayList, SkipList, QuadTree), `concurrent` (ArrayBlockingQueue, ThreadPool with graceful shutdown), `ids` (Snowflake).
- **[distributedpatterns/wal](src/main/java/distributedpatterns/README.md)**: a crash-safe KV store built on a segmented write-ahead log, with CRC-checked records, torn-write recovery, snapshots and snapshot- or time-based log cleaning.
- **[machinecoding](src/main/java/machinecoding/README.md)**: Snakes & Ladders LLD with an immutable board, injected dice, and configurable rules (extra turn on six, play until last).
- **sql-problems**: joins, window functions, top-N per group, deduplication.

## Approach to a New Problem

1. **Sorted input or monotonic answer?** Use binary search, or two pointers.
2. **Contiguous subarray/substring?** Use sliding window, or prefix sum.
3. **"Top/smallest k" or a running median?** Use a heap.
4. **Next greater/smaller element?** Use a monotonic stack.
5. **Need all combinations?** Use backtracking.
6. **Overlapping subproblems plus optimal substructure?** Use DP.
7. **Connectivity, dependencies, or shortest path?** Use graphs (BFS, union-find, topological sort, Dijkstra).
8. **Range queries with updates?** Use a segment tree or Fenwick tree.

## Running

```bash
mvn test
```
