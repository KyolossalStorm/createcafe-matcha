# Design notes: Create Cafe: Matcha

## Goal

A Create Cafe addon for NeoForge 1.21.1 that turns tea cultivation and the production of Matcha and Kukicha into a connected gameplay loop. Farmer's Delight supplies the Cooking Pot, Cutting Board, Rich Soil, Canvas, and Stove interactions; Create supplies the processing and drink-production machinery.

## Dependencies

- **Create Cafe >= 1.4.3** — required at runtime and on the compile classpath. Its `CafeDrink`, `IcedCoffeeDrinkFlavor`, and `ModFoods` APIs are reused.
- **Farmer's Delight >= 1.3.4** — required at runtime. The integration is data-driven or checks registered block/item IDs; no Farmer's Delight code is bundled.
- **Create** — supplied through Create Cafe's dependency chain; used for Mixing, Milling, Crushing, and Filling recipes.

Farmer's Delight remains the only additional direct gameplay dependency.

## Gameplay loop

| Stage | Implementation |
|---|---|
| Find tea | Wild Tea Bushes generate in the `createcafe_matcha:tea_biomes` biome tag. Breaking them drops 1–2 Tea Seeds. |
| Cultivate | Tea Seeds plant the four-stage Tea Bush crop. It grows in sufficient light and can be accelerated with Bone Meal or Rich Soil. |
| Shade | Shade Cloth and configured shade providers cover mature bushes. A timer converts a covered mature bush to its shaded state. |
| Harvest | Unshaded mature bushes yield Tea Leaves; shaded mature bushes yield Tencha Leaves. Harvesting resets the bush to its configured regrowth age. |
| Steam | Farmer's Delight Cooking Pot turns four Tencha Leaves into four Steamed Tencha Leaves. |
| Dry | Campfire, Farmer's Delight Stove, or Smoker turns Steamed Tencha Leaves into Dried Tencha Leaves. |
| Separate | Farmer's Delight Cutting Board turns Dried Tencha Leaves into Tencha Flakes, with a 50% chance of a Tea Stem. |
| Grind | Create Millstone produces Matcha Powder; Crushing Wheels add a 10% bonus powder chance. |
| Prepare | Create heated Mixing and Spout/Filling recipes produce Matcha Tea, Kukicha Tea, Matcha Syrup, and cafe drinks. |

## Ingredient compatibility

- **Matcha:** recipes use `createcafe_matcha:matcha`. Other mods can contribute matcha ingredients through this tag or the optional common tags referenced by it.
- **Kukicha:** recipes use two ingredients from `createcafe_matcha:kukicha_ingredients`. That tag accepts Tea Stems and `c:tea_leaves`.
- **Common tea leaves:** `c:tea_leaves` references this mod's `createcafe_matcha:tea_leaves` tag, which contains Tea Leaf and Tencha Leaf. Other mods that add their tea items to `c:tea_leaves` can contribute Kukicha ingredients too.
- **Tea Stems:** two vertically arranged Tea Stems craft into one vanilla Stick. Tea Stems are deliberately not added to `c:rods/wooden`.

## World generation

Wild Tea Bush generation uses a configured random-patch feature, a placed feature, and a NeoForge biome modifier at `vegetal_decoration`. The biome list is data-driven through `createcafe_matcha:tea_biomes`; optional biome-mod entries are marked non-required.

The placed feature uses the registered `createcafe_matcha:wild_tea_bush_chance` placement filter. Its config value is a **multiplier of the original vanilla 1-in-32 rarity gate**:

- `0.0` disables natural Wild Tea Bush generation.
- `0.5` gives approximately half the original frequency (about 1 in 64).
- `1.0` preserves the original 1-in-32 frequency and is the default.

The multiplier changes only the rarity gate. It does not alter the configured patch tries, horizontal/vertical spread, biome selection, heightmap, or terrain predicates. Bone-meal spreading and the placeable Wild Tea Bush item are independent of natural world generation.

## Shading implementation

- Shade providers are listed in `createcafe_matcha:shade_providers`.
- The configured `shade.reach` determines how far above a bush a provider may be.
- A mature bush must remain continuously covered for `shade.delayTicks`. Shade-provider updates within the configured reach reset the timer when coverage is removed. Random-tick fallback logic detects coverage already present as the bush matures.
- Bone Meal and Farmer's Delight Rich Soil can instantly shade a covered mature bush when `shade.boneMealShades` is enabled.
- Covering a young Tea Bush slows its growth because it receives less light. Farmer's Delight Rich Soil helps offset the slowdown; letting it mature before covering it is still the quickest route to shaded tea.
- Replacing a Tea Bush clears its pending shade timer, preventing a newly planted bush at the same position from inheriting an older countdown.

## Drinks and food

Drinks reuse Create Cafe's item classes and food presets so their existing tooltip, empty-cup, and effect-duration behaviour remains consistent.

| Product | Effect or food behaviour |
|---|---|
| Matcha Milk Tea | Speed |
| Kukicha Milk Tea | Regeneration |
| Matcha Iced Coffee | Speed |
| Matcha Cookie | Vanilla-cookie food values; no custom status effect |

Matcha Cookies are crafted shapelessly from two Wheat and one Matcha Powder, producing eight cookies. Tea-related items and Matcha Cookies are compostable through NeoForge's `neoforge:compostables` data map.

## Configuration

The mod uses NeoForge's native `ModConfigSpec` and writes `config/createcafe_matcha-common.toml`. Settings are grouped into `growth`, `shade`, `harvest`, and `worldgen` sections. A shade delay of `0` means almost immediate shading (within one game tick). The worldgen chance is a bounded 0.0–1.0 multiplier of the original 1-in-32 spawn frequency, not a raw probability.

## Scope decisions

- No separate ceremonial/culinary matcha grades; drink effects reuse Create Cafe's existing presets.
- Tea Stems have a simple Stick recipe but no common wooden-rods tag integration.
- No custom advancements are added; Create Cafe's drink classes retain their own integrations.
- Additional tea varieties, seasonal flowers, and more drink variants are future ideas rather than requirements for the current feature-complete release.

## Known integration assumptions

- Create Cafe exposes the `CafeDrink`, `IcedCoffeeDrinkFlavor`, and `ModFoods` APIs used by `MatchaRegistry`.
- Recipes reference Create Cafe's `createcafe:boba_cup`, `createcafe:iced_coffee`, and `createcafe:melted_sugar` IDs.
- Fluid visuals reuse Create Cafe's `block/milk_tea_still` and `block/milk_tea_flow` textures at runtime.

## License

GPL-2.0-only. See the repository's `LICENSE` and `NOTICE.md` for attribution and asset notes.
