package com.cavernsdelight.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.function.Predicate;

/**
 * A small plantable cavern or Nether plant with simple soil + light rules, gentle natural
 * spreading on random ticks, and Bone Meal propagation.
 */
public class CavePlantBlock extends BushBlock implements BonemealableBlock {
    private static final VoxelShape SHAPE = Block.box(3.0, 0.0, 3.0, 13.0, 11.0, 13.0);

    private final Predicate<BlockState> groundPredicate;
    /** Max raw light level to survive/spread (15 = any light, e.g. Nether plants). */
    private final int maxLightLevel;

    public CavePlantBlock(BlockBehaviour.Properties properties, Predicate<BlockState> groundPredicate) {
        this(properties, groundPredicate, 15);
    }

    public CavePlantBlock(BlockBehaviour.Properties properties, Predicate<BlockState> groundPredicate, int maxLightLevel) {
        super(properties);
        this.groundPredicate = groundPredicate;
        this.maxLightLevel = maxLightLevel;
    }

    @Override
    public boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return this.groundPredicate.test(state);
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos belowPos = pos.below();
        BlockState belowState = level.getBlockState(belowPos);
        if (!this.mayPlaceOn(belowState, level, belowPos)) {
            return false;
        }
        // Always allowed on Moss Block / Rooted Dirt / Farmland so players can farm/decorate in lit bases
        if (this.maxLightLevel >= 15
                || belowState.is(Blocks.MOSS_BLOCK)
                || belowState.is(Blocks.ROOTED_DIRT)
                || belowState.is(Blocks.FARMLAND)) {
            return true;
        }
        return level.getRawBrightness(pos, 0) <= this.maxLightLevel;
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (random.nextInt(25) != 0) {
            return;
        }
        // Keep local density reasonable (max 4 nearby, like vanilla mushrooms)
        int nearby = 0;
        for (BlockPos checkPos : BlockPos.betweenClosed(pos.offset(-2, -1, -2), pos.offset(2, 1, 2))) {
            if (level.getBlockState(checkPos).is(this)) {
                nearby++;
                if (nearby >= 5) {
                    return;
                }
            }
        }
        trySpread(level, pos, random);
    }

    private boolean trySpread(ServerLevel level, BlockPos origin, RandomSource random) {
        for (int attempt = 0; attempt < 6; attempt++) {
            BlockPos target = origin.offset(
                    random.nextInt(3) - 1,
                    random.nextInt(3) - 1,
                    random.nextInt(3) - 1);
            if (level.isEmptyBlock(target) && this.defaultBlockState().canSurvive(level, target)) {
                level.setBlock(target, this.defaultBlockState(), 2);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean isValidBonemealTarget(BlockGetter level, BlockPos pos, BlockState state, boolean isClient) {
        return true;
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        if (!trySpread(level, pos, random)) {
            popResource(level, pos, new ItemStack(this));
        }
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }
}
