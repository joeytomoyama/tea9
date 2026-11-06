# tea9 · Nine Keys

Chosen logo: **01 · Nine Keys** from the [Figma logo board](https://www.figma.com/design/9L62iI4VaP1KqWJgjNW1gY?node-id=62-591).

The SVGs are the original Figma exports for purple, light and dark backgrounds.
`generate.py` converts their geometry to Android VectorDrawables and generates
the density-specific legacy launcher PNGs. Run with Python, CairoSVG and Pillow.
`preview.png` shows the launcher tile, light splash mark and dark splash mark.

Adaptive icons have a purple background with artwork inside Android's mask-safe
area; the separate opaque monochrome layer supports themed launchers. Legacy
icons include rounded-square and circular variants for Android 7.

The AndroidX SplashScreen theme uses the matching mark and system light/dark
appearance on all supported Android versions. There is no artificial startup
delay or extra splash activity.
