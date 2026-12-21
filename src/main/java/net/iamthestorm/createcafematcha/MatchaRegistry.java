package net.iamthestorm.createcafematcha;

import com.Imphuls3.createcafe.common.item.foods.CafeDrink;
import com.Imphuls3.createcafe.common.item.foods.IcedCoffeeDrinkFlavor;
import com.Imphuls3.createcafe.common.item.foods.ModFoods;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class MatchaRegistry {
    private static final String ID = CreateCafeMatcha.MODID;

    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, ID);
    public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(Registries.FLUID, ID);
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ID);
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ID);

    /** Everything one tea needs: fluid type, source/flowing fluid, fluid block, bucket. */
    public static class TeaFluid {
        public DeferredHolder<FluidType, FluidType> type;
        public DeferredHolder<Fluid, BaseFlowingFluid.Source> source;
        public DeferredHolder<Fluid, BaseFlowingFluid.Flowing> flowing;
        public DeferredHolder<Block, LiquidBlock> block;
        public DeferredHolder<Item, BucketItem> bucket;
        public BaseFlowingFluid.Properties props;

        TeaFluid(String name, int tint) {
            final TeaFluid self = this;
            type = FLUID_TYPES.register(name, () -> new TintedFluidType(name, tint));
            source = FLUIDS.register(name, () -> new BaseFlowingFluid.Source(self.props));
            flowing = FLUIDS.register("flowing_" + name, () -> new BaseFlowingFluid.Flowing(self.props));
            block = BLOCKS.register(name, () -> new LiquidBlock(self.source.get(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).noLootTable()));
            bucket = ITEMS.register(name + "_bucket", () -> new BucketItem(self.source.get(),
                    new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));
            props = new BaseFlowingFluid.Properties(type, source, flowing).bucket(bucket).block(block);
        }
    }

    public static final TeaFluid MATCHA_TEA = new TeaFluid("matcha_tea", 0xFFA3C46A);
    public static final TeaFluid KUKICHA_TEA = new TeaFluid("kukicha_tea", 0xFFC9B866);
    /** Syrup variant, like Create Cafe's vanilla/mint/etc syrups: used to flavor Iced Coffee. */
    public static final TeaFluid MATCHA_SYRUP = new TeaFluid("matcha_syrup", 0xFF86A94A);

    // ---------------------------------------------------------------- blocks
    public static final DeferredBlock<ShadeClothBlock> SHADE_CLOTH = BLOCKS.register("shade_cloth",
            () -> new ShadeClothBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLACK_WOOL).strength(0.4f).noOcclusion()));

    public static final DeferredBlock<WildTeaBushBlock> WILD_TEA_BUSH = BLOCKS.register("wild_tea_bush",
            () -> new WildTeaBushBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SWEET_BERRY_BUSH)));

    public static final DeferredBlock<TeaBushBlock> TEA_BUSH = BLOCKS.register("tea_bush",
            () -> new TeaBushBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SWEET_BERRY_BUSH)));

    // ---------------------------------------------------------------- items: the tencha chain
    public static final DeferredItem<ItemNameBlockItem> TEA_SEEDS = ITEMS.register("tea_seeds",
            () -> new ItemNameBlockItem(TEA_BUSH.get(), new Item.Properties()));
    /** Places a wild (non-growing) bush, like Farmer's Delight's wild crop items. */
    public static final DeferredItem<BlockItem> WILD_TEA_BUSH_ITEM =
            ITEMS.registerSimpleBlockItem("wild_tea_bush", WILD_TEA_BUSH);
    public static final DeferredItem<BlockItem> SHADE_CLOTH_ITEM =
            ITEMS.registerSimpleBlockItem("shade_cloth", SHADE_CLOTH);

    public static final DeferredItem<Item> TEA_LEAF = ITEMS.registerSimpleItem("tea_leaf");
    public static final DeferredItem<Item> TENCHA_LEAF = ITEMS.registerSimpleItem("tencha_leaf");
    public static final DeferredItem<Item> STEAMED_TENCHA_LEAF = ITEMS.registerSimpleItem("steamed_tencha_leaf");
    public static final DeferredItem<Item> DRIED_TENCHA_LEAF = ITEMS.registerSimpleItem("dried_tencha_leaf");
    public static final DeferredItem<Item> TENCHA_FLAKES = ITEMS.registerSimpleItem("tencha_flakes");
    public static final DeferredItem<Item> TEA_STEM = ITEMS.registerSimpleItem("tea_stem");
    public static final DeferredItem<Item> MATCHA_POWDER = ITEMS.registerSimpleItem("matcha_powder");

    /** A simple food item; the crafting recipe makes eight cookies. */
    public static final DeferredItem<Item> MATCHA_COOKIE = ITEMS.register("matcha_cookie",
            () -> new Item(new Item.Properties().food(
                    new FoodProperties.Builder().nutrition(2).saturationModifier(0.1f).build())));

    // ---------------------------------------------------------------- drinks (mirror Create Cafe's milk teas)
    // CafeDrink handles the tooltip, empty cup, advancements and the effectDuration config.
    // Effect presets come from Create Cafe's ModFoods; swap them here to change the effect.
    public static final DeferredHolder<Item, CafeDrink> MATCHA_MILK_TEA = ITEMS.register("matcha_milk_tea",
            () -> new CafeDrink(new Item.Properties().stacksTo(16).food(ModFoods.SPEED_DRINK), "speed"));
    public static final DeferredHolder<Item, CafeDrink> KUKICHA_MILK_TEA = ITEMS.register("kukicha_milk_tea",
            () -> new CafeDrink(new Item.Properties().stacksTo(16).food(ModFoods.REGEN_DRINK), "regen"));

    // Iced coffee flavored with matcha syrup, built the same way as Create Cafe's flavored iced coffees.
    public static final DeferredHolder<Item, IcedCoffeeDrinkFlavor> MATCHA_ICED_COFFEE =
            ITEMS.register("matcha_iced_coffee", () -> new IcedCoffeeDrinkFlavor(new Item.Properties().stacksTo(16)
                    .food(ModFoods.ICED_COFFEE_DRINK_FLAVOR.apply(MobEffects.MOVEMENT_SPEED)), "speed"));

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAB =
            TABS.register("matcha", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + ID))
                    .icon(() -> MATCHA_MILK_TEA.get().getDefaultInstance())
                    .displayItems((params, out) -> {
                        out.accept(TEA_SEEDS.get());
                        out.accept(WILD_TEA_BUSH_ITEM.get());
                        out.accept(SHADE_CLOTH_ITEM.get());
                        out.accept(TEA_LEAF.get());
                        out.accept(TENCHA_LEAF.get());
                        out.accept(STEAMED_TENCHA_LEAF.get());
                        out.accept(DRIED_TENCHA_LEAF.get());
                        out.accept(TENCHA_FLAKES.get());
                        out.accept(TEA_STEM.get());
                        out.accept(MATCHA_POWDER.get());
                        out.accept(MATCHA_COOKIE.get());
                        out.accept(MATCHA_MILK_TEA.get());
                        out.accept(KUKICHA_MILK_TEA.get());
                        out.accept(MATCHA_ICED_COFFEE.get());
                        out.accept(MATCHA_TEA.bucket.get());
                        out.accept(KUKICHA_TEA.bucket.get());
                        out.accept(MATCHA_SYRUP.bucket.get());
                    }).build());

    public static void register(IEventBus bus) {
        FLUID_TYPES.register(bus);
        FLUIDS.register(bus);
        BLOCKS.register(bus);
        ITEMS.register(bus);
        TABS.register(bus);
    }
}
