# Create Cafe: Matcha (NeoForge 1.21.1)

An addon for [Create Cafe](https://www.curseforge.com/minecraft/mc-mods/create-cafe) that adds matcha and kukicha milk teas, with a grow, shade, steam, dry, sort and mill chain built on Farmer's Delight. Licensed GPL-2.0-only (see LICENSE and NOTICE.md).

Requires: Create Cafe >= 1.4.3, Farmer's Delight >= 1.3.4 (Create comes with Create Cafe).

## Building
1. Copy your Create Cafe jar into `libs/` (we reuse its `CafeDrink` and `ModFoods`).
2. Add a Gradle wrapper (copy from the NeoForge MDK), then `./gradlew build`.
3. For the dev client, put Create, Create Cafe and Farmer's Delight jars in `run/mods`.

## The chain
1. **Wild Tea Bushes** generate in cherry groves, bamboo jungles and sparse jungles (same random-patch approach as
   Fruits Delight's bushes). Break one for 1-2 **Tea Seeds**. The creative tab also has a **Wild Tea Bush** item that
   places the wild variant (bone meal spreads it), separate from the seeds, which plant the real crop.
2. Plant **Tea Seeds** on dirt / farmland / Farmer's Delight Rich Soil. Bone meal and Rich Soil speed up growth.
3. When fully grown, hang a **Shade Cloth** (2 canvas + black dye -> 2 cloth) above it (up to 2 blocks above by default;
   straw bales count too). After a short delay the bush turns dark ("shaded"). **Bone meal** or **Rich Soil** shade a
   covered mature bush instantly. Shading a young bush stalls its growth, so shade AFTER it matures. Night does not shade.
4. **Harvest** by hand (the bush regrows). Shaded -> Tencha Leaves. Unshaded -> Tea Leaves.
5. **Matcha:** Cooking Pot (4 leaves, steam) -> Campfire/Stove (dry) -> Knife on Cutting Board (Tencha + 50% Tea Stems)
   -> Create Millstone **or Crushing Wheels** (Matcha Powder; crushing wheels have a 10% chance of a bonus powder).
6. **Kukicha:** 2x (Tea Stems or Tea Leaves) in Create Mixing with milk + melted sugar (heated).
7. **Matcha Tea:** Matcha Powder (any item in tag `createcafe_matcha:matcha`) + 250 mB milk + 250 mB melted sugar, heated.
8. **Matcha Syrup:** Matcha Powder + 250 mB water + 750 mB melted sugar -> 1000 mB, heated (like Create Cafe's syrups).
9. **Fill** with a Spout: Boba Cup + Matcha Tea -> Matcha Milk Tea. Kukicha likewise.
   Create Cafe's **Iced Coffee** + 250 mB Matcha Syrup -> **Matcha Iced Coffee**.

Drinks reuse Create Cafe's own classes: Matcha Milk Tea = Speed, Kukicha = Regeneration, Matcha Iced Coffee = flavored
iced coffee with Speed, all using Create Cafe's `effectDuration` config, tooltips and empty-cup behavior.
Change the preset in `MatchaRegistry`.

## Config
`config/createcafe_matcha-common.toml` (created on first launch): bush growth speed, shade reach, shade delay,
random-tick fallback chance, whether bone meal / Rich Soil shade, leaves per harvest, and the stage a bush regrows to.

## Status / TODO
- Placeholder textures. Bush models are built from boxes (bushy, not crossed planes).
- Still early: report issues from in-game testing.
