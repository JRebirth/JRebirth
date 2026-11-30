# P01 - AbstractMultiCommand state reset
Module / file: core - command/multi/AbstractMultiCommand.java#beforePerform
Severity: High

## Why it was a problem
Facade command singletons kept `commandRunIndex`, pending waves, and cancel flags across runs, so sequential multi-commands such as ShowModel silently skipped work on the second navigation.

## What was fixed
Reset index, pending waves, and cancel flag at the start of each top-level run in `beforePerform`.

## Proof
Test: AbstractMultiCommandRegressionTest (via integration) / ChainWaveCommandRegressionTest pattern
Changed lines covered: JaCoCo on `mvn verify -pl core`