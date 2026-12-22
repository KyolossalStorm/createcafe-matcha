package net.iamthestorm.createcafematcha;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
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
import net.minecraft.world.entity.Entity;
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
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.level.BlockEvent;

/**
 * Cultivated tea bush. Grows through ages 0-3 in light. Once fully grown, a shade provider above it
 * (see config: reach / delay) turns it "shaded". Harvest gives Tencha Leaf if shaded, Tea Leaf otherwise.
 * Bone meal and Farmer's Delight Rich Soil also push a covered mature bush to shaded.
 * Covering a young bush slows its growth because it receives less light; Rich Soil helps offset this.
 */
public class TeaBushBlock extends BushBlock implements BonemealableBlock {
    public static final MapCodec<TeaBushBlock> CODEC = simpleCodec(TeaBushBlock::new);
    public static final IntegerProperty AGE = BlockStateProperties.AGE_3;
    public static final BooleanProperty SHADED = BooleanProperty.create("shaded");
    public static final int MAX_AGE = 3;

    public static final TagKey<Block> SHADE_PROVIDERS = TagKey.create(Registries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(CreateCafeMatcha.MODID, "shade_providers"));

    private static final VoxelShape[] SHAPES = {
            Block.box(4, 0, 4, 12, 5, 12),
            Block.box(3, 0, 3, 13, 8, 13),
            Block.box(2, 0, 2, 14, 11, 14),
            Block.box(1, 0, 1, 15, 14, 15)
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
    protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        if (entity instanceof Player) {
            entity.makeStuckInBlock(state, new Vec3(0.8D, 1.0D, 0.8D));
        }
    }

    /** Dirt-like blocks, farmland, and Farmer's Delight rich soil (matched by id, no compile dependency). */
    public static boolean canSitOn(BlockState state) {
        if (state.is(BlockTags.DIRT) || state.is(Blocks.FARMLAND)) return true;
        ResourceLocation id = BuiltInRegistries.BLOCK.getKey(state.getBlock());
        return id.getNamespace().equals("farmersdelight") && id.getPath().startsWith("rich_soil");
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return canSitOn(state);
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        return new ItemStack(MatchaRegistry.TEA_SEEDS.get());
    }

    @Override
    public boolean isRandomlyTicking(BlockState state) {
        // Immature bushes need random ticks for growth; mature unshaded bushes still need the fallback shade check.
        // Once a bush is mature and shaded, neither process needs random ticks anymore.
        return state.getValue(AGE) < MAX_AGE || !state.getValue(SHADED);
    }

    // ------------------------------------------------------------------ shading
    private static boolean isCovered(LevelReader level, BlockPos pos) {
        int reach = MatchaConfig.SHADE_REACH.get();
        for (int i = 1; i <= reach; i++) {
            if (level.getBlockState(pos.above(i)).is(SHADE_PROVIDERS)) return true;
        }
        return false;
    }

    private static boolean needsShading(BlockState state, LevelReader level, BlockPos pos) {
        return state.getValue(AGE) == MAX_AGE && !state.getValue(SHADED) && isCovered(level, pos);
    }

    private void startShadeTimer(ServerLevel level, BlockPos pos) {
        if (!level.getBlockTicks().hasScheduledTick(pos, this)) {
            level.scheduleTick(pos, this, Math.max(1, MatchaConfig.SHADE_DELAY_TICKS.get()));
        }
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block neighborBlock,
                                   BlockPos neighborPos, boolean movedByPiston) {
        super.neighborChanged(state, level, pos, neighborBlock, neighborPos, movedByPiston);
        if (level instanceof ServerLevel server) {
            refreshShadeTimer(server, pos, state);
        }
    }

    /**
     * Handles shade-provider changes anywhere within the configured vertical reach.
     * A block above the crop can notify its lower neighbour even when it is several blocks away.
     */
    public static void onNeighborNotify(BlockEvent.NeighborNotifyEvent event) {
        if (!(event.getLevel() instanceof ServerLevel level)
                || !event.getNotifiedSides().contains(Direction.DOWN)) {
            return;
        }

        BlockPos changedPos = event.getPos();
        int reach = MatchaConfig.SHADE_REACH.get();
        for (int distance = 1; distance <= reach; distance++) {
            BlockPos cropPos = changedPos.below(distance);
            BlockState cropState = level.getBlockState(cropPos);
            if (cropState.getBlock() instanceof TeaBushBlock teaBush) {
                teaBush.refreshShadeTimer(level, cropPos, cropState);
            }
        }
    }

    private void refreshShadeTimer(ServerLevel level, BlockPos pos, BlockState state) {
        if (needsShading(state, level, pos)) {
            startShadeTimer(level, pos);
        } else {
            // Remove the pending shade tick if the bush is no longer covered or mature.
            // The crop only schedules its own block tick for this shading timer.
            level.getBlockTicks().clearArea(new BoundingBox(pos));
        }
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos,
                            BlockState newState, boolean movedByPiston) {
        // Clear a pending timer when this bush is replaced, including break-and-replant at the same position.
        if (!state.is(newState.getBlock()) && level instanceof ServerLevel serverLevel) {
            serverLevel.getBlockTicks().clearArea(new BoundingBox(pos));
        }

        super.onRemove(state, level, pos, newState, movedByPiston);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (needsShading(state, level, pos)) {
            level.setBlock(pos, state.setValue(SHADED, true), Block.UPDATE_CLIENTS);
        }
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        int age = state.getValue(AGE);
        if (age < MAX_AGE) {
            if (level.getRawBrightness(pos.above(), 0) >= 9 && random.nextInt(MatchaConfig.GROWTH_ONE_IN.get()) == 0) {
                level.setBlock(pos, state.setValue(AGE, age + 1), Block.UPDATE_CLIENTS);
            }
        } else if (needsShading(state, level, pos) && random.nextInt(MatchaConfig.SHADE_RANDOM_ONE_IN.get()) == 0) {
            startShadeTimer(level, pos);
        }
    }

    // ------------------------------------------------------------------ harvesting
    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                              Player player, InteractionHand hand, BlockHitResult hit) {
        // let bone meal act instead of harvesting whenever it would do something
        if (stack.is(Items.BONE_MEAL) && isValidBonemealTarget(level, pos, state)) {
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
            int min = MatchaConfig.LEAF_MIN.get();
            int max = Math.max(min, MatchaConfig.LEAF_MAX.get());
            ItemStack drop = new ItemStack(
                    shaded ? MatchaRegistry.TENCHA_LEAF.get() : MatchaRegistry.TEA_LEAF.get(),
                    min + level.random.nextInt(max - min + 1));
            Block.popResource(level, pos, drop);
            level.playSound(null, pos, SoundEvents.SWEET_BERRY_BUSH_PICK_BERRIES, SoundSource.BLOCKS,
                    1.0f, 0.8f + level.random.nextFloat() * 0.4f);

            BlockState regrown = state.setValue(AGE, MatchaConfig.REGROW_AGE.get()).setValue(SHADED, false);
            level.setBlock(pos, regrown, Block.UPDATE_CLIENTS);

            if (level instanceof ServerLevel serverLevel) {
                refreshShadeTimer(serverLevel, pos, regrown);
            }

            level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(player, regrown));
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    // ------------------------------------------------------------------ bone meal / rich soil
    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
        if (state.getValue(AGE) < MAX_AGE) return true;
        return MatchaConfig.BONE_MEAL_SHADES.get() && needsShading(state, level, pos);
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        int age = state.getValue(AGE);
        if (age < MAX_AGE) {
            level.setBlock(pos, state.setValue(AGE, age + 1), Block.UPDATE_CLIENTS);
        } else if (needsShading(state, level, pos)) {
            level.setBlock(pos, state.setValue(SHADED, true), Block.UPDATE_CLIENTS);
        }
    }
}
