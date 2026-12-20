# Sloppy Roads

A Minecraft 1.12.2 mod designed with CleanroomMC in mind.

Built from [CleanroomModTemplate](https://github.com/CleanroomMC/CleanroomModTemplate) with [CleanroomGradle](https://github.com/CleanroomMC/CleanroomGradle) and [Conventions](https://github.com/CleanroomMC/Conventions). Requires Cleanroom 0.7.0 or above.

## Content

- **Asphalt**: a full-sized block with a plain black 16x16 texture.

## Development

1. Run `./gradlew extractConventions applyLicenseHeader`.
2. Run `./gradlew runClient`.

The version is computed from git tags, `./gradlew -q printVersion` prints the current value.
