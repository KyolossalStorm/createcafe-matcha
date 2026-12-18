package net.iamthestorm.createcafematcha;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/** A thin, translucent cloth panel (3/16 thick, like a trapdoor) that sits at the top of its block. */
public class ShadeClothBlock extends Block {
    public static final MapCodec<ShadeClothBlock> CODEC = simpleCodec(ShadeClothBlock::new);
    private static final VoxelShape SHAPE = Block.box(0, 13, 0, 16, 16, 16);

    public ShadeClothBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends Block> codec() {
        return CODEC;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext ctx) {
        return SHAPE;
    }
}
