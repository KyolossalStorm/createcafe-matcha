Create Cafe: Matcha — Third-Party Notices

Create Cafe: Matcha is an unofficial addon for Create Cafe.

Upstream project: Create Cafe by Myst (1mphuls3)
https://github.com/1mphuls3/CreateCafe
https://www.curseforge.com/minecraft/mc-mods/create-cafe

## Create Cafe assets and APIs

- `matcha_milk_tea.png` and `matcha_tea_bucket.png` are hue-shifted recolors of Create Cafe's Lavender drink and tea-bucket textures.
- `kukicha_milk_tea.png` and `kukicha_tea_bucket.png` are recolors of Create Cafe's Lavender textures.
- `matcha_powder.png` is a recolor of Create Cafe's `coffee_grounds.png`.
- `matcha_iced_coffee.png` and `matcha_syrup_bucket.png` are recolors of Create Cafe's Mint iced-coffee and syrup-bucket textures.
- The custom fluid types reuse Create Cafe's `block/milk_tea_still` and `block/milk_tea_flow` textures at runtime; those textures are not copied into this project.
- Recipe JSON formats and drink classes follow or reuse Create Cafe's own implementations. Create Cafe is a compile-time API dependency and is not bundled in this repository.

## Other dependencies and project assets

- Farmer's Delight (MIT) is a required runtime dependency. No Farmer's Delight code or assets are included; the addon references its items, blocks, and recipe types by registry ID.
- Tea Bush, Wild Tea Bush, Shade Cloth, and Tencha-chain block/item artwork and models are project assets. World-generation data is authored for this addon; Fruits Delight served as a design reference for the random-patch bush approach, not as a source of copied files.
- The Matcha Cookie icon is a project-specific matcha recolor with a vanilla-cookie-inspired pixel silhouette; it is not a redistributed copy of the vanilla texture.

This addon declares GPL-2.0-only. The complete GNU General Public License,
version 2, is included in META-INF/LICENSE-GPL-2.0.txt.

Addon source repository:
https://github.com/KyolossalStorm/createcafe-matcha
