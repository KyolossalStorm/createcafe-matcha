package net.iamthestorm.createcafematcha;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * A thin, translucent cloth panel (3/16 thick) placed like a trapdoor: it goes in the top or bottom half of
 * its block space, chosen by where you click.
 */
public class ShadeClothBlock extends Block {
    public static final MapCodec<ShadeClothBlock> CODEC = simpleCodec(ShadeClothBlock::new);
    public static final EnumProperty<Half> HALF = BlockStateProperties.HALF;

    private static final VoxelShape BOTTOM = Block.box(0, 0, 0, 16, 3, 16);
    private static final VoxelShape TOP = Block.box(0, 13, 0, 16, 16, 16);

    public ShadeClothBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(HALF, Half.BOTTOM));
    }

    @Override
    protected MapCodec<? extends Block> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(HALF);
    }

    @Override
    protected boolean skipRendering(BlockState state, BlockState adjacentState, Direction direction) {
        if (!adjacentState.is(this)) {
            return super.skipRendering(state, adjacentState, direction);
        }

        Half currentHalf = state.getValue(HALF);
        Half adjacentHalf = adjacentState.getValue(HALF);

        // Hide internal side faces when both panels occupy the same half.
        if (direction.getAxis().isHorizontal()) {
            return currentHalf == adjacentHalf;
        }

        // Hide vertical faces only when the panels physically touch.
        return direction == Direction.UP
                ? currentHalf == Half.TOP && adjacentHalf == Half.BOTTOM
                : currentHalf == Half.BOTTOM && adjacentHalf == Half.TOP;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Direction face = context.getClickedFace();
        Half half;

        if (!context.replacingClickedOnBlock() && face.getAxis().isHorizontal()) {
            half = context.getClickLocation().y
                    - (double) context.getClickedPos().getY() > 0.5D
                    ? Half.TOP
                    : Half.BOTTOM;
        } else {
            half = face == Direction.UP ? Half.BOTTOM : Half.TOP;
        }

        return defaultBlockState().setValue(HALF, half);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext ctx) {
        return state.getValue(HALF) == Half.TOP ? TOP : BOTTOM;
    }
}