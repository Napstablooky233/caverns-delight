package com.cavernsdelight.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * A generic, purely decorative block that faces the player who placed it and only occupies a
 * small custom {@link VoxelShape} instead of a full cube.
 * <p>
 * Shared by the v2.6.0 cozy decorations (garlic braid, jar rack, herb planter, copper kettle): each
 * one only needs its own properties plus a tight hitbox, so instead of four near-identical classes
 * the shape is injected through the constructor.
 */
public class DecorBlock extends HorizontalDirectionalBlock {
    public static final MapCodec<DecorBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            propertiesCodec(),
            BlockShapeCodec.CODEC.fieldOf("shape").forGetter(block -> block.shape)
    ).apply(instance, DecorBlock::new));

    /** The tight, non-full-cube hitbox this decoration occupies. */
    private final VoxelShape shape;

    @Override
    protected MapCodec<DecorBlock> codec() {
        return CODEC;
    }

    public DecorBlock(BlockBehaviour.Properties properties, VoxelShape shape) {
        super(properties);
        this.shape = shape;
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    /**
     * Faces the player who placed the block, so the front of the decoration always looks at
     * whoever put it down.
     */
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return this.defaultBlockState().setValue(FACING, ctx.getHorizontalDirection().getOpposite());
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    /** Both the outline and the collision box use the same tight decoration shape. */
    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return this.shape;
    }
}
