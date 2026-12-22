package com.cavernsdelight.block;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import java.util.List;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class BlockShapeCodec {
    private static final Codec<AABB> BOX = Codec.DOUBLE.listOf().comapFlatMap(
            coordinates -> coordinates.size() == 6
                    ? DataResult.success(new AABB(coordinates.get(0), coordinates.get(1), coordinates.get(2),
                            coordinates.get(3), coordinates.get(4), coordinates.get(5)))
                    : DataResult.error(() -> "A block shape box requires six coordinates"),
            box -> List.of(box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ));

    public static final Codec<VoxelShape> CODEC = BOX.listOf().xmap(
            boxes -> {
                VoxelShape shape = Shapes.empty();
                for (AABB box : boxes) {
                    shape = Shapes.or(shape, Shapes.create(box));
                }
                return shape;
            },
            VoxelShape::toAabbs);

    private BlockShapeCodec() {
    }
}
