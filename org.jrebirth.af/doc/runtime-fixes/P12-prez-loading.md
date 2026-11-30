# P12 - Presentation XML loading
Module / file: presentation - `PresentationService`
Severity: High

## Why it was a problem
The `XMLInputFactory` resolved DTD external entities: a presentation file could inline any local file or URL (XXE). The resource stream was never closed. A missing XML file threw an NPE from `InputStreamReader`, then every slide access failed on a null presentation; a file without `<slides>` failed the same way.

## What was fixed
DTD support and external entities disabled; stream opened with try-with-resources; clear error for a missing file; empty presentation (with an empty slide list) kept when loading fails so the UI still starts.

## How
`PresentationService.initService` and the new static `loadPresentation(InputStream)`.

## Proof
Test: `PresentationServiceRegressionTest` (3 tests). The XXE test fails when the two factory properties are removed (secret file content injected into the title) and passes with them.
