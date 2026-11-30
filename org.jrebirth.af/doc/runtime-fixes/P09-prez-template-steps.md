# P09 - Presentation template step rendering
Module / file: presentation - `AbstractTemplateView`, `SlideTextUtility`, `SplashModel`, `QandAModel`, `ImageSlideModel`
Severity: High

## Why it was a problem
`showSlideStep` tested `subSlides.size() >= stepPosition || get(pos) == null`: the inverted guard rebuilt the step content (including new `WebView`s) almost every time and inserted it with a shifting `add(index)`, so `slideContent` accumulated duplicate nodes and indexes drifted. Entering a multi-step slide backwards before it was ever shown threw `IndexOutOfBoundsException: Index 2 out of bounds for length 0`. An optional slide title threw an NPE in the header, which then broke the reload animation (`rectangle` null). `headerPane.minWidth(1024)` called a compute method instead of the setter. Links were always prefixed by `http://`. Each title went through `replaceAll` regex compilation.

## What was fixed
Step nodes are built once, stored at their position (padding with null) and reused; a replaced node is detached; the subtitle is refreshed when a built step is shown again; a reused node is made visible without animation when nothing is displayed. Null title is rendered empty; header uses `setMinWidth/setPrefWidth`; links keep their scheme; `SlideTextUtility.unescape` uses literal replaces.

## How
`AbstractTemplateView.setSubSlide/getSubSlide/displaySubSlide/updateSecondaryTitle`, `SlideTextUtility.unescape/toUrl`.

## Proof
Test: `SlideTextUtilityRegressionTest` (5 tests). Scripted Xvfb walkthrough enters the classic slide backwards then steps back and forth: correct step subtitle and content each time, no exception (the original code threw both `IndexOutOfBoundsException`s and the title NPE on the same script).
