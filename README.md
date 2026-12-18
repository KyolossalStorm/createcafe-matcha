# Create Cafe: Matcha (NeoForge 1.21.1)

An addon for [Create Cafe](https://www.curseforge.com/minecraft/mc-mods/create-cafe) that adds matcha and kukicha milk teas, with a grow, shade, steam, dry, sort and mill chain built on Farmer's Delight. Licensed GPL-2.0-only (see LICENSE and NOTICE.md).

Requires: Create Cafe >= 1.4.3, Farmer's Delight >= 1.3.4 (Create comes with Create Cafe).

## Building
1. Copy your Create Cafe jar into `libs/` (we reuse its `CafeDrink` and `ModFoods`).
2. Add a Gradle wrapper (copy from the NeoForge MDK), then `./gradlew build`.
3. For the dev client, put Create, Create Cafe and Farmer's Delight jars in `run/mods`.

## The chain
1. **Wild Tea Bushes** generate in cherry groves, bamboo jungles and sparse jungles (same random-patch
   approach as Fruits Delight's bushes). Break one for 1-2 **Tea Seeds**.
2. Plant seeds on dirt / farmland / Farmer's Delight Rich Soil (Rich Soil speeds growth). Bone meal works.
3. When fully grown, put a **Shade Cloth** (2 canvas + black dye -> 2 cloth) directly above, or one block higher
   (straw bales count too). The bush slowly turns dark. Shading a young bush stalls it, so shade AFTER it matures.
4. **Harvest** by hand (the bush regrows). Shaded -> Tencha Leaves. Unshaded -> Tea Leaves.
5. **Matcha:** Cooking Pot (4 leaves, steam) -> Campfire/Stove (dry) -> Knife on Cutting Board (Tencha + 50% Tea Stems)
   -> Create Millstone (Matcha Powder).
6. **Kukicha:** 2x (Tea Stems or Tea Leaves) in Create Mixing with milk + melted sugar (heated).
7. **Matcha Tea:** Matcha Powder (any item in tag `createcafe_matcha:matcha`) + 250 mB milk + 250 mB melted sugar, heated.
8. **Fill** a Create Cafe Boba Cup with a Spout.

Drinks reuse Create Cafe's own classes: Matcha = Speed, Kukicha = Regeneration, with its `effectDuration` config,
tooltip and empty-cup behavior. Change the preset in `MatchaRegistry` (ModFoods.*_DRINK + tooltip type).

## Status / TODO
- Not compiled or tested yet.
- Textures are placeholders.
