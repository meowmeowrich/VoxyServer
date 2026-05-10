package me.jules.lumen.client;

import me.jules.lumen.network.LODPayload;
import net.minecraft.util.math.BlockPos;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class LODReceiver {
    private static final Map<BlockPos, byte[]> CLIENT_CACHE = new ConcurrentHashMap<>();
    public void handle(LODPayload payload) { CLIENT_CACHE.put(payload.pos(), payload.data()); }
    public static Map<BlockPos, byte[]> getCache() { return CLIENT_CACHE; }
}
