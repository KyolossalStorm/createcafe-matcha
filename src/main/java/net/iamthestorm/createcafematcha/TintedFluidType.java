package net.iamthestorm.createcafematcha;

import java.util.function.Consumer;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.material.FluidState;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidType;

/** Fluid type that reuses Create Cafe's milk tea textures, tinted. */
public class TintedFluidType extends FluidType {
    private static final ResourceLocation STILL =
            ResourceLocation.fromNamespaceAndPath("createcafe", "block/milk_tea_still");
    private static final ResourceLocation FLOW =
            ResourceLocation.fromNamespaceAndPath("createcafe", "block/milk_tea_flow");
    private final int tint;

    public TintedFluidType(String name, int tint) {
        super(FluidType.Properties.create().density(1000).viscosity(1000)
                .canSwim(false).canDrown(false).supportsBoating(false)
                .descriptionId("fluid." + CreateCafeMatcha.MODID + "." + name));
        this.tint = tint;
    }

    @Override
    public void initializeClient(Consumer<IClientFluidTypeExtensions> consumer) {
        final int t = tint;
        consumer.accept(new IClientFluidTypeExtensions() {
            @Override public ResourceLocation getStillTexture() { return STILL; }
            @Override public ResourceLocation getFlowingTexture() { return FLOW; }
            @Override public int getTintColor() { return t; }
            @Override public int getTintColor(FluidStack stack) { return t; }
            @Override public int getTintColor(FluidState state, BlockAndTintGetter getter, BlockPos pos) { return t; }
        });
    }
}
