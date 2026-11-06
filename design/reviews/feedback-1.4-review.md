# tea9 1.4 feedback review — 5 November 2026

Scope: early recall feedback, its interaction with the word carousel, and associated
Compose rendering. This is a code/timing and design review, not a physical haptic
evaluation or a release-build frame-time benchmark. No application code was changed
as part of this reassessment.

## Skills applied

- Emil Kowalski, review-animations, plus STANDARDS.md:
  https://github.com/emilkowalski/skills/blob/main/skills/review-animations/SKILL.md
- Google, jetpack-compose-performance, with animation, state-and-stability,
  effects-and-threading, graphics-performance and layouts references:
  https://github.com/android/skills/blob/main/jetpack-compose/jetpack-compose-performance/SKILL.md

These skills were read directly from their original repositories for this review;
they were not installed globally. Web-specific CSS recommendations were interpreted
for native Compose rather than copied literally. The animation skill's default of
removing frequent keyboard animations conflicts with the user's explicit reward and
carousel-motion request: retain intentional feedback, but substantially reduce it.

## Findings

| Before | Proposed revision | Why |
| --- | --- | --- |
| RecallShake.kt:25, 360/480 ms mixed sine shake, four or more horizontal oscillations | One short spring impulse and settling wobble; target roughly 120–180 ms for normal and 180–250 ms for fast feedback | Multiple oscillations compete with the 280 ms horizontal word transition. A short success accent preserves momentum. These durations are proposed product tuning, not experimentally validated thresholds. |
| RecallFeedback.kt:78, 650 ms badge response and 12% scale | Smaller badge pulse and shorter +1 fade, driven by the same reward event as card/audio/haptics | Several independent effects with different durations make a frequently repeated action visually busy. |
| RecallShake.kt:24, snap progress to zero on each reward | Preserve current transform and spring velocity when another reward arrives | Restarting from zero can visibly jump during rapid input. Existing acceptance/scoring must remain immediate and never wait for motion. |
| RecallHaptics.kt:29, two/three identical CLICKs 65 ms apart | Normal: one crisp full-scale click. Fast: deeper THUD plus a lighter closing CLICK, when supported | Distinguish success by impact/texture rather than mostly adding repeated key-like clicks. Physical quality must be tested on the user's phone. |
| RecallHaptics.kt:42, old-device 28–45 ms waveform pulses | Use a short native View haptic fallback on old devices; use predefined supported effects on newer fallback devices | Android cautions against buzzy legacy vibration as ordinary interaction feedback. |
| RecallFeedback.kt:87–88, pulse value read by conditional composition, dp offset and alpha | Keep the label composed and read animated alpha/translation inside graphicsLayer | Avoids recomposing/re-laying-out the reward label every animation frame. This is an identifiable invalidation path, not evidence of measured dropped frames. |
| WordCarousel.kt:59–78, animated width/font-size plus alpha in composition | Audit separately if measured frame timing warrants it; preserve fixed center, clipping and ellipsis | Animated width and font size cause measurement work. Do not claim a frame-rate improvement without a release-build benchmark. |

## Measurements and checks

- Current horizontal shake envelope peaks at about 2.54 dp at 18 ms for hiragana,
  and 5.92 dp at 24 ms for translation (analytical sampling at 10,001 time points).
  The problem is not simply too little amplitude: the motion then continues for
  360/480 ms while the word also moves horizontally.
- Both selected sound files have their strongest 10 ms RMS windows in the first
  20 ms. Emphasize one prompt haptic/visual attack; delayed equal-strength taps are
  not required to mirror the audio attack. RMS timing is not a listening evaluation.
- Existing media routing and zero-volume guard are correct and should be retained.
- Confirmed words advance immediately; there is no deliberate animation delay in
  acceptance. Existing SQLite writes are queued off the UI thread.
- The current card shake already reads frame state inside graphicsLayer, which is
  appropriate. Do not replace it with layout offsets or a new animation library.
- Existing tests cover tier boundaries and animation settling, but cannot establish
  pleasantness, physical vibration strength, or real-device frame-rate performance.
- Preserve system animation-duration settings and haptic preferences in any revision.

## Verdict by impact

**Feel-breaking / cohesion:** Block the current feedback design for the next release.
The camera-shake treatment is excessive for frequent word confirmation. This is a
contextual motion-design judgment, not a claim that the current implementation is
functionally broken.

**Missed simplification:** Fewer, more distinct haptic impacts and one coordinated
visual accent should be the next candidate, rather than increasing shake amplitude
or adding more taps again. Preserve confirmation_003/002 and both +1 point rules.

**Performance:** Defer badge animation reads to draw. Carousel measurement remains
an audit concern; no performance regression is asserted without measurement.

**Interruptibility:** Replace snap/restart motion with a continuous, interruptible
spring response.

**Accessibility / compatibility:** Remove buzzy legacy patterns. Honor haptic settings
and reduced-motion/system animation scale. Check THUD and CLICK separately; never
compose an unsupported primitive and assume Android will play the rest.

## Sources supporting the proposed direction

- Android haptic principles: co-design visual/audio/haptic feedback, account for
  repeated use, favor clear/rich effects, avoid buzzy legacy interaction patterns:
  https://developer.android.com/develop/ui/views/haptics/haptics-principles
- Android custom haptics: primitive support checks, distinct textures, THUD bounce:
  https://developer.android.com/develop/ui/views/haptics/custom-haptic-effects
- Material motion: springs preserve continuity under interruption and allow coherent
  spatial/effects behavior:
  https://m3.material.io/styles/motion

## Follow-up: broad device support, version 1.5

The user requested common-phone coverage instead of tuning to one phone. The
revision therefore selects effects by motor capabilities, not brand/model. There
is no per-user calibration requirement or manufacturer whitelist.

Implemented: a shared interruptible spring for the badge/card, shorter label
feedback, CLICK / THUD+CLICK compositions with independent API and support guards,
framework presets and native old-device fallbacks. Long waveforms were removed.
Sound selection, point rules and normal media routing were retained.

The existing carousel's 280 ms word transition, font sizing and width interpolation
were preserved. Those are separate from the reward response; the review does not
claim measured frame-time improvements without a release-build benchmark.

Policy tests cover Android API levels 24, 28, 29, 30, 31, 33 and 37 with rich,
click-only and unsupported motor configurations. Emulator tests cover settling,
rapid retrigger continuity, disabled animation scale, reward rules and media
routing. This does not substitute for physical testing on representative Samsung,
Pixel, Xiaomi and lower-end motors. Such hardware testing remains a quality check,
not a prerequisite imposed on this user.
