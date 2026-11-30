# P02 - ChainWaveCommand cannot run twice
Module / file: core - `command/basic/ChainWaveCommand.java#perform`
Severity: High

## Why it was a problem
The chain index was never reset between invocations. A second chain run threw `IndexOutOfBoundsException`.

## What was fixed
Reload `CHAINED_WAVES` when starting a new chain; null-check missing wave data.

## How
Reset when `waveList == null || index >= waveList.size()` before `unqueueWaves()`.

## Proof
Test: `ChainWaveCommandRegressionTest` (planned). Build: `mvn install -pl processor,api,core,component -am` succeeds with JDK 25.