package me.jules.lumen;

import me.jules.lumen.compat.ChunkyCompat;
import me.jules.lumen.network.LODPayload;
import me.jules.lumen.server.LODGenerator;
import me.jules.lumen.server.LODStore;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.network.ServerPlayerEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Lumen implements ModInitializer {
    public static final String MOD_ID = "lumen";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing Lumen LOD System...");

        PayloadTypeRegistry.playS2C().register(LODPayload.ID, LODPayload.CODEC);

        ServerChunkEvents.CHUNK_LOAD.register((world, chunk) -> {
            LODGenerator.generateLOD(world, chunk).thenAccept(data -> {
                LODStore.store(chunk.getPos().getStartPos(), data);
                LODPayload payload = new LODPayload(chunk.getPos().getStartPos(), 0, data);
                for (ServerPlayerEntity player : PlayerLookup.world(world)) {
                    if (ServerPlayNetworking.canSend(player, LODPayload.ID)) {
                        ServerPlayNetworking.send(player, payload);
                    }
                }
            });
        });

        ChunkyCompat.init();
    }
}
