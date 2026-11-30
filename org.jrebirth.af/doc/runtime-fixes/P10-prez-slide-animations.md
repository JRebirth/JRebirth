# P10 - Presentation slide model animations and steps
Module / file: presentation - `AbstractSlideModel`
Severity: Medium

## Why it was a problem
`getStepPosition()` threw an NPE before `showView` (used by `initView` of step-less slides and by `toString`). `findAngle` was declared `(fromX, fromY, toX, toY)` but called `(fromX, toX, fromY, toY)` and applied a spherical bearing formula to pixels, so horizontal moves got an arbitrary blur angle. `buildHorizontalAnimation` set the `MotionBlur` on the node at build time: the hide animation replaced the show animation blur and the effect stayed on the slide forever, costing an extra effect pass on every rendered frame. Two unnamed contents threw an NPE in `hasStep`, an `index` above the step count threw `IndexOutOfBoundsException`.

## What was fixed
Step position defaults to 0; angle computed with `atan2(dy, dx)` in [0, 360[; the blur is attached by discrete `effectProperty` key frames only while the animation runs (both play directions) and the node's own effect is restored; null-safe step name comparison; step index clamped.

## How
`AbstractSlideModel.getStepPosition/findAngle/buildHorizontalAnimation/hasStep/getStepList`.

## Proof
Test: `AbstractSlideModelRegressionTest` (8 tests). Walkthrough video shows a vertical blur on the MoveToTop slide exit and no blur once slides are settled.
