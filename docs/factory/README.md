# DoorDasH · The night shift

Launch with `mvn javafx:run`. Choose Scarers or Laughers. Pick a face for player one to read the class guide, or leave **Random monster** selected. A team change resets the pick. Play Again keeps an explicit pick and rerolls a random one. The opposite seat is drawn from the other team, including for local play.

[Scarers](screens/scarer.png) · [Laughers](screens/laugher.png) · [Laptop match](screens/laptop.png) · [Movement choice](screens/choice.png) · [Winner](screens/winner.png)

## Art inventory and credits

The three PNGs in [assets/factory](../../assets/factory/) are original outputs of OpenAI's built-in Imagegen tool, generated for this project on 15 December 2026. Codex created the art direction and prompts, names, CSS, JavaFX shapes and component code for this project. No external source images, stock packs or font files were imported. The generated files are used under the account's OpenAI output terms. No separate public asset license has been assigned. JavaFX uses the host's installed System font under its platform license. The lettering is part of the logo image.

| File | Source and use |
| --- | --- |
| foundry.png | 1672 × 941 hall painting. The left portal, suspended doors, platforms, hazard sign and right canisters frame the central controls. Factory.scene layers a center-cover painting, vignette or match scrim, static foreground sparks on menus, then live content. |
| wordmark.png | Transparent 2172 × 724 lettering with a lit door in the second o. Use Factory.logo(width). |
| crew.png | Transparent 1774 × 887 atlas. Factory.portrait(monster, size) selects a viewport on the cached portrait or token sheet. Preserve row and column order below. |
| factory.css | Shared controls, type, focus and tile states. Included by Factory.scene. |
| [Symbol.java](../../src/game/gui/factory/Symbol.java) | Native paths, circles and rounded dice. Includes both team doors, spent and finish doors, flag, card, belt, spill, shield, frost, confusion, rush, focus, theft, energy and six die faces. |
| [BoardTile.java](../../src/game/gui/factory/BoardTile.java) | Persistent tile, number, illustration, hover details, move and brake destinations, spent state, station and occupant chips. |

## Cast and integration

| Atlas row | Dasher | Dynamo | MultiTasker | Schemer |
| --- | --- | --- | --- | --- |
| Scarer | Flintzip · flame crest | Cragvolt · crystal horns | Mothimble · three eyes | Vesperix · bat ears |
| Laugher | Skimfin · frilled fins | Popcoil · spines | Tinkettle · hard hat | Rusebud · single horn |

Keep exactly one [CSV definition](../../monsters.csv) per original role and class for this atlas. The CSV owns the names, jobs and initial energy. The picker passes a class into Game.Setup. The engine still owns the seeded draw, rules, prices and outcomes. ClassGuide reads the rules. Portraits retain the original role during confusion. The live status panel names the temporary role and duration. Earlier match reports correspond to their own CSV versions.

The [JavaFX kit](../../src/game/gui/factory/) uses System regular and bold, with 12 px board labels, 14 px body, 16 px names and actions and 25 px player names. Use 4 px spacing increments, 8–12 px between related controls and 20 px panel insets. Midnight surfaces carry pale text. Cyan marks energy, amber marks primary actions, violet fangs and orange smiles identify teams. An X marks a spent door. Player faces have light rims and stationary monsters sit on teal. Choice buttons repeat the corresponding destination number.

Use Factory.button, selector, hint and status for shared states. Hover lights the edge, pressing moves the button down, keyboard focus draws a pale ring, and disabled actions use muted fills. Use Tab, arrow keys and Space for selectors, Enter to start and R/P/M/B for actions. CrewPicker and PortraitPanel share ClassGuide. Refresh the panel and existing tiles after accepted commands. EnergyMeter caps the fill at the goal while retaining the actual amount in text.

## Verification

[1× sheet](screens/details.png) · [2× sheet](screens/details-2x.png). The two sheets reverse the background brightness. Each face appears at 88 logical pixels and at 21, 26, 28 and 36 pixels. In the game the compact and regular boards use 42 and 52 pixel tiles. The shared tokens are 21 and 26 pixels, solo tokens 26 and 36. Player panels use 88 and 112. Small faces rely on the outer silhouette, headgear and matching larger portrait.

Run from the repository root in a desktop session. Set FX to the JavaFX SDK lib directory or the platform-specific JavaFX base, graphics and controls JARs separated by the platform path separator. The two drivers use separate output directories. The application also supports run.sh with JAVAFX_HOME set to the SDK.

```sh
mvn clean verify
mkdir -p target/factory-check target/factory-check/hard
javac --release 17 --module-path "$FX" --add-modules javafx.controls \
  -cp target/classes -d target/factory-check docs/factory/tools/FactoryCheck.java docs/ai/tools/Smoke.java
java --module-path "$FX" --add-modules javafx.controls \
  -cp target/classes:target/factory-check game.gui.controller.FactoryCheck target/factory-check/local
java --module-path "$FX" --add-modules javafx.controls \
  -cp target/classes:target/factory-check game.gui.controller.Smoke target/factory-check/hard
```

FactoryCheck launches Main, inspects the menu and help, activates every portrait, checks that the last pick reaches the match, checks scene fit with a 60 px desktop allowance, drives both local seats through the buttons and exercises rematch and captures size sheets. The Hard smoke driver uses keyboard accelerators and checks input locking, stale answers, victory and rematch. See [progress](../PROGRESS.md) for results and limitations.

## Generation prompts

### foundry.png

A finished 16:9 wide landscape illustrated video game background, inside a fantastical sprawling industrial monster power factory at midnight, no characters or text. Cinematic vista from a catwalk inside a colossal vaulted hall, with extraordinary atmospheric depth, layers of suspended walkways, hanging arched luminous portal doors carried by overhead tracks disappearing into purple mist, distant foundry towers. Frame the sides with chunky rounded machinery, curving copper steam pipes and riveted metal. On far left a dramatic radiant cyan dimensional doorway on a platform with hazard stripes and a little triangular lightning warning sign, on far right big glowing glass energy canisters with cyan fluid and orange valves, a small warm gold door on a distant walkway. Leave the middle third quiet and dark hazy deep indigo for menu overlay. Deep midnight navy and violet shadows, electric cyan glow with accents of orange and amber work lights, sparse sparks, beautiful atmospheric light. Premium animated feature film background painting, expressive hand-painted shapes with confident edges, bold playful chunky proportions, highly art directed, vibrant, rich, polished professional fantasy indie game environment. Full bleed. No lettering, no watermark, no UI, no figures.

### crew.png

Wide landscape 2:1 transparent PNG sprite atlas. EXACTLY EIGHT individual isolated original monster head portrait stickers in an evenly spaced strict grid of FOUR columns and TWO rows, centered in equal square cells, transparent gutters, no boxes. Each portrait is a single huge expressive face facing viewer from neck up, no bodies. All ears, horns and hair fully contained inside each cell with breathing room. Premium polished hand-painted 2D cartoon game art with very bold dark navy outlines, strong iconic silhouettes, vivid color, sharp chunky cel shading, warm highlights and cyan rim light, very readable at tiny size. Charming mischievous monster factory workers, strong clear eyes, unique, memorable and very different faces. TOP ROW from left to right: (1) scarlet red speed demon with long swept-back flame hair, yellow racing goggles on forehead and cocky fanged grin; (2) blocky grumpy dark indigo rock golem with two big rectangular glowing electric cyan crystal horns and furrowed brow; (3) pink fluffy moth monster with two curled antennae, three big eyes and tiny surprised mouth; (4) sly purple bat imp with huge pointed ears, narrow gold eyes and a smug smirk. BOTTOM ROW from left to right: (1) joyful aqua blue axolotl dragon with coral pink frilly cheek fins, laughing wide open mouth; (2) sunny yellow pufferfish monster with round spiked cheeks, two big buck teeth and little copper headphones; (3) mint green octopus engineer with tentacle moustache, orange hard hat, huge round spectacles and proud grin; (4) orange red panda trickster monster with dark eye mask markings, cream cheek fluff, a single little ivory horn, winking. No lettering, no background, no frames, no extra objects, no shadows outside the silhouettes.

### wordmark.png

Transparent PNG. Design an original professional hand-lettered video game title logo that reads exactly “DoorDasH” (D o o r D a s H), single horizontal line, about 4:1 wide shape. The first word Door in luminous icy cyan, the second DasH in warm golden yellow with orange shadows. Very bold chunky playful slightly slanted custom lettering with thick dark midnight navy contour, dimensional deep violet extruded sides, crisp painted highlights, a few tiny metal rivets and little speed streaks. Transform the counter of one of the two o letters into a small glowing arched factory door with a round knob. Highly legible even small. Charming premium illustrated cartoon game wordmark for a magical industrial monster factory. Close crop, whole logo visible. No additional text, no subtitle, no characters, no background, no emblem outside lettering.
