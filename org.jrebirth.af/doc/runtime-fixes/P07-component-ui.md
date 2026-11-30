# P07 - Component tab, dock, and Swipable defects
Module / file: component - `RemoveDockCommand`, `Swipable`, `TabbedPaneModel`, `DockPaneModel`, `module-info`, drag adapter
Severity: High

## Why it was a problem
Remove dock sent ADD; Swipable set `redo` twice; tab list changes used invalid `Change` off FX thread; empty `doRemoveTab`; JPMS missing `provides`/`opens`.

## What was fixed
REMOVE wave to `DockPaneModel`; `redo`/`undo` pairs; snapshot list deltas before JAT; multi-add via `getAddedSubList`; `ModuleStarter` + package opens; drag `acceptTransferModes`.

## How
`RemoveDockCommand`, `Swipable.initEventTypes`, `TabbedPaneModel.onTabsChanged`, `component/module-info.java`.

## Proof
Tests: `SwipableRegressionTest` (4), `DockableRegressionTest` (1). Processor generates `ComponentModuleStarter` at compile.