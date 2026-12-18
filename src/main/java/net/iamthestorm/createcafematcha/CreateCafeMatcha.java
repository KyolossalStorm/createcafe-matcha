package net.iamthestorm.createcafematcha;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(CreateCafeMatcha.MODID)
public class CreateCafeMatcha {
    public static final String MODID = "createcafe_matcha";

    public CreateCafeMatcha(IEventBus modBus) {
        MatchaRegistry.register(modBus);
    }
}
