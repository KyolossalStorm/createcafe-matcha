# Create Cafe: Matcha (NeoForge 1.21.1)

An addon for [Create Cafe](https://www.curseforge.com/minecraft/mc-mods/create-cafe) that introduces matcha and kukicha milk teas, alongside a complete tea cultivation and processing chain built around Farmer's Delight and Create.

Grow tea, shade your crops, process tea into Tencha Flakes, mill matcha powder, and prepare new drinks and snacks for your cafe.

**License:** GPL-2.0-only (see [LICENSE](LICENSE) and [NOTICE.md](NOTICE.md)).

**Dependencies:**
- Minecraft 1.21.1
- NeoForge
- Create Cafe >= 1.4.3
- Farmer's Delight >= 1.3.4

Create is provided through Create Cafe's dependencies.

## The Production Chain

### 1. Wild Tea Bushes

Wild Tea Bushes generate in the enabled tea biomes listed in the `createcafe_matcha:tea_biomes` biome tag, using a random-patch generation approach inspired by Fruits Delight.

Natural generation frequency is controlled by `worldgen.wildTeaBushChance` in `config/createcafe_matcha-common.toml`:

- `0.0` disables natural Wild Tea Bush generation.
- Values between `0.0` and `1.0` give each feature placement attempt that probability of passing the rarity check.
- `1.0` (the default) allows every attempt through the rarity check. Biome, terrain, and placement conditions still apply.

Breaking a wild bush yields 1–2 Tea Seeds.

The creative tab also includes a separate Wild Tea Bush item that places the wild variant. Bone meal can spread it.

### 2. Cultivation

Plant Tea Seeds on dirt, farmland, or Farmer's Delight Rich Soil.

Bone meal and Rich Soil accelerate crop growth.

### 3. Shading

Once a tea bush is fully grown, place Shade Cloth above it to produce shaded tea.

- Crafting: 2 canvas + black dye → 2 Shade Cloth.
- Shade reach: up to 3 blocks above by default.
- Straw bales also count as shade coverage.
- Shading occurs after a short delay (30 seconds by default).
- Bone meal or Rich Soil can instantly shade a covered mature bush.

Shading a young bush stalls its growth, so wait until maturity before covering it. Nighttime does not count as shading.

### 4. Harvesting

Tea bushes can be harvested by hand and will regrow.

- Shaded bushes yield Tencha Leaves.
- Unshaded bushes yield Tea Leaves.

### 5. Matcha Production

Process Tencha Leaves into Matcha Powder:

1. Cooking Pot: steam 4 leaves.
2. Campfire or Stove: dry the steamed leaves. A Smoker is also supported.
3. Cutting Board: cut Dried Tencha Leaves into Tencha Flakes, with a 50% chance of Tea Stems.
4. Millstone or Crushing Wheels: mill Tencha Flakes into Matcha Powder.

Crushing Wheels additionally have a 10% chance of producing bonus powder.

### 6. Kukicha Production

Combine any two items in the `createcafe_matcha:kukicha_ingredients` item tag with milk and melted sugar using Create's heated Mixing process.

The tag accepts Tea Stems and the common `c:tea_leaves` tag. This mod adds its Tea Leaf and Tencha Leaf to that common tag, so tea leaves from other mods can also work when those mods use the same common tag.

Two Tea Stems arranged vertically can be crafted into one vanilla Stick.

### 7. Matcha Tea

Combine Matcha Powder (including compatible items in the `createcafe_matcha:matcha` item tag), 250 mB milk, and 250 mB melted sugar using heated mixing.

### 8. Matcha Syrup

Combine Matcha Powder, 250 mB water, and 750 mB melted sugar to produce 1000 mB of Matcha Syrup.

### 9. Drink Preparation

Use a Spout to fill Boba Cups:

- Matcha Tea → Matcha Milk Tea.
- Kukicha Tea → Kukicha Milk Tea.
- Create Cafe Iced Coffee + 250 mB Matcha Syrup → Matcha Iced Coffee.

## Matcha Cookies

Craft 8 Matcha Cookies shapelessly from 2 Wheat and 1 Matcha Powder. They behave like ordinary cookies (2 hunger points and 0.1 saturation) and currently have no status effect.

## Composting

Tea Seeds, Wild Tea Bushes, tea leaves, Tencha processing ingredients, Tea Stems, Matcha Powder, and Matcha Cookies can be composted. The success chances are defined by NeoForge's built-in `neoforge:compostables` data map.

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

The TOML file is grouped into four sections:

- **growth:** the chance for a planted bush to advance on a random tick (default 1 in 5).
- **shade:** shade-provider reach (3 blocks), shading delay (600 ticks / 30 seconds), fallback random-tick chance (1 in 3), and whether Bone Meal/Rich Soil instantly shades a covered mature bush.
- **harvest:** minimum and maximum leaves per harvest (1–2) and the growth stage the bush returns to (stage 1).
- **worldgen:** natural Wild Tea Bush placement chance from `0.0` to `1.0` (default `1.0`; `0.0` disables natural generation).

Values are bounded and each setting has an explanatory comment in the file.

## Development and Building

1. Place your Create Cafe JAR inside `libs/` (the addon reuses its `CafeDrink` and `ModFoods` classes).
2. Add a Gradle wrapper from the NeoForge MDK.
3. Run `./gradlew build`.

For the development client, place the Create, Create Cafe, and Farmer's Delight JARs inside `run/mods`.

## Project Status

**Early release — in-game testing and feedback welcome**
