# Design notes: Create Cafe: Matcha

## Goal
An addon for Create Cafe (NeoForge 1.21.1) that adds a matcha variant of its milk tea, and turns the real-life
tencha process into a gameplay chain using Farmer's Delight and Create mechanics.

## Dependencies
- Create Cafe >= 1.4.3 (GPL-2.0). Compile-time: its jar goes in `libs/` (gitignored) so we can reuse `CafeDrink`,
  `IcedCoffeeDrinkFlavor` and `ModFoods`.
- Farmer's Delight >= 1.3.4 (MIT). Runtime only, referenced by id (cooking pot, cutting board, rich soil, canvas, straw bale).
- Create comes with Create Cafe (millstone, crushing wheels, mixer, spout recipes).
- Decision: Farmer's Delight is the only extra dependency, for simplicity.

## Real process -> game chain
| Real life | In the mod |
|---|---|
| Shade-grow tea bushes ~3-4 weeks before harvest | Tea Bush + Shade Cloth above it; a mature covered bush becomes "shaded" |
| Pick young leaves | Hand harvest; shaded -> Tencha Leaves, unshaded -> Tea Leaves; bush regrows |
| Steam to stop oxidation | Farmer's Delight cooking pot |
| Air-dry | Campfire / Farmer's Delight stove |
| Remove stems and veins | Knife on cutting board -> Tencha Flakes (+50% Tea Stems) |
| Slow stone grind | Create millstone (crushing wheels add a 10% bonus powder) |
| Whisk | Create mixing |

Unshaded Tea Leaves and Tea Stems make Kukicha (real kukicha is a stem tea).

## Decisions
- Drinks reuse Create Cafe's own classes and effect presets so tooltips, empty cups, advancements and the
  `effectDuration` config match. Matcha = Speed, Kukicha = Regeneration, Matcha Iced Coffee = flavored iced coffee (Speed).
  Change presets in `MatchaRegistry`.
- Dropped "ceremonial vs culinary" grades: effects mirror Create Cafe, so grades only added complexity.
- Wild Tea Bush is a separate block/item from the cultivated bush (like Farmer's Delight's wild crops).
  Worldgen mirrors Fruits Delight's bush features: random_patch + simple_block, rarity filter, biome modifier
  at vegetal_decoration.
- Shading: a shade provider (tag `createcafe_matcha:shade_providers`) within `shade.reach` blocks above starts a timer
  (`shade.delayTicks`). Bone meal and Farmer's Delight Rich Soil shade instantly (Rich Soil acts like bone meal on
  any BonemealableBlock). Night does not shade. Shading a young bush stalls its growth (needs light).
- Matcha source is tag-driven: any item in `createcafe_matcha:matcha` works in the drink and syrup recipes, so other
  mods' matcha can be added by a datapack.
- Models are box-built (bushy), not crossed planes. Textures are placeholders.

## Known assumptions about Create Cafe (verify if something breaks)
- `ModFoods.SPEED_DRINK`, `REGEN_DRINK` and `ICED_COFFEE_DRINK_FLAVOR` are public static.
- `CafeDrink(Item.Properties, String type)` and `IcedCoffeeDrinkFlavor(Item.Properties)` constructors.
- Item/fluid ids used in recipes: `createcafe:boba_cup`, `createcafe:iced_coffee`, `createcafe:melted_sugar`.
- Fluid textures reused: `createcafe:block/milk_tea_still` and `milk_tea_flow`.

## Ideas not done
- Tea flowers in autumn / a white tea ingredient.
- A use for Tea Stems beyond kukicha (compost, a block).
- Better art (bush, leaves, shade cloth, drinks).
- Separate effects or strengths for different drinks.

## License
GPL-2.0-only (see LICENSE). Matcha/kukicha/syrup/iced coffee art are recolors of Create Cafe textures; see NOTICE.md.
