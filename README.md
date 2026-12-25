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

## Paint Bench

Crafted from a crafting table, a bucket and any three dyes, in any arrangement. Pick a road paint from the grid, switch between white and yellow with the button, and put in white dye (or bone meal) or yellow dye. Each dye makes 16.

## Asphalt Cutters

Right click any asphalt with a cutter to take 2 pixels off the top and drop them as a 2px layer. Cutting a 2px layer removes it. The iron cutter lasts 1,000 cuts, steel 2,500 and diamond 8,500.

Layers of one colour combine shapelessly into a taller one, up to a full block. Up to four pieces fit in the inventory grid; five or more need a crafting table.

## Road Paint

There are 35 white road paints (`sloppyroads:<shape>_paint_white`) and 33 yellow ones (`sloppyroads:<shape>_paint_yellow`; Arrow and Warning are white only). They are placed on top of any asphalt block, at any height, face the way you are looking, have no collision, and drop if the asphalt under them is removed.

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
