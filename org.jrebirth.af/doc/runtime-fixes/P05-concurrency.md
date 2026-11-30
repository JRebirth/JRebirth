# P05 - Concurrency races and frozen sync waiters
Module / file: core - `SyncRunnable`, `AbstractFacade`, resource builders, services, `NamedThreadBuilder`, `GlobalFacadeBase`, `JRebirthThread`
Severity: High

## Why it was a problem
Unstable priority-queue ordering, stuck `waitEnd`, unsynchronized weak maps, stage map races, interrupt swallowed on JIT.

## What was fixed
Frozen `creationTime` on `SyncRunnable`, `finally` + release on failed tasks; synchronized maps/counters; safe stage close/destroy; interrupt restores on JIT loop.

## How
`SyncRunnable`, `AbstractResourceBuilder`, `StageServiceImpl`, `AbstractService.pendingTasks`, `NamedThreadBuilder`, `GlobalFacadeBase`.

## Proof
Test: `SyncRunnableRegressionTest` (2 tests). Build: `mvn package -pl core -am` on JDK 25.