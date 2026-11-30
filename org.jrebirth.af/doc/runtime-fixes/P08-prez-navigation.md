# P08 - Presentation slide navigation and menu
Module / file: presentation - `SlideStackModel`, `ShowNextSlideCommand`, `ShowPreviousSlideCommand`, `SlideMenuView`
Severity: Medium

## Why it was a problem
Ctrl+next on the last slide (ctrl+previous on the first) clamped with `Math.min`/`Math.max` and replayed the current slide against itself (show and hide animations on the same node). `next`, `previous` and `isReadyForSlideUpdate` threw NPEs on an empty presentation; a wave without `SKIP_SLIDE_STEP` unboxed null. `gotoSlide` was not synchronized and accepted null or the current slide. The menu cast a possibly null parent, registered one more parent listener on every opening, and displayed `null` / raw `\n` titles. Each navigation ran `Class.forName` twice and re-resolved the previous model through the facade.

## What was fixed
Bounds checked before moving; navigation ignored while no slide is displayed; `gotoSlide` synchronized and ignoring unknown, null or current slides; previous model reused from `selectedSlideModel`; model classes cached by name; slide list resolved once; null-safe menu selection; single menu listener; menu labels unescaped on one line with first content title fallback.

## How
`SlideStackModel.next/previous/gotoSlide/displaySlide/resolveModelClass/showSlideMenu`, `Boolean.TRUE.equals(wave.get(SKIP_SLIDE_STEP))` in both commands, `SlideMenuView.menuTitle`.

## Proof
Test: `SlideMenuViewRegressionTest` (2 tests). Scripted Xvfb walkthrough: ctrl+next on the last slide stays on it, menu jumps and ctrl+previous work, no exception.
