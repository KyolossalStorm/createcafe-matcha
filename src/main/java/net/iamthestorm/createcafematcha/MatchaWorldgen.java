package net.iamthestorm.createcafematcha;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Registration for this mod's custom world-generation placement rules. */
public final class MatchaWorldgen {
    private static final DeferredRegister<PlacementModifierType<?>> PLACEMENT_MODIFIERS =
            DeferredRegister.create(Registries.PLACEMENT_MODIFIER_TYPE, CreateCafeMatcha.MODID);

    public static final DeferredHolder<PlacementModifierType<?>, PlacementModifierType<WildTeaBushChanceFilter>>
            WILD_TEA_BUSH_CHANCE = PLACEMENT_MODIFIERS.register(
                    "wild_tea_bush_chance",
                    () -> () -> WildTeaBushChanceFilter.CODEC
            );

    private MatchaWorldgen() {
    }

    public static void register(IEventBus modBus) {
        PLACEMENT_MODIFIERS.register(modBus);
    }
}
