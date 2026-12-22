# Sloppy Roads

A Minecraft 1.12.2 mod designed with CleanroomMC in mind.

Built from [CleanroomModTemplate](https://github.com/CleanroomMC/CleanroomModTemplate) with [CleanroomGradle](https://github.com/CleanroomMC/CleanroomGradle) and [Conventions](https://github.com/CleanroomMC/Conventions). Requires Cleanroom 0.7.0 or above.

## Content

Four asphalt blocks, each with a plain solid-colour 16x16 texture, all in the "Sloppy Roads" creative tab:

- `sloppyroads:black_asphalt`
- `sloppyroads:dark_grey_asphalt`
- `sloppyroads:gray_asphalt`
- `sloppyroads:light_gray_asphalt`

Each one has eight metadata variants with matching hitboxes: 0 is the full block, then 14, 12, 10, 8, 6, 4 and 2 pixels tall.

## Development

1. Run `./gradlew extractConventions`.
2. Run `./gradlew runClient`.

The version is computed from git tags, `./gradlew -q printVersion` prints the current value.
