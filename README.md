# Create Cafe: Matcha (NeoForge 1.21.1)

An addon for [Create Cafe](https://www.curseforge.com/minecraft/mc-mods/create-cafe) that introduces matcha and kukicha milk teas, alongside a complete tea cultivation and processing chain built around Farmer's Delight and Create.

Grow tea, shade your crops, process tea into Tencha Flakes, mill matcha powder, and prepare new drinks for your cafe.

**License:** GPL-2.0-only (see [LICENSE](LICENSE) and [NOTICE.md](NOTICE.md)).

**Dependencies:**
- Minecraft 1.21.1
- NeoForge
- Create Cafe >= 1.4.3
- Farmer's Delight >= 1.3.4

Create is provided through Create Cafe's dependencies.

## The Production Chain

### 1. Wild Tea Bushes

Wild Tea Bushes generate in cherry groves, bamboo jungles, and sparse jungles, using a random-patch generation approach inspired by Fruits Delight.

Breaking a wild bush yields 1–2 Tea Seeds.

The creative tab also includes a separate Wild Tea Bush item that places the wild variant. Bone meal can spread it.

### 2. Cultivation

Plant Tea Seeds on dirt, farmland, or Farmer's Delight Rich Soil.

Bone meal and Rich Soil accelerate crop growth.

### 3. Shading

Once a tea bush is fully grown, place Shade Cloth above it to produce shaded tea.

- Crafting: 2 canvas + black dye → 2 Shade Cloth.
- Shade reach: Up to 2 blocks above by default.
- Straw bales also count as shade coverage.
- Shading occurs after a short delay.
- Bone meal or Rich Soil can instantly shade a covered mature bush.

Shading a young bush stalls its growth, so wait until maturity before covering it. Nighttime does not count as shading.

### 4. Harvesting

Tea bushes can be harvested by hand and will regrow.

- Shaded bushes yield Tencha Leaves.
- Unshaded bushes yield Tea Leaves.

### 5. Matcha Production

Process Tencha Leaves into Matcha Powder:

1. Cooking Pot: Steam 4 leaves.
2. Campfire or Stove: Dry the steamed leaves.
3. Cutting Board: Cut Dried Tencha Leaves into Tencha Flakes, with a 50% chance of Tea Stems.
4. Millstone or Crushing Wheels: Mill Tencha Flakes into Matcha Powder.

Crushing Wheels additionally have a 10% chance of producing bonus powder.

### 6. Kukicha Production

Combine 2 Tea Stems or Tea Leaves with milk and melted sugar using Create's heated Mixing process.

### 7. Matcha Tea

Combine Matcha Powder (including compatible items in the `createcafe_matcha:matcha` item tag), 250 mB milk, and 250 mB melted sugar using heated mixing.

### 8. Matcha Syrup

Combine Matcha Powder, 250 mB water, and 750 mB melted sugar to produce 1000 mB of Matcha Syrup.

### 9. Drink Preparation

Use a Spout to fill Boba Cups:

- Matcha Tea → Matcha Milk Tea.
- Kukicha Tea → Kukicha Milk Tea.
- Create Cafe Iced Coffee + 250 mB Matcha Syrup → Matcha Iced Coffee.

## Drinks and Effects

The addon reuses Create Cafe's existing drink classes and systems.

| Drink | Effect |
|---|---|
| Matcha Milk Tea | Speed |
| Kukicha Milk Tea | Regeneration |
| Matcha Iced Coffee | Speed |

All drinks use Create Cafe's `effectDuration` configuration, tooltips, and empty-cup behavior.

The drink effect presets can be changed in `MatchaRegistry`.

## Configuration

The configuration file is generated on first launch:

`config/createcafe_matcha-common.toml`

Available settings include:

- Tea bush growth speed.
- Shade reach and delay.
- Random-tick fallback chance.
- Bone meal and Rich Soil shading behavior.
- Leaves per harvest.
- Regrowth stage after harvesting.

## Development and Building

1. Place your Create Cafe JAR inside `libs/` (the addon reuses its `CafeDrink` and `ModFoods` classes).
2. Add a Gradle wrapper from the NeoForge MDK.
3. Run `./gradlew build`.

For the development client, place the Create, Create Cafe, and Farmer's Delight JARs inside `run/mods`.

## Project Status

**Early release — in-game testing and feedback welcome**
