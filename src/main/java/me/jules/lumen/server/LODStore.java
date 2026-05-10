package me.jules.lumen.server;

import net.minecraft.util.math.BlockPos;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class LODStore {
    private static final Map<BlockPos, byte[]> STORAGE = new ConcurrentHashMap<>();
    public static void store(BlockPos pos, byte[] data) { STORAGE.put(pos, data); }
}
