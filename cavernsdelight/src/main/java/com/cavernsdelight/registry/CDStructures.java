package com.cavernsdelight.registry;

import com.cavernsdelight.CavernsDelight;
import com.cavernsdelight.worldgen.CaveFrontStructure;
import net.minecraft.core.Registry;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/**
 * Custom cave-facing underground structure & piece type registrations for Cavern's Delight.
 */
public final class CDStructures {
    public static final DeferredRegister<StructureType<?>> STRUCTURE_TYPES =
            DeferredRegister.create(Registry.STRUCTURE_TYPE_REGISTRY, CavernsDelight.MODID);

    public static final DeferredRegister<StructurePieceType> STRUCTURE_PIECES =
            DeferredRegister.create(Registry.STRUCTURE_PIECE_REGISTRY, CavernsDelight.MODID);

    public static final RegistryObject<StructureType<CaveFrontStructure>> CAVE_FRONT_STRUCTURE =
            STRUCTURE_TYPES.register("cave_front", () -> () -> CaveFrontStructure.CODEC);

    public static final RegistryObject<StructurePieceType> CAVE_FRONT_PIECE =
            STRUCTURE_PIECES.register("cave_front_piece",
                    () -> (StructurePieceType.StructureTemplateType) CaveFrontStructure.Piece::new);

    private CDStructures() {
    }
}
