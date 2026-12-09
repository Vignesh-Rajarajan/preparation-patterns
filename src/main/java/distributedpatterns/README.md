# Distributed patterns

Run the tests: `mvn test -Dtest='distributedpatterns.**.*Test'`

## `wal`: Write-Ahead Log, Segmented Log, Low-Water Mark, Snapshot

A durable key-value store built from the patterns that Postgres, Kafka, etcd/Raft and RocksDB all share.

```
put(k, v) ──► WriteAheadLog.append(Command) ──► apply to in-memory map
                     │
                     ▼
   wal-00000000000000000001.log   (closed, immutable)
   wal-00000000000000000043.log   (closed, immutable)
   wal-00000000000000000088.log   ◄── open segment, appends only
   snapshot.bin                   (state as of index S)
```

| Class | Pattern | What to say in an interview |
|---|---|---|
| `WriteAheadLog` | WAL + Segmented Log | Log before you apply. Sequential appends. Roll segments by size. Indexes are never reused after a restart |
| `WalSegment` | Record framing | `len · crc32 · index · ts · payload`. On recovery, truncate at the first torn or corrupt record |
| `WalConfig` | Durability knob | `fsyncEveryWrite` trades latency for safety. Group commit is the middle ground |
| `Command` | Command log | Sealed `Set` / `Delete` / `Batch`. A batch is one record, so it is atomic |
| `KVStore` | Snapshot + replay | Startup = load the snapshot, then replay entries > S **in log order**. The snapshot is written as temp file + atomic rename |
| `LogCleaner` | Low-Water Mark | Delete whole closed segments: snapshot-based (`lastIndex ≤ S`) or time-based (retention) |

**Follow-ups**: group commit and batching fsyncs; replicating the log (Raft: leader appends, followers ack, commit at quorum); log compaction (keep the latest value per key, as in Kafka); checksums per page; `O_DIRECT` vs the page cache; what happens if a crash hits during the snapshot rename (atomic on POSIX).
