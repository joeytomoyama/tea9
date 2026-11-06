# Recall feedback

Two unchanged Kenney Interface Sounds 1.0 assets are bundled offline under CC0:

- `res/raw/recall_fast.ogg`: `Audio/confirmation_002.ogg`, before translation begins at 3 seconds.
- `res/raw/recall_success.ogg`: `Audio/confirmation_003.ogg`, after that but before hiragana begins at 8 seconds.
- Both award one point; confirmations at or after 8 seconds award nothing.
- The threshold is the start of the reveal, not the end of its fade.

Creator and license: https://kenney.nl/assets/interface-sounds
Download mirror: https://github.com/GeorgeQLe/assets-sfx-ui/tree/main/assets/kenney/interface-sounds
License text: KENNEY-LICENSE.txt

`alternatives/confirmation_002.wav`, `003.wav`, `004.wav` are decoded previews of
unchanged OGGs from the same pack. `recall-success-preview.wav` is the historical
confirmation_001 audition and is no longer the runtime sound.

## Media volume fix (1.4)

The previous USAGE_ASSISTANCE_SONIFICATION routed rewards as system/UI sounds.
The pool now uses USAGE_MEDIA, and the activity sets STREAM_MUSIC as its volume
control stream. An explicit zero-media-volume check suppresses playback too.
Ringer mode is no longer used as a proxy for media volume. The app never raises
volume or requests alarm routing. Both sounds play at 45% within that media stream.

## Haptics and motion (1.6)

The requested direction is a quick playful upward bounce and a single deeper bump.

- API 31+ with THUD support: one THUD, scale 0.7 before hiragana and 1.0 before
  translation. No bright click or extra tap follows it.
- API 29+ without THUD: one framework HEAVY_CLICK with Android's device-specific
  fallback. This fallback cannot promise different tier strengths; sound and bounce
  still distinguish both tiers.
- API 24–28: native LONG_PRESS feedback. No long waveform or repeated taps.

Selection uses motor support and Android version, not phone brand. System/View
haptic settings remain honored; modern effects use USAGE_TOUCH. Actual low-frequency
depth is limited by the motor, so a deeper sensation cannot be guaranteed on every
phone. No manufacturer-specific tuning or overridden settings are used.

The card hops vertically with a small stretch on ascent and a gentle squash on its
single landing. Horizontal translation and rotation were removed. Spring damping
is 0.58, stiffness 1200, and initial velocity 50/75 for normal/fast rewards; rapid
rewards preserve current position and velocity. The card and point badge share the
same event; the +1 fades over 240 ms. Motion reads stay in graphicsLayer. System
animation duration scale remains honored, and acceptance never waits for motion.

`bounce-1.6.mp4` in ../verification is a rendered preview using the actual Compose
carousel and points badge. It demonstrates the two tiers and word transition;
it is not a frame-rate benchmark and contains no user progress.

Sources:
https://developer.android.com/develop/ui/views/haptics/haptics-principles
https://developer.android.com/develop/ui/views/haptics/custom-haptic-effects
https://developer.android.com/reference/android/os/VibrationEffect.Composition
https://m3.material.io/styles/motion

Review and skill references: ../reviews/feedback-1.4-review.md
