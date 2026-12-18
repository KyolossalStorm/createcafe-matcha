package net.iamthestorm.createcafematcha;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * Tea bush. Grows through ages 0-3 in light. When fully grown, a shade provider
 * directly above (or two blocks above) slowly turns it "shaded". Harvesting
 * yields Tencha Leaves if shaded, plain Tea Leaves otherwise, and the bush
 * regrows from age 1 (it is a perennial, like the real thing).
 *
 * Shading a young bush stalls its growth (it needs light), so shade AFTER it matures.
 */
public class TeaBushBlock extends BushBlock implements BonemealableBlock {
    public static final MapCodec<TeaBushBlock> CODEC = simpleCodec(TeaBushBlock::new);
    public static final IntegerProperty AGE = BlockStateProperties.AGE_3;
    public static final BooleanProperty SHADED = BooleanProperty.create("shaded");
    public static final int MAX_AGE = 3;

    public static final TagKey<Block> SHADE_PROVIDERS = TagKey.create(Registries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(CreateCafeMatcha.MODID, "shade_providers"));

    private static final VoxelShape[] SHAPES = {
            Block.box(3, 0, 3, 13, 6, 13),
            Block.box(2, 0, 2, 14, 9, 14),
            Block.box(1, 0, 1, 15, 12, 15),
            Block.box(1, 0, 1, 15, 15, 15)
    };

    public TeaBushBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(AGE, 0).setValue(SHADED, false));
    }

    @Override
    protected MapCodec<? extends BushBlock> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AGE, SHADED);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext ctx) {
        return SHAPES[state.getValue(AGE)];
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        if (state.is(BlockTags.DIRT) || state.is(Blocks.FARMLAND)) return true;
        // Farmer's Delight rich soil / rich soil farmland, matched by id (no compile dependency)
        ResourceLocation id = BuiltInRegistries.BLOCK.getKey(state.getBlock());
        return id.getNamespace().equals("farmersdelight") && id.getPath().startsWith("rich_soil");
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        return new ItemStack(MatchaRegistry.TEA_SEEDS.get());
    }

    @Override
    public boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    private static boolean isShadedFromAbove(LevelReader level, BlockPos pos) {
        return level.getBlockState(pos.above()).is(SHADE_PROVIDERS)
                || level.getBlockState(pos.above(2)).is(SHADE_PROVIDERS);
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        int age = state.getValue(AGE);
        if (age < MAX_AGE) {
            if (level.getRawBrightness(pos.above(), 0) >= 9 && random.nextInt(5) == 0) {
                level.setBlock(pos, state.setValue(AGE, age + 1), Block.UPDATE_CLIENTS);
            }
        } else if (!state.getValue(SHADED) && isShadedFromAbove(level, pos) && random.nextInt(3) == 0) {
            level.setBlock(pos, state.setValue(SHADED, true), Block.UPDATE_CLIENTS);
        }
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                              Player player, InteractionHand hand, BlockHitResult hit) {
        if (state.getValue(AGE) != MAX_AGE && stack.is(Items.BONE_MEAL)) {
            return ItemInteractionResult.SKIP_DEFAULT_BLOCK_INTERACTION;
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hit);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
                                               BlockHitResult hit) {
        if (state.getValue(AGE) != MAX_AGE) return InteractionResult.PASS;
        if (!level.isClientSide) {
            boolean shaded = state.getValue(SHADED);
            ItemStack drop = new ItemStack(
                    shaded ? MatchaRegistry.TENCHA_LEAVES.get() : MatchaRegistry.TEA_LEAVES.get(),
                    1 + level.random.nextInt(2));
            Block.popResource(level, pos, drop);
            level.playSound(null, pos, SoundEvents.SWEET_BERRY_BUSH_PICK_BERRIES, SoundSource.BLOCKS,
                    1.0f, 0.8f + level.random.nextFloat() * 0.4f);
            BlockState regrown = state.setValue(AGE, 1).setValue(SHADED, false);
            level.setBlock(pos, regrown, Block.UPDATE_CLIENTS);
            level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(player, regrown));
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    // --- bone meal ---
    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
        return state.getValue(AGE) < MAX_AGE;
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        level.setBlock(pos, state.setValue(AGE, Math.min(MAX_AGE, state.getValue(AGE) + 1)), Block.UPDATE_CLIENTS);
    }
}
