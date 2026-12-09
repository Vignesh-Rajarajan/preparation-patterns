# Machine coding (LLD)

Run the tests: `mvn test -Dtest='machinecoding.**.*Test'`

## `snakesandladder`

| Class | Responsibility |
|---|---|
| `Jump` | A snake or a ladder. Both mean "land on `from`, go to `to`", so one record replaces two classes |
| `Board` | Immutable. Validates bounds, duplicate starts and jump cycles once, up front. `resolve()` follows chained jumps |
| `Dice` | Strategy: `standard(n)` for real games, `fixed(...)` for deterministic tests |
| `Game` | Turn queue and positions. Rules: exact finish, `extraTurnOnSix` (three sixes cancel the turn), `playUntilLast` |
| `Driver` | Reads the board and players from stdin and prints each move |

**Design choices to call out**: the board is immutable while the game holds the state; dependencies are injected (dice and a move listener rather than `System.out`), so tests replay exact games; and validation happens at construction, so the game loop needs no defensive checks.

**Follow-ups**: undo and replay (event-source the `Move`s); a networked multiplayer game (`Game` becomes a state machine driven by roll events); pluggable rules (Strategy); a board with special cells (Chain of Responsibility on landing).
