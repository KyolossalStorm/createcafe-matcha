package net.iamthestorm.createcafematcha;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;

@Mod(CreateCafeMatcha.MODID)
public class CreateCafeMatcha {
    public static final String MODID = "createcafe_matcha";

    public CreateCafeMatcha(IEventBus modBus, ModContainer container) {
        MatchaRegistry.register(modBus);
        MatchaWorldgen.register(modBus);
        container.registerConfig(ModConfig.Type.COMMON, MatchaConfig.SPEC);
        NeoForge.EVENT_BUS.addListener(TeaBushBlock::onNeighborNotify);
    }
}
