package com.cavernsdelight.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import vectorwing.farmersdelight.common.block.FeastBlock;

import java.util.function.Supplier;

/**
 * The placed Miner's Hotpot - a Farmer's Delight {@link FeastBlock} that keeps steaming for as
 * long as there is stew left in the pot.
 * <p>
 * All placing, serving and leftover behaviour comes straight from {@code FeastBlock}; this class
 * only adds ambient particles: a lazy curl of steam rising from the middle of the pot and the
 * occasional tiny simmering bubble. Once every serving has been scooped out the pot falls silent.
 */
public class MinersHotpotFeastBlock extends FeastBlock {

    /** Chance per tick that a puff of steam is spawned. */
    private static final float STEAM_CHANCE = 0.35F;
    /** Chance per tick that a simmering bubble pops. */
    private static final float BUBBLE_CHANCE = 0.2F;

    public MinersHotpotFeastBlock(BlockBehaviour.Properties properties, Supplier<Item> servingItem,
                                  boolean hasLeftovers) {
        super(properties, servingItem, hasLeftovers);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        IntegerProperty servingsProperty = this.getServingsProperty();
        if (servingsProperty == null || !state.hasProperty(servingsProperty)) {
            return;
        }
        // An empty pot (no servings left) is cold - no steam, no bubbles.
        if (state.getValue(servingsProperty) <= 0) {
            return;
        }

        double x = pos.getX() + 0.35 + random.nextDouble() * 0.3;
        double y = pos.getY() + 0.52;
        double z = pos.getZ() + 0.35 + random.nextDouble() * 0.3;

        if (random.nextFloat() < STEAM_CHANCE) {
            level.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, x, y, z, 0.0, 0.03, 0.0);
        }
        if (random.nextFloat() < BUBBLE_CHANCE) {
            level.addParticle(ParticleTypes.BUBBLE_POP, x, y, z, 0.0, 0.01, 0.0);
        }
    }
}
