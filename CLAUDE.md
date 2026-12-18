# Project notes for AI assistants

**What:** NeoForge 1.21.1 addon `createcafe_matcha` for the Create Cafe mod. Java 21, ModDevGradle, GPL-2.0-only.
**Author:** I_AM_THE_STORM. See `docs/DESIGN.md` for goals and decisions.

## Build
1. Put the Create Cafe jar in `libs/` (gitignored; compile-only).
2. `gradlew build`. Dev client: `gradlew runClient` with Create, Create Cafe and Farmer's Delight jars in `run/mods`.

## Layout
- `src/main/java/net/iamthestorm/createcafematcha/`: `MatchaRegistry` (all registration), `TeaBushBlock`,
  `WildTeaBushBlock`, `ShadeClothBlock`, `TintedFluidType`, `MatchaConfig`, `CreateCafeMatcha`.
- `src/main/resources/data/createcafe_matcha/`: recipes (1.21.1 singular folders: `recipe`, `tags/item`, `loot_table`),
  worldgen, biome modifier, tags. `assets/createcafe_matcha/`: models, blockstates, lang, textures.

## Conventions and gotchas
- No Farmer's Delight classes at compile time; reference by id/tag only.
- Reuse Create Cafe's `CafeDrink` / `IcedCoffeeDrinkFlavor` / `ModFoods` for drinks; don't reimplement.
- Fluids go through `MatchaRegistry.TeaFluid` (type, source, flowing, block, bucket); art reuses Create Cafe's milk tea fluid textures, tinted.
- When adding an item: registry, model JSON, texture, lang, creative tab entry in `MatchaRegistry`.
- Art is placeholder/procedural or recolored from Create Cafe (credit in `NOTICE.md`).
- Recipe formats follow Create Cafe / Farmer's Delight 1.3.4 files; fix them as they get tested in game.
