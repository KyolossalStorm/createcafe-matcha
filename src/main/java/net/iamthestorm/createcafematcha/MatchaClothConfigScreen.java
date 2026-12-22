package net.iamthestorm.createcafematcha;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.Screen;

/**
 * Cloth Config UI for the existing NeoForge ModConfigSpec.
 *
 * All entries write to the existing ConfigValue instances. The spec is saved
 * once when the player presses Cloth Config's Save button.
 */
public final class MatchaClothConfigScreen {
    private MatchaClothConfigScreen() {
    }

    public static Screen create(Screen parent) {
        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Component.literal("Create Cafe: Matcha Configuration"))
                .setSavingRunnable(MatchaConfig.SPEC::save);

        ConfigEntryBuilder entries = builder.entryBuilder();

        // Growth
        ConfigCategory growth = builder.getOrCreateCategory(
                Component.literal("Tea Bush Growth")
        );

        growth.addEntry(entries.startIntSlider(
                        Component.literal("Growth chance (1 in N)"),
                        MatchaConfig.GROWTH_ONE_IN.get(), 1, 100)
                .setDefaultValue(8)
                .setTooltip(Component.literal(
                        "Chance per random tick for a planted Tea Bush to advance one growth stage. "
                                + "Lower values make bushes grow faster."
                ))
                .setSaveConsumer(MatchaConfig.GROWTH_ONE_IN::set)
                .build());

        // Shading
        ConfigCategory shade = builder.getOrCreateCategory(
                Component.literal("Shading")
        );

        shade.addEntry(entries.startIntSlider(
                        Component.literal("Shade reach"),
                        MatchaConfig.SHADE_REACH.get(), 1, 5)
                .setDefaultValue(3)
                .setTooltip(Component.literal(
                        "Maximum number of blocks above a bush that Shade Cloth or another shade provider can be."
                ))
                .setSaveConsumer(MatchaConfig.SHADE_REACH::set)
                .build());

        shade.addEntry(entries.startIntField(
                        Component.literal("Shading delay (ticks)"),
                        MatchaConfig.SHADE_DELAY_TICKS.get())
                .setDefaultValue(600)
                .setMin(0)
                .setMax(24000)
                .setTooltip(Component.literal(
                        "How long a fully grown bush must stay covered before becoming shaded. "
                                + "20 ticks = 1 second; 600 ticks = 30 seconds. Set to 0 for almost immediate shading."
                ))
                .setSaveConsumer(MatchaConfig.SHADE_DELAY_TICKS::set)
                .build());

        shade.addEntry(entries.startIntSlider(
                        Component.literal("Fallback random chance (1 in N)"),
                        MatchaConfig.SHADE_RANDOM_ONE_IN.get(), 1, 100)
                .setDefaultValue(3)
                .setTooltip(Component.literal(
                        "Fallback random-tick chance for a covered mature bush to begin shading progress. "
                                + "Lower values make the fallback more likely."
                ))
                .setSaveConsumer(MatchaConfig.SHADE_RANDOM_ONE_IN::set)
                .build());

        shade.addEntry(entries.startBooleanToggle(
                        Component.literal("Bone Meal instantly shades covered bushes"),
                        MatchaConfig.BONE_MEAL_SHADES.get())
                .setDefaultValue(true)
                .setTooltip(Component.literal(
                        "Whether Bone Meal (and Farmer's Delight Rich Soil) instantly shades a covered, mature bush."
                ))
                .setSaveConsumer(MatchaConfig.BONE_MEAL_SHADES::set)
                .build());

        // Harvesting
        ConfigCategory harvest = builder.getOrCreateCategory(
                Component.literal("Harvesting")
        );

        harvest.addEntry(entries.startIntSlider(
                        Component.literal("Minimum leaves per harvest"),
                        MatchaConfig.LEAF_MIN.get(), 1, 16)
                .setDefaultValue(1)
                .setTooltip(Component.literal("Minimum number of leaves dropped per harvest."))
                .setSaveConsumer(MatchaConfig.LEAF_MIN::set)
                .build());

        harvest.addEntry(entries.startIntSlider(
                        Component.literal("Maximum leaves per harvest"),
                        MatchaConfig.LEAF_MAX.get(), 1, 16)
                .setDefaultValue(2)
                .setTooltip(Component.literal("Maximum number of leaves dropped per harvest."))
                .setSaveConsumer(MatchaConfig.LEAF_MAX::set)
                .build());

        harvest.addEntry(entries.startIntSlider(
                        Component.literal("Regrowth age"),
                        MatchaConfig.REGROW_AGE.get(), 0, 2)
                .setDefaultValue(1)
                .setTooltip(Component.literal(
                        "Growth stage the bush returns to after harvesting. 0 = youngest; 2 = almost mature."
                ))
                .setSaveConsumer(MatchaConfig.REGROW_AGE::set)
                .build());

        // World generation
        ConfigCategory worldgen = builder.getOrCreateCategory(
                Component.literal("World Generation")
        );

        worldgen.addEntry(entries.startDoubleField(
                        Component.literal("Wild Tea Bush spawn multiplier"),
                        MatchaConfig.WILD_TEA_BUSH_CHANCE.get())
                .setDefaultValue(1.0)
                .setMin(0.0)
                .setMax(1.0)
                .setTooltip(Component.literal(
                        "Scales the original 1-in-32 natural generation chance without changing patch size. "
                                + "0 disables natural generation; 0.5 gives about half the original frequency; "
                                + "1.0 preserves the original frequency. Biome, terrain and placement conditions still apply."
                ))
                .setSaveConsumer(MatchaConfig.WILD_TEA_BUSH_CHANCE::set)
                .build());

        return builder.build();
    }
}
