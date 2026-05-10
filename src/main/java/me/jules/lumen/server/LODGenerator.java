package me.jules.lumen.server;

import me.jules.lumen.data.VoxelPalette;
import net.minecraft.util.math.BlockPos;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.block.BlockState;
import net.minecraft.world.chunk.WorldChunk;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LODGenerator {
    private static final ExecutorService EXECUTOR = Executors.newFixedThreadPool(
        Math.max(1, Runtime.getRuntime().availableProcessors() / 2)
    );
    public static CompletableFuture<byte[]> generateLOD(ServerWorld world, WorldChunk chunk) {
        return CompletableFuture.supplyAsync(() -> {
            VoxelPalette palette = new VoxelPalette();
            int chunkX = chunk.getPos().x << 4;
            int chunkZ = chunk.getPos().z << 4;
            byte[] data = new byte[8 * 8 * 8];
            int i = 0;
            for (int y = world.getBottomY(); y < world.getTopY(); y += (world.getHeight() / 8)) {
                for (int z = 0; z < 16; z += 2) {
                    for (int x = 0; x < 16; x += 2) {
                        if (i >= data.length) break;
                        BlockState state = chunk.getBlockState(new BlockPos(chunkX + x, y, chunkZ + z));
                        data[i++] = (byte) palette.getOrAdd(state);
                    }
                }
            }
            return data;
        }, EXECUTOR);
    }
}
