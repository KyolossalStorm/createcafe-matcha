package net.iamthestorm.createcafematcha;

import net.neoforged.neoforge.common.ModConfigSpec;

/** Written to config/createcafe_matcha-common.toml. */
public class MatchaConfig {
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.IntValue GROWTH_ONE_IN;
    public static final ModConfigSpec.IntValue SHADE_REACH;
    public static final ModConfigSpec.IntValue SHADE_DELAY_TICKS;
    public static final ModConfigSpec.IntValue SHADE_RANDOM_ONE_IN;
    public static final ModConfigSpec.BooleanValue BONE_MEAL_SHADES;
    public static final ModConfigSpec.IntValue LEAF_MIN;
    public static final ModConfigSpec.IntValue LEAF_MAX;
    public static final ModConfigSpec.IntValue REGROW_AGE;
    public static final ModConfigSpec.DoubleValue WILD_TEA_BUSH_CHANCE;

    static {
        ModConfigSpec.Builder b = new ModConfigSpec.Builder();

        b.comment("Tea Bush Growth", "Controls the growth speed of planted Tea Bushes.")
                .push("growth");
        GROWTH_ONE_IN = b.comment("Chance per random tick for a bush to advance one growth stage.",
                        "Example: 5 means a 1-in-5 chance. Lower values make bushes grow faster.")
                .defineInRange("growthOneInN", 5, 1, 100);
        b.pop();

        b.comment("Shading", "Controls how mature Tea Bushes become shaded and produce Tencha Leaves.")
                .push("shade");
        SHADE_REACH = b.comment("Maximum number of blocks above the bush that a Shade Cloth or other shade provider can be.")
                .defineInRange("reach", 3, 1, 5);
        SHADE_DELAY_TICKS = b.comment("How long a fully grown Tea Bush must stay covered before it becomes shaded.",
                        "20 ticks = 1 second. The default is 30 seconds.",
                        "Set to 0 for almost immediate shading (within 1 game tick).")
                .defineInRange("delayTicks", 600, 0, 24000);
        SHADE_RANDOM_ONE_IN = b.comment("Fallback random-tick chance for a covered mature bush to begin shading progress.",
                        "Example: 3 means a 1-in-3 chance. Lower values make the fallback more likely.")
                .defineInRange("randomTickOneInN", 3, 1, 100);
        BONE_MEAL_SHADES = b.comment("Whether Bone Meal (and Farmer's Delight Rich Soil) instantly shades a covered, mature bush.")
                .define("boneMealShades", true);
        b.pop();

        b.comment("Harvesting", "Controls how many leaves a Tea Bush drops and how far it regrows.")
                .push("harvest");
        LEAF_MIN = b.comment("Minimum number of leaves dropped per harvest.")
                .defineInRange("leafMin", 1, 1, 16);
        LEAF_MAX = b.comment("Maximum number of leaves dropped per harvest.")
                .defineInRange("leafMax", 2, 1, 16);
        REGROW_AGE = b.comment("Growth stage (0-2) the bush returns to after harvesting.",
                        "0 = youngest stage; 2 = almost mature.")
                .defineInRange("regrowAge", 1, 0, 2);
        b.pop();

        b.comment("Wild Tea Bush world generation",
                        "Scales the original Wild Tea Bush spawn frequency without changing the feature's patch size.")
                .push("worldgen");
        WILD_TEA_BUSH_CHANCE = b.comment(
                        "Multiplier for the original 1-in-32 natural generation chance.",
                        "0.0 disables natural generation; 0.5 gives about half the original frequency (about 1 in 64).",
                        "1.0 (default and maximum) preserves the original 1-in-32 frequency.",
                        "Biome, terrain, and feature placement conditions still apply.")
                .defineInRange("wildTeaBushChance", 1.0, 0.0, 1.0);
        b.pop();

        SPEC = b.build();
    }
}
