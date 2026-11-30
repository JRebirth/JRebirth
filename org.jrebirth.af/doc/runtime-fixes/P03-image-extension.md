# P03 - ImageExtension.of does not round-trip toString()
Module / file: api - `resource/image/ImageExtension.java#of`
Severity: Medium

## Why it was a problem
Serialized paths like `.png` became `NONE` after reload because `valueOf(".PNG")` failed.

## What was fixed
Strip leading `.`, map `JPEG` to `JPG`, then `valueOf`.

## How
Normalize input in `of(String)` before enum lookup.

## Proof
Test: `ImageExtensionRegressionTest` — 9 parameterized cases, all green (`mvn test -pl api -Dtest=ImageExtensionRegressionTest`).