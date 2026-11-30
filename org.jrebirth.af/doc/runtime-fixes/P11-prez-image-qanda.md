# P11 - Presentation image and QandA slides
Module / file: presentation - `ImageSlideView`, `ImageSlideModel`, `QandAModel`
Severity: High

## Why it was a problem
`ImageSlideView.initView` always built the 50x50 tile grid: 2,500 `ImageView`s, each holding the full image with a `Rectangle` clip, even for slides without tile animation. The tile `FadeTransition`s had no node, so tiles never faded one by one and the running transition flooded the log with `NullPointerException: ... "this.cachedNode" is null` (100 occurrences on a single slide). The tiles were kept in the scene after the animation, making every later frame and slide transition render 2,500 clipped nodes. `ImageSlideModel.getImage` threw on a slide without content or item. `QandAModel` dereferenced the optional `index` attribute.

## What was fixed
Tiles only built for TileIn / TileIn60k, using `viewport` instead of clips and placed in a fixed-size `Pane`; each fade sequence bound to its tile; once finished the tiles are replaced by a single `ImageView` and released. Null-safe image lookup. QandA tracks the content position itself.

## How
`ImageSlideView.initView/isTiled/start/getTileTransition`, `ImageSlideModel.getImage`, `QandAModel.nextContentIndex/previousContentIndex`.

## Proof
Test: `QandAModelRegressionTest` (2 tests). Walkthrough: tiles fade in progressively, then a single image node; no exception (original: tile NPE flood and QandA `getIndex()` NPE on the same script).
