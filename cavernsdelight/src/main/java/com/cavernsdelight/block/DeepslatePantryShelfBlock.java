package com.cavernsdelight.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.BlockBehaviour;

/**
 * A deepslate pantry shelf - a purely decorative, horizontally facing block.
 * <p>
 * The shelf faces the player who placed it, so the front (and therefore the
 * stored jars) always looks at whoever put it down.
 */
public class DeepslatePantryShelfBlock extends HorizontalDirectionalBlock {
    public static final MapCodec<DeepslatePantryShelfBlock> CODEC = simpleCodec(DeepslatePantryShelfBlock::new);

    @Override
    protected MapCodec<DeepslatePantryShelfBlock> codec() {
        return CODEC;
    }

    public DeepslatePantryShelfBlock(BlockBehaviour.Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return this.defaultBlockState().setValue(FACING, ctx.getHorizontalDirection().getOpposite());
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }
}
