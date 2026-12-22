package com.cavernsdelight.registry;

import com.cavernsdelight.CavernsDelight;
import com.cavernsdelight.block.CavePlantBlock;
import com.cavernsdelight.block.DecorBlock;
import com.cavernsdelight.block.DeepslatePantryShelfBlock;
import com.cavernsdelight.block.MinersHotpotFeastBlock;
import com.cavernsdelight.block.TinCanStackBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MaterialColor;
import net.minecraft.world.level.material.Material;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import vectorwing.farmersdelight.common.block.PieBlock;

import java.util.function.Predicate;

/**
 * All blocks registered by Cavern's Delight.
 */
public class CDBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, CavernsDelight.MODID);

    /** A crate packed with glow berries - decorative storage block. */
    public static final RegistryObject<Block> GLOW_BERRY_CRATE = BLOCKS.register("glow_berry_crate",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.WOOD)));

    /** A crate packed with cave mushrooms - decorative storage block. */
    public static final RegistryObject<Block> CAVE_MUSHROOM_CRATE = BLOCKS.register("cave_mushroom_crate",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.WOOD)));

    // ------------------------------------------------------------------
    // v1.2.0 additions - placeable blocks
    // ------------------------------------------------------------------

    /** A whole glow berry tart, baked and placed on a table - right-click to slice. */
    public static final RegistryObject<Block> GLOW_BERRY_TART = BLOCKS.register("glow_berry_tart",
            () -> new PieBlock(BlockBehaviour.Properties.copy(Blocks.CAKE).noOcclusion(), CDItems.GLOW_BERRY_TART_SLICE));

    // ------------------------------------------------------------------
    // v2.0.0 additions - "The Miner's Underground Kitchen"
    // ------------------------------------------------------------------

    /** A sturdy miner's lantern - brighter than a vanilla lantern, keeps the caves at bay. */
    public static final RegistryObject<Block> MINERS_LANTERN = BLOCKS.register("miners_lantern",
            () -> new LanternBlock(BlockBehaviour.Properties.copy(Blocks.LANTERN)
                    .lightLevel(state -> 15)
                    .noOcclusion()));

    /** A carved deepslate shelf used to store jars and cans underground. */
    public static final RegistryObject<Block> DEEPSLATE_PANTRY_SHELF = BLOCKS.register("deepslate_pantry_shelf",
            () -> new DeepslatePantryShelfBlock(BlockBehaviour.Properties.copy(Blocks.DEEPSLATE_BRICKS)
                    .strength(2.5F, 4.0F)));

    /** A stack of empty tin cans left behind by previous mining crews. */
    public static final RegistryObject<Block> TIN_CAN_STACK = BLOCKS.register("tin_can_stack",
            () -> new TinCanStackBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BARS)
                    .strength(1.0F, 2.0F)
                    .noOcclusion()));

    /** A weathered crate washed down into the caves, still full of supplies. */
    public static final RegistryObject<Block> WEATHERED_SUPPLY_CRATE = BLOCKS.register("weathered_supply_crate",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.WOOD)));

    /**
     * A full Miner's Hotpot set down on the floor - right-click with a bowl to take a
     * {@link CDItems#MINERS_HOTPOT_SERVING serving}.
     * <p>
     * Backed by {@link MinersHotpotFeastBlock}, a {@code FeastBlock} that keeps steaming while
     * there are servings left in the pot.
     */
    public static final RegistryObject<Block> MINERS_HOTPOT_FEAST = BLOCKS.register("miners_hotpot_feast",
            () -> new MinersHotpotFeastBlock(BlockBehaviour.Properties.copy(Blocks.CAKE).noOcclusion(),
                    CDItems.MINERS_HOTPOT_SERVING, true));

    // ------------------------------------------------------------------
    // v2.3.0 additions - "Flora & Nether Spices"
    // ------------------------------------------------------------------

    /**
     * Ground blocks a cave plant can take root in: plain stone and its cobbled / deepslate cousins,
     * mossy cave floors and the dirt patches that collect in dry tunnels.
     */
    private static final Predicate<BlockState> CAVE_GROUND = state ->
            state.is(Blocks.STONE)
                    || state.is(Blocks.DEEPSLATE)
                    || state.is(Blocks.COBBLESTONE)
                    || state.is(Blocks.COBBLED_DEEPSLATE)
                    || state.is(Blocks.MOSS_BLOCK)
                    || state.is(Blocks.CLAY)
                    || state.is(Blocks.DIRT)
                    || state.is(Blocks.COARSE_DIRT)
                    || state.is(Blocks.ROOTED_DIRT)
                    || state.is(Blocks.FARMLAND)
                    || state.is(Blocks.MUD);

    /** Ground blocks a Nether plant can take root in: netherrack, nylium, soul soil, magma and basalt. */
    private static final Predicate<BlockState> NETHER_GROUND = state ->
            state.is(Blocks.NETHERRACK)
                    || state.is(Blocks.CRIMSON_NYLIUM)
                    || state.is(Blocks.WARPED_NYLIUM)
                    || state.is(Blocks.SOUL_SOIL)
                    || state.is(Blocks.SOUL_SAND)
                    || state.is(Blocks.BASALT)
                    || state.is(Blocks.BLACKSTONE)
                    || state.is(Blocks.MAGMA_BLOCK);

    /** A wild garlic clove that sprouts in dim caves (<= 12 light) or any lit moss/farmland. */
    public static final RegistryObject<Block> CAVE_GARLIC = BLOCKS.register("cave_garlic",
            () -> new CavePlantBlock(plantProperties(MaterialColor.PLANT), CAVE_GROUND, 12));

    /** A glowing amber-capped mushroom that thrives in dim caves (<= 12 light) or moss/farmland. */
    public static final RegistryObject<Block> AMBER_CAP_MUSHROOM = BLOCKS.register("amber_cap_mushroom",
            () -> new CavePlantBlock(plantProperties(MaterialColor.COLOR_ORANGE).lightLevel(state -> 6),
                    CAVE_GROUND, 12));

    /** A fierce pepper that fruits in any light on Nether soils. */
    public static final RegistryObject<Block> CINDER_PEPPER = BLOCKS.register("cinder_pepper",
            () -> new CavePlantBlock(plantProperties(MaterialColor.COLOR_ORANGE).lightLevel(state -> 5),
                    NETHER_GROUND, 15));

    // ------------------------------------------------------------------
    // v2.5.0 additions - "Cavern Sushi & Wasabi"
    // ------------------------------------------------------------------

    /** A pungent wasabi root that sprouts on damp cave floors in dim light (<= 12 light). */
    public static final RegistryObject<Block> CAVE_WASABI = BLOCKS.register("cave_wasabi",
            () -> new CavePlantBlock(plantProperties(MaterialColor.PLANT), CAVE_GROUND, 12));

    // ------------------------------------------------------------------
    // v2.6.0 additions - cozy decorations
    // ------------------------------------------------------------------

    /** A braid of cave garlic hung up to dry - purely decorative, faces the player who placed it. */
    public static final RegistryObject<Block> HANGING_CAVE_GARLIC_BRAID = BLOCKS.register("hanging_cave_garlic_braid",
            () -> new DecorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)
                    .strength(1.0F, 2.0F)
                    .sound(SoundType.WOOD)
                    .noOcclusion(),
                    Block.box(4.0, 2.0, 4.0, 12.0, 16.0, 12.0)));

    /** A little wooden rack of spice jars - purely decorative, faces the player who placed it. */
    public static final RegistryObject<Block> CAVE_SPICE_JAR_RACK = BLOCKS.register("cave_spice_jar_rack",
            () -> new DecorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)
                    .strength(1.0F, 2.0F)
                    .sound(SoundType.WOOD)
                    .noOcclusion(),
                    Block.box(2.0, 0.0, 3.0, 14.0, 10.0, 13.0)));

    /** A mossy stone planter of cavern herbs that gives off a faint glow. */
    public static final RegistryObject<Block> CAVERN_HERB_PLANTER = BLOCKS.register("cavern_herb_planter",
            () -> new DecorBlock(BlockBehaviour.Properties.copy(Blocks.DEEPSLATE_BRICKS)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.STONE)
                    .lightLevel(state -> 5)
                    .noOcclusion(),
                    Block.box(1.0, 0.0, 2.0, 15.0, 9.0, 14.0)));

    /** A dented copper kettle left to simmer - purely decorative, faces the player who placed it. */
    public static final RegistryObject<Block> MINERS_COPPER_KETTLE = BLOCKS.register("miners_copper_kettle",
            () -> new DecorBlock(BlockBehaviour.Properties.copy(Blocks.COPPER_BLOCK)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.COPPER)
                    .noOcclusion(),
                    Block.box(3.0, 0.0, 3.0, 13.0, 10.0, 13.0)));

    /** Shared properties of the v2.3.0 plantable flora: randomTicks for gentle spreading. */
    private static BlockBehaviour.Properties plantProperties(MaterialColor mapColor) {
        return BlockBehaviour.Properties.of(Material.PLANT, mapColor)
                .noCollission()
                .randomTicks()
                .instabreak()
                .sound(SoundType.GRASS)
                .offsetType(BlockBehaviour.OffsetType.XZ);
    }

    private CDBlocks() {
    }
}
