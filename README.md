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

## Asphalt Mixer

`sloppyroads:asphalt_mixer` makes the asphalt. Put gravel, sand and coal (or charcoal) in the three input slots and each batch turns 12 gravel, 12 sand and 2 coal into 16 full blocks in 4 seconds. It uses 80 RF per tick while working (6,400 RF per batch) and stores up to 80,000 RF. A dye in the fourth slot picks the colour and is used up too:

| Dye | Asphalt |
|---|---|
| none | Black |
| Gray dye | Dark Gray |
| Light gray dye | Gray |
| White dye or bone meal | Light Gray |

The output goes in the slot on the right. Hoppers can fill the inputs and empty the output.

## Crafting

The mixer needs two **Asphalt Mixer Mainboards** (`sloppyroads:asphalt_mixer_mainboard`).

Mainboard (the repeater and comparator can swap sides):

| | | |
|---|---|---|
| Iron Ingot | Redstone | Iron Ingot |
| Repeater | Green Dye | Comparator |
| Iron Ingot | Redstone | Iron Ingot |

Asphalt Mixer:

| | | |
|---|---|---|
| Iron Block | Mainboard | Iron Block |
| Redstone Block | Glass Pane | Redstone Block |
| Iron Block | Mainboard | Iron Block |

## Road Paint

Road paints (Arrow, Warning, Straight Line, Thick Straight Line, Double Straight Line, Double Thick Straight Line, Short Straight Line, Short Thick Straight Line, Edge Line, Corner Line, Cross, Thick Cross, Double Cross, Double Thick Cross, Crossing, Hatching Box, Chevron, Arrow Head, Arrow Head Small, Arrow Normal Stem, Arrow Thick Stem, Arrow Small Normal Stem, Arrow Small Thick Stem, Diagonal Line, Thick Diagonal Line, Short Diagonal Line, Short Thick Diagonal Line, Thick Edge Line, Thick Corner Line, Mid Corner Left, Mid Corner Right, Thick Mid Corner Left, Thick Mid Corner Right, Parallel Stripes, Thick Parallel Stripes) are placed on top of any asphalt block, at any height. They face the way you are looking, have no collision, and drop if the asphalt under them is removed.

## Advanced Asphalt Mixer

`sloppyroads:advanced_asphalt_mixer` takes the same batches in 2 seconds at 100 RF per tick (4,000 RF per batch).

Advanced Mainboard (steel is any mod's `ingotSteel`):

| | | |
|---|---|---|
| Steel Ingot | Redstone Block | Steel Ingot |
| Gold Ingot | Mainboard | Gold Ingot |
| Steel Ingot | Redstone Block | Steel Ingot |

Advanced Asphalt Mixer:

| | | |
|---|---|---|
| Steel Ingot | Steel Ingot | Steel Ingot |
| Advanced Mainboard | Asphalt Mixer | Advanced Mainboard |
| Steel Ingot | Steel Ingot | Steel Ingot |

## JEI/HEI

With Just Enough Items or Had Enough Items installed, the mixer recipes have their own "Asphalt Mixing" page. Look up any asphalt block or a mixer, or click the progress arrow in a mixer.

## Development

1. Run `./gradlew extractConventions`.
2. Run `./gradlew runClient`.

The version is computed from git tags, `./gradlew -q printVersion` prints the current value.
