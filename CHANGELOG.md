# Changelog

## Unreleased

### Added
- Optional Cloth Config in-game configuration screen for the existing nine NeoForge config settings, grouped into Growth, Shading, Harvesting, and World Generation.
- Cloth Config API compile dependency through the Modrinth Maven repository; Cloth Config remains an optional runtime/client dependency and is not bundled into the mod.

## 0.2.1 — Hotfix

### Changed
- Mature shaded Tea Bushes no longer receive unnecessary random ticks.

### Fixed
- Pending shade timers are cleared when a shade provider is removed, a mature bush is harvested and regrows, or a Tea Bush is replaced. This prevents stale countdowns from affecting regrown or newly planted bushes.

## 0.2.0 — Stable Release

### Added
- Four-stage cultivated Tea Bush crop and a separate decorative Wild Tea Bush that generates in configurable biome tags.
- Shade Cloth, configurable shade reach and delay, straw-bale shade compatibility, and Bone Meal/Rich Soil shading for mature bushes.
- Complete Tencha processing chain: Cooking Pot steaming, Campfire/Stove/Smoker drying, Cutting Board separation, and Create Millstone/Crushing Wheels grinding.
- Matcha Milk Tea, Kukicha Milk Tea, Matcha Tea fluid, Kukicha Tea fluid, Matcha Syrup, and Matcha Iced Coffee.
- Matcha Cookies: shapeless recipe using 2 Wheat and 1 Matcha Powder, producing 8 cookies.
- Tea Stem-to-Stick crafting recipe.
- Composting support for tea seeds, tea plants and processing ingredients, Matcha Powder, and Matcha Cookies through NeoForge's compostable data map.
- Common `c:tea_leaves` compatibility for this mod's Tea Leaf and Tencha Leaf, allowing compatible tea ingredients from other mods in Kukicha recipes.

### Changed
- Wild Tea Bush natural generation can be configured with `worldgen.wildTeaBushChance` from `0.0` to `1.0`. The value scales the original 1-in-32 rarity gate: `0.0` disables natural generation and `1.0` (default) preserves the original frequency.
- Tea Stem is not registered in `c:rods/wooden`; it retains its dedicated Stick recipe.
- Documentation updated to describe the current recipes, common tags, composting, configuration, and world-generation behaviour.

### Fixed
- Shade timer now resets when a shade provider is removed within the crop's configured reach, so time spent uncovered does not count toward the shading delay.
