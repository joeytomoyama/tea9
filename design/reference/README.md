Approved design: https://www.figma.com/design/9L62iI4VaP1KqWJgjNW1gY

The stopwatch SVG is the Material outlined Timer icon. The Android app uses its exact
Compose Material icon equivalent, tinted by the selected state. The profile icon is
Material AccountCircle. The history SVG is the Figma sample plot, kept as design
reference only: runtime data is rendered with GraphView rather than a static image.

The outlined Timer Compose source is vendored from AndroidX Material Icons 1.7.8
(`ui/icons/Timer.kt`, original Apache 2.0 header retained). Only its package changes;
this avoids bundling the full extended icon collection for a single icon.
