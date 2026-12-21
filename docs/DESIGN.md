# Design notes: Create Cafe: Matcha

## Goal
An addon for Create Cafe (NeoForge 1.21.1) that adds matcha and kukicha drinks, plus a tea-growing and processing chain using Farmer's Delight and Create.

## Dependencies
- Create Cafe >= 1.4.3 (GPL-2.0). Compile-time: its jar goes in `libs/` (gitignored) so we can reuse `CafeDrink`,
  `IcedCoffeeDrinkFlavor` and `ModFoods`.
- Farmer's Delight >= 1.3.4 (MIT). Runtime only, referenced by id (cooking pot, cutting board, rich soil, canvas, straw bale).
- Create comes with Create Cafe (millstone, crushing wheels, mixer, spout recipes).
- Decision: Farmer's Delight is the only extra dependency, for simplicity.

## Real process -> game chain
| Real life | In the mod |
|---|---|
| Shade-grow tea bushes before harvest | Tea Bush + Shade Cloth above it; a mature covered bush becomes shaded |
| Pick young leaves | Hand harvest; shaded -> Tencha Leaves, unshaded -> Tea Leaves; bush regrows |
| Steam to stop oxidation | Farmer's Delight Cooking Pot |
| Dry the steamed leaves | Campfire, Farmer's Delight Stove, or Smoker |
| Separate stems and leaves | Knife on Cutting Board -> Tencha Flakes (+50% chance of Tea Stems) |
| Grind tencha | Create Millstone (Crushing Wheels add a 10% bonus powder chance) |
| Prepare drinks | Create heated Mixing + Spout |
| Reuse plant material | Tea Stems craft into vanilla Sticks and can be composted |

Unshaded Tea Leaves, Tencha Leaves, and compatible items in the common `c:tea_leaves` tag can be used in the Kukicha recipe alongside Tea Stems.

## Gameplay additions
- Matcha Cookies: shapeless 2 Wheat + 1 Matcha Powder -> 8 cookies. They use vanilla-cookie food values and have no custom status effect.
- Composting: tea seeds, the wild bush item, tea leaves and tencha stages, flakes, stems, matcha powder, and Matcha Cookies use NeoForge's built-in compostable data map.
- Cross-mod tea compatibility: the common `c:tea_leaves` tag includes this mod's `createcafe_matcha:tea_leaves` tag; the Kukicha ingredient tag references the common tag. Other mods that add their tea items to `c:tea_leaves` can therefore supply Kukicha ingredients too.
- Tea Stem use: two vertically arranged Tea Stems craft into one vanilla Stick. Tea Stems are deliberately not added to `c:rods/wooden`.

## Decisions
- Drinks reuse Create Cafe's own classes and effect presets so tooltips, empty cups, and the `effectDuration` config match. Matcha = Speed, Kukicha = Regeneration, Matcha Iced Coffee = flavored iced coffee (Speed).
  Change presets in `MatchaRegistry`.
- Dropped "ceremonial vs culinary" grades: effects mirror Create Cafe, so grades only added complexity.
- Wild Tea Bush is a separate block/item from the cultivated bush (like Farmer's Delight's wild crops).
  Worldgen uses random_patch + simple_block, a custom probability placement filter controlled by `worldgen.wildTeaBushChance` (0.0–1.0), and a biome modifier at vegetal_decoration.
- Shading: a shade provider (tag `createcafe_matcha:shade_providers`) within `shade.reach` blocks above starts a timer
  (`shade.delayTicks`). Bone meal and Farmer's Delight Rich Soil shade instantly. Night does not shade.
  Shading a young bush stalls its growth (needs light).
- Matcha is tag-driven: any item in `createcafe_matcha:matcha` works in the drink and syrup recipes, so other
  mods' matcha can be added by a datapack.
- The TOML config keeps NeoForge's native config system and documents each growth, shading, harvest, and worldgen setting.

## Known assumptions about Create Cafe (verify if something breaks)
- `ModFoods.SPEED_DRINK`, `REGEN_DRINK` and `ICED_COFFEE_DRINK_FLAVOR` are public static.
- `CafeDrink(Item.Properties, String type)` and `IcedCoffeeDrinkFlavor(Item.Properties)` constructors.
- Item/fluid ids used in recipes: `createcafe:boba_cup`, `createcafe:iced_coffee`, `createcafe:melted_sugar`.
- Fluid textures reused: `createcafe:block/milk_tea_still` and `milk_tea_flow`.

## Ideas not done
- Tea flowers in autumn / a white tea ingredient.
- Further polish to the crop and item artwork.
- Separate effects or strengths for different drinks.

## License
GPL-2.0-only (see LICENSE). Matcha/kukicha/syrup/iced coffee art are recolors of Create Cafe textures; see NOTICE.md.
