# Create Cafe: Matcha (NeoForge 1.21.1)

A gameplay expansion for [Create Cafe](https://www.curseforge.com/minecraft/mc-mods/create-cafe), adding tea cultivation, Japanese-inspired tea processing, and new cafe products. Grow tea bushes, shade mature crops to produce Tencha, process leaves into Matcha Powder, and prepare Matcha and Kukicha drinks.

**License:** GPL-2.0-only (see [LICENSE](LICENSE) and [NOTICE.md](NOTICE.md)).

## Requirements

- Minecraft 1.21.1
- NeoForge 21.1.214 or newer
- Create Cafe 1.4.3 or newer
- Farmer's Delight 1.3.4 or newer

Create is provided through Create Cafe's dependencies. Farmer's Delight is required for the cooking pot, cutting board, Rich Soil, canvas, and straw-bale interactions.

### Optional client dependency

- **Cloth Config API 15.0.140 or newer (NeoForge, Minecraft 1.21.1)** — enables the in-game configuration screen. The mod remains playable without Cloth Config; the normal TOML configuration remains available.

## Gameplay

### 1. Find Wild Tea Bushes

Wild Tea Bushes generate in the biomes listed in the `createcafe_matcha:tea_biomes` biome tag. The default biome list includes several vanilla forest and jungle biomes, plus optional entries for supported biome mods. Optional biome entries do not require those mods to be installed.

Breaking a Wild Tea Bush drops 1–2 Tea Seeds. The creative tab also contains a Wild Tea Bush item that places the decorative wild variant. Bone meal can spread wild bushes nearby.

Natural generation frequency is controlled by `worldgen.wildTeaBushChance` in `config/createcafe_matcha-common.toml`. This value is a **multiplier of the original 1-in-32 rarity**, not a literal probability:

| Value | Natural generation frequency |
|---:|---|
| `0.0` | Disabled |
| `0.25` | About one quarter of the original frequency (roughly 1 in 128) |
| `0.5` | About half the original frequency (roughly 1 in 64) |
| `1.0` | Original frequency (1 in 32); default and maximum |

The multiplier affects the rarity check only. Biome eligibility, terrain predicates, and the configured random-patch placement still apply. It does not change the patch's 24 tries or its spread settings. The Wild Tea Bush item and bone-meal spreading remain available when natural generation is disabled.

### 2. Cultivate Tea

Plant Tea Seeds on dirt, farmland, or Farmer's Delight Rich Soil. Tea Bushes grow through four stages when they have sufficient light. Bone meal and Rich Soil accelerate growth.

### 3. Shade Mature Bushes

Once a Tea Bush is fully grown, place Shade Cloth above it to produce shaded tea.

- Crafting: 2 Farmer's Delight Canvas + 1 Black Dye → 2 Shade Cloth.
- Default shade-provider reach: up to 3 blocks above the bush.
- Default shading delay: 600 ticks (30 seconds).
- The bush must stay covered for the full delay; removing a shade provider within range restarts the timer.
- Straw bales also provide shade.
- Bone meal or Rich Soil can instantly shade a covered mature bush when enabled in the config.

Covering a young Tea Bush slows its growth because it receives less light. Farmer's Delight Rich Soil helps offset the slowdown, but letting the bush mature before covering it is still the quickest way to produce shaded tea.

### 4. Harvest and Process Tencha

Mature bushes can be harvested by hand and regrow afterward.

- Unshaded mature bushes yield Tea Leaves.
- Shaded mature bushes yield Tencha Leaves.

Process Tencha Leaves into Matcha Powder:

1. **Cooking Pot:** Steam 4 Tencha Leaves into 4 Steamed Tencha Leaves.
2. **Campfire, Farmer's Delight Stove, or Smoker:** Dry Steamed Tencha Leaves into Dried Tencha Leaves.
3. **Cutting Board:** Cut Dried Tencha Leaves into Tencha Flakes, with a 50% chance to obtain a Tea Stem.
4. **Create Millstone:** Mill Tencha Flakes into Matcha Powder.
5. **Create Crushing Wheels:** Crush Tencha Flakes into Matcha Powder, with an additional 10% chance for bonus powder.

### 5. Make Kukicha

Use Create's heated Mixing process to combine two ingredients from `createcafe_matcha:kukicha_ingredients`, 250 mB milk, and 250 mB melted sugar to produce 500 mB Kukicha Tea.

The ingredient tag accepts Tea Stems and the common `c:tea_leaves` tag. This mod adds its Tea Leaf and Tencha Leaf to `c:tea_leaves`, so tea items from other mods can also be used when those mods add them to the same common tag.

Two Tea Stems arranged vertically can also be crafted into one vanilla Stick. Tea Stems are **not** added to `c:rods/wooden`.

### 6. Make Matcha Tea and Matcha Syrup

Use Create's heated Mixing process:

- **Matcha Tea:** a matcha ingredient, 250 mB milk, and 250 mB melted sugar → 500 mB Matcha Tea.
- **Matcha Syrup:** a matcha ingredient, 250 mB water, and 750 mB melted sugar → 1,000 mB Matcha Syrup.

Matcha ingredients are supplied by the `createcafe_matcha:matcha` item tag. Datapacks can add other mods' matcha items to that tag.

### 7. Prepare Cafe Drinks

Use a Create Spout to fill Boba Cups:

- Matcha Tea → Matcha Milk Tea.
- Kukicha Tea → Kukicha Milk Tea.
- Create Cafe Iced Coffee + 250 mB Matcha Syrup → Matcha Iced Coffee.

### 8. Matcha Cookies and Composting

Craft 8 Matcha Cookies shapelessly from 2 Wheat and 1 Matcha Powder. They use ordinary cookie food values (2 hunger points and 0.1 saturation) and have no custom status effect.

Tea Seeds, the Wild Tea Bush item, tea leaves and Tencha processing ingredients, Tea Stems, Matcha Powder, and Matcha Cookies can be composted. Composting success chances are defined through NeoForge's `neoforge:compostables` data map.

## Drinks and Effects

The addon reuses Create Cafe's drink classes and food presets.

| Drink | Effect |
|---|---|
| Matcha Milk Tea | Speed |
| Kukicha Milk Tea | Regeneration |
| Matcha Iced Coffee | Speed |

Drink tooltips, empty-cup handling, and effect-duration configuration are provided by Create Cafe. The effect presets are selected in `MatchaRegistry`.

## Configuration

The config is generated on first launch at `config/createcafe_matcha-common.toml`. It contains four sections:

- **`growth`** — random-tick growth speed for planted Tea Bushes (default 1 in 8).
- **`shade`** — shade-provider reach (3 blocks), shading delay (600 ticks / 30 seconds; `0` means almost immediate), fallback random-tick chance (1 in 3), and whether Bone Meal/Rich Soil instantly shades a covered mature bush.
- **`harvest`** — minimum and maximum leaves per harvest (1–2) and the growth stage after harvesting (stage 1).
- **`worldgen`** — multiplier for the original 1-in-32 Wild Tea Bush generation frequency (0.0–1.0; default 1.0 preserves the original rate, 0.0 disables natural generation).

Each setting includes an explanatory comment and is range-validated by NeoForge's config system.

### In-game configuration screen

Install **Cloth Config API 15.0.140 or newer for NeoForge 1.21.1**, then open **Mods → Create Cafe: Matcha → Config**. The screen exposes all nine existing settings across Tea Bush Growth, Shading, Harvesting, and World Generation. Changes are saved to the same `createcafe_matcha-common.toml` file used by NeoForge.

Cloth Config is optional. Without it, Create Cafe: Matcha continues to load and use the TOML configuration; only the in-game screen is unavailable.

## Development and Building

1. Place the Create Cafe JAR in `libs/` so the project can compile against its `CafeDrink` and `ModFoods` classes.
2. For the development client, place Create, Create Cafe, and Farmer's Delight JARs in `run/mods/`.
3. To test the in-game configuration screen in the development client, also place the NeoForge 1.21.1 build of Cloth Config API in `run/mods/`.
4. Run `./gradlew build` (the Gradle wrapper is included in this repository).

The Gradle build downloads Cloth Config's API artifact for compilation from the Modrinth Maven repository. It is a `compileOnly` dependency and is **not bundled** into the released mod JAR.

## Project Status

**Feature-complete stable release.** Please report reproducible gameplay or compatibility issues through the repository's issue tracker.
