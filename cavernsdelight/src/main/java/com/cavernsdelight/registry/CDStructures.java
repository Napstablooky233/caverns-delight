package com.cavernsdelight.registry;

import com.cavernsdelight.CavernsDelight;
import com.cavernsdelight.worldgen.CaveFrontStructure;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

/**
 * Custom cave-facing underground structure & piece type registrations for Cavern's Delight.
 */
public final class CDStructures {
    public static final DeferredRegister<StructureType<?>> STRUCTURE_TYPES =
            DeferredRegister.create(Registries.STRUCTURE_TYPE, CavernsDelight.MODID);

    public static final DeferredRegister<StructurePieceType> STRUCTURE_PIECES =
            DeferredRegister.create(Registries.STRUCTURE_PIECE, CavernsDelight.MODID);

    public static final DeferredHolder<StructureType<?>, StructureType<CaveFrontStructure>> CAVE_FRONT_STRUCTURE =
            STRUCTURE_TYPES.register("cave_front", () -> () -> CaveFrontStructure.CODEC);

    public static final DeferredHolder<StructurePieceType, StructurePieceType> CAVE_FRONT_PIECE =
            STRUCTURE_PIECES.register("cave_front_piece",
                    () -> (StructurePieceType.StructureTemplateType) CaveFrontStructure.Piece::new);

    private CDStructures() {
    }
}
