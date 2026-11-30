# Runtime defect repairs (api / core / component / presentation)

| Id | Module | Severity | Symptom | Report |
|----|--------|----------|---------|--------|
| P01 | core | High | Multi-command runs only once | [P01-multi-command-reset.md](P01-multi-command-reset.md) |
| P02 | core | High | Chain wave crashes on second run | [P02-chain-wave-reset.md](P02-chain-wave-reset.md) |
| P03 | api | Medium | Image extension round-trip broken | [P03-image-extension.md](P03-image-extension.md) |
| P04 | core | High | Wave / notifier attach NPEs | [P04-wave-link-guards.md](P04-wave-link-guards.md) |
| P05 | core | High | Concurrency races and frozen threads | [P05-concurrency.md](P05-concurrency.md) |
| P06 | core | Medium | Component / key utilities | [P06-components-util.md](P06-components-util.md) |
| P07 | component | High | Tab/dock/workbench defects | [P07-component-ui.md](P07-component-ui.md) |
| P08 | presentation | Medium | Slide navigation replays / NPEs, menu labels | [P08-prez-navigation.md](P08-prez-navigation.md) |
| P09 | presentation | High | Step content rebuilt on every step, crash entering a slide backwards | [P09-prez-template-steps.md](P09-prez-template-steps.md) |
| P10 | presentation | Medium | Step position NPE, wrong and permanent motion blur | [P10-prez-slide-animations.md](P10-prez-slide-animations.md) |
| P11 | presentation | High | 2,500 tile nodes on every image slide, tile fade NPE flood, QandA NPE | [P11-prez-image-qanda.md](P11-prez-image-qanda.md) |
| P12 | presentation | High | Presentation XML loading: XXE, leaked stream, NPE on missing file | [P12-prez-loading.md](P12-prez-loading.md) |

See [NOT-FIXED-dock-drop.md](NOT-FIXED-dock-drop.md), [NOT-FIXED-abstract-view-listeners.md](NOT-FIXED-abstract-view-listeners.md) and [NOT-FIXED-presentation-model-cache.md](NOT-FIXED-presentation-model-cache.md) for excluded follow-ups.
