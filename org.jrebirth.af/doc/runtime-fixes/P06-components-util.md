# P06 - Component lifecycle and key utilities
Module / file: core - `AbstractComponent`, behaviors, `InnerComponentEnum`, `MultitonKey`, `ClassUtility`, `ObjectUtility`
Severity: Medium

## Why it was a problem
`@SkipAnnotation` NPE on `lifecycleMethod`; inverted behavior `isAssignableFrom`; dropped optional inner data; broken `MultitonKey.equals`; reflection typos.

## What was fixed
Empty lifecycle map default; corrected behavior class check; `Key.create` for inner enums; type-safe `equals`; `findProperty` uses `getType()`, guards on underscore/lowerFirstChar.

## How
See `AbstractBehavioredComponent`, `AbstractBehavior`, `InnerComponentEnum`, `MultitonKey`, `ClassUtility`.

## Proof
Tests: `MultitonKeyRegressionTest`, `ClassUtilityRegressionTest`, `ObjectUtilityRegressionTest`.