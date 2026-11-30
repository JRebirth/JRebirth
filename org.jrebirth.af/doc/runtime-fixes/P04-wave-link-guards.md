# P04 - Wave / notifier attach NPEs
Module / file: core - `NotifierBase`, `WaveBase`, `WaveDataBase`, `AbstractReady`, `WaveHandlerBase`, `CheckerUtility`
Severity: High

## Why it was a problem
Attach UI assumed `EXTRA_WAVE_BEANS`; wave bean lookup used bare `.get()`; `containsNotNull` NPEd; sync `@RunInto` fell through to JIT.

## What was fixed
Guard optional beans, safe wave-bean get, `containsNotNull` via `get()`, null-safe `relatedWave`, `JRebirth.run(runType,...)`, signature check for empty handler params.

## How
See commits on `NotifierBase.displayUi`, `WaveBase`, `WaveHandlerBase.handle`.

## Proof
Tests: `WaveBaseRegressionTest`, `CheckerUtilityRegressionTest` (core `*RegressionTest` — 11 green).