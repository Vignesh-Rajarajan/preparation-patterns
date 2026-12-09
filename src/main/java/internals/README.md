# Internals: build the JDK yourself

Run the tests: `mvn test -Dtest='internals.**.*Test'`

Each class starts with a header: `PROBLEM · IDEA · INVARIANT/GUARD · PITFALL · FOLLOW-UP`. The PITFALL line names the bug the earlier version of this repo had, because interviewers probe for exactly those bugs.

| Package | Class | JDK equivalent | Key idea |
|---|---|---|---|
| `maps` | `ChainedHashMap` | `HashMap` | Power-of-two table, `h ^ (h >>> 16)` spreading, and a resize split on `hash & oldCap` |
| | `TreeifyingHashMap` | `HashMap` (Java 8+) | A chain of 8 or more becomes a red-black tree (only once capacity ≥ 64), and shrinks back at 6 |
| | `LinkedHashMapImpl` | `LinkedHashMap` | Hash map plus a doubly linked list. Access order plus eviction gives an LRU cache |
| | `StripedConcurrentHashMap` | `ConcurrentHashMap` (Java 7) | Lock striping: N segments, each with its own read-write lock. Atomic `compute` / `putIfAbsent` |
| `structures` | `DynamicArray` | `ArrayList` | 1.5x geometric growth, so appends are O(1) amortized. Fail-fast iterator |
| | `SkipList` | `ConcurrentSkipListMap` | Coin-flip levels give O(log n) expected time with no rebalancing. Range scan |
| | `QuadTree` | (spatial index) | Split into 4 on overflow, prune non-intersecting quadrants, cap the depth for duplicate points |
| `concurrent` | `ArrayBlockingQueueImpl` | `ArrayBlockingQueue` | Circular buffer, one lock and two conditions, timed `offer` / `poll` |
| | `SimpleThreadPool` | `ThreadPoolExecutor` | Workers loop on `take()`. Graceful shutdown with one poison pill per worker |
| `ids` | `SnowflakeIdGenerator` | (Twitter Snowflake) | 41-bit ms timestamp, 10-bit node, 12-bit sequence. Rejects a clock that moves backwards |

## Talking points

- **HashMap**: why a power-of-two capacity, why load factor 0.75, why treeify at 8 (Poisson(0.5) makes a chain of 8 ≈ 6e-8 likely), and why `equals` and `hashCode` must agree.
- **ConcurrentHashMap**: Java 7 used segments. Java 8 CASes into an empty bin, locks the first node of a busy bin, resizes cooperatively, and counts with `LongAdder`-style cells. Reads never block.
- **ArrayList vs LinkedList**: cache locality usually wins, even for inserts in the middle.
- **Skip list vs balanced tree**: similar Big-O, but a skip list is much simpler to make lock-free.
- **Thread pools**: size about cores for CPU-bound work, more for I/O-bound work. Bounded queue plus a rejection policy gives back-pressure. Use virtual threads for blocking I/O.
- **IDs**: Snowflake vs UUIDv4 (random, bad for B-tree index locality) vs UUIDv7 (time-ordered and standardized).
