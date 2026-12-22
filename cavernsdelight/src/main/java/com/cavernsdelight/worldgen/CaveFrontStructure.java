package com.cavernsdelight.worldgen;

import com.cavernsdelight.registry.CDStructures;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.TemplateStructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockIgnoreProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

/**
 * Cave-streetfront underground kitchen structure with exact doorway-to-cave alignment
 * and automatic stone foundation piers down to solid rock.
 */
public class CaveFrontStructure extends Structure {
    public static final MapCodec<CaveFrontStructure> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            settingsCodec(instance),
            ResourceLocation.CODEC.listOf().fieldOf("templates").forGetter(s -> s.templates),
            Codec.INT.fieldOf("min_y").forGetter(s -> s.minY),
            Codec.INT.fieldOf("max_y").forGetter(s -> s.maxY)
    ).apply(instance, CaveFrontStructure::new));

    private static final int[][] PROBE_OFFSETS = {
            {0, 0}, {5, 0}, {-5, 0}, {0, 5}, {0, -5}, {5, 5}, {-5, -5}
    };

    private static final int TEMPLATE_W = 11;
    private static final int TEMPLATE_D = 11;

    private final List<ResourceLocation> templates;
    private final int minY;
    private final int maxY;

    public CaveFrontStructure(StructureSettings settings, List<ResourceLocation> templates, int minY, int maxY) {
        super(settings);
        this.templates = templates;
        this.minY = minY;
        this.maxY = maxY;
    }

    @Override
    public Optional<GenerationStub> findGenerationPoint(GenerationContext context) {
        if (this.templates.isEmpty()) {
            return Optional.empty();
        }
        int baseX = context.chunkPos().getMiddleBlockX();
        int baseZ = context.chunkPos().getMiddleBlockZ();

        for (int[] off : PROBE_OFFSETS) {
            int cx = baseX + off[0];
            int cz = baseZ + off[1];
            int surfaceY = context.chunkGenerator().getFirstOccupiedHeight(
                    cx, cz, Heightmap.Types.WORLD_SURFACE_WG, context.heightAccessor(), context.randomState());
            int topY = Math.min(this.maxY, surfaceY - 12);
            if (topY <= this.minY + 5) {
                continue;
            }
            NoiseColumn col = context.chunkGenerator().getBaseColumn(
                    cx, cz, context.heightAccessor(), context.randomState());

            int floorY = findCaveFloor(col, this.minY, topY, context.random());
            if (floorY == Integer.MIN_VALUE) {
                continue;
            }

            Direction streetDir = pickStreetDirection(context, cx, floorY, cz);
            if (streetDir == null) {
                continue;
            }

            Rotation rotation = rotationForSouthFront(streetDir);
            BlockPos placePos = originForDoorway(cx, floorY - 1, cz, rotation, TEMPLATE_W, TEMPLATE_D);

            ResourceLocation chosen = this.templates.get(context.random().nextInt(this.templates.size()));
            return Optional.of(new GenerationStub(placePos, builder ->
                    builder.addPiece(new Piece(context.structureTemplateManager(), chosen, placePos, rotation))));
        }

        return Optional.empty();
    }

    private static int findCaveFloor(NoiseColumn col, int minY, int maxY, RandomSource random) {
        int[] candidates = new int[8];
        int count = 0;
        for (int y = maxY; y >= minY; y--) {
            if (!isSolidGround(col.getBlock(y - 1))) {
                continue;
            }
            if (isAir(col.getBlock(y)) && isAir(col.getBlock(y + 1))
                    && isAir(col.getBlock(y + 2)) && isAir(col.getBlock(y + 3))
                    && isAir(col.getBlock(y + 4))) {
                if (count < candidates.length) {
                    candidates[count++] = y;
                }
                y -= 7;
            }
        }
        return count == 0 ? Integer.MIN_VALUE : candidates[random.nextInt(count)];
    }

    private static Direction pickStreetDirection(GenerationContext context, int x, int floorY, int z) {
        Direction bestDir = null;
        int bestScore = -1;

        for (Direction dir : Direction.Plane.HORIZONTAL) {
            int frontAir3 = countAirInDir(context, x, floorY, z, dir, 3);
            int frontAir6 = countAirInDir(context, x, floorY, z, dir, 6);
            if (frontAir3 < 3 || frontAir3 + frontAir6 < 5) {
                continue;
            }
            boolean streetWalkable = hasFloorNear(context, x + dir.getStepX() * 3, z + dir.getStepZ() * 3, floorY, 3);
            if (!streetWalkable) {
                continue;
            }
            int backSolid = countSolidInDir(context, x, floorY, z, dir.getOpposite(), 6)
                    + countSolidInDir(context, x, floorY, z, dir.getOpposite(), 9);
            int score = (frontAir3 + frontAir6) * 2 + backSolid * 2;
            if (score > bestScore) {
                bestScore = score;
                bestDir = dir;
            }
        }
        return bestDir;
    }

    private static boolean hasFloorNear(GenerationContext context, int x, int z, int targetY, int tol) {
        NoiseColumn col = context.chunkGenerator().getBaseColumn(
                x, z, context.heightAccessor(), context.randomState());
        for (int dy = -tol; dy <= tol; dy++) {
            int y = targetY + dy;
            if (isSolidGround(col.getBlock(y - 1)) && isAir(col.getBlock(y))) {
                return true;
            }
        }
        return false;
    }

    private static int countAirInDir(GenerationContext context, int x, int floorY, int z, Direction dir, int dist) {
        NoiseColumn col = context.chunkGenerator().getBaseColumn(
                x + dir.getStepX() * dist, z + dir.getStepZ() * dist,
                context.heightAccessor(), context.randomState());
        int air = 0;
        for (int dy = 0; dy <= 4; dy++) {
            if (isAir(col.getBlock(floorY + dy))) {
                air++;
            }
        }
        return air;
    }

    private static int countSolidInDir(GenerationContext context, int x, int floorY, int z, Direction dir, int dist) {
        NoiseColumn col = context.chunkGenerator().getBaseColumn(
                x + dir.getStepX() * dist, z + dir.getStepZ() * dist,
                context.heightAccessor(), context.randomState());
        int solid = 0;
        for (int dy = 1; dy <= 4; dy++) {
            if (isSolidGround(col.getBlock(floorY + dy))) {
                solid++;
            }
        }
        return solid;
    }

    private static boolean isAir(BlockState state) {
        return state.isAir();
    }

    private static boolean isSolidGround(BlockState state) {
        return !state.isAir() && state.getFluidState().isEmpty();
    }

    private static Rotation rotationForSouthFront(Direction targetFront) {
        return switch (targetFront) {
            case SOUTH -> Rotation.NONE;
            case WEST -> Rotation.CLOCKWISE_90;
            case NORTH -> Rotation.CLOCKWISE_180;
            case EAST -> Rotation.COUNTERCLOCKWISE_90;
            default -> Rotation.NONE;
        };
    }

    private static BlockPos originForDoorway(int doorX, int floorY, int doorZ, Rotation rot, int w, int d) {
        int lx = w / 2;
        int lz = d - 1;
        return switch (rot) {
            case NONE -> new BlockPos(doorX - lx, floorY, doorZ - lz);
            case CLOCKWISE_90 -> new BlockPos(doorX + lz, floorY, doorZ - lx);
            case CLOCKWISE_180 -> new BlockPos(doorX + lx, floorY, doorZ + lz);
            case COUNTERCLOCKWISE_90 -> new BlockPos(doorX - lz, floorY, doorZ + lx);
        };
    }

    @Override
    public StructureType<?> type() {
        return CDStructures.CAVE_FRONT_STRUCTURE.get();
    }

    public static class Piece extends TemplateStructurePiece {
        public Piece(StructureTemplateManager manager, ResourceLocation template, BlockPos pos, Rotation rotation) {
            super(CDStructures.CAVE_FRONT_PIECE.get(), 0, manager, template, template.toString(),
                    makeSettings(rotation), pos);
        }

        public Piece(StructureTemplateManager manager, CompoundTag tag) {
            super(CDStructures.CAVE_FRONT_PIECE.get(), tag, manager,
                    id -> makeSettings(Rotation.valueOf(tag.getString("Rot"))));
        }

        private static StructurePlaceSettings makeSettings(Rotation rotation) {
            return new StructurePlaceSettings()
                    .setRotation(rotation)
                    .setMirror(Mirror.NONE)
                    .addProcessor(BlockIgnoreProcessor.STRUCTURE_BLOCK);
        }

        @Override
        protected void addAdditionalSaveData(StructurePieceSerializationContext context, CompoundTag tag) {
            super.addAdditionalSaveData(context, tag);
            tag.putString("Rot", this.placeSettings.getRotation().name());
        }

        @Override
        public void postProcess(WorldGenLevel level, StructureManager structureManager, ChunkGenerator generator,
                RandomSource random, BoundingBox box, ChunkPos chunkPos, BlockPos pivot) {
            super.postProcess(level, structureManager, generator, random, box, chunkPos, pivot);
            int baseY = this.templatePosition.getY();
            BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
            for (int x = Math.max(this.boundingBox.minX(), box.minX());
                 x <= Math.min(this.boundingBox.maxX(), box.maxX()); x++) {
                for (int z = Math.max(this.boundingBox.minZ(), box.minZ());
                     z <= Math.min(this.boundingBox.maxZ(), box.maxZ()); z++) {
                    cursor.set(x, baseY, z);
                    BlockState floor = level.getBlockState(cursor);
                    if (floor.isAir() || !floor.getFluidState().isEmpty()) {
                        continue;
                    }
                    BlockState pier = baseY < 0
                            ? Blocks.COBBLED_DEEPSLATE.defaultBlockState()
                            : Blocks.COBBLESTONE.defaultBlockState();
                    for (int dy = 1; dy <= 10; dy++) {
                        cursor.set(x, baseY - dy, z);
                        BlockState below = level.getBlockState(cursor);
                        if (!below.isAir() && below.getFluidState().isEmpty()) {
                            break;
                        }
                        level.setBlock(cursor, (dy % 3 == 0 && baseY >= 0)
                                ? Blocks.MOSSY_COBBLESTONE.defaultBlockState() : pier, 2);
                    }
                }
            }
        }

        @Override
        protected void handleDataMarker(String name, BlockPos pos, ServerLevelAccessor level,
                RandomSource random, BoundingBox box) {
        }
    }
}
