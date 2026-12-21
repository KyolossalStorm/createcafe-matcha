package net.iamthestorm.createcafematcha;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;

/**
 * Applies the configured 0.0-1.0 chance to each Wild Tea Bush placement attempt.
 * This is a normal Minecraft placement filter registered by the mod.
 */
public final class WildTeaBushChanceFilter extends PlacementFilter {
    public static final WildTeaBushChanceFilter INSTANCE = new WildTeaBushChanceFilter();
    public static final MapCodec<WildTeaBushChanceFilter> CODEC = MapCodec.unit(INSTANCE);

    private WildTeaBushChanceFilter() {
    }

    @Override
    protected boolean shouldPlace(PlacementContext context, RandomSource random, BlockPos pos) {
        double chance = MatchaConfig.WILD_TEA_BUSH_CHANCE.get();

        if (chance <= 0.0D) {
            return false;
        }
        if (chance >= 1.0D) {
            return true;
        }
        return random.nextDouble() < chance;
    }

    @Override
    public PlacementModifierType<?> type() {
        return MatchaWorldgen.WILD_TEA_BUSH_CHANCE.get();
    }
}
