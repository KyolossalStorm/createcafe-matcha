package net.iamthestorm.createcafematcha;

import net.neoforged.neoforge.common.ModConfigSpec;

/** Written to config/createcafe_matcha-common.toml. Drink effects/durations come from Create Cafe's own config. */
public class MatchaConfig {
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.IntValue GROWTH_ONE_IN;
    public static final ModConfigSpec.IntValue SHADE_REACH;
    public static final ModConfigSpec.IntValue SHADE_DELAY_TICKS;
    public static final ModConfigSpec.IntValue SHADE_RANDOM_ONE_IN;
    public static final ModConfigSpec.BooleanValue BONE_MEAL_SHADES;
    public static final ModConfigSpec.IntValue LEAVES_MIN;
    public static final ModConfigSpec.IntValue LEAVES_MAX;
    public static final ModConfigSpec.IntValue REGROW_AGE;

    static {
        ModConfigSpec.Builder b = new ModConfigSpec.Builder();

        b.comment("Tea bush growth").push("growth");
        GROWTH_ONE_IN = b.comment("A growing bush advances one stage on roughly 1 in N random ticks (needs light). Lower = faster.")
                .defineInRange("growthOneInN", 5, 1, 100);
        b.pop();

        b.comment("Shading (turns a fully grown bush into a shaded one that yields Tencha Leaves)").push("shade");
        SHADE_REACH = b.comment("How many blocks above the bush a Shade Cloth (or other shade provider) can be.")
                .defineInRange("reach", 2, 1, 4);
        SHADE_DELAY_TICKS = b.comment("Ticks a mature bush must stay covered before it becomes shaded (20 ticks = 1 second).")
                .defineInRange("delayTicks", 400, 0, 24000);
        SHADE_RANDOM_ONE_IN = b.comment("Fallback: a covered mature bush also starts its shading timer on 1 in N random ticks.")
                .defineInRange("randomTickOneInN", 3, 1, 100);
        BONE_MEAL_SHADES = b.comment("Bone meal (and Farmer's Delight Rich Soil) instantly shades a covered, fully grown bush.")
                .define("boneMealShades", true);
        b.pop();

        b.comment("Harvesting").push("harvest");
        LEAVES_MIN = b.comment("Minimum leaves per harvest").defineInRange("leavesMin", 1, 1, 16);
        LEAVES_MAX = b.comment("Maximum leaves per harvest").defineInRange("leavesMax", 2, 1, 16);
        REGROW_AGE = b.comment("Growth stage (0-2) a bush drops back to after harvesting.")
                .defineInRange("regrowAge", 1, 0, 2);
        b.pop();

        SPEC = b.build();
    }
}
