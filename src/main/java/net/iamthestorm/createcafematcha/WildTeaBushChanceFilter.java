package net.iamthestorm.createcafematcha;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;

/**
 * Scales the original vanilla 1-in-32 Wild Tea Bush rarity gate.
 * A configured value of 1.0 preserves the original frequency; 0.0 disables natural generation.
 */
public final class WildTeaBushChanceFilter extends PlacementFilter {
    private static final double BASE_CHANCE = 1.0D / 32.0D;

    public static final WildTeaBushChanceFilter INSTANCE = new WildTeaBushChanceFilter();
    public static final MapCodec<WildTeaBushChanceFilter> CODEC = MapCodec.unit(INSTANCE);

    private WildTeaBushChanceFilter() {
    }

    @Override
    protected boolean shouldPlace(PlacementContext context, RandomSource random, BlockPos pos) {
        double multiplier = MatchaConfig.WILD_TEA_BUSH_CHANCE.get();
        return multiplier > 0.0D && random.nextDouble() < BASE_CHANCE * multiplier;
    }

    @Override
    public PlacementModifierType<?> type() {
        return MatchaWorldgen.WILD_TEA_BUSH_CHANCE.get();
    }
}
