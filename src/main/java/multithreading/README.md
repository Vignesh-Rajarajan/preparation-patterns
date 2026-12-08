# Multithreading — interview study guide

Run all tests: `mvn test -Dtest='multithreading.**.*Test'`

## The one pattern to remember: **S-G-S (State, Guard, Signal)**

Almost every concurrency problem is answered by naming three things:

| | Question to ask | Example (bounded queue) |
|---|---|---|
| **S**tate | What shared data changes? | `items`, `size` |
| **G**uard | What must be true before *I* can act? | producer: `size < capacity` |
| **S**ignal | After I act, who might now be able to go? | wake consumers (`notEmpty`) |

Then write it with one of two recipes (they are the same idea):

```java
// Monitor recipe                          // Lock recipe
synchronized (this) {                      lock.lock();
    while (!guard) wait();                 try {
    mutate(state);                             while (!guard) cond.await();
    notifyAll();                               mutate(state);
}                                              otherCond.signal();
                                           } finally { lock.unlock(); }
```

**Three rules that catch most bugs:**
1. `while`, never `if`, around `wait()`/`await()`. Spurious wakeups happen, and the state can change before you get the lock back.
2. Use `notifyAll()` when waiters wait for *different* things. `notify()`/`signal()` is safe only when every waiter waits for the same thing.
3. Never block (I/O, sleep, another lock, a user callback) while holding the lock.

Every class in this package starts with the same header so you can revise quickly:
`PROBLEM · PATTERN · STATE · GUARD · SIGNAL · PITFALL · FOLLOW-UP`.

## Map: problem → pattern

Study in this order. Each folder builds on the previous one.

| # | Package | Pattern | Classes |
|---|---|---|---|
| 1 | `basics` | Atomicity, visibility, lifecycle, deadlock | `RaceCondition`, `Deadlock`, `ThreadLifecycle`, `FuturesAndExecutors`, `ThreadLocalDemo`, `Singletons` |
| 2 | `ordering` | **Semaphore baton**: "acquire mine, work, release next". **Shared counter + predicate** (general form) | `PrintInOrder`, `FooBar`, `OddEvenPrinter`, `ZeroEvenOdd`, `FizzBuzzMultithreaded`, `H2O` |
| 3 | `primitives` | Build the JDK tools yourself with S-G-S | `NonReentrantLock`, `SimpleReentrantLock`, `CountingSemaphore`, `ReadWriteLock`, `SimpleCountDownLatch`, `SimpleCyclicBarrier` |
| 4 | `producerconsumer` | Bounded buffer: two guards (full/empty), poison pill shutdown | `BoundedBlockingQueue`, `BoundedBlockingQueueWithConditions`, `PoisonPillPipeline` |
| 5 | `classic` | Resource sharing: lock ordering, compound guards, rendezvous, leader election | `DiningPhilosophers`, `UnisexBathroom`, `BarberShop`, `UberRide` |
| 6 | `design` | System-design building blocks (staff-level follow-ups) | `TokenBucketRateLimiter`, `DeferredCallbackExecutor`, `HitCounter`, `AsyncToSync`, `BankAccount` |
| 7 | `parallel` | Partition → compute → join; fork/join; concurrent BFS | `ParallelSum`, `ParallelMergeSort`, `WebCrawler` |

## Picking the right tool

| Need | Use |
|---|---|
| Make a compound action atomic | `synchronized` / `ReentrantLock` (or `Atomic*` for a single variable) |
| Wait for a condition | monitor `wait/notifyAll`, or `Condition.await/signal` |
| Strict turn-taking between threads | `Semaphore`s with 0/1 permits (baton) |
| Limit concurrency to N | `Semaphore(N)` |
| Wait once for N events | `CountDownLatch` |
| N threads meet, repeatedly | `CyclicBarrier` / `Phaser` |
| Hand work between threads | `BlockingQueue` |
| Many readers, few writers | `ReadWriteLock`, `StampedLock` |
| Run tasks / get results | `ExecutorService`, `CompletableFuture`, `ForkJoinPool` |

## How the tests are written: **Arrange → Race → Assert**

All tests use `src/test/java/multithreading/ConcurrencyTestKit.java`:

- **Arrange**: create the object and a thread-safe recorder (`Collections.synchronizedList`, `StringBuffer`, `Atomic*`).
- **Race**: `runConcurrently(...)` releases every task through a start gate at the same instant and fails with "deadlock or missed signal?" on timeout.
- **Assert**: check the *invariant* (order, exclusivity, totals), never timing.
- **Proving that something blocks**: `startThread(...)` + `awaitBlocked(thread)`, then release it and `joinOrFail`. Never `sleep` and hope.
- **Time-based code** (rate limiter, hit counter) takes an injected clock, so tests are deterministic.

Test names follow `action_scenario_expectedResult`.

## Staff-level talking points

- **Why it's correct**: say the invariant aloud ("at most 3 inside, never mixed genders"), and say which lock guards each field.
- **Liveness**: deadlock (4 Coffman conditions), livelock (tryLock without jitter), starvation (writer preference, fair locks).
- **Performance**: lock contention → striping / `LongAdder`; false sharing; Amdahl's law; pool sizing (CPU-bound vs IO-bound); virtual threads for blocking IO.
- **Going distributed**: rate limiter → Redis + Lua; hit counter → per-second keys with TTL; crawler → distributed frontier + Bloom filter; locks → leases with fencing tokens.
