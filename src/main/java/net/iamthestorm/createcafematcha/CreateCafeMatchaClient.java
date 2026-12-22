package net.iamthestorm.createcafematcha;

import java.util.function.Supplier;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

/**
 * Client-only entry point for the optional Cloth Config integration.
 */
@Mod(value = CreateCafeMatcha.MODID, dist = Dist.CLIENT)
public final class CreateCafeMatchaClient {
    private static final String CLOTH_CONFIG_MOD_ID = "cloth_config";

    public CreateCafeMatchaClient(ModContainer container) {
        if (ModList.get().isLoaded(CLOTH_CONFIG_MOD_ID)) {
            Supplier<IConfigScreenFactory> screenFactory =
                    () -> (modContainer, parent) -> MatchaClothConfigScreen.create(parent);

            container.registerExtensionPoint(IConfigScreenFactory.class, screenFactory);
        }
    }
}
